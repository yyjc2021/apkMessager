package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.7vp */
/* loaded from: classes5.dex */
public final class C169367vp extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final FbUserSession A04;
    public final C6BA A05;
    public final C2H6 A06;
    public final InterfaceC44335Kuv A07;
    public final Capabilities A08;
    public final C130956Dz A09;
    public final C5W2 A0A;
    public final AbstractC187958sr A0B;
    public final AnonymousClass277 A0C;
    public final Boolean A0D;
    public final Boolean A0E;
    public final CharSequence A0F;
    public final CharSequence A0G;
    public final Integer A0H;
    public final Integer A0I;
    public final Integer A0J;
    public final String A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final String A0S;

    public C169367vp(FbUserSession fbUserSession, C6BA c6ba, C2H6 c2h6, InterfaceC44335Kuv interfaceC44335Kuv, Capabilities capabilities, C130956Dz c130956Dz, C5W2 c5w2, AbstractC187958sr abstractC187958sr, AnonymousClass277 anonymousClass277, Boolean bool, Boolean bool2, CharSequence charSequence, CharSequence charSequence2, Integer num, Integer num2, Integer num3, String str, String str2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A08 = capabilities;
        this.A0S = str;
        this.A0A = c5w2;
        this.A03 = 2132344837;
        this.A02 = C01882._name_removed__res_0x7f19001b;
        this.A0I = num;
        this.A0L = z;
        this.A01 = i;
        this.A0J = num2;
        this.A07 = interfaceC44335Kuv;
        this.A00 = i2;
        this.A05 = c6ba;
        this.A0G = charSequence;
        this.A09 = c130956Dz;
        this.A0K = str2;
        this.A0E = bool;
        this.A0D = bool2;
        this.A0Q = z2;
        this.A0R = z3;
        this.A0O = z4;
        this.A0P = z5;
        this.A0M = z6;
        this.A0N = z7;
        this.A0C = anonymousClass277;
        this.A0F = charSequence2;
        this.A0B = abstractC187958sr;
        this.A0H = num3;
        this.A06 = c2h6;
    }

    @Override // p000X.C1H4
    public C1GB render(final C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        final C130956Dz c130956Dz = (C130956Dz) C2J4.A00(c479229a, new C186528qB(this, 36), new Object[]{this.A0A, this.A0B});
        final int iIntValue = ((Number) C2J4.A00(c479229a, new C186698qT(48, c479229a, this), new Object[]{Boolean.valueOf(this.A0Q), this.A0I})).intValue();
        C1GB c1gb = (C1GB) C6E1.A00(AbstractC130916Dv.A00(new InterfaceC162707jE() { // from class: X.7y3
            /* JADX WARN: Removed duplicated region for block: B:113:0x02f6  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0305  */
            /* JADX WARN: Removed duplicated region for block: B:120:0x0307  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x01ac  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01da A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0210  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0213  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0244  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x0260  */
            @Override // p000X.InterfaceC162707jE
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object get() {
                boolean z;
                C29X c29x;
                C29X c29x2;
                C29X c29x3;
                C5W0 c5w0;
                Boolean boolValueOf;
                C5W2 c5w2;
                C169367vp c169367vp = this;
                String str = c169367vp.A0K;
                String str2 = null;
                if (str == null) {
                    C5W2 c5w22 = c169367vp.A0A;
                    str = c5w22 != null ? c5w22.A03 : null;
                }
                C6BA c6ba = c169367vp.A05;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                CharSequence charSequenceAMf = c6ba.AMf(str);
                C24750yX.A0C(charSequenceAMf);
                Boolean bool = c169367vp.A0D;
                boolean z2 = (bool != null ? bool.booleanValue() : false) || (!((boolValueOf = c169367vp.A0E) == null && ((c5w2 = c169367vp.A0A) == null || (boolValueOf = Boolean.valueOf(c5w2.A04)) == null)) && boolValueOf.booleanValue());
                C5W2 c5w23 = c169367vp.A0A;
                if (c5w23 != null && (c5w0 = ((AbstractC187088rA) c5w23).A05) != null && (str2 = c5w0.A0A) == null) {
                    str2 = c5w0.A07;
                }
                CharSequence charSequence = c169367vp.A0G;
                CharSequence charSequence2 = charSequence;
                if (charSequence == null) {
                    charSequence2 = charSequenceAMf;
                }
                C479229a c479229a2 = c479229a;
                String str3 = (String) C2J4.A00(c479229a2, new C186828qg(str2, charSequence2, 3), new Object[]{charSequence2, str2});
                C130956Dz c130956Dz2 = c130956Dz;
                int i = iIntValue;
                C272118f.A01(67728);
                FbUserSession fbUserSession = c169367vp.A04;
                C41681s6 c41681s6 = c479229a2.A06;
                int i2 = c169367vp.A01;
                if (charSequence == null) {
                    C130956Dz c130956Dz3 = c169367vp.A09;
                    if (c130956Dz3 != null && (charSequence = c130956Dz3.A00) != null) {
                        charSequence = charSequence;
                    } else if (c130956Dz2 == null || (charSequence = c130956Dz2.A00) == null) {
                        CharSequence charSequence3 = charSequenceAMf;
                        charSequence = charSequence3;
                    }
                }
                boolean z3 = c169367vp.A0L;
                Integer num = c169367vp.A0J;
                int iIntValue2 = num != null ? num.intValue() : C01882._name_removed__res_0x7f190031;
                int i3 = c169367vp.A00;
                CharSequence charSequence4 = c169367vp.A0F;
                InterfaceC44335Kuv interfaceC44335Kuv = c169367vp.A07;
                boolean z4 = c130956Dz2 != null;
                Integer num2 = c169367vp.A0H;
                C2H6 c2h6 = c169367vp.A06;
                if (c5w23 != null) {
                    z = c5w23.A0F;
                }
                boolean z5 = c169367vp.A0O;
                int i4 = c169367vp.A03;
                int i5 = c169367vp.A02;
                boolean z6 = c169367vp.A0N;
                AnonymousClass277 anonymousClass277 = c169367vp.A0C;
                boolean z7 = c169367vp.A0R;
                boolean z8 = c169367vp.A0M;
                boolean z9 = c169367vp.A0P;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(charSequence, 6);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324814755026853L)) {
                    Context context = c41681s6.A0C;
                    C24750yX.A0C(context);
                    MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66203);
                    C2O6 c2o6 = new C2O6(i2, i2);
                    C29Y c29y = C29X.A02;
                    C29X c29x4 = new C29X(new C29X(null, new C61692qy(C0RG.A08, "TextMessageComponent", 2)), new C61682qx(C0RG.A0Y, 0, AbstractC480029j.A05(new C479229a(c41681s6), C01882._name_removed__res_0x7f190015)));
                    if (str3 != null) {
                        c29x4 = new C29X(c29x4, new C61692qy(C0RG.A0N, str3, 0));
                    }
                    if (z4) {
                        c29x4 = new C29X(c29x4, new C61692qy(C0RG.A0A, null, 2));
                    }
                    if (num2 != null) {
                        c29x4 = AbstractC165637oT.A0Q(c29x4, C0RG.A00, num2.intValue(), 2);
                    }
                    if (c2h6 != null) {
                        c29x4 = new C29X(c29x4, new C61682qx(C0RG.A03, 0, c2h6.A00));
                    }
                    if (!z) {
                        c29x = new C29X(c29x4, new C61682qx(C0RG.A0u, 0, AbstractC480029j.A05(new C479229a(c41681s6), C01882._name_removed__res_0x7f190015)));
                        if (anonymousClass277 != null) {
                            c29x4 = new C29X(c29x, new C61682qx(C0RG.A07, 0, AbstractC480029j.A05(new C479229a(c41681s6), i4)));
                        }
                        if (!z9) {
                            c29x2 = new C29X(c29x4, new C61682qx(C0RG.A06, 0, AbstractC480029j.A05(new C479229a(c41681s6), i5)));
                            c29x4 = c29x2;
                            c29x3 = new C29X(c29x4, new C61682qx(C0RG.A0j, 0, i | 9221401712017801216L));
                            return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x3, null, EnumC49722Gy.A04, c2o6, c2o6, (z7 || !z) ? C29T.A09 : C29T.A0D, migColorScheme, interfaceC44335Kuv, charSequence, charSequence4, null, 1.0f, Float.MAX_VALUE, i3, false, true, false, z2, z3, false, false);
                        }
                        c29x3 = c29x4;
                        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x3, null, EnumC49722Gy.A04, c2o6, c2o6, (z7 || !z) ? C29T.A09 : C29T.A0D, migColorScheme, interfaceC44335Kuv, charSequence, charSequence4, null, 1.0f, Float.MAX_VALUE, i3, false, true, false, z2, z3, false, false);
                    }
                    if (!z5) {
                        c29x4 = new C29X(c29x4, new C61682qx(C0RG.A07, 0, AbstractC480029j.A05(new C479229a(c41681s6), i4)));
                    }
                    if (!z6) {
                        c29x = new C29X(c29x4, new C61682qx(C0RG.A0u, 0, AbstractC480029j.A05(new C479229a(c41681s6), C01882._name_removed__res_0x7f190015)));
                    }
                    if (!z8) {
                        if (!z9) {
                            c29x3 = new C29X(c29x4, new C61682qx(C0RG.A0j, 0, i | 9221401712017801216L));
                        }
                        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x3, null, EnumC49722Gy.A04, c2o6, c2o6, (z7 || !z) ? C29T.A09 : C29T.A0D, migColorScheme, interfaceC44335Kuv, charSequence, charSequence4, null, 1.0f, Float.MAX_VALUE, i3, false, true, false, z2, z3, false, false);
                    }
                    if (!z9) {
                        c29x2 = new C29X(c29x4, new C61682qx(C0RG.A06, 0, AbstractC480029j.A05(new C479229a(c41681s6), i5)));
                        c29x4 = c29x2;
                        c29x3 = new C29X(c29x4, new C61682qx(C0RG.A0j, 0, i | 9221401712017801216L));
                        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x3, null, EnumC49722Gy.A04, c2o6, c2o6, (z7 || !z) ? C29T.A09 : C29T.A0D, migColorScheme, interfaceC44335Kuv, charSequence, charSequence4, null, 1.0f, Float.MAX_VALUE, i3, false, true, false, z2, z3, false, false);
                    }
                    c29x3 = c29x4;
                    return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x3, null, EnumC49722Gy.A04, c2o6, c2o6, (z7 || !z) ? C29T.A09 : C29T.A0D, migColorScheme, interfaceC44335Kuv, charSequence, charSequence4, null, 1.0f, Float.MAX_VALUE, i3, false, true, false, z2, z3, false, false);
                    c29x4 = c29x;
                    if (z) {
                        if (!z8) {
                        }
                        c29x3 = c29x4;
                    } else {
                        if (!z9) {
                        }
                        c29x3 = c29x4;
                    }
                    return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x3, null, EnumC49722Gy.A04, c2o6, c2o6, (z7 || !z) ? C29T.A09 : C29T.A0D, migColorScheme, interfaceC44335Kuv, charSequence, charSequence4, null, 1.0f, Float.MAX_VALUE, i3, false, true, false, z2, z3, false, false);
                }
                C2IM c2imA05 = C2IK.A05(c41681s6, 0);
                c2imA05.A35(true);
                c2imA05.A2A("TextMessageComponent");
                c2imA05.A1I(C01882._name_removed__res_0x7f190015);
                C2IK c2ik = c2imA05.A01;
                c2ik.A0F = i2;
                c2imA05.A34(charSequence);
                c2imA05.A2o(i2);
                c2imA05.A2L(str3);
                c2imA05.A38(z2);
                c2imA05.A36(z3);
                c2imA05.A39(false);
                c2imA05.A2t(iIntValue2);
                c2imA05.A2l(i3);
                c2ik.A0c = charSequence4;
                c2imA05.A32(null);
                c2imA05.A33(interfaceC44335Kuv);
                if (z4) {
                    c2imA05.A0E();
                }
                if (num2 != null) {
                    c2imA05.A15(num2.intValue());
                }
                if (c2h6 != null) {
                    AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
                    long j = c2h6.A00;
                    C41731sB c41731sB = c41681s6.A0E;
                    C24750yX.A0C(c41731sB);
                    c2imA05.A20(anonymousClass2772, C2H6.A00(c41731sB, j));
                }
                if (z) {
                    if (!z5) {
                        c2imA05.A21(AnonymousClass277.VERTICAL, i4);
                    }
                    if (!z6) {
                        c2imA05.A1G(C01882._name_removed__res_0x7f190015);
                    }
                } else {
                    c2imA05.A1G(C01882._name_removed__res_0x7f190015);
                    if (anonymousClass277 == null) {
                        anonymousClass277 = AnonymousClass277.VERTICAL;
                    }
                    c2imA05.A21(anonymousClass277, i4);
                }
                if (z7) {
                    if (z) {
                        c2imA05.A2u(1);
                        if (!z8) {
                            if (!z9) {
                                c2imA05.A1D(i);
                            }
                        }
                    }
                    if (!z9) {
                        c2imA05.A21(AnonymousClass277.HORIZONTAL, i5);
                        c2imA05.A1D(i);
                    }
                } else if (z) {
                    if (!z8) {
                        if (!z9) {
                        }
                    }
                }
                return c2imA05.A2N();
            }
        }, ZonePolicy.A0F), C0RG.A0H);
        String str = this.A0S;
        if (str != null) {
            AbstractC138016dJ.A01(c1gb, str);
        }
        return new C2YA(c1gb, new C03R[]{new C03R(C53582a8.class, new C53582a8(195771409088126L))}, null);
    }
}
