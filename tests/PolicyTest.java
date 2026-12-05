package dev.flipfull.app;
final class PolicyTest {
    static void check(boolean b) { if(!b) throw new AssertionError(); }
    public static void main(String[] args) {
        String internal = "Display: mDisplayId=0\n mCurrentFocus=Window{1 u0 com.example.main/.Main}\n";
        String cover = "Display: mDisplayId=1\n mCurrentFocus=Window{2 u0 com.tencent.mm/.Main}\n";
        String other = "Display: mDisplayId=2\n mCurrentFocus=Window{3 u0 com.example.other/.Main}\n";
        check(CoverState.focusedApp(internal+cover+other).equals("com.tencent.mm"));
        check(CoverState.focusedApp(internal+"Display: mDisplayId=1\n mCurrentFocus=null\n"+other).isEmpty());
        check(CoverState.focusedApp(internal+other).isEmpty());
        check(CoverState.focusedApp(cover.replace("com.tencent.mm","com.android.systemui")).isEmpty());
        check(CoverState.focusedApp(cover.replace("com.tencent.mm","com.samsung.android.app.coverlauncher")).isEmpty());
        check(CoverState.coverOn("Display id 0: state ON\nDisplay id 1: DisplayInfo state ON"));
        check(!CoverState.coverOn("Display id 0: state ON\nDisplay id 1: DisplayInfo state OFF"));
        check(!CoverState.coverOn("Display id 10: DisplayInfo state ON"));
        check(CoverState.shouldApply("landscape\n"));
        check(!CoverState.shouldApply("fullscreen"));
        check(!CoverState.shouldApply("null"));
        String hash="a".repeat(64);
        check(VerifiedBuild.supportedDevice("samsung","SM-F766U"));
        check(!VerifiedBuild.supportedDevice("samsung","SM-F766U1"));
        check(!VerifiedBuild.matches("",""));
        check(!VerifiedBuild.matches(hash,"b".repeat(64)));
        check(VerifiedBuild.matches(hash,hash));
        check(WindowReply.classify("Result: Parcel(00000000 '....')")==WindowReply.Kind.OK);
        check(WindowReply.classify("Result: Parcel( 00000000 '....')")==WindowReply.Kind.OK);
        check(WindowReply.classify("Result: Parcel(\n  0x00000000: 00000000 '....'\n)")==WindowReply.Kind.OK);
        check(WindowReply.classify("Result: Parcel(00000000: 00000000)")==WindowReply.Kind.OK);
        check(WindowReply.classify("Result: Parcel(NULL)")==WindowReply.Kind.EMPTY);
        check(WindowReply.classify("Result: Parcel()")==WindowReply.Kind.EMPTY);
        check(WindowReply.classify("Result: Parcel(ffffffff 00000000 '........')")==WindowReply.Kind.REJECTED);
        check(WindowReply.classify("Result: Parcel(0x00000000: ffffffff 00000000)")==WindowReply.Kind.REJECTED);
        check(WindowReply.classify("Permission denied")==WindowReply.Kind.REJECTED);
        check(WindowReply.classify("")==WindowReply.Kind.REJECTED);
        check(WindowReply.classify("Failed\nResult: Parcel(NULL)")==WindowReply.Kind.REJECTED);
        CoverEventPolicy.LaunchGate gate=new CoverEventPolicy.LaunchGate();
        check(gate.enter("com.tencent.mm"));
        check(!gate.enter("com.tencent.mm"));
        check(!gate.enter("com.android.systemui"));
        check(gate.current("com.tencent.mm"));
        check(gate.enter("com.example.second"));
        check(gate.enter("com.tencent.mm"));
        gate.reset();
        check(gate.enter("com.tencent.mm"));
        check(!CoverEventPolicy.eligibleForCover(false,"com.tencent.mm","com.tencent.mm"));
        check(!CoverEventPolicy.eligibleForCover(true,"com.tencent.mm","com.example.second"));
        check(CoverEventPolicy.eligibleForCover(true,"com.tencent.mm","com.tencent.mm"));
        check(!CoverEventPolicy.eligible("bad package"));
        check(!CoverEventPolicy.launcher("com.android.systemui","Keyboard"));
        check(CoverEventPolicy.launcher("com.android.systemui","CoverLauncherActivity"));
        System.out.println("40 checks passed");
    }
}
