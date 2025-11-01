package p000X;

/* loaded from: classes8.dex */
public abstract class JG3 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static Integer A00(String str) {
        switch (str.hashCode()) {
            case -1042882535:
                if (str.equals("do_nothing")) {
                    return C0RG.A01;
                }
                break;
            case 511885841:
                if (str.equals("close_optin")) {
                    return C0RG.A00;
                }
                break;
            case 933194854:
                if (str.equals("primary_button_action")) {
                    return C0RG.A0C;
                }
                break;
            case 1408665232:
                if (str.equals("default_behavior")) {
                    return C0RG.A0Y;
                }
                break;
            case 1597169752:
                if (str.equals("secondary_button_action")) {
                    return C0RG.A0N;
                }
                break;
        }
        C18960nH.A0P("ZeroOptinInterstitialActivityBase", "Encountered unexpected BackButtonBehavior string: %s", str);
        return null;
    }
}
