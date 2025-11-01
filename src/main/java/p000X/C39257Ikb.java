package p000X;

import com.facebook.messaging.photos.editing.layer.Layer;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ikb */
/* loaded from: classes8.dex */
public final class C39257Ikb extends KHZ {
    public final /* synthetic */ C42348K4b A00;

    public C39257Ikb(C42348K4b c42348K4b) {
        this.A00 = c42348K4b;
    }

    @Override // p000X.InterfaceC44539KyL
    public boolean CRS(JYP jyp) {
        C42348K4b c42348K4b = this.A00;
        if (c42348K4b.A0p) {
            ImmutableList immutableList = c42348K4b.A0W.A01;
            if (immutableList == null || immutableList.isEmpty()) {
                return false;
            }
            float fA00 = jyp.A00();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                Layer layerA0w = AbstractC36435HSq.A0w(it);
                Preconditions.checkNotNull(c42348K4b.A0f.get(layerA0w));
                float f = layerA0w.A00;
                float fMin = Math.min(7.5f, Math.max(0.1f, jyp.A00() * f));
                if (fMin == 0.1f) {
                    fA00 = Math.max(fA00, fMin / f);
                } else if (fMin == 7.5f) {
                    fA00 = Math.min(fA00, fMin / f);
                }
            }
            C4GG it2 = immutableList.iterator();
            while (it2.hasNext()) {
                Layer layerA0w2 = AbstractC36435HSq.A0w(it2);
                layerA0w2.A09(layerA0w2.A00 * fA00);
            }
        } else {
            AbstractC42001JtZ abstractC42001JtZ = c42348K4b.A0a;
            if (abstractC42001JtZ != null && c42348K4b.A0n) {
                Layer layer = abstractC42001JtZ.A06;
                float fA002 = layer.A00 * jyp.A00();
                layer.A09(fA002);
                C38792Ia7 c38792Ia7 = c42348K4b.A0U;
                if (c38792Ia7 != null) {
                    c38792Ia7.A06.A09(fA002);
                }
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC44539KyL
    public boolean CRU(JYP jyp) {
        int i = (int) jyp.A03;
        int i2 = (int) jyp.A04;
        C42348K4b c42348K4b = this.A00;
        ImmutableList immutableListA07 = C42348K4b.A07(c42348K4b, i, i2);
        if (immutableListA07 == null || immutableListA07.isEmpty()) {
            return c42348K4b.A0a != null && c42348K4b.A0n;
        }
        if (!c42348K4b.A0u) {
            C4GG it = immutableListA07.iterator();
            while (it.hasNext()) {
                Layer layerA0w = AbstractC36435HSq.A0w(it);
                if (C42348K4b.A03(c42348K4b, layerA0w, i, i2) != null) {
                    C42348K4b.A09(C42348K4b.A03(c42348K4b, layerA0w, i, i2), c42348K4b, layerA0w);
                }
            }
        }
        c42348K4b.A0v = true;
        return true;
    }
}
