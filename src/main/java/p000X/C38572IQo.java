package p000X;

import android.graphics.Rect;
import android.net.Uri;
import android.widget.ImageView;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38572IQo extends C1H4 {
    public AnonymousClass473 A00;
    public InterfaceC44640Kzz A01;
    public C42864KOm A02;
    public Integer A03;

    public static final float A05(InterfaceC881248q interfaceC881248q) {
        int i = (int) (r2.widthPixels / AbstractC22358AkJ.A0J(interfaceC881248q.AgU()).density);
        return AbstractC42038JuL.A01(interfaceC881248q, i >= 425 ? EnumC40029Iyt.A0Q : i >= 375 ? EnumC40029Iyt.A0P : EnumC40029Iyt.A0O);
    }

    public static final C53V A06(InterfaceC881248q interfaceC881248q, Integer num) {
        if (num.intValue() == 0) {
            return C53V.A05;
        }
        float fA01 = AbstractC22356AkH.A01(interfaceC881248q.AgU(), AbstractC42038JuL.A04(interfaceC881248q, EnumC40024Iyo.A09));
        return C53U.A01(fA01, fA01, fA01, fA01);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float fA05;
        float fA052;
        C26T c26tA0Y;
        C24750yX.A0G(c479229a, 0);
        C42864KOm c42864KOm = this.A02;
        C41767JnC c41767JnC = c42864KOm.A01;
        int i = 0;
        Object objA00 = C2J4.A00(c479229a, C43765Kkn.A03(this, 1), new Object[]{c41767JnC.A03, c41767JnC.A04, Long.valueOf(c41767JnC.A02)});
        C24750yX.A0C(objA00);
        C28u c28u = C28u.FLEX_START;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A03, 0, AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A0b));
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 0.0f, 1);
        Integer num2 = C0RG.A0C;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61672qw.A00(c29xA002, num2, 0.0f, 1), C43984Kob.A00(this, 27), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01((Uri) objA00, null);
        Integer num3 = this.A03;
        C53V c53vA06 = A06(c2h4A0V, num3);
        if (num3.intValue() == 2) {
            int i2 = (int) (r0.widthPixels / AbstractC22358AkJ.A0J(c2h4A0V.A00).density);
            fA05 = AbstractC42038JuL.A01(c2h4A0V, i2 >= 425 ? EnumC40029Iyt.A0T : i2 >= 375 ? EnumC40029Iyt.A0S : EnumC40029Iyt.A0R);
        } else {
            fA05 = A05(c2h4A0V);
        }
        C29X c29xA0O = AbstractC165637oT.A0O(null, num2, fA05, 0);
        if (num3.intValue() == 2) {
            int i3 = (int) (r0.widthPixels / AbstractC22358AkJ.A0J(c2h4A0V.A00).density);
            fA052 = AbstractC42038JuL.A01(c2h4A0V, i3 >= 425 ? EnumC40029Iyt.A0W : i3 >= 375 ? EnumC40029Iyt.A0V : EnumC40029Iyt.A0U);
        } else {
            fA052 = A05(c2h4A0V);
        }
        long jA04 = AbstractC22352AkD.A04(fA052);
        Integer num4 = C0RG.A00;
        c2h4A0V.A00(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, c53vA06, interfaceC162197iLA01, null, C61682qx.A00(c29xA0O, num4, 0, jA04), "MetaAIRichListItemImageComponent", 0, true, AbstractC42038JuL.A0E(c2h4A0V, EnumC40025Iyp.A0I)));
        Integer num5 = c42864KOm.A03;
        if (num5 != null) {
            int iIntValue = num5.intValue();
            if (iIntValue == 0) {
                C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC36441HSw.A05(AbstractC22361AkM.A0L(null, 1)), num4, num, 100.0f, 0);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                Float fValueOf = Float.valueOf(100.0f);
                float[] fArr = A06(c2h4A0V2, num3).A04;
                if (fArr == null) {
                    fArr = new float[8];
                    do {
                        fArr[i] = 0.0f;
                        i++;
                    } while (i < 8);
                }
                c26tA0Y = AbstractC165607oQ.A0Y(new C38574IQq(null, fValueOf, fValueOf, fArr), c41681s62, c2h4A0V2, c29xA0Q);
            } else if (iIntValue == 2) {
                Rect rect = ION.A01;
                C53V c53vA062 = A06(c2h4A0V, num3);
                C24750yX.A0G(c53vA062, 1);
                ION ion = new ION();
                ion.A00 = c53vA062;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c26tA0Y = ion;
            }
            c2h4A0V.A00(c26tA0Y);
        }
        return C2H5.A0h(c41681s6, c2h4A0V, c29xA0W, c28u);
    }
}
