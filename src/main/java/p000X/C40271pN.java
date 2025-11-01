package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.banner.BasicBannerNotificationView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.1pN */
/* loaded from: classes2.dex */
public final class C40271pN extends C4LP {
    public InterfaceC881848y A00;
    public InterfaceC880948m A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C40201pD A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C4HN A09;
    public final C0K4 A0A;
    public final LayoutInflater A0B;
    public final InterfaceC90234Iy A0C;
    public final C1Ae A0D;
    public final C40311pR A0E;

    public C40271pN(C1Ae c1Ae) {
        super("MuteGlobalWarningNotification");
        this.A0D = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A08 = C273318u.A03(interfaceC76673fl, 68766);
        this.A06 = C273318u.A03(interfaceC76673fl, 16934);
        this.A05 = C273318u.A03(interfaceC76673fl, 98572);
        this.A07 = C273318u.A03(interfaceC76673fl, 16689);
        Context context = (Context) AbstractC272018e.A08(null, interfaceC76673fl, 66026);
        this.A02 = context;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context, 65552);
        this.A0C = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A03 = fbUserSessionA06;
        this.A0A = AnonymousClass016.A00(C0RG.A0C, new C61862rG(15, c1Ae, this));
        this.A00 = C40291pP.A00;
        C40201pD c40201pD = (C40201pD) AbstractC272018e.A08(null, interfaceC76673fl, 16687);
        C4HN c4hn = (C4HN) C273318u.A05(context, 66318);
        C24750yX.A0G(context, 1);
        LayoutInflater layoutInflater = (LayoutInflater) C28231Dh.A01(context, 131212);
        this.A04 = c40201pD;
        this.A09 = c4hn;
        this.A0B = layoutInflater;
        this.A0E = ((C61612qq) this.A06.A00.get()).A02(context, fbUserSessionA06, null);
    }

    public static final void A00(C40271pN c40271pN) {
        InterfaceC881848y interfaceC881848y = c40271pN.A00;
        if ((interfaceC881848y instanceof C3S4) || (interfaceC881848y instanceof C3S5) || (interfaceC881848y instanceof C672532w)) {
            c40271pN.A09.DGh();
        }
        InterfaceC881848y interfaceC881848y2 = c40271pN.A00;
        if ((interfaceC881848y2 instanceof C672432v) || (interfaceC881848y2 instanceof C672532w)) {
            c40271pN.A0E.A0y(true);
        }
        ((C4LP) c40271pN).A00.A05(c40271pN);
    }

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) {
        C40321pS c40321pS;
        int i;
        int i2;
        long j;
        String strA04;
        C40321pS c40321pS2;
        int i3;
        int i4;
        long j2;
        String strA042;
        C24750yX.A0G(viewGroup, 0);
        C273418w.A0G(this.A08);
        C24750yX.A0G(this.A03, 0);
        if (C18N.A1X(C1CO.A03(), 72342419089138434L)) {
            Context context = this.A02;
            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
            C2GO c2goA00 = C2GL.A00(new C41681s6(context));
            long j3 = C25178Brj.A08;
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A15;
            InterfaceC881848y interfaceC881848y = this.A00;
            if (interfaceC881848y instanceof C3S4) {
                strA042 = C18O.A0f(context, ((C40321pS) C273418w.A0D(this.A07)).A03(((C3S4) interfaceC881848y).A00), 2132023257);
            } else if (interfaceC881848y instanceof C672532w) {
                C672532w c672532w = (C672532w) interfaceC881848y;
                long j4 = c672532w.A01;
                long jMin = j4 > 0 ? Math.min(Long.MAX_VALUE, j4) : Long.MAX_VALUE;
                long j5 = c672532w.A00;
                if (j5 > 0) {
                    jMin = Math.min(jMin, j5);
                }
                strA042 = ((C40321pS) C273418w.A0D(this.A07)).A04(jMin != Long.MAX_VALUE ? jMin : 0L, 2132028962, 2132028963);
            } else {
                if (interfaceC881848y instanceof C3S5) {
                    c40321pS2 = (C40321pS) C273418w.A0D(this.A07);
                    i3 = 2132028965;
                    i4 = 2132028966;
                    j2 = ((C3S5) interfaceC881848y).A00;
                } else {
                    if (!(interfaceC881848y instanceof C672432v)) {
                        if (interfaceC881848y instanceof C40291pP) {
                            throw AnonymousClass001.A0P("We should never generate the banner when notifications are unmuted");
                        }
                        throw C18N.A16();
                    }
                    c40321pS2 = (C40321pS) C273418w.A0D(this.A07);
                    i3 = 2132028956;
                    i4 = 2132028957;
                    j2 = ((C672432v) interfaceC881848y).A00;
                }
                strA042 = c40321pS2.A04(j2, i3, i4);
            }
            C24750yX.A0F(strA042);
            String string = context.getString(2132028973);
            Integer num = C0RG.A01;
            c2goA00.A2P(new C25178Brj(new C3NB(this), enumC34131dQ, migColorScheme, num, num, strA042, string));
            c2goA00.A15(migColorScheme.BHB());
            return LithoView.A01(context, c2goA00.A2N());
        }
        View viewInflate = this.A0B.inflate(C01932._name_removed__res_0x7f1e00a0, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.common.banner.BasicBannerNotificationView");
        BasicBannerNotificationView basicBannerNotificationView = (BasicBannerNotificationView) viewInflate;
        basicBannerNotificationView.setClickable(true);
        ImmutableList.m410of();
        ImmutableList.m410of();
        Integer num2 = C0RG.A01;
        InterfaceC881848y interfaceC881848y2 = this.A00;
        if (interfaceC881848y2 instanceof C3S4) {
            C0M4 c0m4 = ((C40301pQ) this.A09).A02;
            if (((C40321pS) c0m4.get()).A00().A02()) {
                strA04 = C18N.A0t(this.A02, 2132033897);
            } else {
                C40321pS c40321pS3 = (C40321pS) c0m4.get();
                NotificationSetting notificationSettingA00 = c40321pS3.A00();
                strA04 = notificationSettingA00 == NotificationSetting.A05 ? c40321pS3.A01.getString(2132028974) : C18O.A0f(c40321pS3.A01, c40321pS3.A03(notificationSettingA00.A00), 2132028975);
            }
        } else {
            if (interfaceC881848y2 instanceof C672532w) {
                C672532w c672532w2 = (C672532w) interfaceC881848y2;
                long j6 = c672532w2.A01;
                long jMin2 = j6 > 0 ? Math.min(Long.MAX_VALUE, j6) : Long.MAX_VALUE;
                long j7 = c672532w2.A00;
                if (j7 > 0) {
                    jMin2 = Math.min(jMin2, j7);
                }
                strA04 = ((C40321pS) C273418w.A0D(this.A07)).A04(jMin2 != Long.MAX_VALUE ? jMin2 : 0L, 2132030019, 2132030020);
            } else {
                if (interfaceC881848y2 instanceof C3S5) {
                    c40321pS = (C40321pS) C273418w.A0D(this.A07);
                    i = 2132030021;
                    i2 = 2132030022;
                    j = ((C3S5) interfaceC881848y2).A00;
                } else {
                    if (!(interfaceC881848y2 instanceof C672432v)) {
                        if (interfaceC881848y2 instanceof C40291pP) {
                            throw AnonymousClass001.A0P("We should never generate the banner when notifications are unmuted");
                        }
                        throw C18N.A16();
                    }
                    c40321pS = (C40321pS) C273418w.A0D(this.A07);
                    i = 2132030017;
                    i2 = 2132030018;
                    j = ((C672432v) interfaceC881848y2).A00;
                }
                strA04 = c40321pS.A04(j, i, i2);
            }
            C24750yX.A0F(strA04);
        }
        Context context2 = this.A02;
        ColorDrawable colorDrawable = new ColorDrawable(context2.getColor(C01872._name_removed__res_0x7f180027));
        String string2 = context2.getString(2132028973);
        ImmutableList immutableListM410of = string2 == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) string2);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) 0);
        Preconditions.checkNotNull(strA04);
        basicBannerNotificationView.A0F(new C79693n5(colorDrawable, null, immutableListM411of, immutableListM410of, strA04, num2, 0.0f, 0, 0));
        basicBannerNotificationView.A00 = new InterfaceC93264Ym() { // from class: X.3OA
            @Override // p000X.InterfaceC93264Ym
            public final void Br5() {
                C40271pN c40271pN = this.A00;
                ((AbstractC30199ECs) C273418w.A0D(c40271pN.A05)).A06(c40271pN.A03);
                c40271pN.A04.A00("click", "android_button", "MuteGlobalWarningNotification");
                C40271pN.A00(c40271pN);
            }
        };
        return basicBannerNotificationView;
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onPause() {
        C470825f c470825f = (C470825f) this.A0A.getValue();
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c470825f.A02.A00.get();
        C28051Cd c28051Cd = C1DM.A4D;
        ImmutableSet immutableSetA03 = ImmutableSet.A03(((Boolean) AbstractC272018e.A05(98344)).booleanValue() ? C1DM.A3O : C1DM.A3I, C1DM.A3P);
        C24750yX.A0C(immutableSetA03);
        fbSharedPreferences.DH2(c470825f.A07, immutableSetA03);
        ((C470925g) c470825f.A05.A00.get()).A00();
        InterfaceC880948m interfaceC880948m = this.A01;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A01 = null;
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onResume() {
        C470825f c470825f = (C470825f) this.A0A.getValue();
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c470825f.A02.A00.get();
        C28051Cd c28051Cd = C1DM.A4D;
        ImmutableSet immutableSetA03 = ImmutableSet.A03(((Boolean) AbstractC272018e.A05(98344)).booleanValue() ? C1DM.A3O : C1DM.A3I, C1DM.A3P);
        C24750yX.A0C(immutableSetA03);
        fbSharedPreferences.CmY(c470825f.A07, immutableSetA03);
        ((C470925g) c470825f.A05.A00.get()).A00 = new InterfaceC89264Eg() { // from class: X.25h
            public C471025h() {
            }

            @Override // p000X.InterfaceC89264Eg
            public final void CaE(String str) {
                C470825f.A00(c470825f);
            }
        };
        C470825f.A00(c470825f);
        this.A01 = AbstractC42681u7.A02(null, null, new C61712r0(this, null, 3), AbstractC43061un.A01(AbstractC43031uk.A05(false)), 3);
    }
}
