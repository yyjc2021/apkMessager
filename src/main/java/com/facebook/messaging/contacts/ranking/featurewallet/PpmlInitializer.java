package com.facebook.messaging.contacts.ranking.featurewallet;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.mantle.logger.MantleLogger;
import com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.papaya.mldw.Host;
import com.facebook.papaya.mldw.ITransport;
import com.facebook.papaya.mldw.Manager;
import com.facebook.papaya.mldw.network_transport.Transport;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.tigon.nativeservice.NativeTigonServiceHolder;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AbstractC62092re;
import p000X.AbstractC93754aD;
import p000X.AbstractRunnableC50869Og6;
import p000X.AnonymousClass169;
import p000X.AnonymousClass451;
import p000X.C09T;
import p000X.C09U;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C118255hM;
import p000X.C118645iN;
import p000X.C123825sH;
import p000X.C123835sI;
import p000X.C123845sJ;
import p000X.C16P;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CL;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C35643Gws;
import p000X.C48c;
import p000X.C5XT;
import p000X.C5XU;
import p000X.CallableC44824L7g;
import p000X.EGD;
import p000X.EnumC118635iH;
import p000X.HGH;
import p000X.InterfaceExecutorC879147r;
import p000X.O53;

/* loaded from: classes4.dex */
public final class PpmlInitializer {
    public final FbUserSession A00 = ((C19p) C272118f.A01(66011)).A02();
    public final C0M4 A02 = new C271918d(99879);
    public final C0M4 A06 = new C271818c(16411);
    public final C0M4 A01 = new C271818c(100113);
    public final C0M4 A07 = new C271818c(99479);
    public final C0M4 A05 = new C271818c(65574);
    public final AbstractRunnableC50869Og6 A08 = new AbstractRunnableC50869Og6() { // from class: X.4u7
        public static final String __redex_internal_original_name = "PpmlInitializer$1";

        {
            super("feature-wallet-init");
        }

        @Override // java.lang.Runnable
        public void run() {
            PpmlInitializer.A00(this.A00);
        }
    };
    public final AbstractRunnableC50869Og6 A04 = new AbstractRunnableC50869Og6() { // from class: X.4u8
        public static final String __redex_internal_original_name = "PpmlInitializer$2";

        {
            super("feature-wallet-inbox-load-complete");
        }

        @Override // java.lang.Runnable
        public void run() {
            PpmlInitializer.A01(this.A00);
        }
    };
    public final AbstractRunnableC50869Og6 A03 = new AbstractRunnableC50869Og6() { // from class: X.4u9
        public static final String __redex_internal_original_name = "PpmlInitializer$3";

        {
            super("contact-search-ranking-odml-task");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [X.0kr] */
        /* JADX WARN: Type inference failed for: r10v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r9v0, types: [X.0kr] */
        /* JADX WARN: Type inference failed for: r9v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
        @Override // java.lang.Runnable
        public void run() {
            Object objA0t;
            Object objA0t2;
            List listA0w;
            Long lA0g;
            List listA0w2;
            Long lA0g2;
            PpmlInitializer ppmlInitializer = this.A00;
            C34588Gbz c34588Gbz = (C34588Gbz) ppmlInitializer.A01.get();
            FbUserSession fbUserSession = ppmlInitializer.A00;
            String strA0k = C18O.A0k(C104234uA.A00((C104234uA) ppmlInitializer.A02.get()), 72904394085695854L);
            C24750yX.A0G(fbUserSession, 0);
            String strA00 = ECE.A00(363);
            if (strA0k.length() <= 0) {
                C18960nH.A0E(strA00, "Mantle config is null or empty");
                ((C5XT) C273418w.A0D(c34588Gbz.A03)).A03("Mantle config is null or empty");
                MantleLogger.log(EnumC39883IwS.A02, "contact search ranking ODML - mantle config is null or empty");
                return;
            }
            C123945sU c123945sU = (C123945sU) C1C7.A05(fbUserSession, 131871);
            C0M4 c0m4 = c34588Gbz.A02.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            String strBGH = fbSharedPreferencesA0R.BGH(AbstractC122935qb.A01(str));
            if (strBGH == null || (listA0w2 = C18O.A0w(strBGH, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null) {
                objA0t = C17700kr.A00;
            } else {
                objA0t = AnonymousClass001.A0t();
                Iterator it = listA0w2.iterator();
                while (it.hasNext()) {
                    String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it));
                    if (strA0r.length() != 0 && (lA0g2 = AbstractC18180ln.A0g(strA0r)) != null) {
                        objA0t.add(lA0g2);
                    }
                }
            }
            String strBGH2 = C18N.A0R(c0m4).BGH(AbstractC122935qb.A02(str));
            if (strBGH2 == null || (listA0w = C18O.A0w(strBGH2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null) {
                objA0t2 = C17700kr.A00;
            } else {
                objA0t2 = AnonymousClass001.A0t();
                Iterator it2 = listA0w.iterator();
                while (it2.hasNext()) {
                    String strA0r2 = AbstractC93744aC.A0r(AnonymousClass001.A0h(it2));
                    if (strA0r2.length() != 0 && (lA0g = AbstractC18180ln.A0g(strA0r2)) != null) {
                        objA0t2.add(lA0g);
                    }
                }
            }
            C273418w.A0J(c34588Gbz.A00, new H90(fbUserSession, c34588Gbz, objA0t, objA0t2, strA0k, 0), c123945sU.A00());
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:81:0x0141 A[Catch: all -> 0x01ba, TryCatch #0 {, blocks: (B:56:0x0011, B:58:0x0015, B:60:0x0056, B:61:0x0074, B:63:0x007a, B:65:0x008d, B:67:0x0099, B:69:0x009f, B:71:0x00ab, B:77:0x00b8, B:78:0x00ce, B:79:0x00f0, B:81:0x0141, B:82:0x0168, B:83:0x016b), top: B:92:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016b A[Catch: all -> 0x01ba, TRY_LEAVE, TryCatch #0 {, blocks: (B:56:0x0011, B:58:0x0015, B:60:0x0056, B:61:0x0074, B:63:0x007a, B:65:0x008d, B:67:0x0099, B:69:0x009f, B:71:0x00ab, B:77:0x00b8, B:78:0x00ce, B:79:0x00f0, B:81:0x0141, B:82:0x0168, B:83:0x016b), top: B:92:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(PpmlInitializer ppmlInitializer) {
        Host host;
        boolean z;
        C123835sI c123835sI = (C123835sI) ppmlInitializer.A07.get();
        FbUserSession fbUserSession = ppmlInitializer.A00;
        C24750yX.A0G(fbUserSession, 0);
        synchronized (C123835sI.A0A) {
            if (!C123835sI.A09) {
                EnumC118635iH enumC118635iH = EnumC118635iH.VERBOSE;
                C118255hM c118255hM = (C118255hM) C273418w.A0D(c123835sI.A04);
                Map map = Manager.sHosts;
                Manager.nativeAddLogSink("mldw_falco_log_sink", enumC118635iH.value, c118255hM);
                C0M4 c0m4 = c123835sI.A03.A00;
                C123845sJ c123845sJ = (C123845sJ) c0m4.get();
                C273418w.A0G(c123845sJ.A01);
                C1BN.A0A();
                int iA08 = C18N.A08(C1CO.A08(), 36597038373080699L);
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c123845sJ.A02);
                C28061Ce c28061Ce = C123845sJ.A03;
                if (iA08 != fbSharedPreferencesA0B.Atr(c28061Ce, 0)) {
                    C09U c09uA00 = C09T.A00(((FBCask) C273418w.A0D(((C123845sJ) c0m4.get()).A00)).A03(fbUserSession, null, 1643985837).listFiles());
                    while (c09uA00.hasNext()) {
                        File file = (File) c09uA00.next();
                        if (!file.getName().equals("feature_config.json")) {
                            C16P c16p = new C16P(AnonymousClass169.A05(file, C0RG.A01));
                            while (true) {
                                z = true;
                                while (c16p.hasNext()) {
                                    File file2 = (File) c16p.next();
                                    if ((file2.delete() || !file2.exists()) && z) {
                                        break;
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (!z) {
                                C5XT.A01(C5XU.MLDW_REGISTERED, (C5XT) C273418w.A0D(c123835sI.A06), "Cleanup MLDW storage failed");
                                C18960nH.A0E("OdmlTaskMldwInitializer", "Cleanup MLDW storage failed");
                                break;
                            }
                        }
                    }
                    C123845sJ c123845sJ2 = (C123845sJ) c0m4.get();
                    C48c c48cA0A = C273418w.A0A(c123845sJ2.A02);
                    C273418w.A0G(c123845sJ2.A01);
                    C1BN.A0A();
                    c48cA0A.Ck8(c28061Ce, C18N.A08(C1CO.A08(), 36597038373080699L));
                    c48cA0A.commit();
                    ViewerContext viewerContextA02 = C1CL.A02(fbUserSession);
                    C118645iN c118645iN = Transport.Companion;
                    NativeTigonServiceHolder nativeTigonServiceHolder = (NativeTigonServiceHolder) C273418w.A0D(c123835sI.A05);
                    String str = viewerContextA02.mAuthToken;
                    C24750yX.A0C(str);
                    c123835sI.A00 = new Transport(nativeTigonServiceHolder, str, null);
                    ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(c123835sI.A01);
                    String strA0Z = AbstractC10760Rg.A0Z(((FBCask) C273418w.A0D(((C123845sJ) c0m4.get()).A00)).A03(fbUserSession, null, 1643985837).getAbsolutePath(), "/mldw_store.db");
                    ITransport iTransport = c123835sI.A00;
                    C24750yX.A0F(iTransport);
                    Manager.registerHost(1, scheduledExecutorServiceA0z, strA0Z, iTransport, null);
                    host = Manager.getHost(1);
                    if (host == null) {
                        ScheduledExecutorService scheduledExecutorServiceA0z2 = AbstractC93754aD.A0z(c123835sI.A08);
                        HGH hgh = new HGH(2, fbUserSession, host, c123835sI);
                        C273418w.A0G(c123835sI.A02);
                        C1BN.A0A();
                        scheduledExecutorServiceA0z2.schedule(hgh, C18N.A08(C1CO.A08(), 36597038376685189L), TimeUnit.MILLISECONDS);
                    } else {
                        C18960nH.A0E("OdmlTaskMldwInitializer", "MLDW host is null");
                        C5XT.A01(C5XU.MLDW_REGISTERED, (C5XT) C273418w.A0D(c123835sI.A06), "MLDW host is null");
                    }
                    C123835sI.A09 = true;
                } else {
                    ViewerContext viewerContextA022 = C1CL.A02(fbUserSession);
                    C118645iN c118645iN2 = Transport.Companion;
                    NativeTigonServiceHolder nativeTigonServiceHolder2 = (NativeTigonServiceHolder) C273418w.A0D(c123835sI.A05);
                    String str2 = viewerContextA022.mAuthToken;
                    C24750yX.A0C(str2);
                    c123835sI.A00 = new Transport(nativeTigonServiceHolder2, str2, null);
                    ScheduledExecutorService scheduledExecutorServiceA0z3 = AbstractC93754aD.A0z(c123835sI.A01);
                    String strA0Z2 = AbstractC10760Rg.A0Z(((FBCask) C273418w.A0D(((C123845sJ) c0m4.get()).A00)).A03(fbUserSession, null, 1643985837).getAbsolutePath(), "/mldw_store.db");
                    ITransport iTransport2 = c123835sI.A00;
                    C24750yX.A0F(iTransport2);
                    Manager.registerHost(1, scheduledExecutorServiceA0z3, strA0Z2, iTransport2, null);
                    host = Manager.getHost(1);
                    if (host == null) {
                    }
                    C123835sI.A09 = true;
                }
            }
        }
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(802523197203077L));
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A04(fbUserSession, 99763);
        ppmlInitializer.A05.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new C35643Gws(5, mailboxFeature, privacyContextNewPrivacyContextNative, mailboxFutureImplA04, 7))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public static void A01(PpmlInitializer ppmlInitializer) {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(802523197203077L));
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A04(ppmlInitializer.A00, 99763);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new EGD(8, mailboxFeature, mailboxFutureImplA04, privacyContextNewPrivacyContextNative))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public void A02() {
        if (((C123825sH) C1C7.A04(this.A00, 49729)).A00.getAndSet(true)) {
            return;
        }
        AbstractRunnableC50869Og6 abstractRunnableC50869Og6 = this.A08;
        Execution.initialize();
        Execution.executeOnMainContext(abstractRunnableC50869Og6, 0, 0L, true);
    }

    public void A03(Integer num) {
        C0M4 c0m4 = this.A06;
        C1E6.A0C(c0m4, new O53(this, num, 2), ((AnonymousClass451) c0m4.get()).schedule(new CallableC44824L7g(this, 5), TimeUnit.MILLISECONDS, 0L));
    }
}
