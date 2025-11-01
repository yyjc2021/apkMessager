package p000X;

import com.facebook.rtc.launch.CallStartOutcome;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class HDF implements Runnable {
    public static final String __redex_internal_original_name = "RsysBridge$startOutgoingOneToOneCall$startCallSuccess$1$1";
    public final /* synthetic */ ListenableFuture A00;
    public final /* synthetic */ InterfaceC89104Dm A01;

    public HDF(ListenableFuture listenableFuture, InterfaceC89104Dm interfaceC89104Dm) {
        this.A00 = listenableFuture;
        this.A01 = interfaceC89104Dm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.CsZ(null, Boolean.valueOf(C18O.A1W(((CallStartOutcome) this.A00.get()).A00, C8BI.A03)));
    }
}
