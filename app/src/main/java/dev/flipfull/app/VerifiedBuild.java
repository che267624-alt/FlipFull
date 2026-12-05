package dev.flipfull.app;
final class VerifiedBuild {
    static boolean supportedDevice(String maker, String model) {
        return "samsung".equalsIgnoreCase(maker) && "SM-F766U".equals(model);
    }
    static boolean matches(String expected, String observed) {
        return expected != null && expected.matches("[a-f0-9]{64}") && expected.equals(observed);
    }
}
