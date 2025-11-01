package p000X;

import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;

/* renamed from: X.Jcl */
/* loaded from: classes8.dex */
public abstract class AbstractC41136Jcl {
    public static final C40966JZv A00(C40353JAw c40353JAw) {
        C24750yX.A0G(c40353JAw, 0);
        String str = c40353JAw.A04;
        String str2 = c40353JAw.A06;
        String str3 = c40353JAw.A05;
        String str4 = c40353JAw.A07;
        return new C40966JZv(null, c40353JAw.A02, EnumC40013Iyc.A02, str, str2, str4, c40353JAw.A09, c40353JAw.A08, null, null, str3, null, c40353JAw.A0A, C18O.A0y(Integer.valueOf(c40353JAw.A01), c40353JAw.A00), false);
    }

    public static final ImagineCanvasImage A01(C40966JZv c40966JZv, boolean z) {
        C24750yX.A0G(c40966JZv, 0);
        String str = c40966JZv.A03;
        String str2 = c40966JZv.A0B;
        C03R c03r = c40966JZv.A0D;
        int iA04 = AbstractC22357AkI.A04(c03r);
        int iA042 = AbstractC22356AkH.A04(c03r);
        return new ImagineCanvasImage(c40966JZv.A01, c40966JZv.A02, str, str2, c40966JZv.A08, c40966JZv.A09, c40966JZv.A05, c40966JZv.A07, c40966JZv.A06, c40966JZv.A04, c40966JZv.A0A, c40966JZv.A0C, iA04, iA042, z);
    }
}
