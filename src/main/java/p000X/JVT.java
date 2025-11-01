package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes8.dex */
public final class JVT {
    public final /* synthetic */ C42349K4c A00;

    public JVT(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    public void A00() {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KD5 kd5 = c42349K4c.A1L.A0K;
        EffectItem effectItem = kd5.A0E;
        if (effectItem != null) {
            KD5.A05(kd5.A03, kd5, effectItem.A01());
        }
        c42349K4c.A11.A0Z();
        c42349K4c.A1U.A07();
        if (c42349K4c.A0c()) {
            c42349K4c.A1G.A08.A07(AbstractC36437HSs.A0K(((C40265J7g) c42349K4c.A1e.get()).A04));
        }
    }
}
