package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196069Mb extends C1H4 {
    public Function1 A00;

    public static void A05(C2H4 c2h4, final String str, final String str2, final Function1 function1) {
        c2h4.A00(new C1H4(str, str2, function1) { // from class: X.9Mv
            public final String A00;
            public final String A01;
            public final Function1 A02;

            {
                this.A00 = str;
                this.A01 = str2;
                this.A02 = function1;
            }

            @Override // p000X.C1H4
            public C1GB render(C479229a c479229a) {
                C24750yX.A0G(c479229a, 0);
                C2JG c2jgA00 = C2JB.A00(c479229a, new C90W(14, c479229a, this));
                C22667ApT c22667ApT = new C22667ApT(19, c479229a, this, c2jgA00);
                C29Y c29y = C29X.A02;
                C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61692qy.A01(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A05, new HU7(4), 2)), C0RG.A0N, true, 2), C0RG.A01, true, 2), C0RG.A1G, this.A02, 2), C0RG.A04, c22667ApT, 2);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(55.0d);
                Integer num = C0RG.A00;
                C29X c29xA0Q = AbstractC165637oT.A0Q(AbstractC165647oU.A0P(c29xA01, num, 0, jDoubleToRawLongBits), num, AbstractC165627oS.A08(c2jgA00), 2);
                String str3 = this.A00;
                C29X c29xA012 = C61692qy.A01(c29xA0Q, C0RG.A08, AbstractC10760Rg.A0Z("native_call_keypad_button_", str3), 2);
                C28u c28u = C28u.CENTER;
                EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                C41681s6 c41681s6 = c479229a.A06;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Context context = c41681s6.A0C;
                C41611rx c41611rx = C41601rw.A02;
                int iA01 = c41611rx.A01(context);
                Typeface typefaceCreate = Typeface.create("roboto", 0);
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, str3, 0, iA01);
                C41731sB c41731sB = c41681s6.A0E;
                C24750yX.A0C(c41731sB);
                AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, Float.floatToRawIntBits(32.5f) | 9221683186994511872L);
                AbstractC165647oU.A0t(typefaceCreate, c2imA0Y, c41731sB, jA04);
                AbstractC165627oS.A1L(c2imA0Y, null, 0);
                c2imA0Y.A2h(0.8f);
                c2imA0Y.A37(false);
                c2imA0Y.A2m(0);
                c2imA0Y.A2l(1);
                c2imA0Y.A33(null);
                c2imA0Y.A32(null);
                AbstractC165647oU.A17(c2imA0Y, C2H6.A00(c41731sB, jA04), true, false);
                arrayListA0t2.add(AbstractC165607oQ.A0i(null, c2imA0Y));
                String str4 = this.A01;
                if (str4.length() > 0) {
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    int iA012 = c41611rx.A01(context);
                    Typeface typefaceCreate2 = Typeface.create("roboto", 1);
                    C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s6, str4, 0, iA012);
                    AbstractC165627oS.A1M(c2imA0Y2, c41731sB, 0, Float.floatToRawIntBits(9.0f) | 9221683186994511872L);
                    AbstractC165647oU.A0t(typefaceCreate2, c2imA0Y2, c41731sB, jA04);
                    AbstractC165627oS.A1L(c2imA0Y2, null, 0);
                    c2imA0Y2.A2h(0.9f);
                    c2imA0Y2.A37(false);
                    c2imA0Y2.A2m(0);
                    c2imA0Y2.A2l(1);
                    c2imA0Y2.A33(null);
                    c2imA0Y2.A32(null);
                    AbstractC165647oU.A17(c2imA0Y2, C2H6.A00(c41731sB, jA04), true, false);
                    arrayListA0t3.add(AbstractC165607oQ.A0i(null, c2imA0Y2));
                    arrayListA0t2.add(new C26T(null, null, null, null, null, arrayListA0t3, false));
                }
                arrayListA0t.add(new C26T(null, c28u, enumC49622Gn, null, null, arrayListA0t2, false));
                C26T c26t = new C26T(null, c28u, enumC49622Gn, null, null, arrayListA0t, false);
                c29xA012.A01(c26t.A0J(), c41681s6);
                return c26t;
            }
        });
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 90.0f, zA1b ? 1 : 0));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 90.0f, zA1b ? 1 : 0);
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A0D;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, zA1b ? 1 : 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        A05(c2h4A0V2, ConstantsKt.CAMERA_ID_BACK, " ", new C22481AmL(ConstantsKt.CAMERA_ID_BACK, this, 23));
        A05(c2h4A0V2, "2", "A B C", new C22481AmL("2", this, 23));
        A05(c2h4A0V2, "3", "D E F", new C22481AmL("3", this, 23));
        c2h4A0V.A00(C2H5.A0X(c41681s62, c2h4A0V2, c29xA002));
        C29X c29xA003 = C61682qx.A00(C61672qw.A00(null, num, 90.0f, zA1b ? 1 : 0), num2, zA1b ? 1 : 0, jA06);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        A05(c2h4A0V3, "4", "G H I", new C22481AmL("4", this, 23));
        A05(c2h4A0V3, "5", "J K L", new C22481AmL("5", this, 23));
        A05(c2h4A0V3, "6", "M N O", new C22481AmL("6", this, 23));
        c2h4A0V.A00(C2H5.A0X(c41681s62, c2h4A0V3, c29xA003));
        C29X c29xA004 = C61682qx.A00(C61672qw.A00(null, num, 90.0f, zA1b ? 1 : 0), num2, zA1b ? 1 : 0, jA06);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        A05(c2h4A0V4, "7", "P Q R S", new C22481AmL("7", this, 23));
        A05(c2h4A0V4, "8", "T U V", new C22481AmL("8", this, 23));
        A05(c2h4A0V4, "9", "W X Y Z", new C22481AmL("9", this, 23));
        c2h4A0V.A00(C2H5.A0X(c41681s62, c2h4A0V4, c29xA004));
        C29X c29xA005 = C61672qw.A00(null, num, 90.0f, zA1b ? 1 : 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        A05(c2h4A0V5, "*", " ", new C22481AmL("*", this, 23));
        A05(c2h4A0V5, ConstantsKt.CAMERA_ID_FRONT, "+", new C22481AmL(ConstantsKt.CAMERA_ID_FRONT, this, 23));
        A05(c2h4A0V5, "#", " ", new C22481AmL("#", this, 23));
        c2h4A0V.A00(C2H5.A0X(c41681s62, c2h4A0V5, c29xA005));
        return C2H5.A0O(c41681s6, c2h4A0V, c29xA0d, enumC49622Gn);
    }
}
