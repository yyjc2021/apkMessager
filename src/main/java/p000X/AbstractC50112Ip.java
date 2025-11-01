package p000X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;

/* renamed from: X.2Ip */
/* loaded from: classes2.dex */
public abstract class AbstractC50112Ip {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Layout A00(ColorStateList colorStateList, Typeface typeface, TextUtils.TruncateAt truncateAt, InterfaceC90634Ku interfaceC90634Ku, C41681s6 c41681s6, C29W c29w, C2H0 c2h0, CharSequence charSequence, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z, boolean z2) {
        int i15;
        int i16;
        Layout.Alignment alignment;
        boolean zBae;
        boolean zBae2;
        int iA02 = i6;
        C50122Iq c50122Iq = new C50122Iq();
        int i17 = 0;
        c50122Iq.A05 = false;
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i17 = 2;
        } else if (mode != 0) {
            if (mode != 1073741824) {
                throw C18O.A0V("Unexpected size mode: ", View.MeasureSpec.getMode(i));
            }
            i17 = 1;
        }
        if (truncateAt == null && i2 != Integer.MAX_VALUE) {
            truncateAt = TextUtils.TruncateAt.END;
        }
        c50122Iq.A01(f7);
        c50122Iq.A0F(truncateAt);
        c50122Iq.A08(i2);
        c50122Iq.A05(f, f2, f3, i3);
        c50122Iq.A0I(z2);
        c50122Iq.A0G(charSequence);
        c50122Iq.A0B(View.MeasureSpec.getSize(i), i17);
        c50122Iq.A0H(z);
        c50122Iq.A03(f4);
        c50122Iq.A04(f5);
        c50122Iq.A07(i5);
        C50132Ir c50132Ir = c50122Iq.A06;
        if (c50132Ir.A08 != i14) {
            c50132Ir.A08 = i14;
            c50122Iq.A04 = null;
        }
        c50122Iq.A06(i12);
        if (c50132Ir.A07 != i13) {
            c50132Ir.A07 = i13;
            c50122Iq.A04 = null;
        }
        if (iA02 == -1) {
            iA02 = c41681s6.A0E.A02(14.0f);
        }
        c50122Iq.A0A(iA02);
        if (f8 != Float.MAX_VALUE) {
            c50122Iq.A02(f8);
        }
        if (c50132Ir.A0F.getLetterSpacing() != f6) {
            c50132Ir.A00();
            c50132Ir.A0F.setLetterSpacing(f6);
            c50122Iq.A04 = null;
        }
        if (i8 != -1) {
            c50122Iq.A02 = i8;
            i15 = 1;
        } else {
            c50122Iq.A02 = i10;
            i15 = 2;
        }
        c50122Iq.A03 = i15;
        if (i9 != -1) {
            c50122Iq.A00 = i9;
            i16 = 1;
        } else {
            c50122Iq.A00 = i11;
            i16 = 2;
        }
        c50122Iq.A01 = i16;
        if (i4 != 0) {
            c50122Iq.A09(i4);
        } else {
            c50122Iq.A0C(colorStateList);
        }
        if (C24750yX.areEqual(C2IL.A0p, typeface)) {
            typeface = Typeface.defaultFromStyle(i7);
        }
        c50122Iq.A0D(typeface);
        if (interfaceC90634Ku == null) {
            interfaceC90634Ku = c2h0 == C2H0.RTL ? AbstractC43861wL.A02 : AbstractC43861wL.A01;
        }
        if (c50132Ir.A0H != interfaceC90634Ku) {
            c50132Ir.A0H = interfaceC90634Ku;
            c50122Iq.A04 = null;
        }
        int[] iArr = AbstractC50142Is.A00;
        boolean z3 = true;
        switch (c29w.ordinal()) {
            case 1:
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                break;
            case 2:
                alignment = Layout.Alignment.ALIGN_CENTER;
                break;
            case 3:
                zBae2 = c2h0 == C2H0.RTL;
                if (interfaceC90634Ku == null || !interfaceC90634Ku.Bae(charSequence, charSequence.length())) {
                    z3 = false;
                }
                if (zBae2 != z3) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    break;
                }
                break;
            case 4:
                zBae = C18O.A1W(c2h0, C2H0.RTL);
                if (interfaceC90634Ku == null || !interfaceC90634Ku.Bae(charSequence, charSequence.length())) {
                    z3 = false;
                }
                if (zBae != z3) {
                }
                break;
            case 5:
                if (interfaceC90634Ku != null) {
                    zBae = interfaceC90634Ku.Bae(charSequence, charSequence.length());
                    if (zBae != z3) {
                    }
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
                break;
            case 6:
                if (interfaceC90634Ku != null) {
                    zBae2 = interfaceC90634Ku.Bae(charSequence, charSequence.length());
                    if (zBae2 != z3) {
                    }
                }
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                break;
        }
        c50122Iq.A0E(alignment);
        try {
            Layout layoutA00 = c50122Iq.A00();
            if (layoutA00 != null) {
                return layoutA00;
            }
            throw AnonymousClass001.A0O();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw C18N.A0r(AnonymousClass001.A0Z(charSequence, "text: ", AnonymousClass001.A0k()), e);
        }
    }
}
