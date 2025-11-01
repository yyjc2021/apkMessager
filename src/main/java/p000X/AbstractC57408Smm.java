package p000X;

import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Smm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57408Smm {
    public static final int A00(AbstractC57098Sdp abstractC57098Sdp, AbstractC56446S6v abstractC56446S6v) {
        AbstractC56446S6v abstractC56446S6vA0j;
        boolean z = abstractC56446S6v instanceof S7C;
        if (!z) {
            S7C s7c = ((S7F) abstractC56446S6v).A05.A07;
            if (s7c != null) {
                abstractC56446S6vA0j = s7c.A0j();
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Child of ");
            sbA0k.append(abstractC56446S6v);
            AbstractC58463THh.A01(AnonymousClass001.A0e(" cannot be null when calculating alignment line", sbA0k));
            throw C0RU.createAndThrow();
        }
        abstractC56446S6vA0j = ((S7C) abstractC56446S6v).A07;
        if (abstractC56446S6vA0j != null) {
            if (abstractC56446S6v.A0b().AYY().containsKey(abstractC57098Sdp)) {
                Number numberA0m = C18N.A0m(abstractC57098Sdp, abstractC56446S6v.A0b().AYY());
                if (numberA0m != null) {
                    return numberA0m.intValue();
                }
                return Integer.MIN_VALUE;
            }
            int iA0Z = abstractC56446S6vA0j.A0Z(abstractC57098Sdp);
            if (iA0Z == Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            abstractC56446S6vA0j.A05 = true;
            abstractC56446S6v.A04 = true;
            if (z) {
                S7C s7c2 = (S7C) abstractC56446S6v;
                GraphicsLayer graphicsLayer = s7c2.A05;
                if (graphicsLayer != null) {
                    s7c2.A0W(graphicsLayer, s7c2.A00, s7c2.A01);
                } else {
                    s7c2.A0X(s7c2.A0B, s7c2.A00, s7c2.A01);
                }
            } else {
                S7F s7f = (S7F) abstractC56446S6v;
                s7f.A0X(null, 0.0f, s7f.A00);
            }
            abstractC56446S6vA0j.A05 = false;
            abstractC56446S6v.A04 = false;
            boolean z2 = abstractC57098Sdp instanceof C56438S6n;
            long j = abstractC56446S6vA0j instanceof S7C ? ((S7C) abstractC56446S6vA0j).A01 : ((S7F) abstractC56446S6vA0j).A00;
            return iA0Z + ((int) (z2 ? j & KeyPairVersion.UINT32MAX : j >> 32));
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Child of ");
        sbA0k2.append(abstractC56446S6v);
        AbstractC58463THh.A01(AnonymousClass001.A0e(" cannot be null when calculating alignment line", sbA0k2));
        throw C0RU.createAndThrow();
    }
}
