package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;

/* renamed from: X.1ei */
/* loaded from: classes2.dex */
public final class C34781ei {
    public final C273418w A00 = C273318u.A00(65552);
    public final C273418w A01 = C273518x.A00(66034);

    public static final int A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36605937545453389L);
    }

    public static final C45261yn A01() {
        return (C45261yn) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 67761);
    }

    public static final C34801ek A02(C34781ei c34781ei) {
        return (C34801ek) c34781ei.A01.A00.get();
    }

    public static C4A5 A03(C34781ei c34781ei, Object obj) {
        C24750yX.A0G(obj, 0);
        A02(c34781ei);
        return C1CO.A03();
    }

    public static final CQ1 A04(FbUserSession fbUserSession) {
        int iA08 = C18N.A08(C1CO.A0A(fbUserSession), 36602527357999399L);
        return iA08 != 1 ? iA08 != 2 ? iA08 != 3 ? iA08 != 4 ? C5On.A00 : CGD.A00 : C35y.A00 : C18N.A1X(C1CO.A08(), 36321052385494227L) ? C7Lr.A00 : new C113505Ud() : new C5X2();
    }

    public static final String A05() {
        C1BN.A0C();
        return C18O.A0l(C1CO.A08(), "https://www.facebook.com/privacy/guide/generative-ai", 36884002323891703L);
    }

    public static final String A06() {
        C1BN.A0C();
        return C18O.A0l(C1CO.A08(), "https://www.facebook.com/help/messenger-app/671966618200379?ref=ipl", 36884002319238645L);
    }

    public static final String A07() {
        C1BN.A0C();
        return C18O.A0l(C1CO.A08(), "https://www.facebook.com/privacy/dialog/ai-partners", 36884002329134586L);
    }

    public static final String A08() {
        C1BN.A0C();
        return C18O.A0l(C1CO.A03(), "https://www.facebook.com/legal/ai-terms", 72903161433882848L);
    }

    public static final String A09() {
        C1BN.A0C();
        return C18O.A0l(C1CO.A08(), "https://www.facebook.com/legal/ai-terms", 36884002319304182L);
    }

    public static final String A0A() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36321052385625301L)) {
            String strBGD = mobileConfigUnsafeContext.BGD(36884002339096067L);
            C24750yX.A0C(strBGD);
            return strBGD;
        }
        String strBGD2 = mobileConfigUnsafeContext.BGD(1189805506936309245L);
        C24750yX.A0C(strBGD2);
        if (strBGD2.length() != 0) {
            return strBGD2;
        }
        String strBGD3 = mobileConfigUnsafeContext.BGD(36884002324153848L);
        C24750yX.A0F(strBGD3);
        return strBGD3;
    }

    public static final String A0B() {
        C1BN.A0C();
        return C18O.A0l(C1CO.A03(), "https://www.facebook.com/help/contact/6359191084165019", 72904063372689752L);
    }

    public static final String A0C() {
        C1BN.A0C();
        return C18O.A0l(C1CO.A08(), AbstractC22351AkC.A00(7), 36884002329200123L);
    }

    public static final String A0D() {
        C1BN.A0C();
        return C18O.A0l(C1CO.A08(), "https://www.facebook.com/privacy/genai", 36884002329265660L);
    }

    public static final String A0E(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L);
        C24750yX.A0C(strBGD);
        return strBGD;
    }

    public static final boolean A0F() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052372518007L);
    }

    public static final boolean A0G() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324462567839312L);
    }

    public static final boolean A0H() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324462567904849L);
    }

    public static final boolean A0I() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324462568822365L);
    }

    public static final boolean A0J() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052368520290L);
    }

    public static final boolean A0K() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052374418566L);
    }

    public static final boolean A0L() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052374680713L);
    }

    @NeverInline
    public static final boolean A0M() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36324453977708108L);
    }

    public static final boolean A0N() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052367733852L);
    }

    public static final boolean A0O() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052380316845L);
    }

    public static final boolean A0P() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052373042298L);
    }

    public static final boolean A0Q() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052374942859L);
    }

    public static final boolean A0R() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052374353029L);
    }

    public static final boolean A0S() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052386804953L);
    }

    public static final boolean A0T() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052382610618L);
    }

    public static final boolean A0U() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052372190324L);
    }

    public static final boolean A0V() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36321052372255861L);
    }

    public static final boolean A0W(Context context, ThreadKey threadKey) {
        InterfaceC88924Cq interfaceC88924CqA08;
        long j;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (threadKey == null || AbstractC31971Xk.A00(context)) {
            return false;
        }
        if (threadKey.A1R() || threadKey.A15()) {
            interfaceC88924CqA08 = C1CO.A08();
            j = 36321052373501054L;
        } else {
            if (!threadKey.A13()) {
                return false;
            }
            interfaceC88924CqA08 = C1CO.A03();
            j = 72341001749993762L;
        }
        return ((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j);
    }

    public static final boolean A0X(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A05(fbUserSession), 72340211487150636L);
    }

    @NeverInline
    public static final boolean A0Y(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0A(fbUserSession), 36325471886465560L);
    }

    public static final boolean A0Z(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324462567642702L);
    }

    public static final boolean A0a(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324462568101460L);
    }

    public static final boolean A0b(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0A(fbUserSession), 36324634367121173L);
    }

    public static final boolean A0c(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340890082613373L);
    }

    public static final boolean A0d(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052382151864L);
    }

    public static final boolean A0e(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343561550440474L);
    }

    public static final boolean A0f(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A05(fbUserSession), 72340890082744447L);
    }

    public static final boolean A0g(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        if (threadKey == null) {
            return false;
        }
        if (threadKey.A1R() || threadKey.A15() || threadKey.A16()) {
            return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343501420898289L);
        }
        return false;
    }

    public static final boolean A0h(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        if (threadKey.A1R() || threadKey.A15()) {
            return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342436269007647L);
        }
        return false;
    }

    public static final boolean A0i(ThreadKey threadKey) {
        long j;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (threadKey == null) {
            return false;
        }
        if (threadKey.A15()) {
            j = 36321052377367709L;
        } else if (threadKey.A1R()) {
            j = 36321052376908953L;
        } else {
            if (!threadKey.A13()) {
                return false;
            }
            j = 36321052377892003L;
        }
        return C18N.A1X(interfaceC90164IoA08, j);
    }

    public static final boolean A0j(ThreadKey threadKey, boolean z) {
        long j;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (threadKey != null) {
            if (!threadKey.A15()) {
                j = threadKey.A1R() ? 36321052366685267L : 36321052376319122L;
            }
            if (z) {
                return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j);
            }
            return ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, j);
        }
        return false;
    }

    public static final boolean A0k(boolean z) {
        C1BN.A0C();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        return z ? C18N.A1X(interfaceC90164IoA08, 36321052385363153L) : C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36321052385363153L);
    }

    public final String A0l() {
        FbUserSession fbUserSessionA00 = C1BN.A00();
        A02(this);
        return C18O.A0k(C1CO.A05(fbUserSessionA00), 72903840034521389L);
    }

    @NeverInline
    public final String A0m(FbUserSession fbUserSession) {
        return C18O.A0l(A03(this, fbUserSession), "", 72903161435193569L);
    }

    public final boolean A0n() {
        return A0p() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052369503334L);
    }

    @NeverInline
    public final boolean A0o() {
        C1BN.A0C();
        return A0p() && C18N.A1X(C1CO.A08(), 36321052363801671L);
    }

    public final boolean A0p() {
        return A01().A00() == C0RG.A01;
    }

    public final boolean A0q() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return A0p() && !A0d(C1BN.A06(interfaceC90234Iy)) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052365505614L);
    }

    public final boolean A0r() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return !A0d(C1BN.A06(interfaceC90234Iy)) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052380644526L);
    }

    public final boolean A0s() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return (A01().A00() == C0RG.A00 || A0d(C1BN.A06(interfaceC90234Iy)) || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052363932745L)) ? false : true;
    }

    public final boolean A0t() {
        C1BN.A0C();
        return A0q() && C18N.A1X(C1CO.A08(), 36321052366423122L);
    }

    public final boolean A0u() {
        C1BN.A0C();
        return A0p() && C18N.A1X(C1CO.A08(), 36321052363736134L);
    }

    public final boolean A0v() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A00);
        A02(this);
        return C18N.A1X(C1CO.A05(fbUserSessionA04), 72340890080778348L);
    }

    public final boolean A0w() {
        A01();
        return ((((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36602527342401814L) > 3L ? 1 : (((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36602527342401814L) == 3L ? 0 : -1)) == 0 ? C0RG.A01 : C0RG.A00) == C0RG.A01;
    }

    public final boolean A0x() {
        A01();
        return ((((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36602527342401814L) > 3L ? 1 : (((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36602527342401814L) == 3L ? 0 : -1)) == 0 ? C0RG.A01 : C0RG.A00) != C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0046 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0y(Context context, ThreadKey threadKey) {
        long j;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (!A0j(threadKey, true) && !A0W(context, threadKey) && !A0Q()) {
            C24750yX.A0G(fbUserSessionA06, 0);
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (threadKey.A15()) {
                j = 36321052377171099L;
            } else if (threadKey.A1R()) {
                j = 36321052377105562L;
            } else {
                if (threadKey.A13()) {
                    j = 36321052377302172L;
                }
                if (A0L()) {
                    return false;
                }
            }
            if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, j)) {
                if (A0L()) {
                }
            }
        }
        return true;
    }

    public final boolean A0z(Context context, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        if (A0d(C1BN.A06(interfaceC90234Iy)) || AbstractC31971Xk.A00(context) || AbstractC40721qH.A00(context)) {
            return false;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        return (threadKey.A1R() || threadKey.A19()) ? ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36324368078362121L) : threadKey.A1H() && ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36324368078558732L) && A0r();
    }

    public final boolean A10(C2ON c2on, FbUserSession fbUserSession) {
        long j;
        C24750yX.A0G(fbUserSession, 1);
        A02(this);
        if (C18N.A1X(C1CO.A03(), 72340211478106606L) && (A1G(fbUserSession) || A02(this).A02(fbUserSession))) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (c2on != null) {
                int iOrdinal = c2on.ordinal();
                if (iOrdinal != 62) {
                    j = iOrdinal == 74 ? 36325471885089287L : 36325471884958213L;
                }
                return C18N.A1X(interfaceC90164IoA08, j);
            }
        }
        return false;
    }

    public final boolean A11(FbUserSession fbUserSession) {
        A02(this);
        return C18N.A1X(C1CO.A03(), 72340211478106606L) && A1G(fbUserSession) && !A02(this).A02(fbUserSession) && C18N.A1X(C1CO.A08(), 36325570669927048L);
    }

    public final boolean A12(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A0X(fbUserSession) || C18N.A1X(C1CO.A03(), 72342406204433147L);
    }

    public final boolean A13(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A02(this);
        return C34801ek.A00(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211478696437L);
    }

    public final boolean A14(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A02(this);
        if (C34801ek.A00(fbUserSession)) {
            return C18N.A1X(C1CO.A03(), 72340211484594715L);
        }
        return false;
    }

    public final boolean A15(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A02(this).A04(fbUserSession) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052380054699L);
    }

    public final boolean A16(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return C1CL.A02(fbUserSession).A02() && A02(this).A04(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211476926951L);
    }

    public final boolean A17(FbUserSession fbUserSession) {
        return A02(this).A04(fbUserSession) && C18N.A1X(C1CO.A08(), 36321052367864926L);
    }

    public final boolean A18(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A02(this).A04(fbUserSession);
    }

    public final boolean A19(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A02(this);
        return C34801ek.A00(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211476468193L);
    }

    public final boolean A1A(FbUserSession fbUserSession) {
        A02(this);
        return C34801ek.A00(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211476533730L);
    }

    public final boolean A1B(FbUserSession fbUserSession) {
        return C18N.A1X(A03(this, fbUserSession), 72341650291629465L);
    }

    public final boolean A1C(FbUserSession fbUserSession) {
        return C18N.A1X(A03(this, fbUserSession), 72341650290974095L);
    }

    public final boolean A1D(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A02(this);
        return C18N.A1X(C1CO.A03(), 72340890080778348L) && C18N.A1X(C1CO.A03(), 72340890081630320L);
    }

    public final boolean A1E(FbUserSession fbUserSession) {
        return C18N.A1X(A03(this, fbUserSession), 72341650291170706L);
    }

    public final boolean A1F(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return !A0X(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211484332568L);
    }

    public final boolean A1G(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C18N.A1X(C1CO.A03(), 72340211479220730L)) {
            A02(this);
            if (!C18N.A1X(C1CO.A03(), 72340211478106606L) && !A0Y(fbUserSession)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A1H(FbUserSession fbUserSession) {
        return C18N.A1X(A03(this, fbUserSession), 72340211477516779L);
    }

    public final boolean A1I(FbUserSession fbUserSession, ThreadKey threadKey) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, threadKey);
        String strBGH = C18P.A0W().BGH(C3F5.A00);
        if (strBGH == null) {
            strBGH = "not_selected";
        }
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        if (!C24750yX.areEqual(c1d3.A06(c1d3.A04()), Locale.ENGLISH)) {
            return false;
        }
        int iHashCode = strBGH.hashCode();
        if (iHashCode != -1083887540) {
            if (iHashCode != -617548153 && iHashCode == -521187025 && strBGH.equals("text+voice+embodiment")) {
                return zA0Q;
            }
        } else if (strBGH.equals("text-only")) {
            return false;
        }
        return threadKey.A13() ? A0X(fbUserSession) : C18N.A1X(C1CO.A03(), 72342406204433147L);
    }

    public final boolean A1J(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        if (A1T(String.valueOf(threadKey.A0w()))) {
            return true;
        }
        return A0h(fbUserSession, threadKey);
    }

    public final boolean A1K(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        if (threadKey == null) {
            return false;
        }
        if (threadKey.A1R()) {
            interfaceC90164IoA08 = C1CO.A08();
            j = 36324634366531342L;
        } else {
            if (threadKey.A15()) {
                return A0b(fbUserSession);
            }
            if (!z && !threadKey.A1P()) {
                return false;
            }
            interfaceC90164IoA08 = C1CO.A08();
            j = 36324634367317784L;
        }
        return C18N.A1X(interfaceC90164IoA08, j);
    }

    public final boolean A1L(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        long j;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (threadKey == null) {
            return false;
        }
        if (A1T(String.valueOf(threadKey.A0x()))) {
            j = 36324634366596879L;
        } else if (threadKey.A1R()) {
            j = 36324634366465805L;
        } else {
            if (threadKey.A15()) {
                return A0b(fbUserSession);
            }
            if (!z && !threadKey.A1J() && !threadKey.A1P()) {
                return false;
            }
            interfaceC90164IoA08 = C1CO.A08();
            j = 36324634367317784L;
        }
        return C18N.A1X(interfaceC90164IoA08, j);
    }

    public final boolean A1M(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(fbUserSession, 2);
        if (threadKey.A14() && z && C18N.A1X(C1CO.A03(), 72342406204302073L)) {
            return true;
        }
        return threadKey.A13() && !A1T(C18O.A0g(threadKey)) && A1G(fbUserSession);
    }

    public final boolean A1N(ThreadKey threadKey, Capabilities capabilities) {
        return (A1T(C18O.A0g(threadKey)) || capabilities.A00(183)) && C18N.A1X(C1CO.A08(), 36321052379923626L);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A1O(ThreadKey threadKey, Capabilities capabilities, boolean z, boolean z2) {
        boolean zA00;
        Object objA03;
        long j;
        C24750yX.A0G(capabilities, 0);
        if (z || z2 || !A0q()) {
            return false;
        }
        if (!threadKey.A1S()) {
            if (threadKey.A15()) {
                if (!capabilities.A00(183) || !A0s()) {
                    return false;
                }
                FbUserSession fbUserSessionA00 = C1BN.A00();
                if (!capabilities.A00(183) || !A0p() || A0d(fbUserSessionA00)) {
                    return false;
                }
                if (!C18N.A1X(C1CO.A08(), 36321052367078484L)) {
                    objA03 = C1CO.A03();
                    j = 72341160663718499L;
                }
            } else if (!A1T(C18O.A0g(threadKey))) {
                zA00 = capabilities.A00(183);
                if (!zA00) {
                    return false;
                }
            }
            return true;
        }
        if (!A1R(capabilities)) {
            return false;
        }
        C1BN.A0C();
        if (!A0q()) {
            return false;
        }
        objA03 = C1CO.A08();
        j = 36321052367799389L;
        zA00 = C18N.A1X(objA03, j);
        if (!zA00) {
            return true;
        }
    }

    public final boolean A1P(ThreadKey threadKey, boolean z) {
        long j;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (threadKey == null) {
            return false;
        }
        if (threadKey.A15()) {
            j = 36321052376843416L;
        } else if (threadKey.A1R()) {
            j = 36321052376777879L;
        } else if (threadKey.A13()) {
            j = 36321052377826466L;
        } else {
            if (!z && !threadKey.A1J() && !threadKey.A1P()) {
                return false;
            }
            interfaceC90164IoA08 = C1CO.A08();
            j = 36324634367317784L;
        }
        return C18N.A1X(interfaceC90164IoA08, j);
    }

    public final boolean A1Q(ThreadKey threadKey, boolean z) {
        C24750yX.A0G(threadKey, 0);
        String strValueOf = String.valueOf(threadKey.A0x());
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (A0h(fbUserSessionA06, threadKey)) {
            return true;
        }
        if (!threadKey.A16() || !C24750yX.areEqual(strValueOf, A0E(fbUserSessionA06))) {
            return false;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        return z ? C18N.A1X(interfaceC90164IoA08, 36321052380906671L) : C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36321052380906671L);
    }

    public final boolean A1R(Capabilities capabilities) {
        if (capabilities.A00(183)) {
            return (A01().A00() == C0RG.A00 || A0d(C1BN.A00()) || !C18N.A1X(C1CO.A08(), 36321052363867208L)) ? false : true;
        }
        return false;
    }

    public final boolean A1S(Capabilities capabilities) {
        return capabilities.A00(243) && C18N.A1X(C1CO.A05(C1BN.A00()), 72341650292678054L);
    }

    public final boolean A1T(String str) {
        C24750yX.A0G(str, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return str.equals(A0E(C1BN.A06(interfaceC90234Iy)));
    }

    public final boolean A1U(String str) {
        return C24750yX.areEqual(str, A0E(C1BN.A00())) && C18N.A1X(C1CO.A08(), 36321052369765480L);
    }
}
