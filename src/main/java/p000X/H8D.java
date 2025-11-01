package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.plugins.menu.reportmenuitem.ReportMenuItemImplementation;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class H8D implements C4LW {

    /* renamed from: $t */
    public final int f2031$t;
    public final Object A00;

    public H8D(Object obj, int i) {
        this.f2031$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        switch (this.f2031$t) {
            case 0:
                ((AdvancedSafeBrowsingUrlSyncHandler) this.A00).A07.A04(false);
                return;
            case 1:
                C24750yX.A0G(th, 0);
                ((Function2) this.A00).invoke(null, th);
                return;
            case 2:
                C24750yX.A0G(th, 0);
                if (((Ffg) this.A00).A05 == null) {
                    C24750yX.A0O("fetcherCallback");
                    throw C0RU.createAndThrow();
                }
                return;
            case 3:
                C24750yX.A0G(th, 0);
                GBc.A00((GBc) this.A00, th.getMessage());
                return;
            case 4:
                EWr eWr = (EWr) this.A00;
                eWr.A03.setException(th);
                C83483uB c83483uB = eWr.A02;
                C28051Cd c28051Cd = C83483uB.A0W;
                C18N.A0I(c83483uB.A0A).softReport(AbstractC76793hO.A00(315), "handleIntentImpl failed", th);
                return;
            case 5:
                str = "NoteDeletionSubscriptionHandler";
                str2 = "error in note deletion subscription";
                break;
            case 6:
                str = "NotePromptDeletionSubscriptionHandler";
                str2 = "Error in note prompt deletion subscription";
                break;
            case 7:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("ReportMenuItemImplementation", "Error fetching thread key for report note", th);
                return;
            case 8:
            case 13:
            default:
                return;
            case 9:
            case 10:
                ((InterfaceC36355HPg) this.A00).C4R();
                return;
            case 11:
                ((C4EB) this.A00).DGl();
                return;
            case 12:
                AbstractC165617oR.A1Z((Function1) this.A00, false);
                return;
            case 14:
                ((InterfaceC36366HPr) this.A00).C4G();
                return;
        }
        C18960nH.A0E(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x0093 A[Catch: Exception -> 0x03ca, PHI: r8
      0x0093: PHI (r8v5 java.lang.String) = (r8v1 java.lang.String), (r8v6 java.lang.String) binds: [B:212:0x0091, B:210:0x008d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x03ca, blocks: (B:203:0x0061, B:205:0x006e, B:207:0x0076, B:209:0x0086, B:213:0x0093, B:215:0x009b, B:217:0x00ab, B:218:0x00b2, B:220:0x00c4, B:222:0x00cc, B:224:0x00dc, B:226:0x00ec, B:228:0x0128, B:229:0x0155, B:231:0x015e, B:232:0x0181, B:234:0x0193, B:327:0x0372, B:328:0x0381, B:330:0x0387, B:332:0x0396, B:333:0x03af, B:235:0x01a4, B:236:0x01b4), top: B:341:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01b8 A[PHI: r8
      0x01b8: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String), (r8v5 java.lang.String) binds: [B:212:0x0091, B:214:0x0099, B:216:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x024d  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException {
        HT4 ht4;
        HT4 ht4A0F;
        String str;
        String str2;
        HT4 ht4A0J;
        String strA0t;
        HT4 ht4A0J2;
        String strA0t2;
        Long lA0g;
        Function1 function1;
        Object objA0t;
        HT4 ht4A0J3;
        boolean z;
        HT4 ht42;
        TreeJNI treeJNIA0L;
        HT4 ht4A0F2;
        String strA0t3;
        String strA0t4;
        long jA07;
        C31405Em6 c31405Em6;
        Em5 em5;
        C31669EqW c31669EqW;
        Em5 em52;
        C31405Em6 c31405Em62;
        Em5 em53;
        switch (this.f2031$t) {
            case 0:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                try {
                    AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = (AdvancedSafeBrowsingUrlSyncHandler) this.A00;
                    C93804aI c93804aI = advancedSafeBrowsingUrlSyncHandler.A07;
                    c93804aI.A01("start_processing_response");
                    if (interfaceC50532OXf == null || (c31405Em62 = (C31405Em6) interfaceC50532OXf.BAr()) == null || (em53 = (Em5) c31405Em62.A0L(-2024087276, Em5.class, -1360386314)) == null || (strA0t4 = em53.A0t(-1349119146)) == null) {
                        strA0t4 = "";
                        if (interfaceC50532OXf != null) {
                            C31405Em6 c31405Em63 = (C31405Em6) interfaceC50532OXf.BAr();
                            jA07 = (c31405Em63 == null || (em52 = (Em5) c31405Em63.A0L(-2024087276, Em5.class, -1360386314)) == null) ? 0L : ECF.A07(em52, 115180);
                        }
                    }
                    long time = new Date().getTime() + TimeUnit.SECONDS.toMillis(jA07);
                    if (interfaceC50532OXf == null || (c31405Em6 = (C31405Em6) interfaceC50532OXf.BAr()) == null || (em5 = (Em5) c31405Em6.A0L(-2024087276, Em5.class, -1360386314)) == null || (c31669EqW = (C31669EqW) em5.A0L(-1335444549, C31669EqW.class, 1394957016)) == null) {
                        return;
                    }
                    String strA0i = C18P.A0i();
                    FbUserSession fbUserSession = advancedSafeBrowsingUrlSyncHandler.A02;
                    c93804aI.A03("qpl_join_id", strA0i);
                    C48c c48cA0A = C273418w.A0A(advancedSafeBrowsingUrlSyncHandler.A05);
                    C28051Cd c28051Cd = C1DM.A08;
                    String str3 = ((FbUserSessionImpl) fbUserSession).A00;
                    c48cA0A.CkF(C5S3.A08(str3), strA0i);
                    c48cA0A.CkF(C18O.A0K(C1DM.A08, str3), strA0t4);
                    c48cA0A.CkB(C18O.A0K(C1DM.A09, str3), time);
                    c48cA0A.commit();
                    if (c31669EqW.getBooleanValue(-2108175065)) {
                        c93804aI.A03("reset_decision", "true");
                        C122505pi c122505pi = advancedSafeBrowsingUrlSyncHandler.A09;
                        ED7 ed7 = new ED7(38, c31669EqW, advancedSafeBrowsingUrlSyncHandler);
                        C122515pj c122515pj = c122505pi.A03;
                        ECr eCr = new ECr((Function1) ed7, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c122515pj.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, EDK.A01(c122515pj, mailboxFutureImplA06, 60), false);
                    } else {
                        AdvancedSafeBrowsingUrlSyncHandler.A03(c31669EqW, advancedSafeBrowsingUrlSyncHandler);
                    }
                    if (c31669EqW.getBooleanValue(-977721795)) {
                        C122505pi c122505pi2 = advancedSafeBrowsingUrlSyncHandler.A09;
                        G1K g1k = new G1K(c31669EqW, advancedSafeBrowsingUrlSyncHandler);
                        C122515pj c122515pj2 = c122505pi2.A03;
                        ECr eCrA00 = ECr.A00(g1k, 103);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c122515pj2.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, eCrA00);
                        C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rARm2, EDK.A01(c122515pj2, mailboxFutureImplA062, 61), false);
                    } else {
                        AdvancedSafeBrowsingUrlSyncHandler.A08(advancedSafeBrowsingUrlSyncHandler, AbstractC165607oQ.A0x(c31669EqW, C31668EqV.class, 1112901213, -1068448124));
                    }
                    if (AbstractC165607oQ.A0x(c31669EqW, C31404Em4.class, -639357985, -2059684572).isEmpty()) {
                        return;
                    }
                    AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler);
                    if (C18N.A1X(C1CO.A03(), 72341985297703006L)) {
                        C122505pi c122505pi3 = advancedSafeBrowsingUrlSyncHandler.A09;
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c31669EqW, C31404Em4.class, -639357985, -2059684572);
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        Iterator<E> it = immutableListA0x.iterator();
                        while (it.hasNext()) {
                            C31404Em4 c31404Em4 = (C31404Em4) it.next();
                            String strA0t5 = c31404Em4.A0t(-664044242);
                            if (strA0t5 != null) {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                mapA0w.put("secure_channel_data", strA0t5);
                                mapA0w.put("ruleset_version", ECH.A0q(c31404Em4, -89362049));
                                builderA0x.add((Object) mapA0w);
                            }
                        }
                        C122515pj c122515pj3 = c122505pi3.A03;
                        ImmutableList immutableListBuild = builderA0x.build();
                        C35677Gya c35677Gya = C35677Gya.A00;
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c122515pj3, 0);
                        MailboxFutureImpl mailboxFutureImplA063 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c35677Gya);
                        C18P.A1A(mailboxFutureImplA063, interfaceExecutorC879147rA0P, new EDN(43, mailboxFutureImplA063, c122515pj3, immutableListBuild), false);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    DirectReports.A01(AbstractC93724aA.A00(109), "Error while processing preload graphql response");
                    AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler2 = (AdvancedSafeBrowsingUrlSyncHandler) this.A00;
                    AdvancedSafeBrowsingUrlSyncHandler.A09(advancedSafeBrowsingUrlSyncHandler2, e, 970334098);
                    advancedSafeBrowsingUrlSyncHandler2.A07.A04(false);
                    return;
                }
            case 1:
                ((Function2) this.A00).invoke(obj, null);
                return;
            case 2:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C31417EmI c31417EmI = null;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0F = AbstractC165607oQ.A0F(ht4, C31418EmJ.class, 1883466175)) != null) {
                    c31417EmI = (C31417EmI) ht4A0F.A0L(-153788555, C31417EmI.class, 1577172042);
                }
                HOC hoc = ((Ffg) this.A00).A05;
                if (hoc == null) {
                    C24750yX.A0O("fetcherCallback");
                    throw C0RU.createAndThrow();
                }
                hoc.CXs(c31417EmI);
                return;
            case 3:
                ReachabilitySettingsData reachabilitySettingsData = (ReachabilitySettingsData) obj;
                if (reachabilitySettingsData == null) {
                    onFailure(AnonymousClass001.A0P("Fetch reachability settings server error."));
                    return;
                }
                GBc gBc = (GBc) this.A00;
                H96 h96 = new H96(gBc, reachabilitySettingsData);
                CIM cim = (CIM) C273418w.A0D(gBc.A05);
                CallerContext callerContextA0B = CallerContext.A0B("ReachabilitySettingsPresenter");
                ImmutableList immutableListA0y = AbstractC93734aB.A0y("MESSAGING_REACHABILITY_SETTINGS");
                C08540Fu c08540FuA0E = C05A.A0E();
                AbstractC22360AkL.A1N(callerContextA0B, c08540FuA0E);
                cim.A00().A06(callerContextA0B, h96, "msgr_android_linking_cache_mwb_reachability_settings", immutableListA0y, c08540FuA0E);
                return;
            case 4:
                ((EWr) this.A00).A03.set(obj);
                return;
            case 5:
                HT4 ht43 = (HT4) obj;
                Long lA0g2 = (ht43 == null || (ht4A0J = C18N.A0J(ht43, EoL.class, -1233906192, 562301273)) == null || (strA0t = ht4A0J.A0t(2129224840)) == null) ? null : AbstractC18180ln.A0g(strA0t);
                str = "NoteDeletionSubscriptionHandler";
                if (lA0g2 != null) {
                    ((EB7) C273418w.A0D(((C32722Fa7) this.A00).A02)).ANa(lA0g2.longValue());
                    return;
                } else {
                    str2 = "received null note id in note deletion subscription";
                    C18960nH.A0E(str, str2);
                    return;
                }
            case 6:
                HT4 ht44 = (HT4) obj;
                if (ht44 != null && (ht4A0J2 = C18N.A0J(ht44, C31536EoN.class, 1473302570, 1503276641)) != null && (strA0t2 = ht4A0J2.A0t(713150921)) != null && (lA0g = AbstractC18180ln.A0g(strA0t2)) != null) {
                    AbstractC22352AkD.A1V(this.A00, lA0g);
                    return;
                }
                str = "NotePromptDeletionSubscriptionHandler";
                str2 = "Received null note id in note prompt deletion subscription";
                C18960nH.A0E(str, str2);
                return;
            case 7:
                ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey != null) {
                    ReportMenuItemImplementation reportMenuItemImplementation = (ReportMenuItemImplementation) this.A00;
                    HRJ hrj = (HRJ) C273318u.A05(reportMenuItemImplementation.A00, 65696);
                    C0X0 c0x0 = reportMenuItemImplementation.A01;
                    Note note = reportMenuItemImplementation.A03;
                    hrj.D9o(c0x0, threadKey, note != null ? Long.valueOf(note.A05) : null);
                    return;
                }
                return;
            case 8:
                HT4 ht45 = (HT4) obj;
                function1 = (Function1) this.A00;
                objA0t = (ht45 == null || (ht4A0J3 = C18N.A0J(ht45, C31543EoU.class, -130116481, -2058624405)) == null) ? null : ht4A0J3.A0t(288754999);
                function1.invoke(objA0t);
                return;
            case 9:
            case 10:
            default:
                ((InterfaceC36355HPg) this.A00).onSuccess();
                return;
            case 11:
                ((C4EB) this.A00).DGl();
                return;
            case 12:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht42 = (HT4) abstractC1519679d2.A03) == null || (treeJNIA0L = ht42.A0L(-1095385990, C31555Eog.class, -280117703)) == null) {
                    function1 = (Function1) this.A00;
                    z = false;
                    objA0t = Boolean.valueOf(z);
                } else {
                    z = true;
                    if (treeJNIA0L.getBooleanValue(-1867169789)) {
                        function1 = (Function1) this.A00;
                    }
                    objA0t = Boolean.valueOf(z);
                }
                function1.invoke(objA0t);
                return;
            case 13:
                HT4 ht46 = (HT4) ((AbstractC1519679d) obj).A03;
                if (ht46 == null || ht46.A0L(-1857078588, C31556Eoh.class, 1909100040) == null) {
                    return;
                }
                GAS gas = (GAS) this.A00;
                Boolean boolA0n = AbstractC22355AkG.A0n(ht46.A0L(-1857078588, C31556Eoh.class, 1909100040), -595191566);
                Function function = gas.A00;
                if (function != null) {
                    function.apply(boolA0n);
                    return;
                }
                return;
            case 14:
                HT4 ht47 = (HT4) ECI.A0v(obj);
                if (ht47 != null && (ht4A0F2 = AbstractC165607oQ.A0F(ht47, C31570Eov.class, -1992230190)) != null && (strA0t3 = ht4A0F2.A0t(15667866)) != null) {
                    try {
                        JSONObject jSONObjectA18 = C18N.A18(strA0t3);
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        Iterator<String> itKeys = jSONObjectA18.keys();
                        while (itKeys.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(itKeys);
                            JSONArray jSONArray = jSONObjectA18.getJSONArray(strA0h);
                            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                String string = jSONArray.getString(i);
                                C24750yX.A0C(string);
                                linkedHashSetA1B.add(string);
                            }
                            linkedHashMapA10.put(strA0h, linkedHashSetA1B);
                        }
                        ((InterfaceC36366HPr) this.A00).CCz(linkedHashMapA10);
                        return;
                    } catch (Exception unused) {
                    }
                }
                ((InterfaceC36366HPr) this.A00).C4G();
                return;
        }
    }
}
