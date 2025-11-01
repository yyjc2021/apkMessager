package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KGD implements InterfaceC90334Jk {
    public static final KGD A00 = new KGD();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        C37237Hl4 c37237Hl4 = new C37237Hl4(context, null);
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        Paint.Style style = Paint.Style.FILL;
        paintA0V.setStyle(style);
        AbstractC36437HSs.A1E(paintA0V, PorterDuff.Mode.SRC_IN);
        c37237Hl4.A02 = paintA0V;
        Paint paintA0V2 = AbstractC36435HSq.A0V(1);
        paintA0V2.setStyle(style);
        paintA0V2.setColor(-7829368);
        c37237Hl4.A03 = paintA0V2;
        c37237Hl4.A05 = AbstractC36435HSq.A0a();
        c37237Hl4.A04 = AbstractC36435HSq.A0W();
        c37237Hl4.A08 = AnonymousClass001.A0t();
        c37237Hl4.A07 = EnumC39841Ivm.A06;
        c37237Hl4.A06 = EnumC39751IuK.A03;
        c37237Hl4.A00 = 6.0f;
        c37237Hl4.A01 = 5.0f;
        JZ4[][] jz4Arr = new JZ4[4][];
        for (int i = 0; i < 4; i++) {
            JZ4[] jz4Arr2 = new JZ4[25];
            int i2 = 0;
            do {
                EnumC39750IuJ enumC39750IuJ = EnumC39750IuJ.A02;
                JZ4 jz4 = new JZ4();
                jz4.A00 = 6.0f;
                jz4.A01 = enumC39750IuJ;
                jz4.A02 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                jz4Arr2[i2] = jz4;
                i2++;
            } while (i2 < 25);
            jz4Arr[i] = jz4Arr2;
        }
        c37237Hl4.A0H = jz4Arr;
        c37237Hl4.A0G = new PointF[]{AbstractC36435HSq.A0X(0.2f, 1.0f), AbstractC36435HSq.A0X(0.4f, 0.75f), AbstractC36435HSq.A0X(0.6f, 0.5f), AbstractC36435HSq.A0X(0.8f, 0.25f), AbstractC36435HSq.A0X(1.0f, 0.0f)};
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        c37237Hl4.A0A = AbstractC42831uN.A02(C0AQ.A02(AbstractC42631u1.A00, new C42451tj(null)));
        C066307b c066307b = new C066307b(0, 24);
        ArrayList arrayListA1S = AnonymousClass177.A1S(c066307b);
        Iterator it = c066307b.iterator();
        while (it.hasNext()) {
            ((AbstractC09700Me) it).A00();
            arrayListA1S.add(EnumC39750IuJ.A02);
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayListA1S);
        EnumC39750IuJ enumC39750IuJ2 = EnumC39750IuJ.A03;
        arrayListA0g.set(2, enumC39750IuJ2);
        arrayListA0g.set(9, enumC39750IuJ2);
        arrayListA0g.set(14, enumC39750IuJ2);
        arrayListA0g.set(16, enumC39750IuJ2);
        ArrayList arrayListA0g2 = AbstractC12100Xa.A0g(arrayListA1S);
        arrayListA0g2.set(5, enumC39750IuJ2);
        arrayListA0g2.set(7, enumC39750IuJ2);
        arrayListA0g2.set(12, enumC39750IuJ2);
        arrayListA0g2.set(18, enumC39750IuJ2);
        arrayListA0g2.set(23, enumC39750IuJ2);
        ArrayList arrayListA0g3 = AbstractC12100Xa.A0g(arrayListA1S);
        arrayListA0g3.set(0, enumC39750IuJ2);
        arrayListA0g3.set(1, enumC39750IuJ2);
        arrayListA0g3.set(3, enumC39750IuJ2);
        arrayListA0g3.set(4, enumC39750IuJ2);
        arrayListA0g3.set(6, enumC39750IuJ2);
        arrayListA0g3.set(10, enumC39750IuJ2);
        arrayListA0g3.set(11, enumC39750IuJ2);
        arrayListA0g3.set(12, enumC39750IuJ2);
        arrayListA0g3.set(13, enumC39750IuJ2);
        arrayListA0g3.set(15, enumC39750IuJ2);
        arrayListA0g3.set(16, enumC39750IuJ2);
        arrayListA0g3.set(17, enumC39750IuJ2);
        arrayListA0g3.set(19, enumC39750IuJ2);
        arrayListA0g3.set(20, enumC39750IuJ2);
        arrayListA0g3.set(22, enumC39750IuJ2);
        c37237Hl4.A09 = AbstractC16250gj.A1H(arrayListA1S, arrayListA0g, arrayListA0g2, arrayListA0g3);
        c37237Hl4.A0F = new int[]{Color.parseColor("#FF74D7"), Color.parseColor("#015CF3"), Color.parseColor("#1D5FF0"), Color.parseColor("#08F2E0")};
        c37237Hl4.A0E = new float[]{0.0f, 0.24f, 0.73f, 1.0f};
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37237Hl4;
    }
}
