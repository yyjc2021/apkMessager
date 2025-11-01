package p000X;

import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;

/* renamed from: X.FnJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33303FnJ {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final ClientDataSourceIdentifier A00(GK7 gk7) {
        String str = gk7.A01;
        switch (str.hashCode()) {
            case 849749245:
                if (str.equals("DOUBLE_SERVER_QUERY_PRIMARY")) {
                    return ClientDataSourceIdentifier.A07;
                }
                break;
            case 914460483:
                if (str.equals("SINGLE_SERVER_QUERY")) {
                    return ClientDataSourceIdentifier.A0C;
                }
                break;
            case 1589883311:
                if (str.equals("DOUBLE_SERVER_QUERY_SECONDARY")) {
                    return ClientDataSourceIdentifier.A08;
                }
                break;
        }
        return ClientDataSourceIdentifier.A06;
    }
}
