package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.rsys.call.gen.CallModel;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8xA */
/* loaded from: classes5.dex */
public final class C189968xA implements UB3 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;
    public final Function1 A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C80113nm A0L;
    public final C0K4 A0M;
    public final C0K4 A0N;
    public final C0K4 A0O;
    public final C0K4 A0P;
    public final C0K4 A0Q;
    public final C0K4 A0R;
    public final C0K4 A0S;

    public C189968xA(Context context, FbUserSession fbUserSession, C80113nm c80113nm) {
        C03b c03bA01;
        C03b c03bA012;
        int iA04 = AbstractC93754aD.A04(fbUserSession, context, 1);
        C24750yX.A0G(c80113nm, 3);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A0L = c80113nm;
        this.A06 = AbstractC165607oQ.A0M();
        this.A05 = C273318u.A01(context, 66204);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66073);
        this.A0K = C273318u.A01(context, 82152);
        this.A07 = C273518x.A00(66853);
        this.A0J = AbstractC29061Hl.A02(fbUserSession, 66858);
        this.A04 = C273318u.A00(66854);
        this.A0O = AbstractC165627oS.A19(this, 6);
        this.A0S = A02(this) ? AbstractC165627oS.A19(this, 11) : AnonymousClass016.A01(new C92N(EnumC34131dQ.A1U, EnumC34131dQ.A1V, this, 2132031945, 2132031944, null, R.id._name_removed__res_0x7f0b0385, 2132031932, false, true));
        this.A0P = A02(this) ? AbstractC165627oS.A19(this, 8) : AnonymousClass016.A01(new C92N(EnumC34131dQ.A55, EnumC34131dQ.A57, this, 2132028969, 2132028970, null, R.id._name_removed__res_0x7f0b0380, 2132031927, true, true));
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2Z;
        this.A0N = AnonymousClass016.A01(new C92N(enumC34131dQ, enumC34131dQ, this, 2132031950, 2132031949, 2132031948, R.id._name_removed__res_0x7f0b037d, 2132031921, true, true));
        if (A02(this)) {
            c03bA01 = AbstractC165627oS.A19(this, 7);
        } else {
            C273418w.A0G(this.A04);
            c03bA01 = AnonymousClass016.A01(new C92M(C189668wa.A00() ? EnumC34131dQ.A6k : EnumC34131dQ.A5i, this, 2132031941, R.id._name_removed__res_0x7f0b037f, 2132031924, 2132031941));
        }
        this.A0E = c03bA01;
        if (A02(this)) {
            c03bA012 = AbstractC165627oS.A19(this, 9);
        } else {
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A1e;
            c03bA012 = AnonymousClass016.A01(new C92N(enumC34131dQ2, enumC34131dQ2, this, 2132032433, 2132032434, null, R.id._name_removed__res_0x7f0b0384, 2132031923, false, false));
        }
        this.A0G = c03bA012;
        this.A0H = A02(this) ? AbstractC165627oS.A19(this, 10) : AnonymousClass016.A01(new C92M(EnumC34131dQ.A1e, this, 2132032432, R.id._name_removed__res_0x7f0b0384, 2132031923, 2132032432));
        this.A0Q = AnonymousClass016.A01(new C92M(EnumC34131dQ.A3d, this, null, R.id._name_removed__res_0x7f0b0381, 2132031928, 2132031942));
        this.A0M = AnonymousClass016.A01(new C92M(EnumC34131dQ.A3p, this, null, R.id._name_removed__res_0x7f0b037b, 2132031926, 2132031933));
        EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A7s;
        this.A0F = AnonymousClass016.A01(new C92N(enumC34131dQ3, enumC34131dQ3, this, null, null, null, R.id._name_removed__res_0x7f0b0382, 2132031929, false, false));
        this.A0R = AnonymousClass016.A01(new C92M(EnumC34131dQ.A4Y, this, null, R.id._name_removed__res_0x7f0b0383, 2132031930, 2132031943));
        this.A0C = A02(this) ? AbstractC165627oS.A19(this, 4) : AnonymousClass016.A01(new C92M(EnumC34131dQ.A0q, this, null, R.id._name_removed__res_0x7f0b037c, 2132031931, 2132031940));
        this.A09 = A02(this) ? AbstractC165627oS.A19(this, 1) : AnonymousClass016.A01(new C92M(EnumC34131dQ.A0p, this, null, R.id._name_removed__res_0x7f0b037c, 2132031931, 2132031936));
        this.A0B = A02(this) ? AbstractC165627oS.A19(this, 3) : AnonymousClass016.A01(new C92M(EnumC34131dQ.A4K, this, null, R.id._name_removed__res_0x7f0b037c, 2132031925, 2132031937));
        this.A08 = A02(this) ? AbstractC165627oS.A19(this, 0) : AnonymousClass016.A01(new C92M(EnumC34131dQ.A17, this, null, R.id._name_removed__res_0x7f0b037c, 2132031920, 2132031934));
        this.A0A = A02(this) ? AbstractC165627oS.A19(this, iA04) : AnonymousClass016.A01(new C92N(EnumC34131dQ.A0p, EnumC34131dQ.A0q, this, 2132031935, 2132031938, null, R.id._name_removed__res_0x7f0b037c, 2132031931, false, false));
        this.A0D = A02(this) ? AbstractC165627oS.A19(this, 5) : AnonymousClass016.A01(new C92N(EnumC34131dQ.A4K, EnumC34131dQ.A0q, this, 2132031939, 2132031938, null, R.id._name_removed__res_0x7f0b037c, 2132031931, false, false));
        this.A0I = new C22690Apq(this, 49);
    }

    public static final C92L A00(C189968xA c189968xA) {
        return (C92L) C273418w.A0D(c189968xA.A0J);
    }

    public static final C30389EKx A01(C189968xA c189968xA) {
        return (C30389EKx) C273418w.A0D(c189968xA.A0K);
    }

    public static boolean A02(C189968xA c189968xA) {
        return A00(c189968xA).A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(CallModel callModel) {
        InterfaceC186898qn interfaceC186898qnA0Y;
        InterfaceC186898qn interfaceC186898qn;
        if (C174148Bf.A00(this.A07)) {
            C9U0 c9u0 = (C9U0) C273318u.A05(this.A00, 66759);
            if (c9u0 == null || (interfaceC186898qn = c9u0.A02.A00) == null || interfaceC186898qn.BVh()) {
                return false;
            }
            if (C8R2.A0K(callModel)) {
                interfaceC186898qnA0Y = c9u0.A02.A00;
                if (interfaceC186898qnA0Y.BY6()) {
                    return false;
                }
            }
        } else {
            C0M4 c0m4 = this.A02.A00;
            C8BY c8by = (C8BY) c0m4.get();
            InterfaceC186898qn interfaceC186898qnA0Y2 = c8by.A06;
            if (interfaceC186898qnA0Y2 == null) {
                interfaceC186898qnA0Y2 = c8by.A0Y();
            }
            if (interfaceC186898qnA0Y2.BVh()) {
                return false;
            }
            C8BY c8by2 = (C8BY) c0m4.get();
            InterfaceC186898qn interfaceC186898qnA0Y3 = c8by2.A06;
            if (interfaceC186898qnA0Y3 == null) {
                interfaceC186898qnA0Y3 = c8by2.A0Y();
            }
            if (!interfaceC186898qnA0Y3.ADn()) {
                return false;
            }
            if (C8R2.A0K(callModel)) {
                interfaceC186898qnA0Y = ((C8BY) c0m4.get()).A0Y();
                if (interfaceC186898qnA0Y.BY6()) {
                }
            }
        }
        return true;
    }

    @Override // p000X.UB3
    public C56309S0b AXk() {
        return (C56309S0b) this.A0M.getValue();
    }

    @Override // p000X.UB3
    public AGS Aa4() {
        InterfaceC186898qn interfaceC186898qnA0Y;
        C8C9 c8c9;
        C8C9 c8c9AhZ;
        C0K4 c0k4;
        if (A03(AbstractC165637oT.A0i(this.A0L))) {
            if (C174148Bf.A00(this.A07)) {
                C9U0 c9u0 = (C9U0) C273318u.A05(this.A00, 66759);
                if (c9u0 != null) {
                    interfaceC186898qnA0Y = c9u0.A02.A00;
                }
            } else {
                C8BY c8byA0v = AbstractC165627oS.A0v(this.A02);
                interfaceC186898qnA0Y = c8byA0v.A06;
                if (interfaceC186898qnA0Y == null) {
                    interfaceC186898qnA0Y = c8byA0v.A0Y();
                }
            }
            c8c9 = interfaceC186898qnA0Y.BY6() ? C8C9.A04 : C8C9.A03;
        } else {
            c8c9 = null;
        }
        int iOrdinal = c8c9 == null ? -1 : c8c9.ordinal();
        if (iOrdinal == -1) {
            if (C174148Bf.A00(this.A07)) {
                C9U0 c9u02 = (C9U0) C273318u.A05(this.A00, 66759);
                if (c9u02 == null || (c8c9AhZ = InterfaceC186898qn.A00(c9u02)) == null) {
                    c8c9AhZ = C8C9.A03;
                }
            } else {
                c8c9AhZ = AbstractC165637oT.A0l(this.A02).AhZ();
            }
            int iOrdinal2 = c8c9AhZ.ordinal();
            if (iOrdinal2 == 0) {
                c0k4 = this.A09;
            } else if (iOrdinal2 == 1) {
                c0k4 = this.A0C;
            } else if (iOrdinal2 == 2) {
                c0k4 = this.A08;
            } else {
                if (iOrdinal2 != 3) {
                    throw C18N.A16();
                }
                c0k4 = this.A0B;
            }
        } else if (iOrdinal == 0) {
            c0k4 = this.A0A;
        } else {
            if (iOrdinal == 1 || iOrdinal == 2) {
                throw AnonymousClass001.A0L("Trying to get icon for unsupported speakerToggleType");
            }
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            c0k4 = this.A0D;
        }
        return (AGS) c0k4.getValue();
    }

    @Override // p000X.UB3
    public S1N Ak0() {
        return (S1N) this.A0N.getValue();
    }

    @Override // p000X.UB3
    public C56309S0b Am8() {
        return (C56309S0b) this.A0O.getValue();
    }

    @Override // p000X.UB3
    public AGS Aqp() {
        return (AGS) this.A0E.getValue();
    }

    @Override // p000X.UB3
    @NeverInline
    public S1N B1S() {
        return (S1N) this.A0P.getValue();
    }

    @Override // p000X.UB3
    public C56309S0b B56() {
        return (C56309S0b) this.A0Q.getValue();
    }

    @Override // p000X.UB3
    public C56309S0b B8b() {
        return (C56309S0b) this.A0R.getValue();
    }

    @Override // p000X.UB3
    public AGS BHQ() {
        int iOrdinal;
        EnumC174368Cd enumC174368Cd = ((C175338Gh) C273418w.A0D(this.A03)).A00;
        return (AGS) ((enumC174368Cd == null || !((iOrdinal = enumC174368Cd.ordinal()) == 1 || iOrdinal == 0)) ? this.A0H : this.A0G).getValue();
    }

    @Override // p000X.UB3
    public AGS BNN() {
        return BNf();
    }

    @Override // p000X.UB3
    public S1N BNf() {
        return (S1N) this.A0S.getValue();
    }
}
