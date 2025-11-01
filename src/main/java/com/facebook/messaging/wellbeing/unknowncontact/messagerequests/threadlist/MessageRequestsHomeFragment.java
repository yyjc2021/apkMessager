package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC061004r;
import p000X.AbstractC12040Wu;
import p000X.AbstractC26537CfL;
import p000X.AbstractC272018e;
import p000X.AbstractC35411fv;
import p000X.AbstractC52837PuG;
import p000X.AbstractC62092re;
import p000X.AbstractC93944aY;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C1070751e;
import p000X.C114015Wm;
import p000X.C120725mb;
import p000X.C122635pv;
import p000X.C141436jZ;
import p000X.C179688cW;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C27028Cne;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28253DRz;
import p000X.C30440ENe;
import p000X.C34433GRo;
import p000X.C34491e2;
import p000X.C34831en;
import p000X.C35301fk;
import p000X.C37311jI;
import p000X.C39A;
import p000X.C41121qz;
import p000X.C41681s6;
import p000X.C42261tN;
import p000X.C42271tO;
import p000X.C44875L9p;
import p000X.C45421zA;
import p000X.C45761zk;
import p000X.C479929i;
import p000X.C4AH;
import p000X.C4C0;
import p000X.C4CP;
import p000X.C4EI;
import p000X.C4FL;
import p000X.C4IY;
import p000X.C4KZ;
import p000X.C51325Oqd;
import p000X.C51326Oqe;
import p000X.C51327Oqf;
import p000X.C56234Ryi;
import p000X.C62082rd;
import p000X.C63972v5;
import p000X.C63982v6;
import p000X.C65002wy;
import p000X.C65712yJ;
import p000X.C69643Gt;
import p000X.C72063Sr;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.C93954aZ;
import p000X.CKX;
import p000X.E8T;
import p000X.EN0;
import p000X.EnumC120715ma;
import p000X.EnumC28011By;
import p000X.EnumC34121dP;
import p000X.EnumC34131dQ;
import p000X.EnumC44251wz;
import p000X.EnumC45771zl;
import p000X.InterfaceC36401HRb;
import p000X.InterfaceC75833dh;
import p000X.InterfaceExecutorC879147r;
import p000X.S2B;

