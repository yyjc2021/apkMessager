package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.logger.MantleLogger;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class H90 implements C4LW {

    /* renamed from: $t */
    public final int f2054$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public H90(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f2054$t = i;
        this.A02 = obj2;
        this.A03 = obj;
        this.A00 = obj3;
        this.A01 = obj4;
        this.A04 = str;
    }

    public static void A00(EnumC123975sa enumC123975sa, ImmutableMap.Builder builder, Object obj, Object obj2) {
        builder.put(obj2, new MantleDataValue(enumC123975sa, obj));
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2054$t) {
            case 0:
                C24750yX.A0G(th, 0);
                MantleLogger.log(EnumC39883IwS.A02, "getAndInitializeMantle callback onFailure.");
                ((C5XT) C273418w.A0D(((C34588Gbz) this.A02).A03)).A03(AbstractC10760Rg.A1C("getAndInitializeMantle exception: ", th));
                C18960nH.A0Q("OdmlTaskMantleInitializer", th, "getAndInitializeMantle callback onFailure.");
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A09(C117455fa.class, "GetFbid from server failed: %s", th, ((MediaResource) this.A02).A0G);
                String str = this.A04;
                if (str != null) {
                    C117455fa.A00((C117455fa) this.A03).A06(str, AbstractC22360AkL.A0u(2L), 4, 1105);
                    break;
                }
                break;
            default:
                C24750yX.A0G(th, 0);
                AdvancedSafeBrowsingUrlSyncHandler.A07((AdvancedSafeBrowsingUrlSyncHandler) this.A02, (HO8) this.A00, AnonymousClass001.A0Z(th, "LookupUrlSafetyFromTeeQuery graphql failed with error: ", AnonymousClass001.A0k()));
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0074 A[PHI: r16
      0x0074: PHI (r16v1 com.google.common.collect.ImmutableList) = 
      (r16v0 com.google.common.collect.ImmutableList)
      (r16v3 com.google.common.collect.ImmutableList)
      (r16v3 com.google.common.collect.ImmutableList)
      (r16v3 com.google.common.collect.ImmutableList)
      (r16v3 com.google.common.collect.ImmutableList)
     binds: [B:170:0x0071, B:154:0x003c, B:156:0x004a, B:158:0x0057, B:164:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00c2 A[PHI: r12
      0x00c2: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v5 java.lang.String) binds: [B:184:0x00bf, B:178:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        boolean z;
        ImmutableList immutableListA0x;
        String strA0t;
        String strA0t2;
        C31402Em1 c31402Em1A0w;
        C31402Em1 c31402Em1A0w2;
        HT4 ht4A0J;
        EnumC32479FLx enumC32479FLx;
        String str;
        C31402Em1 c31402Em1A0w3;
        switch (this.f2054$t) {
            case 0:
                MessengerMantle messengerMantle = (MessengerMantle) obj;
                if (messengerMantle == null) {
                    C18960nH.A0E("OdmlTaskMantleInitializer", "fail to getAndInitializeMantle");
                    ((C5XT) C273418w.A0D(((C34588Gbz) this.A02).A03)).A03("Mantle initialization failed");
                    MantleLogger.log(EnumC39883IwS.A02, "fail to getAndInitializeMantle");
                    return;
                }
                try {
                    ImmutableMap.Builder builderA15 = ECF.A15();
                    String strA00 = AbstractC165597oP.A00(220);
                    C123965sZ c123965sZ = MantleDataValue.Companion;
                    EnumC123975sa enumC123975sa = EnumC123975sa.A05;
                    C34588Gbz c34588Gbz = (C34588Gbz) this.A02;
                    A00(enumC123975sa, builderA15, Long.valueOf(C273418w.A00(c34588Gbz.A01)), strA00);
                    C0M4 c0m4 = c34588Gbz.A04.A00;
                    A00(enumC123975sa, builderA15, Long.valueOf(ECG.A0Q(c0m4).A06), "limit");
                    A00(enumC123975sa, builderA15, Long.valueOf((long) (ECG.A0Q(c0m4).A06 * ECG.A0Q(c0m4).A00)), "contact_soft_limit");
                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c34588Gbz.A02);
                    FbUserSession fbUserSession = (FbUserSession) this.A03;
                    String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                    C28061Ce c28061Ce = AbstractC122935qb.A00;
                    A00(enumC123975sa, builderA15, Long.valueOf(C18O.A06(fbSharedPreferencesA0B, AbstractC93744aC.A0N(C28061Ce.A01, AbstractC122935qb.A00, AbstractC93724aA.A00(1455), str2))), "batch_id");
                    EnumC123975sa enumC123975sa2 = EnumC123975sa.A02;
                    A00(enumC123975sa2, builderA15, Boolean.valueOf(ECG.A0Q(c0m4).A0O), "skip_mldw_features");
                    A00(enumC123975sa2, builderA15, Boolean.valueOf(ECG.A0Q(c0m4).A0N), "write_ranking_score_to_contact_table");
                    EnumC123975sa enumC123975sa3 = EnumC123975sa.A08;
                    A00(enumC123975sa3, builderA15, (List) this.A00, "candidate_ids");
                    A00(enumC123975sa3, builderA15, (List) this.A01, "candidate_types");
                    A00(enumC123975sa2, builderA15, Boolean.valueOf(ECG.A0Q(c0m4).A0J), "overwrite_score");
                    A00(EnumC123975sa.A04, builderA15, Double.valueOf(ECG.A0Q(c0m4).A01), "reranker_multiplier");
                    A00(enumC123975sa2, builderA15, Boolean.valueOf(ECG.A0Q(c0m4).A0G), "enable_msys_priority");
                    A00(enumC123975sa, builderA15, Long.valueOf(ECG.A0Q(c0m4).A0A), "ranking_score_type");
                    ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr("ContactSearchRankingOdml", this.A04, AbstractC93744aC.A0R(builderA15));
                    C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
                    C1E6.A0D(ED8.A00(c34588Gbz, fbUserSession, 14), listenableFutureRunMantleWithConfigStr);
                    return;
                } catch (Exception e) {
                    MantleLogger.log(EnumC39883IwS.A05, "runMantleWithConfigStr() exception is caught.");
                    ((C5XT) C273418w.A0D(((C34588Gbz) this.A02).A03)).A03(AbstractC10760Rg.A1C("runMantleWithConfigStr exception: ", e));
                    C18960nH.A0H("OdmlTaskMantleInitializer", "runMantleWithConfigStr() exception is caught", e);
                    return;
                }
            case 1:
                String str3 = (String) obj;
                if (!Platform.stringIsNullOrEmpty(str3)) {
                    z = str3.equals(ConstantsKt.CAMERA_ID_FRONT) ? false : true;
                }
                String str4 = this.A04;
                if (!z) {
                    if (str4 != null) {
                        C117455fa.A00((C117455fa) this.A03).A06(str4, C24750yX.A07(2L), 4, 1105);
                    }
                    ((C117365fR) C273418w.A0D(((C117455fa) this.A03).A05)).A01((MediaResource) this.A02);
                    return;
                }
                if (str4 != null) {
                    C117455fa.A00((C117455fa) this.A03).A06(str4, C24750yX.A07(2L), 4, 1104);
                }
                MediaResource mediaResource = (MediaResource) this.A02;
                C117455fa c117455fa = (C117455fa) this.A03;
                ((C117365fR) C273418w.A0D(c117455fa.A05)).A01(mediaResource);
                c117455fa.A0J.Cju(GLD.A01(mediaResource), Double.valueOf(1.0d));
                C117275fI c117275fIA01 = C117455fa.A01(c117455fa);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                SettableFuture settableFuture = (SettableFuture) this.A01;
                if (str3 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c117275fIA01.A0A(fbUserSession2, mediaResource, new MediaUploadResult(str3), settableFuture)) {
                    C117415fW.A01((C117415fW) C273418w.A0D(c117455fa.A06), GLD.A00(mediaResource), mediaResource.A10);
                    return;
                }
                return;
            default:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                if (interfaceC50532OXf == null) {
                    return;
                }
                AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = (AdvancedSafeBrowsingUrlSyncHandler) this.A02;
                HO8 ho8 = (HO8) this.A00;
                String str5 = this.A04;
                Object obj2 = this.A03;
                C03G c03g = (C03G) this.A01;
                C31667EqU c31667EqU = (C31667EqU) interfaceC50532OXf.BAr();
                GvI gvI = null;
                if (c31667EqU == null || (c31402Em1A0w3 = c31667EqU.A0w()) == null) {
                    immutableListA0x = null;
                    if (c31667EqU == null) {
                        advancedSafeBrowsingUrlSyncHandler.A08.A01("start_handling_lookup_response");
                        C122505pi c122505pi = advancedSafeBrowsingUrlSyncHandler.A09;
                        if (c31667EqU != null || (c31402Em1A0w2 = c31667EqU.A0w()) == null) {
                            strA0t = null;
                            if (c31667EqU == null) {
                                strA0t2 = null;
                                G1J g1j = new G1J(advancedSafeBrowsingUrlSyncHandler, ho8);
                                C24750yX.A0G(obj2, 0);
                                C122515pj c122515pj = c122505pi.A03;
                                ECr eCrA00 = ECr.A00(g1j, 102);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c122515pj, 0);
                                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCrA00);
                                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new GxI(c122515pj, mailboxFutureImplA06, obj2, strA0t2, strA0t, 5), false);
                                if (immutableListA0x == null) {
                                    return;
                                }
                            }
                        } else {
                            strA0t = c31402Em1A0w2.A0t(1556028779);
                        }
                        c31402Em1A0w = c31667EqU.A0w();
                        if (c31402Em1A0w == null) {
                            strA0t2 = c31402Em1A0w.A0t(1866795162);
                        }
                        G1J g1j2 = new G1J(advancedSafeBrowsingUrlSyncHandler, ho8);
                        C24750yX.A0G(obj2, 0);
                        C122515pj c122515pj2 = c122505pi.A03;
                        ECr eCrA002 = ECr.A00(g1j2, 102);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c122515pj2, 0);
                        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P2, eCrA002);
                        C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rA0P2, new GxI(c122515pj2, mailboxFutureImplA062, obj2, strA0t2, strA0t, 5), false);
                        if (immutableListA0x == null) {
                        }
                    }
                    if (!immutableListA0x.isEmpty()) {
                        AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler);
                        if (C18N.A1X(C1CO.A03(), 72341985297571932L)) {
                            C122505pi c122505pi2 = advancedSafeBrowsingUrlSyncHandler.A09;
                            GvH gvH = new GvH(gvI, advancedSafeBrowsingUrlSyncHandler);
                            C273418w.A0G(c122505pi2.A01);
                            if (!C18N.A1X(AbstractC93734aB.A0o(c122505pi2.A00, 0), 72341985298751593L)) {
                                C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                                while (c4ggA0e.hasNext()) {
                                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                                    if (!C122505pi.A04(ht4A0V.A0t(131214356), ht4A0V.getIntValue(351608024))) {
                                        gvH.CQT(false);
                                        return;
                                    }
                                }
                                AtomicInteger atomicInteger = new AtomicInteger(0);
                                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                Iterator<E> it = immutableListA0x.iterator();
                                while (it.hasNext()) {
                                    C31401Em0 c31401Em0 = (C31401Em0) it.next();
                                    String strA0t3 = c31401Em0.A0t(131214356);
                                    if (strA0t3 == null) {
                                        throw C18N.A0j();
                                    }
                                    C122505pi.A03(c122505pi2, strA0t3, c31401Em0.getIntValue(351608024), AbstractC165607oQ.A0x(c31401Em0, C31400Elz.class, 108873975, 2124040382).size());
                                    c122505pi2.A03.A01(new C30265EFs(9, atomicInteger, atomicBoolean, gvH, immutableListA0x), C122505pi.A01(AbstractC165607oQ.A0x(c31401Em0, C31400Elz.class, 108873975, 2124040382)), c31401Em0.getIntValue(351608024), Long.parseLong(strA0t3));
                                }
                                return;
                            }
                            C122515pj c122515pj3 = c122505pi2.A03;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Iterator<E> it2 = immutableListA0x.iterator();
                            while (it2.hasNext()) {
                                C31401Em0 c31401Em02 = (C31401Em0) it2.next();
                                if (C122505pi.A04(c31401Em02.A0t(131214356), c31401Em02.getIntValue(351608024))) {
                                    String strA0t4 = c31401Em02.A0t(131214356);
                                    if (strA0t4 == null) {
                                        throw AnonymousClass001.A0L("Required value was null.");
                                    }
                                    C122505pi.A03(c122505pi2, strA0t4, c31401Em02.getIntValue(351608024), AbstractC165607oQ.A0x(c31401Em02, C31400Elz.class, 108873975, 2124040382).size());
                                    String strA0t5 = c31401Em02.A0t(131214356);
                                    if (strA0t5 == null) {
                                        throw AnonymousClass001.A0L("Required value was null.");
                                    }
                                    arrayListA0t.add(AbstractC165637oT.A0z(AbstractC93724aA.A00(1307), C122505pi.A01(AbstractC165607oQ.A0x(c31401Em02, C31400Elz.class, 108873975, 2124040382)), C18N.A17("ruleset_id", C18O.A0c(strA0t5)), C18N.A17("ruleset_version", ECH.A0q(c31401Em02, 351608024))));
                                }
                            }
                            ECr eCrA003 = ECr.A00(gvH, 105);
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(c122515pj3, 0);
                            MailboxFutureImpl mailboxFutureImplA063 = AbstractC62092re.A06(interfaceExecutorC879147rA0P3, eCrA003);
                            if (interfaceExecutorC879147rA0P3.CtE(new EGD(9, c122515pj3, mailboxFutureImplA063, arrayListA0t))) {
                                return;
                            }
                            mailboxFutureImplA063.cancel(false);
                            return;
                        }
                    }
                    if (gvI == null) {
                        gvI.CQT(false);
                        return;
                    }
                    return;
                }
                immutableListA0x = AbstractC165607oQ.A0x(c31402Em1A0w3, C31401Em0.class, 1112901213, -515547731);
                C31402Em1 c31402Em1A0w4 = c31667EqU.A0w();
                if (c31402Em1A0w4 != null && (ht4A0J = C18N.A0J(c31402Em1A0w4, C31399Ely.class, 1801233136, -108728420)) != null && (enumC32479FLx = (EnumC32479FLx) ht4A0J.A0h(EnumC32479FLx.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1486755940)) != null) {
                    int iOrdinal = enumC32479FLx.ordinal();
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            if (iOrdinal == 3) {
                                str = "SERVER_NO_RULESET terminating server lookup";
                            }
                            advancedSafeBrowsingUrlSyncHandler.A08.A01("start_handling_lookup_response");
                            C122505pi c122505pi3 = advancedSafeBrowsingUrlSyncHandler.A09;
                            if (c31667EqU != null) {
                                strA0t = null;
                                if (c31667EqU == null) {
                                    c31402Em1A0w = c31667EqU.A0w();
                                    if (c31402Em1A0w == null) {
                                    }
                                    G1J g1j22 = new G1J(advancedSafeBrowsingUrlSyncHandler, ho8);
                                    C24750yX.A0G(obj2, 0);
                                    C122515pj c122515pj22 = c122505pi3.A03;
                                    ECr eCrA0022 = ECr.A00(g1j22, 102);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P22 = C18N.A0P(c122515pj22, 0);
                                    MailboxFutureImpl mailboxFutureImplA0622 = AbstractC62092re.A06(interfaceExecutorC879147rA0P22, eCrA0022);
                                    C18P.A1A(mailboxFutureImplA0622, interfaceExecutorC879147rA0P22, new GxI(c122515pj22, mailboxFutureImplA0622, obj2, strA0t2, strA0t, 5), false);
                                    if (immutableListA0x == null) {
                                    }
                                }
                            }
                        } else {
                            str = "SERVER_NO_DATA terminating server lookup";
                        }
                    } else if (immutableListA0x == null || immutableListA0x.isEmpty()) {
                        str = "CLIENT_RULESET_OUTDATED with null or empty upsertRulesets, so terminating server lookup";
                    } else {
                        advancedSafeBrowsingUrlSyncHandler.A00++;
                        C92434Tx c92434Tx = (C92434Tx) c03g.element;
                        advancedSafeBrowsingUrlSyncHandler.A08.A01("start_outdated_ruleset_storing");
                        gvI = new GvI(c92434Tx, advancedSafeBrowsingUrlSyncHandler, ho8, str5);
                    }
                    AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, ho8, str);
                    return;
                }
                if (!immutableListA0x.isEmpty()) {
                }
                if (gvI == null) {
                }
                break;
        }
    }
}
