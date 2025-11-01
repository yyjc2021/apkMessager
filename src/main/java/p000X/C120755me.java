package p000X;

import android.graphics.drawable.ShapeDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5me */
/* loaded from: classes4.dex */
public final class C120755me {
    public static final int A04 = EnumC45451zD.A03.A00();
    public final C41681s6 A00;
    public final MigColorScheme A01;
    public final boolean A02;
    public final boolean A03;

    public C120755me(C41681s6 c41681s6, MigColorScheme migColorScheme, boolean z, boolean z2) {
        C24750yX.A0G(migColorScheme, 2);
        this.A00 = c41681s6;
        this.A01 = migColorScheme;
        this.A02 = z;
        this.A03 = z2;
    }

    private final C78983lm A00(BTS bts, Integer num) {
        int iAXN;
        AnonymousClass277 anonymousClass277;
        Number number = (Number) bts.A00;
        if (num != number) {
            return null;
        }
        C78993ln c78993lnA05 = C78983lm.A05(this.A00);
        int iA01 = AnonymousClass001.A01(bts.A01);
        if (iA01 == 1) {
            iAXN = this.A01.AXN();
        } else {
            if (iA01 != 0) {
                throw C18N.A16();
            }
            iAXN = this.A01.AWr();
        }
        c78993lnA05.A2R(iAXN);
        c78993lnA05.A2Q(8.0f);
        c78993lnA05.A0s(2.0f);
        int iIntValue = number.intValue();
        if (iIntValue == 0) {
            anonymousClass277 = AnonymousClass277.END;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            anonymousClass277 = AnonymousClass277.START;
        }
        c78993lnA05.A1s(anonymousClass277, 4.0f);
        c78993lnA05.A0G();
        return c78993lnA05.A2O();
    }

    public static final AnonymousClass271 A01(BTS bts, C1GB c1gb, C41681s6 c41681s6, C120755me c120755me, CharSequence charSequence, boolean z) {
        ShapeDrawable shapeDrawableA05;
        int iBCJ;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(bts != null ? c120755me.A00(bts, C0RG.A00) : null);
        anonymousClass273A01.A2P(c1gb);
        anonymousClass273A01.A2P(bts != null ? c120755me.A00(bts, C0RG.A01) : null);
        anonymousClass273A01.A2L(charSequence);
        anonymousClass273A01.A28("android.widget.Button");
        anonymousClass273A01.A26(c120755me.A00.A0P(2132033857));
        if (z) {
            iBCJ = c120755me.A01.BCk();
        } else {
            if (!c120755me.A03) {
                shapeDrawableA05 = null;
                anonymousClass273A01.A1Q(shapeDrawableA05);
                anonymousClass273A01.A2S(EnumC49622Gn.CENTER);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
                float f = A04;
                anonymousClass273A01.A1t(anonymousClass277, f);
                anonymousClass273A01.A1t(AnonymousClass277.END, f);
                anonymousClass273A01.A0a(28.0f);
                anonymousClass273A01.A0Y(1.0f);
                return anonymousClass273A01.A00;
            }
            iBCJ = c120755me.A01.BCJ();
        }
        C24750yX.A0C(c41681s6.A0C);
        shapeDrawableA05 = AbstractC50172Iv.A05(C0CS.A00(r0, 49.0f), iBCJ);
        anonymousClass273A01.A1Q(shapeDrawableA05);
        anonymousClass273A01.A2S(EnumC49622Gn.CENTER);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.START;
        float f2 = A04;
        anonymousClass273A01.A1t(anonymousClass2772, f2);
        anonymousClass273A01.A1t(AnonymousClass277.END, f2);
        anonymousClass273A01.A0a(28.0f);
        anonymousClass273A01.A0Y(1.0f);
        return anonymousClass273A01.A00;
    }
}