/* loaded from: classes2.dex */
public final class MessageRequestsHomeFragment extends C62082rd implements C4EI, C4AH, C4IY {
    public ViewPager2 A00;
    public FbUserSession A01;
    public C41681s6 A02;
    public LithoView A03;
    public C34491e2 A05;
    public C4CP A06;
    public C179688cW A07;
    public C122635pv A08;
    public C51325Oqd A09;
    public MigColorScheme A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public LithoView A0E;
    public C35301fk A0F;
    public final InterfaceC75833dh A0L = new InterfaceC75833dh() { // from class: X.2yH
        @Override // p000X.InterfaceC75833dh
        public void Crf() throws Resources.NotFoundException {
            MessageRequestsHomeFragment.A06(this.A00);
        }
    };
    public final C69643Gt A0N = new C69643Gt(this);
    public final C4KZ A0Y = new C63982v6(this, 1);
    public final E8T A0Z = new E8T() { // from class: X.3SN
        @Override // p000X.E8T
        public final void CZ9(int i) {
            MessageRequestsHomeFragment messageRequestsHomeFragment = this.A00;
            C34491e2 c34491e2 = messageRequestsHomeFragment.A05;
            if (c34491e2 == null || !c34491e2.A0S.A01) {
                ViewPager2 viewPager2 = messageRequestsHomeFragment.A00;
                if (viewPager2 != null) {
                    viewPager2.A04(i, false);
                } else {
                    C24750yX.A0O("viewPager");
                    throw C0RU.createAndThrow();
                }
            }
        }
    };
    public final C27028Cne A0M = new C27028Cne(this);
    public final S2B A0P = new C28253DRz(this, 1);
    public final C4FL A0X = new C65002wy(this, 2);
    public final AbstractC52837PuG A0W = new AbstractC52837PuG() { // from class: X.2yu
        @Override // p000X.AbstractC52837PuG
        public void A01(int i) {
            MessageRequestsHomeFragment messageRequestsHomeFragment = this.A00;
            C34491e2 c34491e2 = messageRequestsHomeFragment.A05;
            if (c34491e2 == null || !c34491e2.A0S.A01) {
                MessageRequestsHomeFragment.A05(messageRequestsHomeFragment);
            }
        }
    };
    public final InterfaceC36401HRb A0U = new C63972v5(this, 3);
    public final S2B A0S = new C28253DRz(this, 4);
    public final S2B A0Q = new C28253DRz(this, 2);
    public final S2B A0T = new C28253DRz(this, 5);
    public final S2B A0O = new C28253DRz(this, 0);
    public final S2B A0R = new C28253DRz(this, 3);
    public final AbstractC12040Wu A0V = new AbstractC12040Wu() { // from class: X.2y7
        @Override // p000X.AbstractC12040Wu
        public void A02(Context context, Fragment fragment, C0X0 c0x0) {
            if (fragment instanceof C34491e2) {
                C34491e2 c34491e2 = (C34491e2) fragment;
                MessageRequestsHomeFragment messageRequestsHomeFragment = this.A00;
                c34491e2.A0R = messageRequestsHomeFragment.A0L;
                c34491e2.A0U = messageRequestsHomeFragment.A0N;
            }
        }

        @Override // p000X.AbstractC12040Wu
        public void A05(View view, Fragment fragment, C0X0 c0x0) {
            int i;
            MessageRequestsHomeFragment messageRequestsHomeFragment = this.A00;
            C3HW c3hw = (C3HW) C273418w.A0D(messageRequestsHomeFragment.A0J);
            Context contextRequireContext = messageRequestsHomeFragment.requireContext();
            if (messageRequestsHomeFragment.A01 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A03.A06("reachability_settings/"), "reachability_settings_nux_upsell_shown_times");
            C0M4 c0m4 = c3hw.A01.A00;
            int iAtr = C18N.A0R(c0m4).Atr(c28051CdA0K, 0);
            if (iAtr < 1) {
                C48c c48cA0U = C18P.A0U(c0m4);
                int i2 = iAtr + 1;
                c48cA0U.Ck8(c28051CdA0K, i2);
                c48cA0U.commit();
                C273418w.A0G(c3hw.A00);
                C34433GRo.A01(1, i2);
                HTD htd = (HTD) C272118f.A01(67301);
                C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A05(131714);
                N3I n3i = new N3I("com.bloks.www.well_being.unknown_contacts.reachability_settings_upsell");
                n3i.A04 = true;
                C46106LqV c46106LqVA00 = n3i.A00();
                int iA07 = htd.A07();
                if (iA07 >= 1080) {
                    i = 40;
                } else if (iA07 >= 720) {
                    i = 50;
                } else {
                    i = 70;
                    if (iA07 >= 480) {
                        i = 60;
                    }
                }
                C44827L7j.A02(contextRequireContext, c0x0, null, c44827L7j, c46106LqVA00, i, 48);
            }
        }

        @Override // p000X.AbstractC12040Wu
        public void A08(Fragment fragment) throws Resources.NotFoundException {
            MessageRequestsHomeFragment messageRequestsHomeFragment = this.A00;
            if (messageRequestsHomeFragment.A05 == fragment || !(fragment instanceof C34491e2)) {
                return;
            }
            messageRequestsHomeFragment.A05 = (C34491e2) fragment;
            MessageRequestsHomeFragment.A06(messageRequestsHomeFragment);
            MessageRequestsHomeFragment.A05(messageRequestsHomeFragment);
        }

        @Override // p000X.AbstractC12040Wu
        public void A09(Fragment fragment) {
            String str;
            MessageRequestsHomeFragment messageRequestsHomeFragment = this.A00;
            C0M4 c0m4 = messageRequestsHomeFragment.A0H.A00;
            if (((C65712yJ) c0m4.get()).A01 || !messageRequestsHomeFragment.A0B) {
                Integer num = messageRequestsHomeFragment.A0C ? C0RG.A0C : messageRequestsHomeFragment.A0D ? C0RG.A0N : ((C65712yJ) c0m4.get()).A01 ? C0RG.A01 : C0RG.A00;
                C65712yJ c65712yJ = (C65712yJ) c0m4.get();
                C24750yX.A0G(num, 0);
                if (((AbstractC65232xP) c65712yJ).A00 != 0) {
                    c65712yJ.A01(CancelReason.SYSTEM_CANCELLED);
                }
                C0M4 c0m42 = c65712yJ.A02.A00;
                ((AbstractC65232xP) c65712yJ).A00 = ((UserFlowLogger) c0m42.get()).generateNewFlowId(70785807);
                UserFlowLogger userFlowLogger = (UserFlowLogger) c0m42.get();
                long j = ((AbstractC65232xP) c65712yJ).A00;
                switch (num.intValue()) {
                    case 0:
                        str = "ME_SETTINGS";
                        break;
                    case 1:
                        str = "REQUEST_THREAD_VIEW";
                        break;
                    case 2:
                        str = "NOTIFICATION";
                        break;
                    default:
                        str = "DRAWER";
                        break;
                }
                userFlowLogger.flowStartIfNotOngoing(j, new UserFlowConfig(C24750yX.A04(str), false));
                c65712yJ.A01 = false;
                messageRequestsHomeFragment.A0B = true;
            }
            ((AbstractC65232xP) c0m4.get()).A03(EnumC28011By.A0V == MessageRequestsHomeFragment.A01(messageRequestsHomeFragment) ? "open_pending" : "open_other", null);
            C65712yJ c65712yJ2 = (C65712yJ) c0m4.get();
            if (messageRequestsHomeFragment.A01 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (c65712yJ2.A00) {
                c65712yJ2.A03("return_from_reachability_settings", null);
                c65712yJ2.A00 = false;
            }
        }
    };
    public final C273418w A0I = C273518x.A00(16710);
    public final C273418w A0G = C273318u.A00(82768);
    public final C273418w A0H = C273518x.A00(82827);
    public final C273418w A0J = C273318u.A00(82823);
    public final C273418w A0K = C273318u.A00(100081);
    public CKX A04 = CKX.A0I;

    public static final EnumC28011By A01(MessageRequestsHomeFragment messageRequestsHomeFragment) {
        String str;
        C122635pv c122635pv = messageRequestsHomeFragment.A08;
        if (c122635pv == null) {
            str = "messengerMessageRequestsExperimentController";
        } else {
            if (c122635pv.A00()) {
                return EnumC28011By.A0T;
            }
            C51325Oqd c51325Oqd = messageRequestsHomeFragment.A09;
            if (c51325Oqd == null) {
                str = "tabProvider";
            } else {
                ViewPager2 viewPager2 = messageRequestsHomeFragment.A00;
                if (viewPager2 != null) {
                    return C51325Oqd.A00(c51325Oqd)[viewPager2.A00].A00;
                }
                str = "viewPager";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final C42261tN A02() {
        C45421zA c45421zA = (C45421zA) C272118f.A01(82676);
        Context contextRequireContext = requireContext();
        if (this.A01 != null) {
            return c45421zA.A00(contextRequireContext);
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    private final void A03() {
        String str;
        if (this.A07 == null) {
            str = "messageRequestsExperimentController";
        } else {
            if (!C18N.A1X(C1CO.A03(), 72341083354372594L)) {
                return;
            }
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 82769);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                if (interfaceExecutorC879147rARm.CtE(new C56234Ryi(mailboxFeature, mailboxFutureImplA04, 13))) {
                    return;
                }
                mailboxFutureImplA04.cancel(false);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(MessageRequestsHomeFragment messageRequestsHomeFragment) {
        A07(messageRequestsHomeFragment, 11);
        if (messageRequestsHomeFragment.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        AbstractC35411fv.A02(messageRequestsHomeFragment.requireContext(), true);
        C34491e2 c34491e2 = messageRequestsHomeFragment.A05;
        if (c34491e2 != null) {
            c34491e2.A1a();
        }
    }

    public static final void A05(MessageRequestsHomeFragment messageRequestsHomeFragment) {
        C1GB c120725mb;
        LithoView lithoView = messageRequestsHomeFragment.A0E;
        if (lithoView != null) {
            MigColorScheme migColorScheme = messageRequestsHomeFragment.A0A;
            if (migColorScheme != null) {
                C18P.A11(lithoView, migColorScheme);
                C51325Oqd c51325Oqd = messageRequestsHomeFragment.A09;
                String str = "tabProvider";
                if (c51325Oqd != null) {
                    if (C51325Oqd.A00(c51325Oqd).length == 1) {
                        c120725mb = new C479929i();
                    } else {
                        C51325Oqd c51325Oqd2 = messageRequestsHomeFragment.A09;
                        if (c51325Oqd2 != null) {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            for (C51326Oqe c51326Oqe : C51325Oqd.A00(c51325Oqd2)) {
                                builder.add((Object) c51326Oqe.A01);
                            }
                            ImmutableList immutableListA00 = AbstractC26537CfL.A00(C1C4.A01(builder));
                            MigColorScheme migColorScheme2 = messageRequestsHomeFragment.A0A;
                            if (migColorScheme2 != null) {
                                ViewPager2 viewPager2 = messageRequestsHomeFragment.A00;
                                if (viewPager2 != null) {
                                    int i = viewPager2.A00;
                                    C34491e2 c34491e2 = messageRequestsHomeFragment.A05;
                                    c120725mb = new C120725mb(null, null, EnumC44251wz.A04, null, migColorScheme2, EnumC120715ma.A03, messageRequestsHomeFragment.A0Z, immutableListA00, i, !(c34491e2 != null ? c34491e2.A0S.A01 : false), false, false);
                                } else {
                                    str = "viewPager";
                                }
                            }
                            C24750yX.A0O("colorScheme");
                        }
                    }
                    lithoView.A10(c120725mb);
                    return;
                }
                C24750yX.A0O(str);
            } else {
                C24750yX.A0O("colorScheme");
            }
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x029e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(final MessageRequestsHomeFragment messageRequestsHomeFragment) throws Resources.NotFoundException {
        LithoView lithoView;
        C93934aX c93934aXA05;
        String str;
        AbstractC93944aY c93954aZ;
        MigColorScheme migColorScheme;
        String string;
        C141436jZ c141436jZ;
        C34491e2 c34491e2 = messageRequestsHomeFragment.A05;
        if (c34491e2 != null) {
            C37311jI c37311jI = c34491e2.A0S;
            if (!c37311jI.A01) {
                C42261tN c42261tNA02 = messageRequestsHomeFragment.A02();
                if (messageRequestsHomeFragment.A0D) {
                    boolean z = messageRequestsHomeFragment.A0C ? false : true;
                    C122635pv c122635pv = messageRequestsHomeFragment.A08;
                    C42271tO c42271tO = null;
                    if (c122635pv != null) {
                        String string2 = messageRequestsHomeFragment.requireContext().getResources().getString(c122635pv.A00() ? 2132033307 : 2132025945);
                        if (string2 == null) {
                            C24750yX.A08();
                        } else {
                            lithoView = messageRequestsHomeFragment.A03;
                            if (lithoView != null) {
                                C41681s6 c41681s6 = messageRequestsHomeFragment.A02;
                                if (c41681s6 != null) {
                                    c93934aXA05 = C93914aV.A05(c41681s6);
                                    c93934aXA05.A2c(true);
                                    c93934aXA05.A2X(string2);
                                    MigColorScheme migColorScheme2 = messageRequestsHomeFragment.A0A;
                                    if (migColorScheme2 != null) {
                                        c93934aXA05.A2T(migColorScheme2);
                                        CharSequence text = messageRequestsHomeFragment.requireContext().getResources().getText(2132025937);
                                        C24750yX.A0C(text);
                                        C272118f.A01(67967);
                                        if (messageRequestsHomeFragment.A01 != null) {
                                            str = "colorScheme";
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324140445619439L)) {
                                                C30440ENe c30440ENe = C30440ENe.A00;
                                                if (messageRequestsHomeFragment.A01 != null) {
                                                    c30440ENe.A04(A01(messageRequestsHomeFragment));
                                                    int i = AbstractC93944aY.A00;
                                                    C141436jZ c141436jZ2 = new C141436jZ(text.toString());
                                                    c141436jZ2.A00 = ((C45761zk) messageRequestsHomeFragment.A0I.A00.get()).A05(EnumC34131dQ.A2o, EnumC45771zl.SIZE_32);
                                                    c141436jZ2.A04 = messageRequestsHomeFragment.A0R;
                                                    MigColorScheme migColorScheme3 = messageRequestsHomeFragment.A0A;
                                                    if (migColorScheme3 != null) {
                                                        c141436jZ2.A06 = migColorScheme3;
                                                        C34491e2 c34491e22 = messageRequestsHomeFragment.A05;
                                                        c141436jZ2.A09 = c34491e22 != null ? c34491e22.A1i() : false;
                                                        c93954aZ = new C114015Wm(c141436jZ2);
                                                        c93934aXA05.A2W(c93954aZ);
                                                        c93934aXA05.A2a(false);
                                                        c93934aXA05.A2U(!z ? EnumC34121dP.A05 : EnumC34121dP.A02);
                                                        final boolean z2 = messageRequestsHomeFragment.A0D;
                                                        c93934aXA05.A2V(new InterfaceC36401HRb() { // from class: X.2yF
                                                            @Override // p000X.InterfaceC36401HRb
                                                            public final void CcD() {
                                                                Intent intentA07;
                                                                View view;
                                                                InterfaceC875145m interfaceC875145mA00;
                                                                C4CP c4cp;
                                                                C4CP c4cp2;
                                                                EnumC680738j enumC680738j;
                                                                MessageRequestsHomeFragment messageRequestsHomeFragment2 = this.A00;
                                                                C65712yJ c65712yJ = (C65712yJ) C273418w.A0D(messageRequestsHomeFragment2.A0H);
                                                                c65712yJ.A01 = false;
                                                                c65712yJ.A01("back_out");
                                                                CKX ckx = messageRequestsHomeFragment2.A04;
                                                                if (ckx == CKX.A0G) {
                                                                    GRh gRh = (GRh) C272118f.A01(101295);
                                                                    FbUserSession fbUserSession = messageRequestsHomeFragment2.A01;
                                                                    if (fbUserSession == null) {
                                                                        C18N.A1A();
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                    gRh.A02(fbUserSession, new FolderNameDrawerFolderKey(EnumC28011By.A0V), false);
                                                                    c4cp2 = messageRequestsHomeFragment2.A06;
                                                                    if (c4cp2 == null) {
                                                                        return;
                                                                    } else {
                                                                        enumC680738j = EnumC680738j.MENU_TAB;
                                                                    }
                                                                } else {
                                                                    if (ckx != CKX.A0E) {
                                                                        if (z2) {
                                                                            if (!messageRequestsHomeFragment2.A0C && (c4cp = messageRequestsHomeFragment2.A06) != null) {
                                                                                c4cp.CfX(C0RG.A00);
                                                                                return;
                                                                            }
                                                                            intentA07 = ((C122035or) C272118f.A01(49307)).A03();
                                                                        } else {
                                                                            if (!messageRequestsHomeFragment2.A0C && (view = messageRequestsHomeFragment2.mView) != null && (interfaceC875145mA00 = AbstractC44921yC.A00(view)) != null) {
                                                                                interfaceC875145mA00.Coh("message_requests_home_fragment");
                                                                                return;
                                                                            }
                                                                            intentA07 = C18Q.A07(AbstractC93724aA.A00(38));
                                                                        }
                                                                        AbstractC10200Or.A09(messageRequestsHomeFragment2.requireContext(), intentA07);
                                                                        return;
                                                                    }
                                                                    c4cp2 = messageRequestsHomeFragment2.A06;
                                                                    if (c4cp2 == null) {
                                                                        return;
                                                                    } else {
                                                                        enumC680738j = EnumC680738j.INBOX;
                                                                    }
                                                                }
                                                                c4cp2.AGS(enumC680738j);
                                                            }
                                                        });
                                                        C63972v5 c63972v5 = !z ? new C63972v5(messageRequestsHomeFragment, 4) : null;
                                                        C93914aV c93914aV = c93934aXA05.A01;
                                                        c93914aV.A07 = c63972v5;
                                                        if (z && c42261tNA02 != null) {
                                                            c42271tO = ((C4C0) c42261tNA02).A00;
                                                        }
                                                        c93914aV.A03 = c42271tO;
                                                        lithoView.A10(c93934aXA05.A2N());
                                                        return;
                                                    }
                                                } else {
                                                    str = "fbUserSession";
                                                }
                                            } else {
                                                int i2 = AbstractC93944aY.A00;
                                                CharSequence text2 = C62082rd.A0S(messageRequestsHomeFragment).getText(2132025938);
                                                LightColorScheme.A00();
                                                MigColorScheme migColorScheme4 = messageRequestsHomeFragment.A0A;
                                                if (migColorScheme4 != null) {
                                                    S2B s2b = messageRequestsHomeFragment.A0P;
                                                    C24750yX.A0G(s2b, 0);
                                                    C34491e2 c34491e23 = messageRequestsHomeFragment.A05;
                                                    c93954aZ = new C93954aZ(null, s2b, migColorScheme4, text, null, text2, null, c34491e23 != null ? c34491e23.A1i() : false);
                                                    c93934aXA05.A2W(c93954aZ);
                                                    c93934aXA05.A2a(false);
                                                    c93934aXA05.A2U(!z ? EnumC34121dP.A05 : EnumC34121dP.A02);
                                                    final boolean z22 = messageRequestsHomeFragment.A0D;
                                                    c93934aXA05.A2V(new InterfaceC36401HRb() { // from class: X.2yF
                                                        @Override // p000X.InterfaceC36401HRb
                                                        public final void CcD() {
                                                            Intent intentA07;
                                                            View view;
                                                            InterfaceC875145m interfaceC875145mA00;
                                                            C4CP c4cp;
                                                            C4CP c4cp2;
                                                            EnumC680738j enumC680738j;
                                                            MessageRequestsHomeFragment messageRequestsHomeFragment2 = this.A00;
                                                            C65712yJ c65712yJ = (C65712yJ) C273418w.A0D(messageRequestsHomeFragment2.A0H);
                                                            c65712yJ.A01 = false;
                                                            c65712yJ.A01("back_out");
                                                            CKX ckx = messageRequestsHomeFragment2.A04;
                                                            if (ckx == CKX.A0G) {
                                                                GRh gRh = (GRh) C272118f.A01(101295);
                                                                FbUserSession fbUserSession = messageRequestsHomeFragment2.A01;
                                                                if (fbUserSession == null) {
                                                                    C18N.A1A();
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                gRh.A02(fbUserSession, new FolderNameDrawerFolderKey(EnumC28011By.A0V), false);
                                                                c4cp2 = messageRequestsHomeFragment2.A06;
                                                                if (c4cp2 == null) {
                                                                    return;
                                                                } else {
                                                                    enumC680738j = EnumC680738j.MENU_TAB;
                                                                }
                                                            } else {
                                                                if (ckx != CKX.A0E) {
                                                                    if (z22) {
                                                                        if (!messageRequestsHomeFragment2.A0C && (c4cp = messageRequestsHomeFragment2.A06) != null) {
                                                                            c4cp.CfX(C0RG.A00);
                                                                            return;
                                                                        }
                                                                        intentA07 = ((C122035or) C272118f.A01(49307)).A03();
                                                                    } else {
                                                                        if (!messageRequestsHomeFragment2.A0C && (view = messageRequestsHomeFragment2.mView) != null && (interfaceC875145mA00 = AbstractC44921yC.A00(view)) != null) {
                                                                            interfaceC875145mA00.Coh("message_requests_home_fragment");
                                                                            return;
                                                                        }
                                                                        intentA07 = C18Q.A07(AbstractC93724aA.A00(38));
                                                                    }
                                                                    AbstractC10200Or.A09(messageRequestsHomeFragment2.requireContext(), intentA07);
                                                                    return;
                                                                }
                                                                c4cp2 = messageRequestsHomeFragment2.A06;
                                                                if (c4cp2 == null) {
                                                                    return;
                                                                } else {
                                                                    enumC680738j = EnumC680738j.INBOX;
                                                                }
                                                            }
                                                            c4cp2.AGS(enumC680738j);
                                                        }
                                                    });
                                                    if (!z) {
                                                    }
                                                    C93914aV c93914aV2 = c93934aXA05.A01;
                                                    c93914aV2.A07 = c63972v5;
                                                    if (z) {
                                                        c42271tO = ((C4C0) c42261tNA02).A00;
                                                    }
                                                    c93914aV2.A03 = c42271tO;
                                                    lithoView.A10(c93934aXA05.A2N());
                                                    return;
                                                }
                                            }
                                        }
                                    } else {
                                        str = "colorScheme";
                                    }
                                } else {
                                    str = "componentContext";
                                }
                            } else {
                                str = "titleBarView";
                            }
                        }
                    } else {
                        str = "messengerMessageRequestsExperimentController";
                    }
                }
                throw C0RU.createAndThrow();
            }
            int size = c37311jI.A02.size();
            C272118f.A01(67967);
            if (messageRequestsHomeFragment.A01 != null) {
                C114015Wm c114015Wm = null;
                if (C18N.A1X(C1CO.A08(), 36324140445619439L)) {
                    C34491e2 c34491e24 = messageRequestsHomeFragment.A05;
                    if (c34491e24 == null || !c34491e24.A1g() || c34491e24.A1h()) {
                        int i3 = AbstractC93944aY.A00;
                        c141436jZ = new C141436jZ(C62082rd.A0S(messageRequestsHomeFragment).getString(2132025934));
                        c141436jZ.A00 = ((C45761zk) C273418w.A0D(messageRequestsHomeFragment.A0I)).A04(EnumC34131dQ.A2v);
                        c141436jZ.A04 = messageRequestsHomeFragment.A0Q;
                        MigColorScheme migColorScheme5 = messageRequestsHomeFragment.A0A;
                        if (migColorScheme5 != null) {
                            c141436jZ.A06 = migColorScheme5;
                            C34491e2 c34491e25 = messageRequestsHomeFragment.A05;
                            c141436jZ.A09 = c34491e25 != null ? c34491e25.A1g() : false;
                            c114015Wm = new C114015Wm(c141436jZ);
                            int i4 = AbstractC93944aY.A00;
                            C141436jZ c141436jZ3 = new C141436jZ(C62082rd.A0S(messageRequestsHomeFragment).getString(2132025930));
                            C0M4 c0m4 = messageRequestsHomeFragment.A0I.A00;
                            c141436jZ3.A00 = ((C45761zk) c0m4.get()).A01();
                            c141436jZ3.A04 = messageRequestsHomeFragment.A0S;
                            migColorScheme = messageRequestsHomeFragment.A0A;
                            if (migColorScheme != null) {
                            }
                        }
                        str = "colorScheme";
                    } else {
                        int i5 = AbstractC93944aY.A00;
                        c141436jZ = new C141436jZ(C62082rd.A0S(messageRequestsHomeFragment).getString(2132025935));
                        c141436jZ.A00 = ((C45761zk) C273418w.A0D(messageRequestsHomeFragment.A0I)).A04(EnumC34131dQ.A2t);
                        c141436jZ.A04 = messageRequestsHomeFragment.A0T;
                        MigColorScheme migColorScheme6 = messageRequestsHomeFragment.A0A;
                        if (migColorScheme6 != null) {
                            c141436jZ.A06 = migColorScheme6;
                            c114015Wm = new C114015Wm(c141436jZ);
                            int i42 = AbstractC93944aY.A00;
                            C141436jZ c141436jZ32 = new C141436jZ(C62082rd.A0S(messageRequestsHomeFragment).getString(2132025930));
                            C0M4 c0m42 = messageRequestsHomeFragment.A0I.A00;
                            c141436jZ32.A00 = ((C45761zk) c0m42.get()).A01();
                            c141436jZ32.A04 = messageRequestsHomeFragment.A0S;
                            migColorScheme = messageRequestsHomeFragment.A0A;
                            if (migColorScheme != null) {
                            }
                        }
                        str = "colorScheme";
                    }
                } else {
                    int i422 = AbstractC93944aY.A00;
                    C141436jZ c141436jZ322 = new C141436jZ(C62082rd.A0S(messageRequestsHomeFragment).getString(2132025930));
                    C0M4 c0m422 = messageRequestsHomeFragment.A0I.A00;
                    c141436jZ322.A00 = ((C45761zk) c0m422.get()).A01();
                    c141436jZ322.A04 = messageRequestsHomeFragment.A0S;
                    migColorScheme = messageRequestsHomeFragment.A0A;
                    if (migColorScheme != null) {
                        c141436jZ322.A06 = migColorScheme;
                        C34491e2 c34491e26 = messageRequestsHomeFragment.A05;
                        c141436jZ322.A09 = c34491e26 != null ? c34491e26.A1g() : false;
                        C114015Wm c114015Wm2 = new C114015Wm(c141436jZ322);
                        C141436jZ c141436jZ4 = new C141436jZ(C62082rd.A0S(messageRequestsHomeFragment).getString(2132025936));
                        MigColorScheme migColorScheme7 = messageRequestsHomeFragment.A0A;
                        if (migColorScheme7 != null) {
                            c141436jZ4.A06 = migColorScheme7;
                            c141436jZ4.A00 = ((C45761zk) c0m422.get()).A04(EnumC34131dQ.A2o);
                            c141436jZ4.A04 = messageRequestsHomeFragment.A0O;
                            List listA0C = AbstractC061004r.A0C(new AbstractC93944aY[]{c114015Wm2, c114015Wm, new C114015Wm(c141436jZ4)});
                            lithoView = messageRequestsHomeFragment.A03;
                            if (lithoView != null) {
                                C41681s6 c41681s62 = messageRequestsHomeFragment.A02;
                                if (c41681s62 != null) {
                                    c93934aXA05 = C93914aV.A05(c41681s62);
                                    c93934aXA05.A2c(true);
                                    if (size > 0) {
                                        string = C62082rd.A0S(messageRequestsHomeFragment).getString(2132025941, AnonymousClass001.A1Z(size));
                                    } else {
                                        C122635pv c122635pv2 = messageRequestsHomeFragment.A08;
                                        if (c122635pv2 != null) {
                                            string = C62082rd.A0S(messageRequestsHomeFragment).getString(c122635pv2.A00() ? 2132033307 : 2132025945);
                                        }
                                        str = "messengerMessageRequestsExperimentController";
                                    }
                                    C24750yX.A0F(string);
                                    c93934aXA05.A2X(string);
                                    MigColorScheme migColorScheme8 = messageRequestsHomeFragment.A0A;
                                    if (migColorScheme8 != null) {
                                        c93934aXA05.A2T(migColorScheme8);
                                        c93934aXA05.A2Y(listA0C);
                                        c93934aXA05.A2a(false);
                                        c93934aXA05.A2Q();
                                        c93934aXA05.A2V(messageRequestsHomeFragment.A0U);
                                        lithoView.A10(c93934aXA05.A2N());
                                        return;
                                    }
                                }
                                str = "componentContext";
                            }
                            str = "titleBarView";
                        }
                    }
                    str = "colorScheme";
                }
                throw C0RU.createAndThrow();
            }
            str = "fbUserSession";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A07(MessageRequestsHomeFragment messageRequestsHomeFragment, int i) {
        C34491e2 c34491e2 = messageRequestsHomeFragment.A05;
        if (c34491e2 != null) {
            String strA0i = C18P.A0i();
            EN0 en0 = (EN0) C273418w.A0D(messageRequestsHomeFragment.A0K);
            if (messageRequestsHomeFragment.A01 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            en0.A02(messageRequestsHomeFragment.A0C ? C39A.NOTIFICATIONS : C39A.SETTINGS, A01(messageRequestsHomeFragment), strA0i, i, c34491e2.A0F.A00().A00().size(), c34491e2.A1X());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0045  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        boolean z;
        Intent intent;
        FragmentActivity activity = getActivity();
        boolean booleanExtra = false;
        if (activity != null && (intent = activity.getIntent()) != null) {
            booleanExtra = intent.getBooleanExtra("from_notification", false);
        }
        this.A0C = booleanExtra;
        this.A02 = new C41681s6(requireContext());
        C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
        if (c41121qz.A00() && c41121qz.A04()) {
            C272118f.A01(68049);
            z = true;
            if (C34831en.A00()) {
            }
        } else {
            z = false;
        }
        this.A0D = z;
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new FolderNameDrawerFolderKey(EnumC28011By.A0V);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        C65712yJ c65712yJ = (C65712yJ) C273418w.A0D(this.A0H);
        c65712yJ.A01 = false;
        c65712yJ.A01("back_out");
        return false;
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        C24750yX.A0G(c4cp, 0);
        this.A06 = c4cp;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = C18P.A0L(this);
        getChildFragmentManager().A1I(this.A0V, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-717956222);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e040d, viewGroup, false);
        C0DX.A08(131498102, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1943259932);
        super.onDestroyView();
        this.A0E = null;
        C35301fk c35301fk = this.A0F;
        if (c35301fk != null) {
            c35301fk.A01(this.A0Y);
        }
        ViewPager2 viewPager2 = this.A00;
        if (viewPager2 == null) {
            C24750yX.A0O("viewPager");
            throw C0RU.createAndThrow();
        }
        viewPager2.A05.A00.remove(this.A0W);
        A03();
        C0DX.A08(339754777, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-248838106);
        super.onDetach();
        getChildFragmentManager().A1H(this.A0V);
        C0DX.A08(-327992754, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1511269631);
        super.onPause();
        C42261tN c42261tNA02 = A02();
        if (c42261tNA02 != null) {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c42261tNA02.A03(fbUserSession, this.A0X);
        }
        C0DX.A08(27968076, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        int iA02 = C0DX.A02(-216374335);
        super.onResume();
        C42261tN c42261tNA02 = A02();
        if (c42261tNA02 == null) {
            AbstractC272018e.A05(82825);
            if (this.A01 != null) {
                C34433GRo.A01(3, -1);
                C0DX.A08(-502847810, iA02);
                return;
            }
        } else {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                c42261tNA02.A04(fbUserSession, this.A0X);
                AbstractC272018e.A05(82825);
                if (this.A01 != null) {
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("has_qpl_flow_started", this.A0B);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0A = C18P.A0T(requireContext());
        FbUserSession fbUserSession = this.A01;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            this.A07 = (C179688cW) C1C7.A05(fbUserSession, 68377);
            FbUserSession fbUserSession2 = this.A01;
            if (fbUserSession2 != null) {
                this.A08 = (C122635pv) C1C7.A05(fbUserSession2, 83054);
                FbUserSession fbUserSession3 = this.A01;
                if (fbUserSession3 != null) {
                    this.A09 = (C51325Oqd) C1C7.A05(fbUserSession3, 148322);
                    LithoView lithoView = (LithoView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b0e0e);
                    C24750yX.A0G(lithoView, 0);
                    this.A03 = lithoView;
                    A06(this);
                    ViewPager2 viewPager2 = (ViewPager2) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b0e0f);
                    C24750yX.A0G(viewPager2, 0);
                    this.A00 = viewPager2;
                    viewPager2.A06(new C51327Oqf(this));
                    ViewPager2 viewPager22 = this.A00;
                    if (viewPager22 != null) {
                        viewPager22.A07(this.A0W);
                        ViewPager2 viewPager23 = this.A00;
                        if (viewPager23 != null) {
                            viewPager23.A0B = false;
                            viewPager23.A09.A00();
                            this.A0E = (LithoView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b0e10);
                            A05(this);
                            FbUserSession fbUserSession4 = this.A01;
                            if (fbUserSession4 != null) {
                                C35301fk c35301fk = (C35301fk) C1C7.A05(fbUserSession4, 68397);
                                this.A0F = c35301fk;
                                if (c35301fk != null) {
                                    c35301fk.A00(this.A0Y);
                                }
                                if (this.A07 != null) {
                                    if (C18N.A1X(C1CO.A08(), 36320850500404112L)) {
                                        FbUserSession fbUserSession5 = this.A01;
                                        if (fbUserSession5 != null) {
                                            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession5, 65700);
                                            C72063Sr c72063Sr = new MailboxCallback() { // from class: X.3Sr
                                                @Override // com.facebook.msys.mca.MailboxCallback
                                                public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                                                }
                                            };
                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                                            int iA00 = AbstractC62092re.A00(c72063Sr, c1070751eA07, "runTamClientThreadBannerMigrateToMessageRequestExplicitAccept");
                                            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C44875L9p(iA00, 2, mailboxFeature, c1070751eA07), false), iA00);
                                        }
                                    }
                                    A03();
                                    return;
                                }
                                str = "messageRequestsExperimentController";
                            }
                        } else {
                            str = "viewPager";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        String string;
        super.setArguments(bundle);
        if (bundle == null || (string = bundle.getString("message_requests_folder_entry_point")) == null) {
            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        this.A04 = CKX.valueOf(string);
    }
}
