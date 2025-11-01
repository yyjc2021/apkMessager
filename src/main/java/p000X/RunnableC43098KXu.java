package p000X;

import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;

/* renamed from: X.KXu */
/* loaded from: classes8.dex */
public final class RunnableC43098KXu implements Runnable {
    public static final String __redex_internal_original_name = "ArtHandlerImpl$applyArtItem$1";
    public final /* synthetic */ C7Rx A00;
    public final /* synthetic */ ArtItem A01;
    public final /* synthetic */ CompositionInfo A02;
    public final /* synthetic */ boolean A03;

    public RunnableC43098KXu(C7Rx c7Rx, ArtItem artItem, CompositionInfo compositionInfo, boolean z) {
        this.A00 = c7Rx;
        this.A01 = artItem;
        this.A03 = z;
        this.A02 = compositionInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7Rx c7Rx = this.A00;
        c7Rx.A03.D9g();
        C42041JuR c42041JuR = c7Rx.A01;
        c42041JuR.A0p(this.A01, this.A02, null, this.A03);
        if (C42041JuR.A0N(c42041JuR)) {
            C42041JuR.A0D(c42041JuR);
        }
    }
}
