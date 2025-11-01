package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

@Deprecated
/* renamed from: X.2H9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2H9 extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public float A01;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A02;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A03;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A04;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A05;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    @Deprecated
    public Layout.Alignment A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC90634Ku A0E;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0F;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29W A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49722Gy A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A0K;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A0L;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A0M;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44461Kx3 A0O;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44335Kuv A0P;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0Q;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0U;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0V;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Y;
    public static final TextUtils.TruncateAt A0a = TextUtils.TruncateAt.END;
    public static final Layout.Alignment A0Z = Layout.Alignment.ALIGN_NORMAL;
    public static final EnumC49722Gy A0c = EnumC49722Gy.A04;
    public static final InterfaceC90634Ku A0b = AbstractC43861wL.A03;

    public C2H9() {
        super("MigText");
        this.A0C = A0Z;
        this.A0D = A0a;
        this.A01 = Float.MAX_VALUE;
        this.A07 = -1;
        this.A08 = Integer.MAX_VALUE;
        this.A09 = -1;
        this.A0X = true;
        this.A06 = 1.0f;
        this.A0Y = true;
        this.A0E = A0b;
        this.A0I = A0c;
    }

    public static C2HE A05(C41681s6 c41681s6, int i) {
        return new C2HE(c41681s6, new C2H9(), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01d2  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Throwable {
        Typeface typefaceA00;
        float f;
        boolean z;
        boolean z2;
        int i;
        CharSequence charSequence = this.A0R;
        C29T c29t = this.A0M;
        U9Q u9q = this.A0L;
        MigColorScheme migColorScheme = this.A0N;
        int i2 = this.A08;
        TextUtils.TruncateAt truncateAt = this.A0D;
        CharSequence charSequence2 = this.A0Q;
        Layout.Alignment alignment = this.A0C;
        C29W c29w = this.A0H;
        boolean z3 = this.A0Y;
        float f2 = this.A00;
        float f3 = this.A06;
        InterfaceC90634Ku interfaceC90634Ku = this.A0E;
        boolean z4 = this.A0T;
        boolean z5 = this.A0X;
        boolean z6 = this.A0W;
        int i3 = this.A0A;
        U9Q u9q2 = this.A0J;
        EnumC49722Gy enumC49722Gy = this.A0I;
        float f4 = this.A05;
        float f5 = this.A03;
        float f6 = this.A04;
        int i4 = this.A0B;
        U9Q u9q3 = this.A0K;
        float f7 = this.A02;
        boolean z7 = this.A0U;
        InterfaceC44461Kx3 interfaceC44461Kx3 = this.A0O;
        InterfaceC44335Kuv interfaceC44335Kuv = this.A0P;
        int i5 = this.A09;
        int i6 = this.A07;
        float f8 = this.A01;
        boolean z8 = this.A0S;
        C89744Gn c89744Gn = this.A0F;
        C89744Gn c89744Gn2 = this.A0G;
        boolean z9 = this.A0V;
        Context context = c41681s6.A0C;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C2HW c2hwA05 = C2HO.A05(c41681s6);
        C2HO c2ho = c2hwA05.A01;
        c2ho.A0K = fbUserSessionA06;
        if (c29w == null) {
            if (alignment == null || (i = AbstractC49742Ha.A00[alignment.ordinal()]) == -1) {
                c29w = C29W.A04;
            } else if (i == 1) {
                c29w = C29W.A07;
            } else if (i != 2) {
                if (i != 3) {
                    throw C18N.A16();
                }
                c29w = C29W.A04;
            } else {
                c29w = C29W.A02;
            }
        }
        c2ho.A0L = c29w;
        c2ho.A0I = truncateAt;
        c2ho.A0Q = charSequence2;
        c2ho.A0A = i2;
        c2hwA05.A2Q(charSequence);
        C272118f.A01(68399);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322370918566744L)) {
            C24750yX.A0G(migColorScheme, 1);
            typefaceA00 = AbstractC49822Hj.A00(c41681s6, c29t, migColorScheme);
        } else {
            typefaceA00 = AbstractC49822Hj.A04(c29t).A00(context);
        }
        c2ho.A0G = typefaceA00;
        C272118f.A01(68399);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322370918566744L)) {
            C24750yX.A0G(migColorScheme, 1);
            f = JC2.A00(AbstractC49822Hj.A01(c29t), AbstractC49822Hj.A02(c41681s6, migColorScheme)).A00;
        } else {
            f = AbstractC49822Hj.A03(c29t).textSizeSp;
        }
        c2ho.A03 = f;
        c2hwA05.A2P(migColorScheme.CsG(u9q));
        c2ho.A0W = z3;
        c2ho.A00 = f2;
        c2ho.A07 = f3;
        c2ho.A0J = interfaceC90634Ku;
        c2ho.A08 = u9q2 == null ? migColorScheme.AwF() : migColorScheme.CsG(u9q2);
        c2ho.A0S = z4;
        c2hwA05.A1a(c89744Gn);
        c2hwA05.A1g(c89744Gn2);
        c2ho.A0V = z5;
        c2ho.A0U = z6;
        c2ho.A0C = i3;
        c2ho.A0M = enumC49722Gy;
        c2ho.A0E = i4;
        c2ho.A04 = f5;
        c2ho.A05 = f6;
        c2ho.A06 = f4;
        c2ho.A0D = u9q3 == null ? migColorScheme.CsG(u9q) : migColorScheme.CsG(u9q3);
        c2ho.A02 = f7;
        c2ho.A0T = z7;
        c2ho.A0O = interfaceC44461Kx3;
        c2ho.A0P = interfaceC44335Kuv;
        c2ho.A0B = i5;
        c2ho.A09 = i6;
        c2hwA05.A2H(z9);
        c2ho.A01 = f8;
        switch (c29t.ordinal()) {
            case 0:
            case 1:
            case 2:
                z = true;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                z = false;
                break;
            default:
                throw C18N.A16();
        }
        if (z || z8) {
            c2hwA05.A2D(true);
            c2hwA05.A2I(true);
        }
        if (c89744Gn == null && c89744Gn2 == null) {
            z2 = false;
            if (z4) {
            }
        } else {
            z2 = true;
        }
        if (z9 && !z2) {
            c2hwA05.A2I(true);
            c2hwA05.A2H(false);
        }
        return c2hwA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[35];
        System.arraycopy(new Object[]{Boolean.valueOf(this.A0Y), this.A0R, this.A0H, this.A0L, this.A0E, this.A0M, this.A0P, this.A0I}, C18O.A1X(new Object[]{Boolean.valueOf(this.A0S), Boolean.valueOf(this.A0T), this.A0C, this.A0F, Boolean.valueOf(this.A0U), this.A0N, this.A0Q, this.A0D, Float.valueOf(this.A00), Boolean.valueOf(this.A0V), Float.valueOf(this.A01), this.A0J, this.A0G, Integer.valueOf(this.A07), Integer.valueOf(this.A08), Integer.valueOf(this.A09), Boolean.valueOf(this.A0W), Integer.valueOf(this.A0A), this.A0K, Float.valueOf(this.A02), Integer.valueOf(this.A0B), Float.valueOf(this.A03), Float.valueOf(this.A04), Float.valueOf(this.A05), Boolean.valueOf(this.A0X), Float.valueOf(this.A06), this.A0O}, objArr) ? 1 : 0, objArr, 27, 8);
        return objArr;
    }
}
