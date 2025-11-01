package p000X;

/* renamed from: X.9kH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203149kH {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str) {
        switch (str.hashCode()) {
            case -1162027870:
                return str.equals("sc_thread_view_button_video") ? "sc_thread_view_menu_button_video" : str;
            case -757810778:
                if (str.equals("sc_thread_view_button")) {
                    return "sc_thread_view_menu_button";
                }
                break;
            case -229185361:
                if (str.equals("multiway_call_thread_view_button")) {
                    return "multiway_call_thread_view_menu_button";
                }
                break;
            case 911908243:
                if (str.equals("thread_view_button_video")) {
                    return "thread_view_menu_button_video";
                }
                break;
            case 1145979735:
                if (str.equals("thread_view_button")) {
                    return "thread_view_menu_button";
                }
                break;
            case 1742671667:
                if (str.equals("multiway_call_thread_view_video_button")) {
                    return "multiway_call_thread_view_menu_video_button";
                }
                break;
        }
    }
}
