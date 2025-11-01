package com.facebook.messaging.msys.thread.aibot.repository;

import android.app.Application;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.nux.network.MetaAiNuxConsentStatusNetworkHelper;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC07440Ax;
import p000X.AbstractC22351AkC;
import p000X.AbstractC29461Jl;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass189;
import p000X.BTJ;
import p000X.C07370Ao;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Am;
import p000X.C0Es;
import p000X.C0PP;
import p000X.C0RG;
import p000X.C102934rL;
import p000X.C112315Ny;
import p000X.C113505Ud;
import p000X.C187278rV;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1E5;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29004Dku;
import p000X.C29007Dkx;
import p000X.C29049DmB;
import p000X.C29056DmN;
import p000X.C29071Hm;
import p000X.C33331bj;
import p000X.C34781ei;
import p000X.C36563HYq;
import p000X.C43336Kdd;
import p000X.C45401z8;
import p000X.C48c;
import p000X.C5NW;
import p000X.C5NX;
import p000X.C5NY;
import p000X.C5O0;
import p000X.C5X2;
import p000X.CQ1;
import p000X.EnumC25928CKa;
import p000X.EnumC39908Iwr;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MetaAiRepository {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public BTJ A05;
    public ThreadThemeInfo A06;
    public boolean A07;

    public static final C45401z8 A00(MetaAiRepository metaAiRepository) {
        return (C45401z8) C273418w.A0D(metaAiRepository.A02);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Application application, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        MetaAiRepository metaAiRepository;
        if (C29007Dkx.A03(27, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 27);
            }
        }
        Object obj = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C45401z8 c45401z8A00 = A00(this);
            FbUserSession fbUserSession = this.A00;
            C18N.A1I(C45401z8.A02(c45401z8A00), C45401z8.A05(c45401z8A00).A00(C45401z8.A07()), false);
            C45401z8 c45401z8A002 = A00(this);
            C18N.A1I(C45401z8.A02(c45401z8A002), C45401z8.A05(c45401z8A002).A00(C45401z8.A06()), false);
            C45401z8 c45401z8A003 = A00(this);
            C48c c48cA02 = C45401z8.A02(c45401z8A003);
            C29071Hm c29071HmA05 = C45401z8.A05(c45401z8A003);
            C1BN.A09();
            C18N.A1I(c48cA02, c29071HmA05.A00(C18O.A0l(C1CO.A08(), "write_with_ai_nux_consent_accepted", 36885926464128652L)), false);
            A00(this).A0E(fbUserSession);
            C45401z8 c45401z8A004 = A00(this);
            C18N.A1I(C45401z8.A02(c45401z8A004), C45401z8.A05(c45401z8A004).A00(C18M.A00(315)), false);
            C18N.A1I(C45401z8.A02(c45401z8A004), C45401z8.A05(c45401z8A004).A00(C18M.A00(475)), false);
            C45401z8 c45401z8A005 = A00(this);
            C18N.A1I(C45401z8.A02(c45401z8A005), C45401z8.A05(c45401z8A005).A00(AbstractC22351AkC.A00(174)), false);
            C45401z8 c45401z8A006 = A00(this);
            C24750yX.A0G(fbUserSession, 0);
            C18N.A1I(C45401z8.A02(c45401z8A006), C45401z8.A05(c45401z8A006).A00(C18O.A0l(C1CO.A08(), "air131_summon_nux_accepted", 36884002333787649L)), false);
            C45401z8 c45401z8A007 = A00(this);
            C18N.A1I(C45401z8.A02(c45401z8A007), C45401z8.A05(c45401z8A007).A00("meta_ai_voice_nux_accepted"), false);
            C45401z8 c45401z8A008 = A00(this);
            C18N.A1I(C45401z8.A02(c45401z8A008), C45401z8.A05(c45401z8A008).A00(AbstractC22351AkC.A00(635)), false);
            C45401z8 c45401z8A009 = A00(this);
            C18N.A1I(C45401z8.A02(c45401z8A009), C45401z8.A05(c45401z8A009).A00(AbstractC22351AkC.A00(636)), false);
            C45401z8 c45401z8A0010 = A00(this);
            C18N.A1I(C45401z8.A02(c45401z8A0010), C45401z8.A05(c45401z8A0010).A00(AbstractC22351AkC.A00(443)), false);
            C45401z8 c45401z8A0011 = A00(this);
            C18N.A1I(C45401z8.A02(c45401z8A0011), C45401z8.A05(c45401z8A0011).A00("meta_ai_thread_header_nux_accepted"), false);
            C45401z8 c45401z8A0012 = A00(this);
            C48c c48cA022 = C45401z8.A02(c45401z8A0012);
            c48cA022.Cph(C45401z8.A05(c45401z8A0012).A00("meta_ai_nux_admin_text_accepted"));
            c48cA022.commit();
            c29007Dkx.A01 = this;
            c29007Dkx.A02 = application;
            c29007Dkx.A00 = 1;
            if (A05(c29007Dkx, false) == c0ay) {
                return c0ay;
            }
            metaAiRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            application = (Application) c29007Dkx.A02;
            metaAiRepository = (MetaAiRepository) c29007Dkx.A01;
            C0AX.A01(obj);
        }
        metaAiRepository.A06(application);
        return C0Es.A00;
    }

    public final Object A02(Context context, MailboxThreadSourceKey mailboxThreadSourceKey, InterfaceC09350Kg interfaceC09350Kg) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0PP.A01;
        C0PP c0pp = new C0PP(C0AV.A02(interfaceC09350Kg));
        C273418w.A0G(this.A04);
        C24750yX.A0G(context, 0);
        C33331bj c33331bj = C5NW.A01;
        boolean zBWL = C5NX.A00(context).BWL();
        ThreadThemeInfo threadThemeInfo = this.A06;
        if (threadThemeInfo == null || this.A07 != zBWL) {
            this.A07 = zBWL;
            C5NY c5ny = new C5NY(context, this.A00, mailboxThreadSourceKey);
            ThreadKey threadKey = mailboxThreadSourceKey.A00;
            C24750yX.A0G(threadKey, 1);
            C112315Ny c112315Ny = new C112315Ny(c5ny.AXh(threadKey), c5ny.AfB(threadKey), c5ny.Aid(threadKey), C1E5.A01);
            C5O0 c5o0 = new C5O0();
            c5o0.A02 = c112315Ny;
            c5o0.A00 = AbstractC29461Jl.A02();
            C07370Ao c07370AoA00 = C0Am.A00(C0RG.A01, 1, 0);
            c5o0.A04 = c07370AoA00;
            c5o0.A01 = new C187278rV(c5o0, 5);
            c5o0.A03 = AbstractC07440Ax.A01(new AnonymousClass189(new C29056DmN(c5o0, null, 14), new AnonymousClass189((Function2) new C36563HYq(c5o0, null, 17), (InterfaceC17500kW) c07370AoA00, 1), 0));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC42681u7.A02(null, null, new C29049DmB((Object) c5o0, (InterfaceC09350Kg) null, (Object) this, (Object) c0pp, 7), AbstractC93754aD.A10(), 3);
        } else {
            c0pp.resumeWith(threadThemeInfo);
        }
        return c0pp.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(EnumC25928CKa enumC25928CKa, CQ1 cq1, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        C29004Dku c29004Dku;
        MetaAiRepository metaAiRepository;
        BTJ btj;
        if (C29004Dku.A02(21, interfaceC09350Kg)) {
            c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i = c29004Dku.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004Dku = new C29004Dku(this, interfaceC09350Kg, 21);
            }
        }
        Object obj = c29004Dku.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004Dku.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            MetaAiNuxConsentStatusNetworkHelper metaAiNuxConsentStatusNetworkHelper = MetaAiNuxConsentStatusNetworkHelper.A02;
            FbUserSession fbUserSession = this.A00;
            c29004Dku.A01 = this;
            c29004Dku.A00 = 1;
            if (metaAiNuxConsentStatusNetworkHelper.A01(fbUserSession, enumC25928CKa, cq1, c29004Dku, z, z2) == c0ay) {
                return c0ay;
            }
            metaAiRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            metaAiRepository = (MetaAiRepository) c29004Dku.A01;
            C0AX.A01(obj);
        }
        BTJ btj2 = metaAiRepository.A05;
        if (btj2 != null) {
            btj = new BTJ(4, btj2.A01, btj2.A00, true);
        } else {
            btj = null;
        }
        metaAiRepository.A05 = btj;
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x002e, code lost:
    
        if (r1 == null) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C29004Dku c29004Dku;
        BTJ btj;
        MetaAiRepository metaAiRepository;
        if (C29004Dku.A02(20, interfaceC09350Kg)) {
            c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i = c29004Dku.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004Dku = new C29004Dku(this, interfaceC09350Kg, 20);
            }
        }
        Object objA02 = c29004Dku.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004Dku.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            btj = this.A05;
            if (btj == null) {
                if (A00(this).A0J()) {
                    C273418w.A0G(this.A01);
                    FbUserSession fbUserSession = this.A00;
                    C24750yX.A0G(fbUserSession, 0);
                    if (!(C34781ei.A04(fbUserSession) instanceof C5X2) || A00(this).A0I()) {
                        C273418w.A0G(this.A01);
                        FbUserSession fbUserSession2 = this.A00;
                        C24750yX.A0G(fbUserSession2, 0);
                        if (!(C34781ei.A04(fbUserSession2) instanceof C113505Ud)) {
                            C273418w.A0G(this.A01);
                            if (!(C34781ei.A04(fbUserSession2) instanceof C113505Ud)) {
                                return new BTJ(4, null, null, true);
                            }
                        }
                    }
                }
                C273418w.A0G(this.A01);
                FbUserSession fbUserSession3 = this.A00;
                if (!C18N.A1X(C1CO.A0B(fbUserSession3, 0), 36321052372452470L)) {
                    int iA08 = z ? 5 : C18N.A08(C273418w.A09(this.A01), 36602527347972383L);
                    MetaAiNuxConsentStatusNetworkHelper metaAiNuxConsentStatusNetworkHelper = MetaAiNuxConsentStatusNetworkHelper.A02;
                    c29004Dku.A01 = this;
                    c29004Dku.A00 = 1;
                    objA02 = metaAiNuxConsentStatusNetworkHelper.A02(fbUserSession3, c29004Dku, iA08);
                    if (objA02 == c0ay) {
                        return c0ay;
                    }
                    metaAiRepository = this;
                }
                return new BTJ(4, null, null, false);
            }
            return btj;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        metaAiRepository = (MetaAiRepository) c29004Dku.A01;
        C0AX.A01(objA02);
        btj = (BTJ) objA02;
        metaAiRepository.A05 = btj;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C29004Dku c29004Dku;
        MetaAiRepository metaAiRepository;
        if (C29004Dku.A02(22, interfaceC09350Kg)) {
            c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i = c29004Dku.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004Dku = new C29004Dku(this, interfaceC09350Kg, 22);
            }
        }
        Object obj = c29004Dku.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004Dku.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            MetaAiNuxConsentStatusNetworkHelper metaAiNuxConsentStatusNetworkHelper = MetaAiNuxConsentStatusNetworkHelper.A02;
            FbUserSession fbUserSession = this.A00;
            c29004Dku.A01 = this;
            c29004Dku.A00 = 1;
            if (metaAiNuxConsentStatusNetworkHelper.A03(fbUserSession, c29004Dku, z) == c0ay) {
                return c0ay;
            }
            metaAiRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            metaAiRepository = (MetaAiRepository) c29004Dku.A01;
            C0AX.A01(obj);
        }
        metaAiRepository.A05 = null;
        return C0Es.A00;
    }

    public final void A06(Application application) {
        C24750yX.A0G(application, 0);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        for (EnumC39908Iwr enumC39908Iwr : EnumC39908Iwr.A00) {
            new MetaAINuxRepository(application, fbUserSession).A04(enumC39908Iwr, false);
            AbstractC42681u7.A02(null, null, new C43336Kdd(application, fbUserSession, enumC39908Iwr, (InterfaceC09350Kg) null, 27), C102934rL.A00, 3);
        }
    }
}
