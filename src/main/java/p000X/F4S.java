package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4S extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "ManageNotificationsFragment";
    public FbUserSession A00;
    public C33727Fuc A01;
    public C31747Erm A02;
    public ThreadKey A03;
    public ThreadSummary A04;
    public InterfaceC30151EAl A05;
    public Integer A06;
    public String A07;
    public String A08;
    public G66 A09;
    public Go7 A0A;
    public final C273418w A0C = C273318u.A00(147896);
    public final C273418w A0E = C273318u.A00(101058);
    public final C273418w A0F = C273318u.A02(this, 66318);
    public final C273418w A0D = ECG.A0K();
    public final C273418w A0G = C273318u.A00(100647);
    public final C273418w A0B = C273318u.A00(101066);
    public final GCD A0H = new GCD(this);

    private final boolean A01(ThreadKey threadKey) {
        return (ThreadKey.A0q(threadKey) || threadKey.A1L() || threadKey.A16() || threadKey.A1P() || ThreadKey.A0a(threadKey) || ThreadKey.A0b(threadKey) || threadKey.A15()) && ECJ.A1Q(this.A0D);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x018a A[PHI: r9
      0x018a: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v0 java.lang.String), (r9v2 java.lang.String) binds: [B:32:0x0016, B:34:0x004e, B:52:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        C33727Fuc c33727Fuc;
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        C273418w.A0G(this.A0E);
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            Context contextRequireContext = requireContext();
            GCD gcd = this.A0H;
            C24750yX.A0G(gcd, 3);
            Go7 go7 = new Go7();
            go7.A01 = fbUserSession;
            go7.A00 = contextRequireContext;
            go7.A04 = gcd;
            go7.A02 = C273318u.A01(contextRequireContext, 101051);
            go7.A03 = C273318u.A01(contextRequireContext, 101052);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0A = go7;
            C273418w.A0G(this.A0C);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                Context contextRequireContext2 = requireContext();
                G66 g66 = new G66();
                g66.A01 = fbUserSession2;
                g66.A00 = contextRequireContext2;
                g66.A0F = gcd;
                g66.A04 = C18N.A0L();
                g66.A0A = C273318u.A01(contextRequireContext2, 101051);
                g66.A02 = C273318u.A00(101053);
                g66.A08 = C273318u.A00(101056);
                g66.A0C = C273518x.A00(98707);
                g66.A05 = C273318u.A00(101055);
                g66.A07 = C273318u.A00(81996);
                g66.A03 = C273318u.A00(101054);
                g66.A0B = C273318u.A00(101057);
                g66.A0D = C273318u.A01(contextRequireContext2, 16689);
                g66.A09 = C273518x.A00(68117);
                g66.A0E = C273318u.A00(101073);
                g66.A06 = C273318u.A00(101060);
                g66.A0I = (C26956CmK) AbstractC272018e.A05(82794);
                C273418w.A0G(g66.A02);
                C35572GuZ c35572GuZ = new C35572GuZ();
                c35572GuZ.A01 = fbUserSession2;
                c35572GuZ.A00 = contextRequireContext2;
                c35572GuZ.A05 = gcd;
                c35572GuZ.A04 = C273318u.A01(contextRequireContext2, 16689);
                c35572GuZ.A03 = C273318u.A01(contextRequireContext2, 66318);
                c35572GuZ.A02 = C273518x.A00(68117);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                g66.A0G = c35572GuZ;
                C273418w.A0G(g66.A05);
                C32748Fal c32748Fal = new C32748Fal();
                c32748Fal.A00 = contextRequireContext2;
                c32748Fal.A04 = gcd;
                c32748Fal.A03 = C273318u.A01(contextRequireContext2, 101050);
                c32748Fal.A02 = ECF.A0a();
                c32748Fal.A01 = AbstractC22354AkF.A0S();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                g66.A0H = c32748Fal;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A09 = g66;
                this.A01 = (C33727Fuc) AbstractC272018e.A05(101059);
                Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
                if (parcelableA0B == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadKey threadKey = (ThreadKey) parcelableA0B;
                this.A03 = threadKey;
                String str2 = "threadKey";
                if (threadKey != null) {
                    if (threadKey.A17() && (c33727Fuc = this.A01) != null) {
                        if (this.A00 == null) {
                            str2 = "fbUserSession";
                        } else {
                            AbstractC22357AkI.A0S(c33727Fuc.A00).A02(new CommunityMessagingLoggerModel(null, null, C18O.A0g(threadKey), this.A08, null, null, "thread_notif_setting", "messenger", "thread_notif_setting_entry_point_click", null, null, null));
                        }
                    }
                    E9N e9nA0Z = AbstractC22359AkK.A0Z();
                    ThreadKey threadKey2 = this.A03;
                    if (threadKey2 != null) {
                        ECG.A1C(AbstractC35081fI.A00(this, C35101fK.A0A), e9nA0Z.AU7(threadKey2), new C187458rp(this, 37), 20);
                        return;
                    } else {
                        str = "threadKey";
                        C24750yX.A0O(str);
                    }
                }
                C24750yX.A0O(str2);
            } else {
                C24750yX.A0O(str);
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0248  */
    @Override // p000X.AbstractC25831CFz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        boolean z;
        boolean z2;
        String strA06;
        String strA062;
        Context context;
        int i;
        String string;
        SpannableString spannableStringA00;
        ThreadKey threadKey;
        if (((AbstractC25831CFz) this).A01 == null || getContext() == null) {
            return;
        }
        A1c();
        if (this.A04 != null) {
            ThreadKey threadKey2 = this.A03;
            String str = "threadKey";
            C25201BsD c25201BsD = null;
            if (threadKey2 != null) {
                if (threadKey2.A1L() || ThreadKey.A0b(threadKey2)) {
                    C273418w.A0G(this.A0D);
                    if (this.A00 != null) {
                        boolean z3 = C18N.A1X(C1CO.A08(), 36314073042198592L);
                        ThreadKey threadKey3 = this.A03;
                        if (threadKey3 != null) {
                            boolean zA01 = A01(threadKey3);
                            ThreadKey threadKey4 = this.A03;
                            if (threadKey4 != null) {
                                if (threadKey4.A1L() || ThreadKey.A0q(threadKey4)) {
                                    C273418w.A0G(this.A0D);
                                    if (this.A00 != null) {
                                        boolean z4 = C18N.A1X(C1CO.A08(), 36314073042198592L);
                                        Context context2 = getContext();
                                        if (context2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context2);
                                        ThreadSummary threadSummary = this.A04;
                                        if (ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
                                            LithoView lithoView = ((AbstractC25831CFz) this).A01;
                                            if (lithoView != null) {
                                                G66 g66 = this.A09;
                                                if (g66 != null) {
                                                    FbUserSession fbUserSession = this.A00;
                                                    if (fbUserSession != null) {
                                                        if (threadSummary == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
                                                        Integer num = this.A06;
                                                        C31747Erm c31747Erm = this.A02;
                                                        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                                                        NotificationSetting notificationSettingB2U = threadSummary.B2U();
                                                        C24750yX.A0C(notificationSettingB2U);
                                                        boolean zA02 = notificationSettingB2U.A02();
                                                        boolean zA1H = threadKeyA0b.A1H();
                                                        C40321pS c40321pSA0Q = ECH.A0Q(g66.A0D);
                                                        String strA07 = zA1H ? c40321pSA0Q.A07(notificationSettingB2U.A01(), notificationSettingB2U.A00) : c40321pSA0Q.A06(notificationSettingB2U);
                                                        C24750yX.A0F(strA07);
                                                        C34019G0k c34019G0k = (C34019G0k) C273418w.A0D(g66.A06);
                                                        InterfaceC36392HQr interfaceC36392HQr = ThreadKey.A0a(threadKeyA0b) ? c34019G0k.A00 : c34019G0k.A01;
                                                        if (c31747Erm == null || !c31747Erm.A01 || (threadKey = threadSummary.A0g) == null) {
                                                            spannableStringA00 = null;
                                                        } else {
                                                            String strA0y = AbstractC22353AkE.A0y(threadSummary);
                                                            Context contextA08 = AbstractC22353AkE.A08(c41681s6A0L.A0C);
                                                            C0DK c0dkA0H = AbstractC165637oT.A0H(contextA08);
                                                            c0dkA0H.A05(new ForegroundColorSpan(migColorSchemeA0k.B7S()), 18);
                                                            c0dkA0H.A03(AbstractC10760Rg.A0M(GEZ.A00(contextA08, c31747Erm, threadKeyA0b, 2132020445, 2132020446), '\n'));
                                                            c0dkA0H.A01();
                                                            c0dkA0H.A05(new ForegroundColorSpan(migColorSchemeA0k.BCT()), 18);
                                                            c0dkA0H.A03(contextA08.getString(2132020443));
                                                            c0dkA0H.A01();
                                                            c0dkA0H.A06(new C44996LIr(threadKey, fbUserSession, strA0y, 0), AbstractC22351AkC.A00(46), contextA08.getString(2132020444), 18);
                                                            spannableStringA00 = c0dkA0H.A00();
                                                        }
                                                        C273418w.A0G(g66.A0B);
                                                        C35588Gup c35588Gup = new C35588Gup(g66.A00, fbUserSession, threadSummary, g66.A0F);
                                                        C17700kr c17700kr = C17700kr.A00;
                                                        C273418w.A0G(g66.A03);
                                                        C35569GuW c35569GuW = new C35569GuW();
                                                        c35569GuW.A02 = threadSummary;
                                                        c35569GuW.A00 = fbUserSession;
                                                        c35569GuW.A01 = C273518x.A00(101049);
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c25201BsD = new C25201BsD(fbUserSession, G66.A00(threadSummary, g66, interfaceC36392HQr), null, interfaceC36392HQr, c35588Gup, c35569GuW, migColorSchemeA0k, spannableStringA00, num, strA07, c17700kr, zA02, false, true, zA01, true);
                                                    }
                                                }
                                                lithoView.A10(c25201BsD);
                                                return;
                                            }
                                            return;
                                        }
                                        LithoView lithoView2 = ((AbstractC25831CFz) this).A01;
                                        if (lithoView2 != null) {
                                            G66 g662 = this.A09;
                                            if (g662 != null) {
                                                FbUserSession fbUserSession2 = this.A00;
                                                if (fbUserSession2 != null) {
                                                    ThreadKey threadKey5 = this.A03;
                                                    if (threadKey5 != null) {
                                                        if (threadSummary == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        MigColorScheme migColorSchemeA0k2 = AbstractC22354AkF.A0k(this);
                                                        if (!zA01) {
                                                            boolean z5 = z4;
                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                            boolean zA0D = ECH.A0Q(g662.A0D).A0D(threadSummary);
                                                            boolean z6 = !zA0D;
                                                            if (ECH.A0Q(g662.A0D).A01(fbUserSession2, threadKey5).A02()) {
                                                                boolean z7 = C2TH.A04(threadSummary) ? false : true;
                                                                C40321pS c40321pSA0Q2 = ECH.A0Q(g662.A0D);
                                                                C2M9 c2m9 = threadKey5.A06;
                                                                boolean zA0A = c40321pSA0Q2.A0A(fbUserSession2, c2m9);
                                                                if (!zA0A) {
                                                                    z = z6;
                                                                } else if (zA0D) {
                                                                    z = false;
                                                                    if (z7) {
                                                                        z = true;
                                                                    }
                                                                }
                                                                C34019G0k c34019G0k2 = (C34019G0k) C273418w.A0D(g662.A06);
                                                                ThreadKey threadKey6 = threadSummary.A0i;
                                                                InterfaceC36392HQr interfaceC36392HQr2 = ThreadKey.A0a(threadKey6) ? c34019G0k2.A00 : c34019G0k2.A01;
                                                                if (ECH.A0Q(g662.A0D).A0C(fbUserSession2, threadSummary)) {
                                                                    boolean z8 = z;
                                                                    if (C18N.A1X(AbstractC165617oR.A0Q(g662.A09), 72344008227039525L)) {
                                                                        C273418w.A0G(g662.A0D);
                                                                        int iOrdinal = c2m9.ordinal();
                                                                        if (iOrdinal == 1 || iOrdinal == 7) {
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = false;
                                                                            NotificationSetting notificationSettingB2U2 = threadSummary.B2U();
                                                                            C24750yX.A0C(notificationSettingB2U2);
                                                                            C273418w.A0G(g662.A08);
                                                                            Context context3 = g662.A00;
                                                                            GCD gcd = g662.A0F;
                                                                            C18P.A1J(context3, gcd);
                                                                            C35570GuX c35570GuX = new C35570GuX();
                                                                            c35570GuX.A00 = context3;
                                                                            c35570GuX.A01 = fbUserSession2;
                                                                            c35570GuX.A04 = gcd;
                                                                            c35570GuX.A03 = C273318u.A01(context3, 16689);
                                                                            c35570GuX.A02 = C273318u.A01(context3, 101051);
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            if (zA0A && (!threadKey6.A1L() || !z3)) {
                                                                                if (z6) {
                                                                                    strA06 = "";
                                                                                } else {
                                                                                    strA06 = ECH.A0Q(g662.A0D).A06(notificationSettingB2U2);
                                                                                    C24750yX.A0C(strA06);
                                                                                }
                                                                                arrayListA0t.add(new C27604CyR(c35570GuX, strA06, 2132025833, 5L, z6));
                                                                            }
                                                                            C24750yX.A0C(threadKey6);
                                                                            if (z6) {
                                                                                Fh8 fh8 = (Fh8) C273418w.A0D(g662.A0A);
                                                                                if (ThreadKey.A0Y(threadKey6) || ((Ff2) AbstractC93754aD.A0m(fh8.A00, fbUserSession2, 100165)).A00(threadSummary)) {
                                                                                    arrayListA0t.add(new C27604CyR(new Gv3(10, fbUserSession2, threadKey6, g662), "", 2132025845, 2L, !((GCE) C273418w.A0D(g662.A0C)).A01(threadKey6)));
                                                                                }
                                                                            }
                                                                            C273418w.A0G(g662.A0A);
                                                                            if (!ThreadKey.A0V(threadKey5) ? !(ThreadKey.A0q(threadKey5) || ThreadKey.A0v(threadKey5) || threadKey5.A15() || threadKey5.A16()) : C18N.A1X(C1CO.A08(), 36316297836768265L)) {
                                                                                if (!z3) {
                                                                                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(g662.A04);
                                                                                    C28051Cd c28051Cd = C1DM.A08;
                                                                                    arrayListA0t.add(new C27604CyR(new Gv3(9, fbUserSession2, threadKey5, g662), "", 2132025658, 1L, !fbSharedPreferencesA0B.Ac7(C5S3.A03(threadKey5), false)));
                                                                                }
                                                                            }
                                                                            Fh8 fh82 = (Fh8) C273418w.A0D(g662.A0A);
                                                                            if (((C113355Tl) C273418w.A0D(fh82.A02)).A06(threadSummary) && ECI.A1a(fh82.A02, threadSummary)) {
                                                                                FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(g662.A04);
                                                                                C28051Cd c28051Cd2 = C1DM.A08;
                                                                                arrayListA0t.add(new C27604CyR(new Gv2(threadKey5, g662, 19), "", 2132025496, 4L, !fbSharedPreferencesA0B2.Ac7(C5S3.A02(threadKey5), false)));
                                                                            }
                                                                        }
                                                                        if (z8) {
                                                                            C35572GuZ c35572GuZ = g662.A0G;
                                                                            C2N6.A07(c35572GuZ, "clickListener");
                                                                            if (z7) {
                                                                                string = "";
                                                                            } else {
                                                                                C40321pS c40321pSA0Q3 = ECH.A0Q(g662.A0D);
                                                                                NotificationSetting notificationSettingA01 = c40321pSA0Q3.A01(fbUserSession2, threadKey5);
                                                                                string = notificationSettingA01 == NotificationSetting.A05 ? c40321pSA0Q3.A01.getString(2132030851) : C18O.A0f(c40321pSA0Q3.A01, c40321pSA0Q3.A03(notificationSettingA01.A00), 2132030821);
                                                                                C24750yX.A0C(string);
                                                                            }
                                                                            arrayListA0t.add(new C27604CyR(c35572GuZ, string, 2132019638, 5L, z7));
                                                                        }
                                                                        NotificationSetting notificationSettingB2U3 = threadSummary.B2U();
                                                                        C24750yX.A0C(notificationSettingB2U3);
                                                                        boolean zA1X = C18N.A1X(C180958fI.A00((C180958fI) C273418w.A0D(g662.A0E)), 36311337147632661L);
                                                                        C40321pS c40321pSA0Q4 = ECH.A0Q(g662.A0D);
                                                                        if (zA1X) {
                                                                            Integer numA01 = notificationSettingB2U3.A01();
                                                                            long j = notificationSettingB2U3.A00;
                                                                            int iIntValue = numA01.intValue();
                                                                            if (iIntValue == 0) {
                                                                                context = c40321pSA0Q4.A01;
                                                                                i = 2132034269;
                                                                            } else if (iIntValue != 1) {
                                                                                strA062 = C18O.A0f(c40321pSA0Q4.A01, c40321pSA0Q4.A03(j), 2132034268);
                                                                            } else {
                                                                                context = c40321pSA0Q4.A01;
                                                                                i = 2132034267;
                                                                            }
                                                                            strA062 = context.getString(i);
                                                                        } else {
                                                                            strA062 = c40321pSA0Q4.A06(notificationSettingB2U3);
                                                                        }
                                                                        C24750yX.A0F(strA062);
                                                                        if (zA0A) {
                                                                            z6 = z;
                                                                        }
                                                                        C273418w.A0G(g662.A0B);
                                                                        Context context4 = g662.A00;
                                                                        C35588Gup c35588Gup2 = new C35588Gup(context4, fbUserSession2, threadSummary, g662.A0F);
                                                                        C273418w.A0G(g662.A03);
                                                                        C35569GuW c35569GuW2 = new C35569GuW();
                                                                        c35569GuW2.A02 = threadSummary;
                                                                        c35569GuW2.A00 = fbUserSession2;
                                                                        c35569GuW2.A01 = C273518x.A00(101049);
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        C26956CmK c26956CmK = null;
                                                                        FgJ fgJA00 = (z3 || z2) ? G66.A00(threadSummary, g662, interfaceC36392HQr2) : null;
                                                                        C26956CmK c26956CmK2 = g662.A0I;
                                                                        if (C18P.A1Z(((C184978mv) C1C7.A02(null, fbUserSession2, 66863)).A01)) {
                                                                            C24750yX.A0G(context4, 0);
                                                                            c26956CmK2.A00 = ((C61612qq) AbstractC272018e.A05(16934)).A02(context4, fbUserSession2, threadKey5).A0r();
                                                                            c26956CmK = c26956CmK2;
                                                                        }
                                                                        c25201BsD = new C25201BsD(fbUserSession2, fgJA00, c26956CmK, interfaceC36392HQr2, c35588Gup2, c35569GuW2, migColorSchemeA0k2, null, null, strA062, arrayListA0t, z6, zA0A, z5, zA01, z2);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            lithoView2.A10(c25201BsD);
                                            return;
                                        }
                                        return;
                                        C24750yX.A0O("fbUserSession");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            }
                        }
                    }
                    str = "fbUserSession";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        C24750yX.A0G(interfaceC30151EAl, 0);
        this.A05 = interfaceC30151EAl;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (fragment instanceof MuteNotificationsDialogFragment) {
            ((MuteNotificationsDialogFragment) fragment).A06 = this.A0A;
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1030756999);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-1546484125, iA05);
        return lithoViewA1Y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1663844503);
        super.onPause();
        C0DX.A08(1872739712, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003f  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStart() {
        Context context;
        int i;
        int iA02 = C0DX.A02(-504041409);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A05;
        if (interfaceC30151EAl != null) {
            ThreadKey threadKey = this.A03;
            if (threadKey != null) {
                if (A01(threadKey)) {
                    ThreadKey threadKey2 = this.A03;
                    if (threadKey2 != null) {
                        if (!ThreadKey.A0a(threadKey2)) {
                            context = ((C33853Fww) C273418w.A0D(this.A0G)).A00;
                            i = 2132034436;
                        }
                        interfaceC30151EAl.CrA(C18N.A0t(context, i));
                    }
                } else {
                    context = ((C33853Fww) C273418w.A0D(this.A0G)).A00;
                    i = 2132034435;
                    interfaceC30151EAl.CrA(C18N.A0t(context, i));
                }
            }
            C24750yX.A0O("threadKey");
            throw C0RU.createAndThrow();
        }
        C0DX.A08(1927566828, iA02);
    }
}
