package p000X;

/* loaded from: classes6.dex */
public abstract class D0D {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final CO8 A00(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1164796241:
                    if (str.equals("community_creation_ia_inbox_folders")) {
                        return CO8.A0L;
                    }
                    break;
                case 629233382:
                    if (str.equals("deeplink")) {
                        return CO8.A0c;
                    }
                    break;
                case 1311213854:
                    if (str.equals("group_chat_upgrades")) {
                        return CO8.A0C;
                    }
                    break;
                case 1812520830:
                    if (str.equals("community_creation_new_message_sheet")) {
                        return CO8.A0Y;
                    }
                    break;
            }
        }
        return CO8.A0n;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Pj8 A01(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1164796241:
                    if (str.equals("community_creation_ia_inbox_folders")) {
                        return Pj8.A0L;
                    }
                    break;
                case 629233382:
                    if (str.equals("deeplink")) {
                        return Pj8.A0P;
                    }
                    break;
                case 1311213854:
                    if (str.equals("group_chat_upgrades")) {
                        return Pj8.A0K;
                    }
                    break;
                case 1671740846:
                    if (str.equals("community_deprecation_upsell")) {
                        return Pj8.A0I;
                    }
                    break;
                case 1812520830:
                    if (str.equals("community_creation_new_message_sheet")) {
                        return Pj8.A0O;
                    }
                    break;
            }
        }
        return Pj8.A0u;
    }
}
