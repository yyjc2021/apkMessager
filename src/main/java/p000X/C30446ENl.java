package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.bmcconsiderationgrowth.plugins.considerationlogger.threadsettings.BusinessMessagingThreadSettingsLogger;
import com.facebook.messaging.data.repository.error.plugins.errordisplay.threadsettingslifecycle.ThreadSettingsErrorDisplay;
import com.facebook.messaging.ignore.IgnoreMessagesDialogFragment;
import com.facebook.messaging.messagepermissions.plugins.logging.MessagePermissionsLifecycleLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.plugins.threadsettingslifecycle.threadsession.TamThreadSessionManager;
import com.facebook.messaging.publicchats.plugins.logging.threadsettingslifecycle.ChannelsThreadSettingsLoggerImplementation;
import com.facebook.messaging.threadsettings2.params.ThreadSettingsParams;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingslifecycle.IgnoreMessagesThreadSettingsLifecycle;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.ENl */
/* loaded from: classes7.dex */
public final class C30446ENl extends EVN implements InterfaceC83863v3, C4AH {
    public static final int A0E = View.generateViewId();
    public static final String __redex_internal_original_name = "ThreadSettingsFragment";
    public int A00;
    public FbUserSession A01;
    public FTJ A02;
    public HPW A03;
    public C32816Fcc A04;
    public AbstractC10740Re A05;
    public C32819Fcg A06;
    public final C0K4 A09 = AnonymousClass016.A01(new C22443Alj(this, 1));
    public final C35101fK A0A = AbstractC35081fI.A00(this, new C30444ENj(this, 4));
    public final C273418w A07 = C273518x.A00(101330);
    public final HO3 A0C = new C35543Gu6(this);
    public final C34546GbJ A0D = new C34546GbJ(this, 6);
    public final C35523Gtm A08 = new C35523Gtm(this);
    public final C35522Gtl A0B = new C35522Gtl(this);

