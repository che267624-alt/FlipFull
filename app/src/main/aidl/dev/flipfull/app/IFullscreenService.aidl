package dev.flipfull.app;
interface IFullscreenService {
    String status() = 0;
    String setEnabled(boolean enabled) = 1;
    oneway void windowChanged(String packageName) = 2;
    void destroy() = 16777114;
}
