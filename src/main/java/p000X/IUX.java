package p000X;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class IUX extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public IUX() {
        super("NTTextInputComponent");
    }

    public static boolean A05(TextView textView, int i) {
        if (Build.VERSION.SDK_INT < 29) {
            return (i & 255) != 0 || i == 0;
        }
        if (i != (textView.isSingleLine() ? textView.getImeOptions() & 255 : 0)) {
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        AbstractC41993JtO abstractC41993JtOA04;
        int i = c89744Gn.A01;
        if (i == -1974694341) {
            C123565ri c123565ri = (C123565ri) obj;
            Object[] objArr = c89744Gn.A03;
            C118825ig c118825ig = (C118825ig) objArr[0];
            boolean z = c123565ri.A01;
            View view = c123565ri.A00;
            L02 l02 = (L02) objArr[1];
            L02 l022 = (L02) objArr[2];
            if (view.isAccessibilityFocused() && (view instanceof EditText)) {
                AbstractC36438HSt.A1E((EditText) view);
            }
            if (l02 != null && !z) {
                abstractC41993JtOA04 = C36597Ha8.A04(l02, c118825ig);
            } else if (l022 != null && z) {
                abstractC41993JtOA04 = C36597Ha8.A04(l022, c118825ig);
            }
            abstractC41993JtOA04.A06();
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == -612475342) {
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                String str = ((C27484Cvt) obj).A01;
                Object[] objArr2 = c89744Gn.A03;
                J2G j2g = (J2G) objArr2[0];
                abstractC41993JtOA04 = (AbstractC41993JtO) objArr2[1];
                if (c41681s6.A02 != null) {
                    AbstractC22364AkP.A10(c41681s6, str);
                }
                j2g.A00[1] = str;
                if (abstractC41993JtOA04 != null) {
                    abstractC41993JtOA04.A06();
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        int i2;
        char cCharAt;
        int iA0A;
        IW3 iw3 = (IW3) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        String str = iw3.A00;
        Object objA01 = C272118f.A01(66291);
        C38391IJo c38391IJoA05 = C38692IVh.A05(c41681s6, 0);
        c38391IJoA05.A01.A0T = l02.BGC(65, "");
        c38391IJoA05.A2O((int) l02.Ap7(55, 13.0f));
        c38391IJoA05.A01.A0L = AbstractC41841JqM.A01(l02.BGC(57, "START"));
        c38391IJoA05.A01.A0K = AbstractC41841JqM.A00(l02, 56);
        c38391IJoA05.A01.A0B = l02.getInt(62, Integer.MAX_VALUE);
        c38391IJoA05.A01.A0A = l02.getInt(61, Integer.MAX_VALUE);
        boolean z = l02.getBoolean(52, true);
        C38692IVh c38692IVh = c38391IJoA05.A01;
        c38692IVh.A0Z = z;
        c38692IVh.A0V = str;
        c38692IVh.A0W = C0RG.A0N;
        C89744Gn c89744GnA0G = c41681s6.A0G(IUX.class, "NTTextInputComponent", new Object[]{AbstractC22363AkO.A0X(l02, c118825ig), C36597Ha8.A05(l02, c118825ig, 81)}, -612475342);
        C38692IVh c38692IVh2 = c38391IJoA05.A01;
        c38692IVh2.A0P = c89744GnA0G;
        if (objA01 != null) {
            List listA0t = c38692IVh2.A0Y;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c38692IVh2.A0Y = listA0t;
            }
            listA0t.add(objA01);
        }
        try {
            iA0A = AbstractC36439HSu.A0A(l02.BGC(68, "TEXT"));
        } catch (Exception unused) {
        }
        if (iA0A == 2215) {
            i = 33;
        } else if (iA0A == 2500) {
            i = 2;
        } else if (iA0A != 2548) {
            i = 3;
            if (iA0A != 2680) {
                i = 1;
            }
        } else {
            i = 129;
        }
        c38391IJoA05.A01.A08 = i;
        c38391IJoA05.A27(L02.A03(l02));
        c38391IJoA05.A01.A0a = l02.getInt(62, Integer.MAX_VALUE) == 1;
        String string = l02.getString(235);
        int i3 = 0;
        if (string != null) {
            try {
                int iA0A2 = AbstractC36439HSu.A0A(string);
                if (iA0A2 == 2177) {
                    i3 = 6;
                } else if (iA0A2 == 2280) {
                    i3 = 2;
                } else if (iA0A2 == 2487) {
                    i3 = 1;
                } else if (iA0A2 == 2502) {
                    i3 = 5;
                } else if (iA0A2 == 2563) {
                    i3 = 7;
                } else if (iA0A2 == 2641) {
                    i3 = 4;
                } else if (iA0A2 == 2645) {
                    i3 = 3;
                }
            } catch (Exception unused2) {
            }
        }
        C38692IVh c38692IVh3 = c38391IJoA05.A01;
        c38692IVh3.A07 = i3;
        c38692IVh3.A0M = TextUtils.TruncateAt.END;
        String string2 = l02.getString(257);
        if (string2 != null) {
            try {
                cCharAt = string2.charAt(0);
            } catch (Exception unused3) {
            }
            if (cCharAt != 'B') {
                i2 = 8388627;
                if (cCharAt != 'C') {
                    i2 = 8388659;
                }
            } else {
                i2 = 8388691;
            }
            c38391IJoA05.A01.A04 = i2;
        }
        Context context = c118825ig.A00;
        EnumC41571rt enumC41571rt = EnumC41571rt.A1D;
        C41611rx c41611rx = C41601rw.A02;
        c38391IJoA05.A01.A06 = l02.Af3(c118825ig, 66, 278, c41611rx.A03(context, enumC41571rt));
        c38391IJoA05.A01.A0F = l02.Af3(c118825ig, 50, 271, c41611rx.A02(context));
        c38391IJoA05.A01.A05 = c41611rx.A03(c41681s6.A0C, EnumC41571rt.A2K);
        if (l02.getBoolean(230, false)) {
            c38391IJoA05.A15(0);
        }
        L02 l02B0l = l02.B0l(234);
        if (l02B0l != null) {
            c38391IJoA05.A01.A0N = new C42276K1h(l02B0l, c118825ig, 1);
        }
        c38391IJoA05.A1b(c41681s6.A0G(IUX.class, "NTTextInputComponent", new Object[]{c118825ig, l02.B0l(76), l02.B0l(77)}, -1974694341));
        C38391IJo.A06(c38391IJoA05);
        c38391IJoA05.A0D();
        return c38391IJoA05.A01;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW3();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IW3 iw3 = (IW3) abstractC64162vT;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        try {
            Object obj = AbstractC22363AkO.A0X(l02, c118825ig).A00[1];
            iw3.A00 = obj == null ? l02.getString(69) : obj.toString();
        } catch (NullPointerException e) {
            AbstractC41934Js0.A00(c118825ig, e);
            throw e;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
