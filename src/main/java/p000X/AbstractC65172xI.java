package p000X;

/* renamed from: X.2xI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC65172xI {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final C1CR A00(String str) {
        if (str == null || str.length() == 0) {
            return C1CR.A0D;
        }
        String strA04 = C24750yX.A04(str);
        switch (strA04.hashCode()) {
            case -2102929198:
                if (strA04.equals("messengercallguestuser")) {
                    return C1CR.A07;
                }
                break;
            case -384941004:
                if (strA04.equals("rtcactor")) {
                    return C1CR.A0B;
                }
                break;
            case 3433103:
                if (strA04.equals("page")) {
                    return C1CR.A08;
                }
                break;
            case 3599307:
                if (strA04.equals("user")) {
                    return C1CR.A03;
                }
                break;
            case 96891546:
                if (strA04.equals("event")) {
                    return C1CR.A02;
                }
                break;
            case 98629247:
                if (strA04.equals("group")) {
                    return C1CR.A04;
                }
                break;
            case 331844189:
                if (strA04.equals("instagrammessaginguser")) {
                    return C1CR.A05;
                }
                break;
            case 895828417:
                if (strA04.equals("unavailablemessagingactor")) {
                    return C1CR.A0C;
                }
                break;
            case 929309850:
                if (strA04.equals("neoapproveduser")) {
                    return C1CR.A09;
                }
                break;
            case 1240019781:
                if (strA04.equals("livechatonlyperson")) {
                    return C1CR.A06;
                }
                break;
            case 1438419119:
                if (strA04.equals("reducedmessagingactor")) {
                    return C1CR.A0A;
                }
                break;
        }
        C18960nH.A0P("MessagingActorType", "Got an actor of an unsupported GraphQL type: %s", str);
        return C1CR.A0D;
    }
}
