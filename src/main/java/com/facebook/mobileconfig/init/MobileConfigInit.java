package com.facebook.mobileconfig.init;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.MobileConfigDependenciesInFBApps;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.common.MobileConfigContextTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.factory.MobileConfigValueSource;
import com.facebook.mobileconfig.init.MobileConfigInit;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC18140lj;
import p000X.AbstractC19000nL;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36434HSp;
import p000X.AbstractC62132rj;
import p000X.AbstractC68683Cp;
import p000X.AbstractC76793hO;
import p000X.AbstractC98824jb;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass473;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0w1;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C19U;
import p000X.C1AI;
import p000X.C1Ao;
import p000X.C1B0;
import p000X.C1Cx;
import p000X.C1DO;
import p000X.C1DR;
import p000X.C1DS;
import p000X.C1E9;
import p000X.C1F8;
import p000X.C1FH;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27681Ap;
import p000X.C28051Cd;
import p000X.C29051Hk;
import p000X.C3B5;
import p000X.C45U;
import p000X.C48c;
import p000X.C4Ee;
import p000X.InterfaceC76713fp;
import p000X.InterfaceC88754Bt;
import p000X.InterfaceC88924Cq;
import p000X.InterfaceC90144Im;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class MobileConfigInit {
    public static final String CONSISTENCY_LOGGING_INTERVAL_GK_BOOTSTRAP_NAME = "consistencyLoggingInterval";
    public static final Class TAG = MobileConfigInit.class;
    public final C0M4 mMobileConfigPrefsUtil = new C271818c(66193);
    public final C0M4 mEnableMCLazy = new C271818c(66104);
    public final C0M4 mIdleExecutorProvider = new C271818c(65728);
    public final C0M4 mAdminIdInit = new C271918d(65774);
    public final C0M4 mMobileConfigInitTests = new C271918d(49168);
    public final C0M4 mRegisterMobileConfigListener = new C271918d(66192);
    public final C0M4 mMobileConfigQpl = new C271818c(131128);
    public final C0M4 mDomainResolver = new C271818c(65987);

    public static final String A00(List list) {
        return AbstractC12100Xa.A0x(list).size() > 1 ? "MULTIPLE_SOURCES" : (String) C18N.A0p(list);
    }

    public static final boolean A01(MobileConfigValueSource mobileConfigValueSource) {
        return mobileConfigValueSource == MobileConfigValueSource.SERVER || mobileConfigValueSource == MobileConfigValueSource.DEFAULT__SERVER_RETURNED_NULL || mobileConfigValueSource == MobileConfigValueSource.DEFAULT__SERVER_RETURNED_NULL_EMPTY_UNIT_ID;
    }

    /* renamed from: _UL__ULSEP_com_facebook_mobileconfig_init_MobileConfigInit_ULSEP_FACTORY_METHOD */
    public static final MobileConfigInit m277xe5adf2b8(int i, C45U c45u, Object obj) {
        return new MobileConfigInit();
    }

    private void logCacheValues(final C1B0 c1b0) {
        C18N.A14(this.mIdleExecutorProvider).execute(new Runnable() { // from class: X.3YI
            public static final String __redex_internal_original_name = "MobileConfigInit$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.m278xb6bc38e9(c1b0);
            }
        });
    }

    private boolean runPostInit(C1B0 c1b0, boolean z, AnonymousClass473 anonymousClass473) {
        boolean zIsValid = c1b0.Axm().isValid();
        if (z) {
            C1Cx.A00(c1b0, this, "SessionBased");
        }
        if (zIsValid) {
            schedulePostInitTasks(anonymousClass473);
        }
        return zIsValid;
    }

    public void init(AnonymousClass473 anonymousClass473) {
        onSessionedMobileConfigInit();
        onE2ESessionedMobileConfigForcedFetch();
        onSessionedMobileConfigLaterInit(anonymousClass473);
    }

    public boolean initNetwork(InterfaceC90144Im interfaceC90144Im) {
        MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00 = C1Ao.A00(interfaceC90144Im);
        if (mobileConfigManagerHolderImplA00 == null || mobileConfigManagerHolderImplA00.isNetworkServiceSet()) {
            return false;
        }
        AbstractC272018e.A05(65852);
        if (MobileConfigDependenciesInFBApps.setNetworkServiceInternal(mobileConfigManagerHolderImplA00, (TigonServiceHolder) AbstractC29061Hl.A06(C18P.A0K(), 16851), true)) {
            mobileConfigManagerHolderImplA00.SET_NETWORK_SERVICE_SIGNAL.countDown();
        }
        Object obj = this.mDomainResolver.get();
        this.mMobileConfigPrefsUtil.get();
        String strBGH = C18P.A0W().BGH(C1E9.A0e);
        C24750yX.A0G(obj, 1);
        if (strBGH != null) {
            String strA0Y = AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(strBGH, "facebook.com", ""), "facebook.com", "");
            int length = strA0Y.length();
            if (length != 0) {
                int i = length - 1;
                if (strA0Y.charAt(i) == '.') {
                    strA0Y = C24750yX.A05(strA0Y, 0, i);
                }
            }
            mobileConfigManagerHolderImplA00.setSandboxURL(strA0Y);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:333:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x04a2  */
    /* renamed from: lambda$logCacheValues$1$com-facebook-mobileconfig-init-MobileConfigInit */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void m278xb6bc38e9(C1B0 c1b0) throws JSONException {
        String strName;
        short s;
        String str;
        String strA00;
        String strAxl;
        int iA0A;
        int iA0A2;
        int iA0A3;
        int iAgy;
        MobileConfigValueSource mobileConfigValueSourceValueOf;
        boolean z;
        String strBGH;
        InterfaceC76713fp interfaceC76713fp;
        String strBGH2;
        C29051Hk c29051Hk = (C29051Hk) C272118f.A01(131079);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C28051Cd c28051CdA05 = c29051Hk.A05(AbstractC28041Cc.A0B, "mc_sessioned_test_cache", true);
        C24750yX.A0G(fbSharedPreferencesA0W, 1);
        C24750yX.A0G(c28051CdA05, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA002 = AbstractC36434HSp.A00(101);
        if (4 > fbSharedPreferencesA0W.Atr(C18O.A0K(c28051CdA05, strA002), -1)) {
            C48c c48cA0C = C18Q.A0C(fbSharedPreferencesA0W);
            c48cA0C.Cph(c28051CdA05);
            c48cA0C.commit();
            C48c c48cA0C2 = C18Q.A0C(fbSharedPreferencesA0W);
            c48cA0C2.Ck8(C18O.A0K(c28051CdA05, strA002), 4);
            c48cA0C2.commit();
        }
        C3B5 c3b5 = new C3B5();
        c3b5.A01 = "MC.fb4a_publish_params_cleanup.remove_looking_for_players_param";
        c3b5.A00 = 36320614277268078L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3B5 c3b52 = new C3B5();
        c3b52.A01 = "MC.mobileconfig_cache_test_sessionbased_init.bool_1";
        c3b52.A00 = 36324522697184928L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3B5 c3b53 = new C3B5();
        c3b53.A01 = "MC.mobileconfig_cache_test_sessionbased_init.string_1";
        c3b53.A00 = 36887472650716911L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3B5 c3b54 = new C3B5();
        c3b54.A01 = "MC.mobileconfig_cache_test_sessionbased_init.int_1";
        c3b54.A00 = 36605997673946978L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(c3b5, c3b52, c3b53, c3b54));
        Integer num = C0RG.A01;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) this.mMobileConfigQpl.get();
        Integer num2 = C0RG.A03;
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A06 = true;
        C18O.A1P(num, 4, lightweightQuickPerformanceLogger);
        C24750yX.A0G(num2, 8);
        lightweightQuickPerformanceLogger.markerStart(13642166);
        lightweightQuickPerformanceLogger.markerAnnotate(13642166, "config_type", "SESSIONBASED");
        lightweightQuickPerformanceLogger.markerAnnotate(13642166, "call_site", "fb4a_session_based_init");
        lightweightQuickPerformanceLogger.markerAnnotate(13642166, "is_in_peak", false);
        lightweightQuickPerformanceLogger.markerAnnotate(13642166, "time_since_last_sync", -1L);
        Set setAvC = fbSharedPreferencesA0W.AvC(c28051CdA05);
        ArrayList arrayListA1S = AnonymousClass177.A1S(setAvC);
        Iterator it = setAvC.iterator();
        while (it.hasNext()) {
            C18N.A1L(it.next(), arrayListA1S);
        }
        lightweightQuickPerformanceLogger.markerAnnotate(13642166, "cache_keys", C18N.A1b(arrayListA1S, 0));
        lightweightQuickPerformanceLogger.markerAnnotate(13642166, strA002, fbSharedPreferencesA0W.Atr(C18O.A0K(c28051CdA05, strA002), -1));
        if (c1b0 == null) {
            str = "error";
            strName = "MobileConfigContext was null";
        } else {
            long jAxM = fbSharedPreferencesA0W.AxM(C18O.A0K(c28051CdA05, "time_stamp_from_cache_key"), -1L);
            InterfaceC88754Bt interfaceC88754BtA01 = C1B0.A01(c1b0, -1);
            long jBAR = interfaceC88754BtA01 instanceof InterfaceC76713fp ? ((InterfaceC76713fp) interfaceC88754BtA01).BAR() : 0L;
            String strBGH3 = fbSharedPreferencesA0W.BGH(C18O.A0K(c28051CdA05, "app_version_from_cache_key"));
            String str2 = strBGH3 != null ? strBGH3 : null;
            InterfaceC88754Bt interfaceC88754BtA012 = C1B0.A01(c1b0, -1);
            String strBAH = interfaceC88754BtA012 instanceof InterfaceC76713fp ? ((InterfaceC76713fp) interfaceC88754BtA012).BAH() : null;
            InterfaceC88754Bt interfaceC88754BtA013 = C1B0.A01(c1b0, -1);
            String strBAK = interfaceC88754BtA013 instanceof InterfaceC76713fp ? ((InterfaceC76713fp) interfaceC88754BtA013).BAK() : null;
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "time_stamp_from_cache", jBAR);
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "app_version_from_cache", strBAH);
            if (strBAK != null) {
                lightweightQuickPerformanceLogger.markerAnnotate(13642166, "device_id_from_cache", strBAK);
            }
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "previous_time_stamp_from_cache", jAxM);
            if (str2 != null) {
                lightweightQuickPerformanceLogger.markerAnnotate(13642166, "previous_app_version_from_cache", str2);
            }
            C48c c48cA0C3 = C18Q.A0C(fbSharedPreferencesA0W);
            c48cA0C3.CkB(C18O.A0K(c28051CdA05, "time_stamp_from_cache_key"), jBAR);
            c48cA0C3.commit();
            if (strBAH != null) {
                C48c c48cA0C4 = C18Q.A0C(fbSharedPreferencesA0W);
                c48cA0C4.CkF(C18O.A0K(c28051CdA05, "app_version_from_cache_key"), strBAH);
                c48cA0C4.commit();
            }
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "mobile_config_fetch_type", "CACHED");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            ArrayList arrayListA0t5 = AnonymousClass001.A0t();
            ArrayList arrayListA0t6 = AnonymousClass001.A0t();
            ArrayList arrayListA0t7 = AnonymousClass001.A0t();
            Iterator it2 = arrayListA0v.iterator();
            boolean z2 = false;
            while (it2.hasNext()) {
                C3B5 c3b55 = (C3B5) it2.next();
                boolean z3 = c1doA02.A05;
                long j = c3b55.A00;
                InterfaceC88754Bt interfaceC88754BtA0I = z3 ? c1b0.A0I(j) : c1b0.A0H(j);
                long j2 = c3b55.A00;
                int iA00 = C18P.A00(j2);
                Object objValueOf = iA00 != 1 ? iA00 != 2 ? iA00 != 3 ? iA00 != 4 ? null : Double.valueOf(c1b0.AkV(c1doA02, j2)) : c1b0.BGU(c1doA02, j2) : Long.valueOf(c1b0.AxU(c1doA02, j2)) : Boolean.valueOf(c1b0.AcD(c1doA02, j2));
                MobileConfigValueSource mobileConfigValueSource = c1doA02.A04.A00;
                C1DR c1drA02 = C1B0.A02(interfaceC88754BtA0I);
                if (c1drA02 != null) {
                    AbstractC68683Cp abstractC68683Cp = c1drA02.A04;
                    strA00 = abstractC68683Cp == null ? "" : abstractC68683Cp instanceof C4Ee ? AbstractC76793hO.A00(318) : "Unknown";
                } else {
                    strA00 = null;
                }
                if (strA00 == null) {
                    strA00 = "";
                }
                if (c1drA02 != null) {
                    strAxl = c1drA02.Axl();
                    C1DS c1ds = c1drA02.A03;
                    iA0A = -1;
                    if (c1ds != null) {
                        try {
                            int iA08 = c1ds.A08(6);
                            iA0A = iA08 != 0 ? c1ds.A0A(iA08) : 0;
                        } catch (IndexOutOfBoundsException | BufferUnderflowException e) {
                            AbstractC19000nL.A04("MobileConfigContextV2Impl", "Failed to get bools length from config table", e);
                        }
                    }
                    iA0A2 = -1;
                    if (c1ds != null) {
                        try {
                            int iA082 = c1ds.A08(10);
                            iA0A2 = iA082 != 0 ? c1ds.A0A(iA082) : 0;
                        } catch (IndexOutOfBoundsException | BufferUnderflowException e2) {
                            AbstractC19000nL.A04("MobileConfigContextV2Impl", "Failed to get longs length from config table", e2);
                        }
                    }
                    iA0A3 = -1;
                    if (c1ds != null) {
                        try {
                            int iA083 = c1ds.A08(22);
                            iA0A3 = iA083 != 0 ? c1ds.A0A(iA083) : 0;
                        } catch (IndexOutOfBoundsException | BufferUnderflowException e3) {
                            AbstractC19000nL.A04("MobileConfigContextV2Impl", "Failed to get strings length from config table", e3);
                        }
                    }
                    iAgy = c1drA02.Agy();
                } else {
                    strAxl = "";
                    iA0A = -1;
                    iA0A2 = -1;
                    iA0A3 = -1;
                    iAgy = -1;
                }
                StringBuilder sbA0n = AnonymousClass001.A0n(strA00);
                sbA0n.append(';');
                sbA0n.append(strAxl);
                sbA0n.append(';');
                sbA0n.append(iAgy);
                C18N.A1L(sbA0n, arrayListA0t6);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(iA0A);
                sbA0k.append(';');
                sbA0k.append(iA0A2);
                sbA0k.append(';');
                sbA0k.append(iA0A3);
                C18N.A1L(sbA0k, arrayListA0t7);
                arrayListA0t3.add(mobileConfigValueSource.name());
                try {
                    String strA0b = AbstractC10760Rg.A0b(c3b55.A01, "CACHED", ':');
                    C24750yX.A0G(strA0b, 0);
                    String strBGH4 = fbSharedPreferencesA0W.BGH(C18O.A0K(c28051CdA05, strA0b));
                    if (strBGH4 == null || strBGH4.length() == 0) {
                        mobileConfigValueSourceValueOf = MobileConfigValueSource.UNKNOWN;
                    } else {
                        try {
                            JSONObject jSONObjectA18 = C18N.A18(strBGH4);
                            jSONObjectA18.getString("exposureId");
                            String string = jSONObjectA18.getString("valueSource");
                            C24750yX.A0C(string);
                            mobileConfigValueSourceValueOf = MobileConfigValueSource.valueOf(string);
                            jSONObjectA18.optBoolean("atSomePointHadServerValue");
                            C24750yX.A0G(mobileConfigValueSourceValueOf, 2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } catch (Exception unused) {
                            mobileConfigValueSourceValueOf = MobileConfigValueSource.UNKNOWN;
                        }
                    }
                } catch (ClassCastException unused2) {
                    C48c c48cA0C5 = C18Q.A0C(fbSharedPreferencesA0W);
                    c48cA0C5.Cph(c28051CdA05);
                    c48cA0C5.commit();
                    C48c c48cA0C6 = C18Q.A0C(fbSharedPreferencesA0W);
                    c48cA0C6.Ck8(C18O.A0K(c28051CdA05, strA002), 4);
                    c48cA0C6.commit();
                    mobileConfigValueSourceValueOf = MobileConfigValueSource.UNKNOWN;
                }
                arrayListA0t4.add(mobileConfigValueSourceValueOf.name());
                if (z2 || A01(mobileConfigValueSource)) {
                    z2 = true;
                } else {
                    boolean z4 = false;
                    try {
                        String strA0b2 = AbstractC10760Rg.A0b(c3b55.A01, "CACHED", ':');
                        C24750yX.A0G(strA0b2, 0);
                        strBGH2 = fbSharedPreferencesA0W.BGH(C18O.A0K(c28051CdA05, strA0b2));
                    } catch (ClassCastException unused3) {
                    }
                    if (strBGH2 != null && strBGH2.length() != 0) {
                        try {
                            JSONObject jSONObjectA182 = C18N.A18(strBGH2);
                            jSONObjectA182.getString("exposureId");
                            String string2 = jSONObjectA182.getString("valueSource");
                            C24750yX.A0C(string2);
                            MobileConfigValueSource mobileConfigValueSourceValueOf2 = MobileConfigValueSource.valueOf(string2);
                            boolean zOptBoolean = jSONObjectA182.optBoolean("atSomePointHadServerValue");
                            Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
                            C24750yX.A0G(mobileConfigValueSourceValueOf2, 2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (boolValueOf != null) {
                                z4 = zOptBoolean;
                                if (z4) {
                                }
                            }
                        } catch (Exception unused4) {
                        }
                    }
                    z2 = false;
                }
                if (!A01(mobileConfigValueSource) && A01(mobileConfigValueSourceValueOf)) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append(AbstractC10760Rg.A0b(c3b55.A01, "CACHED", ':'));
                    sbA0k2.append(',');
                    sbA0k2.append(mobileConfigValueSource);
                    sbA0k2.append(',');
                    arrayListA0t.add(AnonymousClass001.A0b(objValueOf, sbA0k2));
                    arrayListA0t5.add(mobileConfigValueSource);
                }
                long j3 = c3b55.A00;
                InterfaceC88754Bt interfaceC88754BtA0I2 = c1b0.A0I(j3);
                String strAxB = null;
                if (!(interfaceC88754BtA0I2 instanceof InterfaceC76713fp) || (interfaceC76713fp = (InterfaceC76713fp) interfaceC88754BtA0I2) == null || (strAxB = interfaceC76713fp.AxB(j3)) == null || strAxB.length() == 0) {
                    try {
                        String strA0b3 = AbstractC10760Rg.A0b(c3b55.A01, "CACHED", ':');
                        C24750yX.A0G(strA0b3, 0);
                        String strBGH5 = fbSharedPreferencesA0W.BGH(C18O.A0K(c28051CdA05, strA0b3));
                        if (strBGH5 != null && strBGH5.length() != 0) {
                            try {
                                JSONObject jSONObjectA183 = C18N.A18(strBGH5);
                                String string3 = jSONObjectA183.getString("exposureId");
                                String string4 = jSONObjectA183.getString("valueSource");
                                C24750yX.A0C(string4);
                                MobileConfigValueSource mobileConfigValueSourceValueOf3 = MobileConfigValueSource.valueOf(string4);
                                jSONObjectA183.optBoolean("atSomePointHadServerValue");
                                C24750yX.A0G(mobileConfigValueSourceValueOf3, 2);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (string3 != null && string3.length() != 0) {
                                    arrayListA0t2.add(AbstractC10760Rg.A0b(c3b55.A01, "CACHED", ':'));
                                }
                            } catch (Exception unused5) {
                            }
                        }
                    } catch (ClassCastException unused6) {
                        C48c c48cA0C7 = C18Q.A0C(fbSharedPreferencesA0W);
                        c48cA0C7.Cph(c28051CdA05);
                        c48cA0C7.commit();
                        C48c c48cA0C8 = C18Q.A0C(fbSharedPreferencesA0W);
                        c48cA0C8.Ck8(C18O.A0K(c28051CdA05, strA002), 4);
                        c48cA0C8.commit();
                    }
                }
                if (!A01(mobileConfigValueSource)) {
                    boolean z5 = false;
                    try {
                        String strA0b4 = AbstractC10760Rg.A0b(c3b55.A01, "CACHED", ':');
                        C24750yX.A0G(strA0b4, 0);
                        strBGH = fbSharedPreferencesA0W.BGH(C18O.A0K(c28051CdA05, strA0b4));
                    } catch (ClassCastException unused7) {
                    }
                    if (strBGH != null && strBGH.length() != 0) {
                        try {
                            JSONObject jSONObjectA184 = C18N.A18(strBGH);
                            jSONObjectA184.getString("exposureId");
                            String string5 = jSONObjectA184.getString("valueSource");
                            C24750yX.A0C(string5);
                            MobileConfigValueSource mobileConfigValueSourceValueOf4 = MobileConfigValueSource.valueOf(string5);
                            boolean zOptBoolean2 = jSONObjectA184.optBoolean("atSomePointHadServerValue");
                            Boolean boolValueOf2 = Boolean.valueOf(zOptBoolean2);
                            C24750yX.A0G(mobileConfigValueSourceValueOf4, 2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (boolValueOf2 != null) {
                                z5 = zOptBoolean2;
                                z = z5;
                            }
                        } catch (Exception unused8) {
                        }
                    }
                }
                C48c c48cA0C9 = C18Q.A0C(fbSharedPreferencesA0W);
                String strA0b5 = AbstractC10760Rg.A0b(c3b55.A01, "CACHED", ':');
                Boolean boolValueOf3 = Boolean.valueOf(z);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append("{\"exposureId\": \"");
                if (strAxB == null) {
                    strAxB = "";
                }
                sbA0k3.append(strAxB);
                sbA0k3.append("\", \"valueSource\": ");
                sbA0k3.append(mobileConfigValueSource);
                sbA0k3.append(", \"atSomePointHadServerValue\": ");
                sbA0k3.append(boolValueOf3 != null ? boolValueOf3.booleanValue() : false);
                String strA0f = AnonymousClass001.A0f(sbA0k3);
                C24750yX.A0G(strA0b5, 0);
                c48cA0C9.CkF(C18O.A0K(c28051CdA05, strA0b5), strA0f);
                c48cA0C9.commit();
            }
            if (!arrayListA0t5.isEmpty()) {
                MobileConfigValueSource mobileConfigValueSource2 = (MobileConfigValueSource) arrayListA0t5.get(0);
                Iterator it3 = arrayListA0t5.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        strName = mobileConfigValueSource2.name();
                        break;
                    } else if (it3.next() != mobileConfigValueSource2) {
                        strName = "MULTIPLE_REASONS";
                        break;
                    }
                }
            } else {
                strName = null;
            }
            String strA003 = A00(arrayListA0t3);
            String strA004 = A00(arrayListA0t4);
            String strA005 = A00(arrayListA0t6);
            String strA006 = A00(arrayListA0t7);
            C18O.A1P(strA003, 5, strA004);
            C24750yX.A0G(strA005, 10);
            C24750yX.A0G(strA006, 12);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (!arrayListA0t2.isEmpty()) {
                lightweightQuickPerformanceLogger.markerAnnotate(13642166, "reverted_exposures", C18O.A1b(arrayListA0t2, 0));
            }
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "current_value_source", strA003);
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "current_value_source_list", C18O.A1b(arrayListA0t3, 0));
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "previous_value_source", strA004);
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "previous_value_source_list", C18O.A1b(arrayListA0t4, 0));
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "has_ever_had_server_value", z2);
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "current_mc_context_info", strA005);
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "current_mc_context_info_list", C18O.A1b(arrayListA0t6, 0));
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "current_cache_info", strA006);
            lightweightQuickPerformanceLogger.markerAnnotate(13642166, "current_cache_info_list", C18O.A1b(arrayListA0t7, 0));
            if (arrayListA0t.isEmpty()) {
                s = 2;
                lightweightQuickPerformanceLogger.markerEnd(13642166, s);
            } else {
                lightweightQuickPerformanceLogger.markerAnnotate(13642166, "reverted_params", C18O.A1b(arrayListA0t, 0));
                str = "primary_failure_reason";
            }
        }
        lightweightQuickPerformanceLogger.markerAnnotate(13642166, str, strName);
        s = 3;
        lightweightQuickPerformanceLogger.markerEnd(13642166, s);
    }

    /* renamed from: lambda$onSessionedMobileConfigLaterInit$0$com-facebook-mobileconfig-init-MobileConfigInit */
    public /* synthetic */ void m279x80360a6a(AnonymousClass473 anonymousClass473) {
        C1B0 c1b0 = (C1B0) C1AI.A00.A01();
        if (((C1FH) this.mEnableMCLazy.get()).A00()) {
            c1b0.A0L();
        }
        runPostInit(c1b0, false, anonymousClass473);
        this.mRegisterMobileConfigListener.get();
        C24750yX.A0G(anonymousClass473, 0);
        C272118f.A01(68924);
        if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(C273518x.A00(131090)), 18297612948345231L)) {
            logCacheValues(c1b0);
        }
    }

    public synchronized void login(String str, AnonymousClass473 anonymousClass473) {
        C1B0 c1b0A01;
        if (shouldEnableMobileConfig(str)) {
            C1B0 c1b0A012 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(16391));
            if (c1b0A012 != null) {
                InterfaceC90144Im interfaceC90144ImAxm = c1b0A012.Axm();
                c1b0A012.A0L();
                initNetwork(interfaceC90144ImAxm);
                interfaceC90144ImAxm.isValid();
            }
            C1F8 c1f8 = (C1F8) this.mAdminIdInit.get();
            synchronized (c1f8) {
                C24750yX.A0G(anonymousClass473, 0);
                if (C1F8.A00((FbUserSession) anonymousClass473) && (c1b0A01 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(65775))) != null) {
                    InterfaceC90144Im interfaceC90144ImAxm2 = c1b0A01.Axm();
                    c1b0A01.A0L();
                    C24750yX.A0F(interfaceC90144ImAxm2);
                    c1f8.A02(interfaceC90144ImAxm2, anonymousClass473);
                    interfaceC90144ImAxm2.isValid();
                    interfaceC90144ImAxm2.tryUpdateConfigsSynchronously(MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS);
                }
            }
        }
    }

    public synchronized void logout(boolean z) {
        C1B0 c1b0A01 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(16391));
        if (c1b0A01 != null) {
            c1b0A01.A0N(new C27681Ap());
        }
        if (!z) {
            synchronized (((C1F8) this.mAdminIdInit.get())) {
                try {
                    C1B0 c1b0A012 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(65775));
                    if (c1b0A012 != null) {
                        c1b0A012.A0N(new C27681Ap());
                    }
                } finally {
                }
            }
        }
        C19U c19uA01 = C19U.A01((MobileConfigContextTracker) C272118f.A01(65801));
        if (z) {
            synchronized (c19uA01.A01) {
                try {
                    c19uA01.A00.clearUserSessionTime("_aid");
                } finally {
                }
            }
        } else {
            synchronized (c19uA01.A01) {
                try {
                    c19uA01.A00.clearUserSessionTime("");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void onE2ESessionedMobileConfigForcedFetch() {
        C1Cx.A00((C1B0) C1AI.A00.A01(), this, "SessionBased");
    }

    public void onSessionedMobileConfigInit() {
        try {
            ((LightweightQuickPerformanceLogger) this.mMobileConfigQpl.get()).markerStart(13631491);
            C1AI.A01(1);
            C1B0 c1b0 = (C1B0) C1AI.A00.A00();
            if (((C1FH) this.mEnableMCLazy.get()).A00()) {
                c1b0.A0O(true);
            }
            ((LightweightQuickPerformanceLogger) this.mMobileConfigQpl.get()).markerEnd(13631491, c1b0.Axm().isValid() ? (short) 2 : (short) 3);
        } catch (Throwable th) {
            C18N.A0U(this.mMobileConfigQpl).markerEnd(13631491, (short) 3);
            throw th;
        }
    }

    public void onSessionedMobileConfigLaterInit(AnonymousClass473 anonymousClass473) {
        ((Executor) this.mIdleExecutorProvider.get()).execute(new Runnable() { // from class: X.1Ix
            public static final String __redex_internal_original_name = "MobileConfigInit$$ExternalSyntheticLambda1";
            public final /* synthetic */ AnonymousClass473 A01;

            public /* synthetic */ RunnableC29341Ix(AnonymousClass473 anonymousClass4732) {
                anonymousClass473 = anonymousClass4732;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.m279x80360a6a(anonymousClass473);
            }
        });
    }

    public void schedulePostInitTasks(final AnonymousClass473 anonymousClass473) {
        C18N.A14(this.mIdleExecutorProvider).execute(C0w1.A01(new Runnable() { // from class: X.4je
            public static final String __redex_internal_original_name = "MobileConfigInit$1";

            @Override // java.lang.Runnable
            public void run() {
                MobileConfigInit mobileConfigInit = this.A00;
                mobileConfigInit.mMobileConfigInitTests.get();
                AnonymousClass473 anonymousClass4732 = anonymousClass473;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                mobileConfigUnsafeContext.Ac4(36311478881553639L);
                mobileConfigUnsafeContext.Ac4(36311818183970837L);
                mobileConfigUnsafeContext.BGD(36874768137650624L);
                mobileConfigUnsafeContext.Ac4(36313802458865492L);
                mobileConfigUnsafeContext.AxI(36595277435701983L);
                mobileConfigUnsafeContext.AkJ(37158227389055382L);
                mobileConfigUnsafeContext.BGD(36876752412476177L);
                mobileConfigUnsafeContext.Ac4(36313806753832789L);
                mobileConfigUnsafeContext.AxI(36595281730669280L);
                mobileConfigUnsafeContext.AkJ(37158231684022679L);
                mobileConfigUnsafeContext.BGD(36876756707443474L);
                mobileConfigUnsafeContext.Ac4(36313811048800086L);
                mobileConfigUnsafeContext.AxI(36595286025636577L);
                mobileConfigUnsafeContext.AkJ(37158235978989976L);
                mobileConfigUnsafeContext.BGD(36876761002410771L);
                mobileConfigUnsafeContext.Ac4(36313832523636595L);
                mobileConfigUnsafeContext.AxI(36595307500407524L);
                mobileConfigUnsafeContext.BGD(36876782477181717L);
                mobileConfigUnsafeContext.Ac4(36313836818603892L);
                mobileConfigUnsafeContext.AxI(36595311795374821L);
                mobileConfigUnsafeContext.BGD(36876786772149014L);
                mobileConfigUnsafeContext.Ac4(36313841113571189L);
                mobileConfigUnsafeContext.AxI(36595316090342118L);
                mobileConfigUnsafeContext.BGD(36876791067116311L);
                mobileConfigUnsafeContext.Ac4(36313845408538486L);
                mobileConfigUnsafeContext.AxI(36595320385309415L);
                mobileConfigUnsafeContext.BGD(36876795362083608L);
                mobileConfigUnsafeContext.Ac4(36313849703505783L);
                mobileConfigUnsafeContext.AxI(36595324680276712L);
                mobileConfigUnsafeContext.BGD(36876799657050905L);
                mobileConfigUnsafeContext.Ac4(36313828228669298L);
                mobileConfigUnsafeContext.AxI(36595303205440227L);
                mobileConfigUnsafeContext.BGD(36876778182214420L);
                C99834lM c99834lM = (C99834lM) mobileConfigInit.mMobileConfigInitTests.get();
                Class cls = MobileConfigInit.TAG;
                FbUserSession fbUserSession = (FbUserSession) anonymousClass4732;
                if (C18N.A1X(C1CO.A08(), 2342161175359272494L)) {
                    AbstractC272018e.A05(68925);
                    ((ScheduledExecutorService) C272118f.A01(16429)).scheduleWithFixedDelay(C0w1.A01(new RunnableC54858RQj(fbUserSession, c99834lM), C18M.A00(799), 0), 1L, 30L, TimeUnit.MINUTES);
                }
                mobileConfigInit.mMobileConfigInitTests.get();
                C18960nH.A02(cls, "MobileConfigDebug: endToEndConfigLevelConsistencyTests");
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                boolean zAc4 = mobileConfigUnsafeContext2.Ac4(2342154827397992470L);
                boolean zAc42 = mobileConfigUnsafeContext2.Ac4(36311818184364055L);
                if (zAc4 == zAc42) {
                    C99834lM.A00("booleanConsistencyTest", AbstractC10760Rg.A1A("bool value 1: ", " bool value 2: ", zAc4, zAc42));
                }
                mobileConfigUnsafeContext2.Ac4(36326618641226927L);
                long jAxI = mobileConfigUnsafeContext2.AxI(36593293161137586L);
                if (jAxI != 1 && jAxI != 0) {
                    C99834lM.A00("integerConsistencyTest", AbstractC10760Rg.A0W("int value: ", jAxI));
                }
                double dAkJ = mobileConfigUnsafeContext2.AkJ(37156243114623243L);
                if (Math.abs(dAkJ - 1.1d) > 1.0E-5d && Math.abs(dAkJ - 0.0d) > 1.0E-5d) {
                    StringBuilder sbA0n = AnonymousClass001.A0n("double value: ");
                    sbA0n.append(dAkJ);
                    C99834lM.A00("doubleConsistencyTest", sbA0n.toString());
                }
                String strBGD = mobileConfigUnsafeContext2.BGD(36874768137978305L);
                if (strBGD.equals("abc") || strBGD.equals("a")) {
                    return;
                }
                C99834lM.A00("stringConsistencyTest", AbstractC10760Rg.A0Z("string value: ", strBGD));
            }
        }, "MobileConfigInit", 0));
    }

    public synchronized void setGlobalContextOnEnterSession(boolean z) {
        C1AI.A01(2);
        if (!z) {
            ((C1F8) this.mAdminIdInit.get()).A01(2);
        }
    }

    public boolean shouldEnableMobileConfig(String str) {
        return ((C1FH) this.mEnableMCLazy.get()).A01(str);
    }

    public synchronized void updateMobileConfigManagerHolderIfNecessary(String str, boolean z) {
        if (!z) {
            if (shouldEnableMobileConfig(str)) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C272118f.A01(16391);
                C24750yX.A0K(mobileConfigUnsafeContext, "null cannot be cast to non-null type com.facebook.mobileconfig.impl.MobileConfigFactoryImpl");
                C1B0 c1b0A00 = AbstractC98824jb.A00((C1B0) mobileConfigUnsafeContext);
                if (c1b0A00 != null) {
                    c1b0A00.A0L();
                }
            }
        }
    }

    public boolean updateMobileConfigManagerHolderIfNecessary() {
        C18960nH.A02(TAG, "Method not Implemented: updateMobileConfigManagerHolderIfNecessary");
        return false;
    }
}
