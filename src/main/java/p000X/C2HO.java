package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.2HO */
/* loaded from: classes2.dex */
public final class C2HO extends AbstractC63432tz {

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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A03;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A04;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A05;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A06;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0E;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC90634Ku A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public FbUserSession A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29W A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49722Gy A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2I4 A0N;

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
    public static final TextUtils.TruncateAt A0Y = TextUtils.TruncateAt.END;
    public static final Layout.Alignment A0X = Layout.Alignment.ALIGN_NORMAL;
    public static final C29W A0a = C29W.A04;
    public static final InterfaceC90634Ku A0Z = AbstractC43861wL.A03;
    public static final EnumC49722Gy A0b = EnumC49722Gy.A04;

    public C2HO() {
        super("MigConfigurableText");
        this.A0H = A0X;
        this.A0I = A0Y;
        this.A01 = Float.MAX_VALUE;
        this.A09 = -1;
        this.A0A = Integer.MAX_VALUE;
        this.A0B = -1;
        this.A03 = -1.0f;
        this.A0E = -16777216;
        this.A0V = true;
        this.A07 = 1.0f;
        this.A0L = A0a;
        this.A0J = A0Z;
        this.A0M = A0b;
    }

    public static C2HW A05(C41681s6 c41681s6) {
        return new C2HW(c41681s6, new C2HO());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A0R;
        int i = this.A0F;
        C2I4 c2i4 = this.A0N;
        Typeface typefaceA00 = this.A0G;
        float f = this.A03;
        int i2 = this.A0A;
        TextUtils.TruncateAt truncateAt = this.A0I;
        CharSequence charSequence2 = this.A0Q;
        Layout.Alignment alignment = this.A0H;
        C29W c29w = this.A0L;
        boolean z = this.A0W;
        float f2 = this.A00;
        float f3 = this.A07;
        InterfaceC90634Ku interfaceC90634Ku = this.A0J;
        EnumC49722Gy enumC49722Gy = this.A0M;
        int i3 = this.A08;
        boolean z2 = this.A0S;
        boolean z3 = this.A0V;
        boolean z4 = this.A0U;
        int i4 = this.A0C;
        float f4 = this.A06;
        float f5 = this.A04;
        float f6 = this.A05;
        int i5 = this.A0E;
        int i6 = this.A0D;
        float f7 = this.A02;
        boolean z5 = this.A0T;
        float f8 = this.A01;
        InterfaceC44461Kx3 interfaceC44461Kx3 = this.A0O;
        InterfaceC44335Kuv interfaceC44335Kuv = this.A0P;
        int i7 = this.A0B;
        int i8 = this.A09;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(truncateAt, 9);
        C24750yX.A0G(alignment, 11);
        C24750yX.A0G(c29w, 12);
        C24750yX.A0G(interfaceC90634Ku, 16);
        C24750yX.A0G(enumC49722Gy, 17);
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        C2II c2ii = c2ijA05.A00;
        c2ii.A0a = z5;
        c2ii.A0Q = alignment;
        c2ii.A0T = c29w;
        c2ijA05.A2V(truncateAt);
        c2ii.A0X = charSequence2;
        c2ijA05.A2R(i2);
        if (charSequence == null) {
            charSequence = "";
        }
        c2ijA05.A2W(charSequence);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        if (typefaceA00 == null) {
            if (c2i4 == null) {
                throw AnonymousClass001.A0P("No typeface prop set. Provide either typeface or rawTypeface.");
            }
            typefaceA00 = c2i4.A00(context);
        }
        c2ijA05.A2U(typefaceA00);
        if (f == -1.0f) {
            throw AnonymousClass001.A0P("No text size prop set. Provide either textSize or rawTextSizeSp.");
        }
        c2ijA05.A2Q(f);
        c2ii.A0L = i;
        c2ii.A0e = z;
        c2ii.A00 = f2;
        c2ii.A0b = i2 == 1;
        c2ii.A06 = f3;
        c2ii.A0S = interfaceC90634Ku;
        c2ii.A0U = enumC49722Gy;
        c2ii.A0B = i3;
        c2ii.A0Z = z2;
        c2ii.A0d = z3;
        c2ii.A0c = z4;
        c2ii.A0I = i4;
        c2ii.A0K = i5;
        c2ii.A03 = f5;
        c2ii.A04 = f6;
        c2ii.A05 = f4;
        c2ii.A0J = i6;
        c2ii.A02 = f7;
        c2ii.A01 = f8;
        c2ii.A0V = interfaceC44461Kx3;
        c2ii.A0W = interfaceC44335Kuv;
        c2ii.A0F = i7;
        c2ii.A0C = i8;
        return c2ijA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[34];
        System.arraycopy(new Object[]{this.A0L, Integer.valueOf(this.A0F), this.A0J, null, this.A0P, this.A0N, this.A0M}, C18O.A1X(new Object[]{Boolean.valueOf(this.A0S), this.A0H, Boolean.valueOf(this.A0T), this.A0Q, this.A0I, Float.valueOf(this.A00), this.A0K, Float.valueOf(this.A01), Integer.valueOf(this.A08), Integer.valueOf(this.A09), Integer.valueOf(this.A0A), Integer.valueOf(this.A0B), Boolean.valueOf(this.A0U), Integer.valueOf(this.A0C), Integer.valueOf(this.A0D), Float.valueOf(this.A02), Float.valueOf(this.A03), this.A0G, Integer.valueOf(this.A0E), Float.valueOf(this.A04), Float.valueOf(this.A05), Float.valueOf(this.A06), Boolean.valueOf(this.A0V), Float.valueOf(this.A07), this.A0O, Boolean.valueOf(this.A0W), this.A0R}, objArr) ? 1 : 0, objArr, 27, 7);
        return objArr;
    }
}
