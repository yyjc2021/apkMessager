package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.FoJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33364FoJ {
    public static final boolean A00(EnumC32463FLf enumC32463FLf, InterfaceC36404HRe interfaceC36404HRe, GC2 gc2, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, ListenableFuture listenableFuture3, boolean z) {
        AbstractC22363AkO.A1V(listenableFuture, listenableFuture2, listenableFuture3, interfaceC36404HRe, gc2);
        if (enumC32463FLf == EnumC32463FLf.A0C) {
            return true;
        }
        if (!z) {
            try {
                if ((ECI.A1b(listenableFuture) || ECI.A1b(listenableFuture2)) && !interfaceC36404HRe.B0k().A0n) {
                    if (ECI.A1b(listenableFuture3)) {
                        return true;
                    }
                }
            } catch (Exception e) {
                C18960nH.A0J("BroadcastFlowHoistedMoreWaysToShareSectionsLoader", "BroadcastFlowSectionsLoader failure", e);
                gc2.A01(e);
            }
        }
        return false;
    }
}
