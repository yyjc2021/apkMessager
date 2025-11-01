package p000X;

import android.graphics.Bitmap;

/* renamed from: X.49L */
/* loaded from: classes3.dex */
public final class C49L implements Runnable {
    public static final String __redex_internal_original_name = "PostprocessorProducer$PostprocessorConsumer$2";
    public final /* synthetic */ C126665xm A00;

    public C49L(C126665xm c126665xm) {
        this.A00 = c126665xm;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2D2 c2d2;
        int i;
        C4LQ c4lq;
        C2D5 c2d5;
        C4ZN c4zn;
        C2D2 c2d2Cix;
        boolean zA02;
        C126665xm c126665xm = this.A00;
        synchronized (c126665xm) {
            c2d2 = c126665xm.A01;
            i = c126665xm.A00;
            c126665xm.A01 = null;
            c126665xm.A03 = false;
        }
        if (C2D2.A06(c2d2)) {
            try {
                C0CO.A01(Boolean.valueOf(C2D2.A06(c2d2)));
                if (((C4LQ) c2d2.A09()) instanceof C2D5) {
                    try {
                        InterfaceC90394Jt interfaceC90394Jt = c126665xm.A06;
                        C4Hb c4Hb = c126665xm.A05;
                        interfaceC90394Jt.CMi(c4Hb, "PostprocessorProducer");
                        C2D2 c2d22 = null;
                        try {
                            c4lq = (C4LQ) c2d2.A09();
                            c2d5 = (C2D5) c4lq;
                            Bitmap bitmap = c2d5.A04;
                            c4zn = c126665xm.A07;
                            c2d2Cix = c4zn.Cix(bitmap, c126665xm.A08.A00);
                        } catch (Exception e) {
                            interfaceC90394Jt.CMe(c4Hb, "PostprocessorProducer", e, !interfaceC90394Jt.Crj(c4Hb, "PostprocessorProducer") ? null : C52792Wy.A00("Postprocessor", c126665xm.A07.getName()));
                            if (C126665xm.A01(c126665xm)) {
                                ((C4L0) c126665xm).A00.onFailure(e);
                            }
                        }
                        try {
                            C2D5 c2d5A01 = AbstractC54852cS.A01(c2d2Cix, c4lq.B8L(), c2d5.A02, c2d5.A01);
                            c2d5A01.Ck5(c2d5.Anh());
                            C2D2 c2d2A03 = C2D2.A03(c2d5A01);
                            C2D2.A04(c2d2Cix);
                            c2d22 = c2d2A03;
                            interfaceC90394Jt.CMg(c4Hb, "PostprocessorProducer", !interfaceC90394Jt.Crj(c4Hb, "PostprocessorProducer") ? null : C52792Wy.A00("Postprocessor", c4zn.getName()));
                            C126665xm.A00(c2d2A03, c126665xm, i);
                            C2D2.A04(c2d22);
                        } catch (Throwable th) {
                            C2D2.A04(c2d2Cix);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        C2D2.A04(null);
                        throw th2;
                    }
                } else {
                    C126665xm.A00(c2d2, c126665xm, i);
                }
            } finally {
                C2D2.A04(c2d2);
            }
        }
        synchronized (c126665xm) {
            c126665xm.A04 = false;
            zA02 = C126665xm.A02(c126665xm);
        }
        if (zA02) {
            c126665xm.A08.A02.execute(new C49L(c126665xm));
        }
    }
}