    /* JADX WARN: Removed duplicated region for block: B:100:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C30446ENl c30446ENl) {
        boolean z;
        HO5 c35567GuU;
        C34079G3r c34079G3r;
        C34080G3s c34080G3s;
        C30457EOf c30457EOf;
        C32819Fcg c32819Fcg;
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        LifecycleOwner lifecycleOwner;
        if (c30446ENl.A03 == null || c30446ENl.getContext() == null || c30446ENl.A06 != null) {
            return;
        }
        Context contextRequireContext = c30446ENl.requireContext();
        Context contextRequireContext2 = c30446ENl.requireContext();
        C35101fK c35101fK = c30446ENl.A0A;
        C35522Gtl c35522Gtl = c30446ENl.A0B;
        C0K4 c0k4 = c30446ENl.A09;
        ThreadKey threadKey2 = ((ThreadSettingsParams) c0k4.getValue()).A01;
        FbUserSession fbUserSession2 = c30446ENl.A01;
        if (fbUserSession2 != null) {
            C33678Ftg c33678Ftg = (C33678Ftg) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_lifecycle_ThreadSettingsLifecycleInterfaceSpec", "All", new Object[]{contextRequireContext2, c35101fK, c35522Gtl, threadKey2, fbUserSession2});
            FTJ ftj = new FTJ();
            ftj.A00 = c33678Ftg;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c30446ENl.A02 = ftj;
            ThreadSettingsParams threadSettingsParams = (ThreadSettingsParams) c0k4.getValue();
            FbUserSession fbUserSession3 = c30446ENl.A01;
            if (fbUserSession3 != null) {
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(c30446ENl);
                C112925Rc c112925Rc = new C112925Rc(c30446ENl);
                C35521Gtk c35521Gtk = new C35521Gtk(c30446ENl);
                C35523Gtm c35523Gtm = c30446ENl.A08;
                HO3 ho3 = c30446ENl.A0C;
                AbstractC10740Re abstractC10740Re = c30446ENl.A05;
                C18O.A1O(threadSettingsParams, 1, c35522Gtl);
                AbstractC165637oT.A1O(c35523Gtm, ho3);
                C32819Fcg c32819Fcg2 = new C32819Fcg();
                c32819Fcg2.A08 = threadSettingsParams;
                c32819Fcg2.A00 = contextRequireContext;
                c32819Fcg2.A03 = fbUserSession3;
                c32819Fcg2.A02 = c0x0A0C;
                c32819Fcg2.A04 = c112925Rc;
                c32819Fcg2.A06 = c35522Gtl;
                c32819Fcg2.A05 = c35521Gtk;
                c32819Fcg2.A07 = c35523Gtm;
                c32819Fcg2.A09 = ho3;
                c32819Fcg2.A01 = abstractC10740Re;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c30446ENl.A06 = c32819Fcg2;
                FbUserSession fbUserSession4 = c30446ENl.A01;
                if (fbUserSession4 != null) {
                    FTL ftl = (FTL) C1C7.A02(null, fbUserSession4, 98456);
                    FbUserSession fbUserSession5 = c30446ENl.A01;
                    if (fbUserSession5 != null) {
                        C5Q4 c5q4 = (C5Q4) C1C7.A02(null, fbUserSession5, 68027);
                        C32819Fcg c32819Fcg3 = c30446ENl.A06;
                        if (c32819Fcg3 != null) {
                            FbUserSession fbUserSession6 = ftl.A00;
                            C24750yX.A0G(fbUserSession6, 0);
                            Context context = c32819Fcg3.A00;
                            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
                            C35520Gtj c35520Gtj = new C35520Gtj(c32819Fcg3);
                            C112945Re c112945Re = new C112945Re();
                            C112955Rf c112955Rf = new C112955Rf();
                            C24750yX.A0G(migColorScheme, 1);
                            H6U h6u = new H6U();
                            h6u.A00 = migColorScheme;
                            A02(c112955Rf, h6u, C31784EtK.class);
                            H6T h6t = new H6T();
                            h6t.A00 = migColorScheme;
                            A02(c112955Rf, h6t, C31785EtL.class);
                            H6S h6s = new H6S();
                            h6s.A00 = migColorScheme;
                            A02(c112955Rf, h6s, C31783EtJ.class);
                            ThreadKey threadKey3 = c32819Fcg3.A08.A01;
                            int iA04 = AbstractC93754aD.A04(context, threadKey3, 1);
                            H6W h6w = new H6W();
                            h6w.A00 = context;
                            h6w.A01 = threadKey3;
                            h6w.A02 = migColorScheme;
                            A02(c112955Rf, h6w, C31787EtN.class);
                            FVp fVp = new FVp();
                            fVp.A00 = c32819Fcg3;
                            fVp.A01 = AnonymousClass016.A01(new C22443Alj(fVp, 10));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H6X h6x = new H6X();
                            h6x.A00 = fbUserSession6;
                            h6x.A03 = migColorScheme;
                            h6x.A01 = threadKey3;
                            h6x.A02 = fVp;
                            A02(c112955Rf, h6x, C31788EtO.class);
                            H6V h6v = new H6V();
                            h6v.A00 = fbUserSession6;
                            h6v.A01 = migColorScheme;
                            A02(c112955Rf, h6v, C31782EtI.class);
                            ThreadKey threadKey4 = c32819Fcg3.A08.A01;
                            if (threadKey4.A1L() || threadKey4.A1P() || ThreadKey.A0a(threadKey4)) {
                                z = true;
                                if (!z) {
                                    C0X0 c0x0 = c32819Fcg3.A02;
                                    C24750yX.A0G(c0x0, iA04);
                                    c35567GuU = new C35566GuT(context, c0x0, fbUserSession6, threadKey3, c35520Gtj);
                                } else if (threadKey3.A1F()) {
                                    C0X0 c0x02 = c32819Fcg3.A02;
                                    C24750yX.A0G(c0x02, iA04);
                                    c35567GuU = new C35567GuU(context, c0x02, fbUserSession6, threadKey3, c35520Gtj);
                                } else {
                                    c35567GuU = null;
                                }
                                if (z) {
                                    c34079G3r = null;
                                } else {
                                    C0X0 c0x03 = c32819Fcg3.A02;
                                    C24750yX.A0G(c0x03, iA04);
                                    c34079G3r = new C34079G3r(context, c0x03, fbUserSession6, threadKey3, c35520Gtj);
                                }
                                if (c32819Fcg3.A08.A01.A1F()) {
                                    c34080G3s = null;
                                } else {
                                    C0X0 c0x04 = c32819Fcg3.A02;
                                    C24750yX.A0G(c0x04, iA04);
                                    c34080G3s = new C34080G3s(context, c0x04, fbUserSession6, threadKey3, c35520Gtj);
                                }
                                H6Y h6y = new H6Y();
                                h6y.A00 = fbUserSession6;
                                h6y.A05 = migColorScheme;
                                h6y.A04 = c35567GuU;
                                h6y.A01 = c34079G3r;
                                h6y.A02 = c34080G3s;
                                h6y.A03 = threadKey3;
                                A02(c112955Rf, h6y, C31786EtM.class);
                                c112955Rf.A00 = new C112965Rg();
                                c112945Re.A01 = new C112975Rh(c112955Rf);
                                C2YW c2yw = new C2YW();
                                c2yw.A00(C31787EtN.class, new C22462Am2(new C22371AkX(23, c32819Fcg3, fbUserSession6), 34));
                                c112945Re.A00 = new C2Yf(c2yw);
                                C2YN c2yn = new C2YN(c112945Re);
                                C32832Fcz c32832Fcz = new C32832Fcz();
                                c32832Fcz.A03 = c32819Fcg3;
                                c32832Fcz.A00 = C273518x.A00(67365);
                                c32832Fcz.A02 = C273318u.A00(66265);
                                c32832Fcz.A01 = C273318u.A00(147491);
                                c32832Fcz.A0B = ECH.A19(c32832Fcz, 41);
                                c32832Fcz.A0C = ECH.A19(c32832Fcz, 42);
                                c32832Fcz.A0A = ECH.A19(c32832Fcz, 40);
                                Integer num = C0RG.A0C;
                                c32832Fcz.A09 = AnonymousClass016.A00(num, new C22386Akm(c32832Fcz, 39));
                                c32832Fcz.A0F = ECH.A19(c32832Fcz, 45);
                                c32832Fcz.A0E = ECH.A19(c32832Fcz, 44);
                                c32832Fcz.A05 = ECH.A19(c32832Fcz, 35);
                                c32832Fcz.A06 = ECH.A19(c32832Fcz, 36);
                                c32832Fcz.A04 = ECH.A19(c32832Fcz, 34);
                                c32832Fcz.A0D = ECH.A19(c32832Fcz, 43);
                                c32832Fcz.A0I = ECH.A19(c32832Fcz, 48);
                                c32832Fcz.A07 = ECH.A19(c32832Fcz, 37);
                                c32832Fcz.A0J = ECH.A19(c32832Fcz, 49);
                                c32832Fcz.A08 = ECH.A19(c32832Fcz, 38);
                                c32832Fcz.A0H = ECH.A19(c32832Fcz, 47);
                                c32832Fcz.A0G = AnonymousClass016.A00(num, new C22386Akm(c32832Fcz, 46));
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C32819Fcg c32819Fcg4 = c32832Fcz.A03;
                                C24750yX.A0G(c32819Fcg4, iA04);
                                c30457EOf = new C30457EOf();
                                c30457EOf.A02 = fbUserSession6;
                                c30457EOf.A05 = c32819Fcg4;
                                c30457EOf.A04 = C273318u.A00(67367);
                                c30457EOf.A03 = C273318u.A00(148156);
                                Context context2 = c32819Fcg4.A00;
                                ThreadSettingsParams threadSettingsParams2 = c32819Fcg4.A08;
                                ThreadKey threadKey5 = threadSettingsParams2.A01;
                                ParcelableSecondaryData parcelableSecondaryData = threadSettingsParams2.A02;
                                FbUserSession fbUserSession7 = c32819Fcg4.A03;
                                AbstractC22360AkL.A0x(1, iA04, context2, threadKey5, parcelableSecondaryData);
                                C24750yX.A0G(fbUserSession7, 4);
                                LG8 lg8 = new LG8(C33901cz.A01);
                                lg8.A00 = fbUserSession7;
                                lg8.A01 = AbstractC93734aB.A0W();
                                lg8.A02 = C273318u.A00(148156);
                                C47702Mmm c47702Mmm = (C47702Mmm) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_secondarydata_ThreadSettingsSecondaryDataInterfaceSpec", "All", new Object[]{context2, threadKey5, new C34131G8i(lg8), parcelableSecondaryData, fbUserSession7});
                                MWS mws = new MWS();
                                mws.A00 = c47702Mmm;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lg8.A04 = mws;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c30457EOf.A06 = lg8;
                                c30457EOf.A08 = true;
                                c30457EOf.A07 = AnonymousClass016.A00(C0RG.A01, new C22443Alj(c30457EOf, 0));
                                C273418w.A0G(((C33752Fv1) AbstractC29061Hl.A06(fbUserSession7, 101333)).A00);
                                C23112AxO c23112AxO = new C23112AxO(context2, fbUserSession6, threadKey5, C0RG.A00);
                                c30457EOf.A01 = c23112AxO;
                                ECG.A1D(c23112AxO, c30457EOf, new ED7(9, fbUserSession6, c30457EOf), 28);
                                ECG.A1D(c30457EOf.A06, c30457EOf, new ED7(8, fbUserSession6, c30457EOf), 28);
                                C273418w c273418wA00 = C273518x.A00(100097);
                                c32819Fcg = c30457EOf.A05;
                                threadKey = c32819Fcg.A08.A01;
                                if (!threadKey.A15() || ((C41201r9) C273418w.A0D(c273418wA00)).A07(threadKey)) {
                                    FbUserSession fbUserSession8 = c32819Fcg.A03;
                                    LiveData liveDataA00 = (C18N.A1X(C1CO.A08(), 2342169499006229629L) || !C18P.A1Z(c30457EOf.A07)) ? C5Rs.A00(new C22371AkX(24, AbstractC29061Hl.A06(fbUserSession8, 66234), threadKey), HL3.A00) : FlowLiveDataConversions.asLiveData(new C07400Ar(new C22556Anb(C27233Cr7.A00(EnumC28011By.A0M, threadKey, (C27233Cr7) C273418w.A0D(((C32676FVo) AbstractC29061Hl.A06(fbUserSession8, 101329)).A01)), (InterfaceC09350Kg) null, 26, 42)), C0AR.A00, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                                    c30457EOf.A00 = liveDataA00;
                                    ECG.A1D(liveDataA00, c30457EOf, new ED7(7, fbUserSession6, c30457EOf), 28);
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C30448ENn c30448ENn = new C30448ENn();
                                c30448ENn.A00 = c30457EOf;
                                c30448ENn.A01 = new C34570Gbh(c30448ENn, 13);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C112315Ny c112315Ny = new C112315Ny(new H6E(fbUserSession6, c32832Fcz), C112305Nx.A00, c30448ENn, C1E5.A01);
                                C32675FVn c32675FVn = new C32675FVn();
                                c32675FVn.A01 = c2yn;
                                c32675FVn.A00 = c112315Ny;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AbstractC272018e.A05(148037);
                                fbUserSession = c30446ENl.A01;
                                if (fbUserSession != null) {
                                    C32819Fcg c32819Fcg5 = c30446ENl.A06;
                                    if (c32819Fcg5 != null) {
                                        Context context3 = c32819Fcg5.A00;
                                        HO3 ho32 = c32819Fcg5.A09;
                                        Object objA01 = c35101fK;
                                        C24750yX.A0G(context3, iA04);
                                        C24750yX.A0G(ho32, 4);
                                        C32816Fcc c32816Fcc = new C32816Fcc();
                                        c32816Fcc.A02 = fbUserSession;
                                        c32816Fcc.A00 = context3;
                                        c32816Fcc.A06 = c32675FVn;
                                        c32816Fcc.A07 = ho32;
                                        c32816Fcc.A01 = c35101fK;
                                        c32816Fcc.A04 = C273318u.A01(context3, 16995);
                                        c32816Fcc.A03 = C273318u.A01(context3, 66203);
                                        LithoView lithoView = new LithoView(context3, (AttributeSet) null);
                                        if (c35101fK == null) {
                                            objA01 = AbstractC460220k.A01(AbstractC93734aB.A0B(lithoView));
                                        }
                                        if ((objA01 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) objA01) != null) {
                                            AnonymousClass209 anonymousClass209 = new AnonymousClass209(lithoView.A0A);
                                            anonymousClass209.A05 = new C1071551n(lifecycleOwner);
                                            anonymousClass209.A02 = lifecycleOwner;
                                            lithoView.A12(anonymousClass209.A00());
                                        }
                                        c32816Fcc.A05 = lithoView;
                                        c32816Fcc.A08 = GwU.A00(c32816Fcc, 29);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c30446ENl.A04 = c32816Fcc;
                                        InterfaceC163977lN interfaceC163977lN = c32675FVn.A00;
                                        H6F h6f = new H6F(c30446ENl, iA04);
                                        C24750yX.A0G(interfaceC163977lN, 0);
                                        C24750yX.A0G(c35101fK, 1);
                                        C30447ENm c30447ENm = new C30447ENm();
                                        c30447ENm.A01 = interfaceC163977lN;
                                        c30447ENm.A00 = h6f;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c35101fK.getLifecycle().addObserver(c30447ENm);
                                        if (c30446ENl.A01 != null) {
                                            c5q4.A09();
                                            C273418w.A0G(c30446ENl.A07);
                                            c30446ENl.getLifecycle().addObserver(ELU.A00);
                                            return;
                                        }
                                    }
                                }
                                C24750yX.A0O("fbUserSession");
                            } else {
                                z = false;
                                if (ThreadKey.A0V(threadKey4)) {
                                }
                                if (!z) {
                                }
                                if (z) {
                                }
                                if (c32819Fcg3.A08.A01.A1F()) {
                                }
                                H6Y h6y2 = new H6Y();
                                h6y2.A00 = fbUserSession6;
                                h6y2.A05 = migColorScheme;
                                h6y2.A04 = c35567GuU;
                                h6y2.A01 = c34079G3r;
                                h6y2.A02 = c34080G3s;
                                h6y2.A03 = threadKey3;
                                A02(c112955Rf, h6y2, C31786EtM.class);
                                c112955Rf.A00 = new C112965Rg();
                                c112945Re.A01 = new C112975Rh(c112955Rf);
                                C2YW c2yw2 = new C2YW();
                                c2yw2.A00(C31787EtN.class, new C22462Am2(new C22371AkX(23, c32819Fcg3, fbUserSession6), 34));
                                c112945Re.A00 = new C2Yf(c2yw2);
                                C2YN c2yn2 = new C2YN(c112945Re);
                                C32832Fcz c32832Fcz2 = new C32832Fcz();
                                c32832Fcz2.A03 = c32819Fcg3;
                                c32832Fcz2.A00 = C273518x.A00(67365);
                                c32832Fcz2.A02 = C273318u.A00(66265);
                                c32832Fcz2.A01 = C273318u.A00(147491);
                                c32832Fcz2.A0B = ECH.A19(c32832Fcz2, 41);
                                c32832Fcz2.A0C = ECH.A19(c32832Fcz2, 42);
                                c32832Fcz2.A0A = ECH.A19(c32832Fcz2, 40);
                                Integer num2 = C0RG.A0C;
                                c32832Fcz2.A09 = AnonymousClass016.A00(num2, new C22386Akm(c32832Fcz2, 39));
                                c32832Fcz2.A0F = ECH.A19(c32832Fcz2, 45);
                                c32832Fcz2.A0E = ECH.A19(c32832Fcz2, 44);
                                c32832Fcz2.A05 = ECH.A19(c32832Fcz2, 35);
                                c32832Fcz2.A06 = ECH.A19(c32832Fcz2, 36);
                                c32832Fcz2.A04 = ECH.A19(c32832Fcz2, 34);
                                c32832Fcz2.A0D = ECH.A19(c32832Fcz2, 43);
                                c32832Fcz2.A0I = ECH.A19(c32832Fcz2, 48);
                                c32832Fcz2.A07 = ECH.A19(c32832Fcz2, 37);
                                c32832Fcz2.A0J = ECH.A19(c32832Fcz2, 49);
                                c32832Fcz2.A08 = ECH.A19(c32832Fcz2, 38);
                                c32832Fcz2.A0H = ECH.A19(c32832Fcz2, 47);
                                c32832Fcz2.A0G = AnonymousClass016.A00(num2, new C22386Akm(c32832Fcz2, 46));
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C32819Fcg c32819Fcg42 = c32832Fcz2.A03;
                                C24750yX.A0G(c32819Fcg42, iA04);
                                c30457EOf = new C30457EOf();
                                c30457EOf.A02 = fbUserSession6;
                                c30457EOf.A05 = c32819Fcg42;
                                c30457EOf.A04 = C273318u.A00(67367);
                                c30457EOf.A03 = C273318u.A00(148156);
                                Context context22 = c32819Fcg42.A00;
                                ThreadSettingsParams threadSettingsParams22 = c32819Fcg42.A08;
                                ThreadKey threadKey52 = threadSettingsParams22.A01;
                                ParcelableSecondaryData parcelableSecondaryData2 = threadSettingsParams22.A02;
                                FbUserSession fbUserSession72 = c32819Fcg42.A03;
                                AbstractC22360AkL.A0x(1, iA04, context22, threadKey52, parcelableSecondaryData2);
                                C24750yX.A0G(fbUserSession72, 4);
                                LG8 lg82 = new LG8(C33901cz.A01);
                                lg82.A00 = fbUserSession72;
                                lg82.A01 = AbstractC93734aB.A0W();
                                lg82.A02 = C273318u.A00(148156);
                                C47702Mmm c47702Mmm2 = (C47702Mmm) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_secondarydata_ThreadSettingsSecondaryDataInterfaceSpec", "All", new Object[]{context22, threadKey52, new C34131G8i(lg82), parcelableSecondaryData2, fbUserSession72});
                                MWS mws2 = new MWS();
                                mws2.A00 = c47702Mmm2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lg82.A04 = mws2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c30457EOf.A06 = lg82;
                                c30457EOf.A08 = true;
                                c30457EOf.A07 = AnonymousClass016.A00(C0RG.A01, new C22443Alj(c30457EOf, 0));
                                C273418w.A0G(((C33752Fv1) AbstractC29061Hl.A06(fbUserSession72, 101333)).A00);
                                C23112AxO c23112AxO2 = new C23112AxO(context22, fbUserSession6, threadKey52, C0RG.A00);
                                c30457EOf.A01 = c23112AxO2;
                                ECG.A1D(c23112AxO2, c30457EOf, new ED7(9, fbUserSession6, c30457EOf), 28);
                                ECG.A1D(c30457EOf.A06, c30457EOf, new ED7(8, fbUserSession6, c30457EOf), 28);
                                C273418w c273418wA002 = C273518x.A00(100097);
                                c32819Fcg = c30457EOf.A05;
                                threadKey = c32819Fcg.A08.A01;
                                if (!threadKey.A15()) {
                                    FbUserSession fbUserSession82 = c32819Fcg.A03;
                                    if (C18N.A1X(C1CO.A08(), 2342169499006229629L)) {
                                        c30457EOf.A00 = liveDataA00;
                                        ECG.A1D(liveDataA00, c30457EOf, new ED7(7, fbUserSession6, c30457EOf), 28);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        C30448ENn c30448ENn2 = new C30448ENn();
                                        c30448ENn2.A00 = c30457EOf;
                                        c30448ENn2.A01 = new C34570Gbh(c30448ENn2, 13);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        C112315Ny c112315Ny2 = new C112315Ny(new H6E(fbUserSession6, c32832Fcz2), C112305Nx.A00, c30448ENn2, C1E5.A01);
                                        C32675FVn c32675FVn2 = new C32675FVn();
                                        c32675FVn2.A01 = c2yn2;
                                        c32675FVn2.A00 = c112315Ny2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        AbstractC272018e.A05(148037);
                                        fbUserSession = c30446ENl.A01;
                                        if (fbUserSession != null) {
                                        }
                                        C24750yX.A0O("fbUserSession");
                                    }
                                }
                            }
                        }
                        C24750yX.A0O("threadSettingsContext");
                    } else {
                        C24750yX.A0O("fbUserSession");
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    public static void A02(C112955Rf c112955Rf, C2YB c2yb, Class cls) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c112955Rf.A00(c2yb, cls, new C2YB[0]);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        if (bundle != null) {
            this.A00 = bundle.getInt("secondary_fragment_num", 0);
        }
        getChildFragmentManager().A1J(this.A0D);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        C0K4 c0k4 = this.A09;
        return ((ThreadSettingsParams) c0k4.getValue()).A01.A17() ? "community_messenger_thread_settings" : ((ThreadSettingsParams) c0k4.getValue()).A01.A1K() ? "community_settings" : "messenger_thread_settings";
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0035  */
    @Override // p000X.C4AH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        C0X0 childFragmentManager;
        if (getChildFragmentManager().A0T() <= 0) {
            return false;
        }
        if (getChildFragmentManager().A0T() == 1) {
            C0K4 c0k4 = this.A09;
            if (((ThreadSettingsParams) c0k4.getValue()).A05 && ((ThreadSettingsParams) c0k4.getValue()).A00 != 0) {
                childFragmentManager = getParentFragmentManager();
            } else {
                if (getChildFragmentManager().A1S()) {
                    return true;
                }
                childFragmentManager = getChildFragmentManager();
            }
        }
        childFragmentManager.A0v();
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = C18P.A0L(this);
        A01(this);
        if (A1W()) {
            this.A05 = C18O.A0M().A08(new C34529Gb1(this, 1), this, new C069708t());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00ac A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #4 {all -> 0x00df, blocks: (B:84:0x004e, B:86:0x0053, B:95:0x0083, B:106:0x00a3, B:103:0x0097, B:122:0x00d7, B:123:0x00da, B:107:0x00a6, B:109:0x00ac, B:115:0x00c5, B:119:0x00cc, B:87:0x0062, B:89:0x0066, B:91:0x006c, B:94:0x0077, B:96:0x0086, B:98:0x008d, B:97:0x008b, B:92:0x0071, B:100:0x0091, B:101:0x0095, B:110:0x00b4, B:112:0x00ba, B:114:0x00be, B:117:0x00ca), top: B:135:0x004e, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x003d  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachFragment(Fragment fragment) {
        FTJ ftj;
        long j;
        int i;
        IgnoreMessagesDialogFragment ignoreMessagesDialogFragment;
        Object obj;
        Boolean boolBZU;
        String str;
        C56481S9t c56481S9t;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (!(fragment instanceof C56481S9t) || (c56481S9t = (C56481S9t) fragment) == null) {
            ftj = this.A02;
            if (ftj == null) {
                G67 g67 = ftj.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = g67.A0B;
                c1ye.A05("messaging.threadsettings.lifecycle.ThreadSettingsLifecycleInterfaceSpec", "onAttachFragment");
                try {
                    if (g67.A0N != null) {
                        if (g67.A0N != C1Y5.A03) {
                        }
                        return;
                    }
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = g67.A0B;
                    String strA00 = AbstractC165597oP.A00(5);
                    c1ye2.A02("messaging.wellbeing.selfremediation.ignore.core.threadsettingslifecycle.IgnoreMessagesThreadSettingsLifecycle");
                    try {
                        try {
                            C4H2 c4h2 = g67.A03;
                            if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1X(c1ye2, atomicIntegerA15) : boolBZU.booleanValue()) {
                                HPU hpu = g67.A0D;
                                C24750yX.A0G(hpu, 1);
                                IgnoreMessagesThreadSettingsLifecycle ignoreMessagesThreadSettingsLifecycle = new IgnoreMessagesThreadSettingsLifecycle();
                                ignoreMessagesThreadSettingsLifecycle.A00 = hpu;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                g67.A0F = ignoreMessagesThreadSettingsLifecycle;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            g67.A0N = obj;
                            C18P.A17(c1ye2);
                            if (g67.A0N != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.threadsettingslifecycle.IgnoreMessagesThreadSettingsLifecycle", "onAttachFragment");
                                try {
                                    try {
                                        IgnoreMessagesThreadSettingsLifecycle ignoreMessagesThreadSettingsLifecycle2 = g67.A0F;
                                        if ((fragment instanceof IgnoreMessagesDialogFragment) && (ignoreMessagesDialogFragment = (IgnoreMessagesDialogFragment) fragment) != null) {
                                            ignoreMessagesDialogFragment.A01 = new C35152GlR(ignoreMessagesThreadSettingsLifecycle2);
                                        }
                                        C18P.A18(c1ye);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            }
                            return;
                        } catch (Exception e2) {
                            g67.A0N = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                    }
                    C0CT.A00(j, i);
                    throw th;
                } finally {
                    c1ye.A00();
                }
            }
            str = "lifecycleInterface";
        } else {
            C32819Fcg c32819Fcg = this.A06;
            str = "threadSettingsContext";
            if (c32819Fcg != null) {
                InterfaceC30126E9m interfaceC30126E9m = c32819Fcg.A05;
                HPU hpu2 = c32819Fcg.A06;
                C35542Gu5 c35542Gu5 = new C35542Gu5(this);
                C35523Gtm c35523Gtm = this.A08;
                C24750yX.A0G(interfaceC30126E9m, 0);
                C18P.A1J(hpu2, c35523Gtm);
                c56481S9t.A00 = interfaceC30126E9m;
                c56481S9t.A01 = hpu2;
                c56481S9t.A03 = c35542Gu5;
                c56481S9t.A02 = c35523Gtm;
                ftj = this.A02;
                if (ftj == null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-844314919);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        frameLayout.setId(A0E);
        frameLayout.setClickable(true);
        C32816Fcc c32816Fcc = this.A04;
        if (c32816Fcc == null) {
            C24750yX.A0O("renderer");
            throw C0RU.createAndThrow();
        }
        frameLayout.addView(c32816Fcc.A05);
        C18P.A11(frameLayout, AbstractC93754aD.A0Y(contextRequireContext));
        C0DX.A08(-873289021, iA02);
        return frameLayout;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putInt("secondary_fragment_num", this.A00);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:272:0x00d8 A[Catch: all -> 0x03b2, TRY_LEAVE, TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x00fc A[Catch: all -> 0x03b2, TRY_LEAVE, TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x018f A[Catch: all -> 0x03b2, PHI: r1
      0x018f: PHI (r1v2 java.lang.String) = (r1v51 java.lang.String), (r1v52 java.lang.String) binds: [B:276:0x00fa, B:314:0x018c] A[DONT_GENERATE, DONT_INLINE], TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0193 A[Catch: all -> 0x03b2, TRY_LEAVE, TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x01c2 A[Catch: all -> 0x03b2, TRY_LEAVE, TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x02a9 A[Catch: all -> 0x03b2, TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x02ad A[Catch: all -> 0x03b2, TRY_LEAVE, TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x02d6 A[Catch: all -> 0x03b2, TRY_LEAVE, TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0355 A[Catch: all -> 0x03b2, TRY_LEAVE, TryCatch #9 {all -> 0x03b2, blocks: (B:232:0x002a, B:234:0x002f, B:269:0x00cf, B:266:0x00c5, B:413:0x038a, B:414:0x038d, B:270:0x00d2, B:272:0x00d8, B:274:0x00f5, B:410:0x037f, B:275:0x00f8, B:277:0x00fc, B:314:0x018c, B:311:0x0182, B:315:0x018f, B:317:0x0193, B:319:0x01b9, B:320:0x01bc, B:322:0x01c2, B:327:0x01f6, B:328:0x01f9, B:330:0x01fd, B:369:0x02a6, B:366:0x029c, B:370:0x02a9, B:372:0x02ad, B:374:0x02cf, B:375:0x02d2, B:377:0x02d6, B:401:0x034e, B:398:0x0342, B:402:0x0351, B:404:0x0355, B:406:0x0378, B:378:0x02e6, B:380:0x02ea, B:382:0x02f0, B:392:0x030d, B:393:0x033a, B:383:0x02f5, B:385:0x02fb, B:387:0x02ff, B:388:0x0304, B:395:0x033e, B:396:0x0340, B:278:0x0108, B:280:0x010c, B:282:0x0112, B:298:0x014a, B:300:0x0155, B:301:0x0173, B:283:0x0117, B:285:0x011d, B:287:0x0121, B:288:0x0126, B:294:0x013f, B:291:0x012c, B:293:0x013c, B:305:0x0179, B:306:0x017c, B:308:0x017e, B:309:0x0180, B:235:0x003b, B:237:0x003f, B:239:0x0045, B:255:0x0091, B:256:0x00b4, B:254:0x008e, B:240:0x004a, B:242:0x0050, B:244:0x0054, B:245:0x0059, B:251:0x0085, B:248:0x005f, B:250:0x0082, B:260:0x00ba, B:261:0x00bd, B:263:0x00bf, B:264:0x00c3, B:331:0x0209, B:333:0x020d, B:335:0x0213, B:351:0x024b, B:353:0x0256, B:355:0x025c, B:356:0x028d, B:336:0x0218, B:338:0x021e, B:340:0x0222, B:341:0x0227, B:347:0x0240, B:344:0x022d, B:346:0x023d, B:360:0x0293, B:361:0x0296, B:363:0x0298, B:364:0x029a, B:273:0x00e0, B:408:0x037d, B:318:0x019b, B:323:0x01ca, B:325:0x01e5, B:326:0x01e8, B:373:0x02b5, B:405:0x035d), top: B:435:0x002a, inners: #1, #2, #3, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x01fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:448:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v20, types: [X.8kV] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v27, types: [com.facebook.messaging.msys.thread.plugins.threadsettingslifecycle.threadsession.TamThreadSessionManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v29, types: [X.1k8] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v35, types: [int] */
    /* JADX WARN: Type inference failed for: r1v38, types: [com.facebook.messaging.data.repository.error.plugins.errordisplay.threadsettingslifecycle.ThreadSettingsErrorDisplay, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v53 */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        Object obj;
        Object obj2;
        long j;
        boolean zBooleanValue;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        boolean zA00;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        boolean zBooleanValue2;
        Boolean bool3;
        String str;
        Object obj5;
        String str2;
        Boolean boolBZU3;
        boolean zA0F;
        int i;
        boolean zBooleanValue3;
        Boolean bool4;
        String str3;
        Object obj6;
        String str4;
        Boolean boolBZU4;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FTJ ftj = this.A02;
        if (ftj == null) {
            C24750yX.A0O("lifecycleInterface");
            throw C0RU.createAndThrow();
        }
        G67 g67 = ftj.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = g67.A0B;
        c1ye.A05("messaging.threadsettings.lifecycle.ThreadSettingsLifecycleInterfaceSpec", "onViewCreated");
        try {
            if (g67.A0G == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = g67.A0B;
                c1ye2.A02("messaging.data.repository.error.errordisplay.threadsettingslifecycle.ThreadSettingsErrorDisplay");
                try {
                    try {
                        C4H2 c4h2 = g67.A03;
                        if (c4h2 == null || (boolBZU4 = c4h2.BZU("com.facebook.messaging.data.repository.error.plugins.errordisplay.ErrorDisplayKillSwitch")) == null) {
                            int i2 = C1Y5.A00;
                            ?? r1 = FRJ.A00;
                            if (r1 != i2 || (bool4 = FRJ.A01) == null) {
                                if (FRJ.A01 == null || r1 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2.A03("messaging.data.repository.error.errordisplay.ErrorDisplayKillSwitch");
                                    try {
                                        try {
                                            C272118f.A01(67387);
                                            FRJ.A01 = C18P.A0b(C1CO.A0B(C1BN.A02(), 0), 2342159148134705733L);
                                            FRJ.A00 = i2;
                                        } finally {
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                zBooleanValue3 = FRJ.A01.booleanValue();
                                str3 = r1;
                            } else {
                                zBooleanValue3 = bool4.booleanValue();
                                str3 = r1;
                            }
                        } else {
                            zBooleanValue3 = boolBZU4.booleanValue();
                            str3 = "com.facebook.messaging.data.repository.error.plugins.errordisplay.ErrorDisplayKillSwitch";
                        }
                        if (zBooleanValue3) {
                            FbUserSession fbUserSession = g67.A02;
                            Context context = g67.A00;
                            LifecycleOwner lifecycleOwner = g67.A01;
                            AbstractC93764aE.A0j(1, fbUserSession, context, lifecycleOwner);
                            ?? threadSettingsErrorDisplay = new ThreadSettingsErrorDisplay();
                            threadSettingsErrorDisplay.A02 = fbUserSession;
                            threadSettingsErrorDisplay.A00 = context;
                            threadSettingsErrorDisplay.A01 = lifecycleOwner;
                            threadSettingsErrorDisplay.A03 = C273318u.A00(67379);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            g67.A05 = threadSettingsErrorDisplay;
                            obj6 = C1Y5.A02;
                            str4 = threadSettingsErrorDisplay;
                        } else {
                            obj6 = C1Y5.A03;
                            str4 = str3;
                        }
                        g67.A0G = obj6;
                        C18P.A17(c1ye2);
                        obj = g67.A0G;
                        obj2 = C1Y5.A03;
                        String str5 = str4;
                        if (obj != obj2) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.data.repository.error.errordisplay.threadsettingslifecycle.ThreadSettingsErrorDisplay", "onViewCreated");
                            try {
                                try {
                                    ThreadSettingsErrorDisplay threadSettingsErrorDisplay2 = g67.A05;
                                    C273418w.A0G(threadSettingsErrorDisplay2.A03);
                                    ?? c37741k8 = new C37741k8(threadSettingsErrorDisplay2.A02, threadSettingsErrorDisplay2.A00);
                                    c37741k8.A00(threadSettingsErrorDisplay2.A01);
                                    C18P.A18(c1ye);
                                    str5 = c37741k8;
                                } catch (Throwable th) {
                                    th = th;
                                    if (!zA0F) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        }
                        String str6 = str5;
                        if (g67.A0K != null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye3 = g67.A0B;
                            c1ye3.A02("messaging.msys.thread.threadsettingslifecycle.threadsession.TamThreadSessionManager");
                            try {
                                try {
                                    C4H2 c4h22 = g67.A03;
                                    if (c4h22 == null || (boolBZU3 = c4h22.BZU("com.facebook.messaging.msys.thread.plugins.threadsettingslifecycle.MsysThreadThreadsettingslifecycleKillSwitch")) == null) {
                                        int i3 = C1Y5.A00;
                                        ?? r12 = FRZ.A00;
                                        if (r12 != i3 || (bool3 = FRZ.A01) == null) {
                                            if (FRZ.A01 == null || r12 != i3) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye3.A03("messaging.msys.thread.threadsettingslifecycle.MsysThreadThreadsettingslifecycleKillSwitch");
                                                try {
                                                    try {
                                                        FRZ.A01 = true;
                                                        FRZ.A00 = i3;
                                                    } finally {
                                                    }
                                                } catch (Exception e3) {
                                                    throw e3;
                                                }
                                            }
                                            zBooleanValue2 = FRZ.A01.booleanValue();
                                            str = r12;
                                        } else {
                                            zBooleanValue2 = bool3.booleanValue();
                                            str = r12;
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU3.booleanValue();
                                        str = "com.facebook.messaging.msys.thread.plugins.threadsettingslifecycle.MsysThreadThreadsettingslifecycleKillSwitch";
                                    }
                                    if (zBooleanValue2) {
                                        ThreadKey threadKey = g67.A08;
                                        C24750yX.A0G(threadKey, 0);
                                        if (threadKey.A15()) {
                                            Context context2 = g67.A00;
                                            FbUserSession fbUserSession2 = g67.A02;
                                            C18O.A1L(context2, 1, fbUserSession2);
                                            ?? tamThreadSessionManager = new TamThreadSessionManager();
                                            tamThreadSessionManager.A00 = context2;
                                            tamThreadSessionManager.A03 = threadKey;
                                            tamThreadSessionManager.A01 = fbUserSession2;
                                            tamThreadSessionManager.A02 = AbstractC22354AkF.A0J();
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            g67.A0A = tamThreadSessionManager;
                                            obj5 = C1Y5.A02;
                                            str2 = tamThreadSessionManager;
                                        } else {
                                            obj5 = obj2;
                                            str2 = str;
                                        }
                                        g67.A0K = obj5;
                                        C18P.A17(c1ye3);
                                        str6 = str2;
                                        ?? r13 = str6;
                                        if (g67.A0K != obj2) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.msys.thread.threadsettingslifecycle.threadsession.TamThreadSessionManager", "onViewCreated");
                                            TamThreadSessionManager tamThreadSessionManager2 = g67.A0A;
                                            r13 = 65700;
                                            C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A06(tamThreadSessionManager2.A01, 65700);
                                            c37781kC.A0O(EDK.A01(c37781kC, tamThreadSessionManager2, 51), C18P.A0i(), tamThreadSessionManager2.A03.A01);
                                            C18P.A18(c1ye);
                                        }
                                        C1YE c1ye4 = r13;
                                        if (G67.A00(g67)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.business.bmcconsiderationgrowth.considerationlogger.threadsettings.BusinessMessagingThreadSettingsLogger", "onViewCreated");
                                            BusinessMessagingThreadSettingsLogger businessMessagingThreadSettingsLogger = g67.A04;
                                            C113065Rv c113065Rv = (C113065Rv) C273418w.A0D(businessMessagingThreadSettingsLogger.A02);
                                            FbUserSession fbUserSession3 = businessMessagingThreadSettingsLogger.A01;
                                            C29673DwS c29673DwS = new C29673DwS(c113065Rv, 10);
                                            if (c113065Rv.A00 != 0) {
                                                c29673DwS.invoke();
                                            }
                                            ?? r14 = (C183598kV) AbstractC29061Hl.A06(fbUserSession3, 67361);
                                            C183598kV.A01(r14, HJF.A00);
                                            C18P.A18(c1ye);
                                            c1ye4 = r14;
                                        }
                                        if (g67.A0L != null) {
                                            try {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye4 = g67.A0B;
                                                c1ye4.A02("messaging.publicchats.logging.threadsettingslifecycle.ChannelsThreadSettingsLoggerImplementation");
                                                try {
                                                    C4H2 c4h23 = g67.A03;
                                                    if (c4h23 == null || (boolBZU = c4h23.BZU("com.facebook.messaging.publicchats.plugins.logging.PublicchatsLoggingKillSwitch")) == null) {
                                                        int i4 = C1Y5.A00;
                                                        int i5 = AbstractC32618FRq.A00;
                                                        if (i5 != i4 || (bool = AbstractC32618FRq.A01) == null) {
                                                            if (AbstractC32618FRq.A01 == null || i5 != i4) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye4.A03("messaging.publicchats.logging.PublicchatsLoggingKillSwitch");
                                                                try {
                                                                    try {
                                                                        AbstractC32618FRq.A01 = true;
                                                                        AbstractC32618FRq.A00 = i4;
                                                                    } finally {
                                                                    }
                                                                } catch (Exception e4) {
                                                                    throw e4;
                                                                }
                                                            }
                                                            zBooleanValue = AbstractC32618FRq.A01.booleanValue();
                                                        } else {
                                                            zBooleanValue = bool.booleanValue();
                                                        }
                                                    } else {
                                                        zBooleanValue = boolBZU.booleanValue();
                                                    }
                                                    if (zBooleanValue) {
                                                        ThreadKey threadKey2 = g67.A08;
                                                        C24750yX.A0G(threadKey2, 0);
                                                        if (threadKey2.A1L() || threadKey2.A18()) {
                                                            Context context3 = g67.A00;
                                                            FbUserSession fbUserSession4 = g67.A02;
                                                            C18O.A1L(context3, 1, fbUserSession4);
                                                            ChannelsThreadSettingsLoggerImplementation channelsThreadSettingsLoggerImplementation = new ChannelsThreadSettingsLoggerImplementation();
                                                            channelsThreadSettingsLoggerImplementation.A00 = context3;
                                                            channelsThreadSettingsLoggerImplementation.A05 = threadKey2;
                                                            channelsThreadSettingsLoggerImplementation.A01 = fbUserSession4;
                                                            channelsThreadSettingsLoggerImplementation.A04 = C273518x.A00(65894);
                                                            channelsThreadSettingsLoggerImplementation.A03 = C273518x.A00(100340);
                                                            channelsThreadSettingsLoggerImplementation.A02 = AbstractC22354AkF.A0I();
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            g67.A0C = channelsThreadSettingsLoggerImplementation;
                                                            obj3 = C1Y5.A02;
                                                        } else {
                                                            obj3 = obj2;
                                                        }
                                                        g67.A0L = obj3;
                                                        C18P.A17(c1ye4);
                                                        if (g67.A0L != obj2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.publicchats.logging.threadsettingslifecycle.ChannelsThreadSettingsLoggerImplementation", "onViewCreated");
                                                            ChannelsThreadSettingsLoggerImplementation channelsThreadSettingsLoggerImplementation2 = g67.A0C;
                                                            LiveData liveDataAU7 = ((E9N) C273418w.A0D(channelsThreadSettingsLoggerImplementation2.A04)).AU7(channelsThreadSettingsLoggerImplementation2.A05);
                                                            liveDataAU7.observeForever(new C34559GbW(liveDataAU7, channelsThreadSettingsLoggerImplementation2, 11));
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (g67.A0I == null) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            C1YE c1ye5 = g67.A0B;
                                                            String strA00 = AbstractC165597oP.A00(170);
                                                            c1ye5.A02("messaging.messagepermissions.logging.MessagePermissionsLifecycleLogger");
                                                            try {
                                                                try {
                                                                    C4H2 c4h24 = g67.A03;
                                                                    if (c4h24 == null || (boolBZU2 = c4h24.BZU(strA00)) == null) {
                                                                        int i6 = C1Y5.A00;
                                                                        zA00 = (AbstractC33590Fs8.A00 != i6 || (bool2 = AbstractC33590Fs8.A01) == null) ? AbstractC33590Fs8.A00(c1ye5, atomicIntegerA15, i6) : bool2.booleanValue();
                                                                    } else {
                                                                        zA00 = boolBZU2.booleanValue();
                                                                    }
                                                                    if (zA00) {
                                                                        FbUserSession fbUserSession5 = g67.A02;
                                                                        Context context4 = g67.A00;
                                                                        ThreadKey threadKey3 = g67.A08;
                                                                        AbstractC93764aE.A0j(1, fbUserSession5, context4, threadKey3);
                                                                        MessagePermissionsLifecycleLogger messagePermissionsLifecycleLogger = new MessagePermissionsLifecycleLogger();
                                                                        messagePermissionsLifecycleLogger.A01 = fbUserSession5;
                                                                        messagePermissionsLifecycleLogger.A00 = context4;
                                                                        messagePermissionsLifecycleLogger.A04 = threadKey3;
                                                                        messagePermissionsLifecycleLogger.A02 = C273318u.A00(69325);
                                                                        messagePermissionsLifecycleLogger.A03 = C273318u.A01(context4, 99300);
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        g67.A07 = messagePermissionsLifecycleLogger;
                                                                        obj4 = C1Y5.A02;
                                                                    } else {
                                                                        obj4 = obj2;
                                                                    }
                                                                    g67.A0I = obj4;
                                                                    C18P.A17(c1ye5);
                                                                } catch (Exception e5) {
                                                                    g67.A0I = obj2;
                                                                    throw e5;
                                                                }
                                                            } finally {
                                                                th = th;
                                                                j = c1ye5.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                }
                                                                i = -1763805368;
                                                                C0CT.A00(j, i);
                                                                throw th;
                                                            }
                                                        }
                                                        if (g67.A0I != obj2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.messagepermissions.logging.MessagePermissionsLifecycleLogger", "onViewCreated");
                                                            MessagePermissionsLifecycleLogger messagePermissionsLifecycleLogger2 = g67.A07;
                                                            C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(messagePermissionsLifecycleLogger2.A03)).A02(messagePermissionsLifecycleLogger2.A04);
                                                            c113085RyA02.A02 = true;
                                                            c113085RyA02.A03(new C28101DLv(messagePermissionsLifecycleLogger2, 5));
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (bundle != null) {
                                                            C0K4 c0k4 = this.A09;
                                                            if (((ThreadSettingsParams) c0k4.getValue()).A00 != 0) {
                                                                this.A08.Cfz(null, null, null, ((ThreadSettingsParams) c0k4.getValue()).A00, -1L, true);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                } catch (Exception e6) {
                                                    g67.A0L = obj2;
                                                    throw e6;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j = c1ye4.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        } else {
                                            if (g67.A0L != obj2) {
                                            }
                                            if (g67.A0I == null) {
                                            }
                                            if (g67.A0I != obj2) {
                                            }
                                            if (bundle != null) {
                                            }
                                        }
                                    }
                                } catch (Exception e7) {
                                    g67.A0K = obj2;
                                    throw e7;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye3.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        } else {
                            ?? r132 = str6;
                            if (g67.A0K != obj2) {
                            }
                            C1YE c1ye42 = r132;
                            if (G67.A00(g67)) {
                            }
                            if (g67.A0L != null) {
                            }
                        }
                    } catch (Exception e8) {
                        g67.A0G = C1Y5.A03;
                        throw e8;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                    C0CT.A00(j, i);
                    throw th;
                }
            } else {
                obj = g67.A0G;
                obj2 = C1Y5.A03;
                String str52 = str4;
                if (obj != obj2) {
                }
                String str62 = str52;
                if (g67.A0K != null) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
