package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.C0180x551adfe2;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.C0181x193fa472;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes7.dex */
public final class ED3 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1614$t;
    public final Object A00;

    @NeverInline
    public ED3(Object obj, int i) {
        this.f1614$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x010b  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC62992t9 abstractC62992t9;
        Long lValueOf;
        ECS ecs;
        C1CI c1ciA07;
        Runnable runnableC36014HBi;
        ECS ecs2;
        StringBuilder sbA0k;
        String str;
        String strA0e;
        switch (this.f1614$t) {
            case 0:
                ((InterfaceC55862RrG) this.A00).C4W(null, "mailboxMedia.retrieveAttachmentMetadata was not run - potentially due to faulty mailbox object");
                return;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
                    return;
                }
                int integer = ecs.mResultSet.getInteger(0, 4);
                C124135su c124135su = ((C124145sv) this.A00).A00;
                c1ciA07 = C273418w.A07(c124135su.A02);
                runnableC36014HBi = new RunnableC36014HBi(c124135su, integer);
                c1ciA07.A06(runnableC36014HBi);
                return;
            case 2:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                C0CN c0cn = new C0CN();
                ECS ecs3 = (ECS) mailboxNullable2.value;
                if (ecs3 != null) {
                    c0cn.element = ecs3.mResultSet.getInteger(0, 0);
                }
                C5t4 c5t4 = (C5t4) this.A00;
                c1ciA07 = C273418w.A07(c5t4.A02);
                runnableC36014HBi = new RunnableC36029HBx(c5t4, c0cn);
                c1ciA07.A06(runnableC36014HBi);
                return;
            case 3:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || Long.valueOf(ecsA0e.mResultSet.getLong(0, 0)) == null) {
                    return;
                }
                C95174cw c95174cw = (C95174cw) this.A00;
                c95174cw.A06 = true;
                G0E g0e = (G0E) C273418w.A0D(c95174cw.A04);
                FbUserSession fbUserSession = c95174cw.A02;
                Context contextA0D = C18N.A0D();
                String str2 = ((FbUserSessionImpl) fbUserSession).A02;
                Fv7 fv7 = new Fv7(c95174cw);
                g0e.A00 = (C95214d3) AbstractC272018e.A07(contextA0D, 49455);
                String id = Calendar.getInstance().getTimeZone().getID();
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("userId", str2);
                C24750yX.A0F(id);
                C24750yX.A0G(id, 0);
                graphQlQueryParamSetA0U.A06(AbstractC22351AkC.A00(765), id);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30915Ee4.class, null, "DailyTimeLimit", null, "fbandroid", null, 1332172915, 0, 3092567710L, 3092567710L, false, true));
                C95214d3 c95214d3 = g0e.A00;
                if (c95214d3 == null) {
                    C24750yX.A0O("graphServiceObserverHolder");
                    throw C0RU.createAndThrow();
                }
                c95214d3.A09(fbUserSession, C34856GgX.A00, new C30363EJv(g0e, fv7, 1), c84793wtA0F, AbstractC93724aA.A00(1400), C273418w.A0E(g0e.A01));
                return;
            case 4:
                Boolean bool = (Boolean) obj;
                if (bool == null || !bool.booleanValue()) {
                    HRT.A00((HRT) this.A00, "Failed to delete session");
                    return;
                }
                ((InterfaceC36416HRw) this.A00).onSuccess();
                return;
            case 5:
                Boolean bool2 = (Boolean) obj;
                if (bool2 == null || !bool2.booleanValue()) {
                    HRT.A00((HRT) this.A00, "Failed to upsert session");
                    return;
                }
                ((InterfaceC36416HRw) this.A00).onSuccess();
                return;
            case 6:
                C34037G1f c34037G1f = (C34037G1f) obj;
                C24750yX.A0G(c34037G1f, 0);
                Number number = c34037G1f.A00;
                if (number != null) {
                    long jLongValue = number.longValue();
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    lValueOf = Long.valueOf(jLongValue);
                } else {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    lValueOf = null;
                }
                abstractC62992t9.set(lValueOf);
                return;
            case 7:
                ((Function1) this.A00).invoke(obj);
                return;
            case 8:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 == null || (ecs2 = (ECS) mailboxNullable3.value) == null) {
                    return;
                }
                final int integer2 = ecs2.mResultSet.getInteger(0, 5);
                final C124165sx c124165sx = ((C124175sy) this.A00).A00;
                c1ciA07 = (C1CI) c124165sx.A02.A00.get();
                runnableC36014HBi = new Runnable() { // from class: X.5t7
                    public static final String __redex_internal_original_name = "SupportChatsBadgeController$badgeCountUpdaterCallback$1$onCompletion$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c124165sx.A05(new C42271tO(integer2, "RED_WITH_TEXT"));
                    }
                };
                c1ciA07.A06(runnableC36014HBi);
                return;
            case 9:
                C34056G2g c34056G2g = (C34056G2g) obj;
                G1L g1l = (G1L) this.A00;
                Number number2 = c34056G2g.A00;
                Integer numA0r = number2 != null ? ECH.A0r(number2) : null;
                Number number3 = c34056G2g.A02;
                Integer numA0r2 = number3 != null ? ECH.A0r(number3) : null;
                Number number4 = c34056G2g.A01;
                Integer numA0r3 = number4 != null ? ECH.A0r(number4) : null;
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U2.A06("cursor", g1l.A01);
                graphQlQueryParamSetA0U2.A05("checksum", numA0r);
                graphQlQueryParamSetA0U2.A05("ruleset_checksum", numA0r3);
                graphQlQueryParamSetA0U2.A05(AbstractC93724aA.A00(1646), numA0r2);
                C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C31405Em6.class, null, "UrlLookupPreload", null, "fbandroid", null, -1601767685, 0, 2297608854L, 2297608854L, false, true));
                AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = g1l.A00;
                C93804aI c93804aI = advancedSafeBrowsingUrlSyncHandler.A07;
                c93804aI.A00();
                H8D h8d = new H8D(advancedSafeBrowsingUrlSyncHandler, 0);
                c93804aI.A01("start_request_to_server");
                C273418w.A0J(advancedSafeBrowsingUrlSyncHandler.A03, h8d, AbstractC93744aC.A0T(advancedSafeBrowsingUrlSyncHandler.A02, c84793wtA0F2));
                return;
            case 10:
                C58406TDl c58406TDl = (C58406TDl) obj;
                if (c58406TDl != null) {
                    G3W g3w = (G3W) this.A00;
                    Object obj2 = c58406TDl.A04;
                    String str3 = c58406TDl.A05;
                    String str4 = c58406TDl.A06;
                    Number number5 = c58406TDl.A01;
                    byte[] bArr = c58406TDl.A08;
                    Number number6 = c58406TDl.A00;
                    Number number7 = c58406TDl.A02;
                    Integer numA0r4 = number7 != null ? ECH.A0r(number7) : null;
                    List list = c58406TDl.A07;
                    Object obj3 = c58406TDl.A03;
                    AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler2 = g3w.A01;
                    HO8 ho8 = g3w.A02;
                    if (obj3 == null) {
                        if (number6 == null) {
                            strA0e = "ASB: Fail to generate UrlHash";
                        } else if (list == null || list.size() != 0) {
                            if (str3 == null || str3.length() == 0 || str4 == null || str4.length() == 0 || obj2 == null) {
                                AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler2);
                                if (C18N.A1X(C1CO.A03(), 72341985298489445L)) {
                                    sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("ASB: lookupRequest : ");
                                    sbA0k.append(obj2);
                                    sbA0k.append(" or oprfRequest:  ");
                                    sbA0k.append(str3);
                                    sbA0k.append(" or teeQuery: ");
                                    sbA0k.append(str4);
                                    str = " for LookupRequest";
                                }
                            } else {
                                C03G c03g = new C03G();
                                AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler2);
                                if (C18N.A1X(C1CO.A03(), 72341985298227298L)) {
                                    c03g.element = numA0r4;
                                }
                                AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler2);
                                if (C18N.A1X(C1CO.A03(), 72341985298620519L)) {
                                    c03g.element = null;
                                }
                                if (obj2 != null && str3 != null && str3.length() != 0 && str4 != null && str4.length() != 0) {
                                    AbstractC42681u7.A02(null, C0AQ.A02(AbstractC43031uk.A02(C0RG.A00), new C0180x551adfe2(CoroutineExceptionHandler.Key, advancedSafeBrowsingUrlSyncHandler2, ho8)), new C0181x193fa472(g3w.A00, advancedSafeBrowsingUrlSyncHandler2, ho8, number5, obj2, g3w.A03, str3, str4, null, c03g, bArr), ViewModelKt.getViewModelScope(advancedSafeBrowsingUrlSyncHandler2), 2);
                                    return;
                                }
                                AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler2);
                                if (C18N.A1X(C1CO.A03(), 72341985298489445L)) {
                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                    sbA0k2.append("lookupRequest : ");
                                    sbA0k2.append(obj2);
                                    sbA0k2.append(" or oprfRequest:  ");
                                    sbA0k2.append(str3);
                                    sbA0k2.append(" or teeQuery: ");
                                    sbA0k2.append(str4);
                                    strA0e = AnonymousClass001.A0e(" found null for LookupRequest", sbA0k2);
                                }
                            }
                            strA0e = "lookupRequest or oprfRequest or teeQuery found null for LookupRequest";
                        } else {
                            AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler2);
                            strA0e = "ASB: Fail to generate intermediateURLChunks";
                            if (C18N.A1X(C1CO.A03(), 72341985298489445L)) {
                                sbA0k = AnonymousClass001.A0n("ASB: Fail to generate intermediateURLChunks");
                                sbA0k.append(list);
                                strA0e = sbA0k.toString();
                                if (strA0e == null) {
                                }
                            }
                        }
                        AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler2, ho8, strA0e);
                        return;
                    }
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("ASB: Error raised from RetriveDataRequiredForURLServer ");
                    sbA0k.append(obj3);
                    str = "?.toString()";
                    sbA0k.append(str);
                    strA0e = sbA0k.toString();
                    if (strA0e == null) {
                    }
                    AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler2, ho8, strA0e);
                    return;
                }
                return;
            case 11:
                if (C18O.A1Y(obj, true)) {
                    C93804aI c93804aI2 = ((C33962Fyv) this.A00).A00.A07;
                    c93804aI2.A02("allow_deny_list_processing_succeeded", 1);
                    c93804aI2.A01("end_processing_allow_deny_list");
                    return;
                }
                return;
            default:
                Boolean bool3 = (Boolean) obj;
                HO7 ho7 = (HO7) this.A00;
                C24750yX.A0F(bool3);
                ho7.CQT(bool3.booleanValue());
                return;
        }
    }
}
