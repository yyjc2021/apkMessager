package p000X;

/* renamed from: X.6Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC132456Ky {
    public static final InterfaceC132456Ky A00 = new InterfaceC132456Ky() { // from class: X.6Kz
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        @Override // p000X.InterfaceC132456Ky
        public AbstractC158377bj AK1(C132756Mc c132756Mc) {
            String str = c132756Mc.A0b;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1348231605:
                        if (str.equals("application/x-icy")) {
                            return new C51471Ots();
                        }
                        break;
                    case -1248341703:
                        if (str.equals("application/id3")) {
                            return new C51472Ott();
                        }
                        break;
                    case 1154383568:
                        if (str.equals("application/x-emsg")) {
                            return new C51469Otq();
                        }
                        break;
                    case 1652648887:
                        if (str.equals("application/x-scte35")) {
                            return new C51470Otr();
                        }
                        break;
                }
            }
            throw AbstractC10760Rg.A04("Attempted to create decoder for unsupported MIME type: ", str);
        }

        @Override // p000X.InterfaceC132456Ky
        public boolean DEF(C132756Mc c132756Mc) {
            String str = c132756Mc.A0b;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str);
        }
    };

    AbstractC158377bj AK1(C132756Mc c132756Mc);

    boolean DEF(C132756Mc c132756Mc);
}
