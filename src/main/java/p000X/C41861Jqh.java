package p000X;

import android.graphics.RectF;

/* renamed from: X.Jqh */
/* loaded from: classes8.dex */
public final class C41861Jqh {
    public final int[] A07;
    public final float[] A05 = new float[2];
    public final float[] A06 = new float[2];
    public final float[] A03 = new float[2];
    public final float[] A04 = new float[2];
    public JQW A01 = null;
    public boolean A02 = false;
    public int A00 = 0;

    public C41861Jqh() {
        int[] iArr = new int[2];
        this.A07 = iArr;
        int i = 0;
        do {
            iArr[i] = -1;
            i++;
        } while (i < 2);
    }

    public static void A00(C41861Jqh c41861Jqh) {
        AbstractC41917Jrh abstractC41917Jrh;
        if (c41861Jqh.A02) {
            return;
        }
        JQW jqw = c41861Jqh.A01;
        if (jqw != null && (abstractC41917Jrh = jqw.A01) != null) {
            abstractC41917Jrh.A03(jqw);
        }
        c41861Jqh.A02 = true;
    }

    public static void A01(C41861Jqh c41861Jqh) {
        AbstractC41917Jrh abstractC41917Jrh;
        if (c41861Jqh.A02) {
            c41861Jqh.A02 = false;
            JQW jqw = c41861Jqh.A01;
            if (jqw == null || (abstractC41917Jrh = jqw.A01) == null) {
                return;
            }
            RectF rectF = AbstractC41917Jrh.A0B;
            InterfaceC44535KyH interfaceC44535KyH = abstractC41917Jrh.A08;
            if (interfaceC44535KyH == null || !abstractC41917Jrh.A09) {
                return;
            }
            interfaceC44535KyH.CbQ(abstractC41917Jrh.A00);
        }
    }
}
