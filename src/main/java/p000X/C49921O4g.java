package p000X;

import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.RegularImmutableMap;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.O4g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49921O4g implements C4LW {

    /* renamed from: $t */
    public final int f2995$t;
    public final Object A00;
    public final String A01;

    public C49921O4g(String str, Object obj, int i) {
        this.f2995$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        char c;
        String message;
        Object[] objArr;
        String str;
        String message2;
        switch (this.f2995$t) {
            case 0:
                C46857MTc c46857MTc = (C46857MTc) this.A00;
                String str2 = this.A01;
                ConcurrentHashMap concurrentHashMap = c46857MTc.A03;
                if (concurrentHashMap.get(str2) != null) {
                    concurrentHashMap.remove(str2);
                    return;
                }
                return;
            case 1:
                C18960nH.A0J(LtJ.__redex_internal_original_name, "Failed to get secure family id", th);
                C46193Lt3.A06(((C48250Mxy) this.A00).A00, "", this.A01);
                return;
            case 2:
                C18960nH.A0J(C46178Lso.__redex_internal_original_name, "Failed to get secure family id", th);
                C46178Lso.A07((C46178Lso) this.A00, "", this.A01);
                return;
            case 3:
                C48093MtX.A00((C48093MtX) this.A00, C18N.A0g(), this.A01);
                return;
            case 4:
                C24750yX.A0G(th, 0);
                C273418w.A0C(((C27277Crq) this.A00).A02).markerEnd(416682160, this.A01.hashCode(), th instanceof CancellationException ? (short) 4 : (short) 87);
                return;
            case 5:
                c = 0;
                C24750yX.A0G(th, 0);
                message = th.getMessage();
                objArr = new Object[1];
                str = "logCtaClickEvent is failed.";
                break;
            case 6:
                c = 0;
                C24750yX.A0G(th, 0);
                message = th.getMessage();
                objArr = new Object[1];
                str = "logThreadViewXmaImpression is failed.";
                break;
            default:
                C24750yX.A0G(th, 0);
                GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                C71T c71t = (C71T) this.A00;
                NLJ nlj = (NLJ) C273418w.A0D(c71t.A00);
                String str3 = this.A01;
                if (graphQLErrorFromException == null || (message2 = graphQLErrorFromException.description) == null) {
                    message2 = th.getMessage();
                }
                nlj.A02(str3, message2);
                C273418w.A0C(c71t.A02).markerEnd(625161889, str3.hashCode(), th instanceof CancellationException ? (short) 4 : (short) 87);
                return;
        }
        objArr[c] = str;
        C18960nH.A0N("ChatEntityLogger", message, objArr);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        TreeJNI treeJNIA0L;
        C62112rg c62112rgA0A;
        String str;
        String str2;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int iHashCode;
        short s;
        switch (this.f2995$t) {
            case 0:
                return;
            case 1:
                C65592y4 c65592y4 = (C65592y4) obj;
                C46193Lt3.A06(((C48250Mxy) this.A00).A00, c65592y4 != null ? c65592y4.A03 : "", this.A01);
                return;
            case 2:
                C65592y4 c65592y42 = (C65592y4) obj;
                C46178Lso.A07((C46178Lso) this.A00, c65592y42 != null ? c65592y42.A03 : "", this.A01);
                return;
            case 3:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C48093MtX.A00((C48093MtX) this.A00, (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht4.A0L(-2102962305, C45614Lgv.class, 1082263579)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0L, -892481550), this.A01);
                return;
            case 4:
                BTP btp = (BTP) obj;
                if (btp != null) {
                    Object obj2 = btp.A00;
                    C27277Crq c27277Crq = (C27277Crq) this.A00;
                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C273418w.A0D(c27277Crq.A02);
                    if (obj2 == null) {
                        quickPerformanceLogger.markerEnd(416682160, this.A01.hashCode(), (short) 2);
                        return;
                    }
                    int iHashCode2 = this.A01.hashCode();
                    quickPerformanceLogger.markerPoint(416682160, iHashCode2, obj2.toString(), btp.A02);
                    C273418w.A0C(c27277Crq.A02).markerEnd(416682160, iHashCode2, (short) 87);
                    return;
                }
                return;
            case 5:
                Map map = (Map) obj;
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "chat_entity_click");
                if (!c62112rgA0A.isSampled() || map == null) {
                    str = "ChatEntityLogger";
                    str2 = "logCtaClickEvent - result is null.";
                    C18960nH.A0E(str, str2);
                    return;
                }
                Object obj3 = map.get("ENTITY_ID");
                if (obj3 == null) {
                    throw AnonymousClass001.A0O();
                }
                c62112rgA0A.A7f("entity_id", (String) obj3);
                MKB[] mkbArrValues = MKB.values();
                String strA0c = AnonymousClass001.A0c("ENTITY_TYPE", map);
                c62112rgA0A.A5q(mkbArrValues[strA0c != null ? Integer.parseInt(strA0c) : 0], "entity_type");
                c62112rgA0A.A6X("tap_surface_type", 3L);
                c62112rgA0A.A7f("thread_id", this.A01);
                c62112rgA0A.A6Z("extra", RegularImmutableMap.A03);
                c62112rgA0A.Beo();
                return;
            case 6:
                Map map2 = (Map) obj;
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(343));
                if (!c62112rgA0A.isSampled() || map2 == null) {
                    str = "ChatEntityLogger";
                    str2 = "logThreadViewXmaImpression - result is null.";
                    C18960nH.A0E(str, str2);
                    return;
                }
                Object obj4 = map2.get("ENTITY_ID");
                if (obj4 == null) {
                    throw AnonymousClass001.A0O();
                }
                c62112rgA0A.A7f("entity_id", (String) obj4);
                c62112rgA0A.A6X("entity_type", Long.valueOf(AbstractC22360AkL.A0A(AnonymousClass001.A0c("ENTITY_TYPE", map2))));
                c62112rgA0A.A6Z("extra", RegularImmutableMap.A03);
                c62112rgA0A.A7f("thread_id", this.A01);
                c62112rgA0A.Beo();
                return;
            default:
                BTP btp2 = (BTP) obj;
                if (btp2 != null) {
                    Object obj5 = btp2.A00;
                    C71T c71t = (C71T) this.A00;
                    NLJ nlj = (NLJ) C273418w.A0D(c71t.A00);
                    if (obj5 != null) {
                        String str3 = this.A01;
                        nlj.A02(str3, obj5.toString());
                        quickPerformanceLoggerA0C = C273418w.A0C(c71t.A02);
                        iHashCode = str3.hashCode();
                        s = 87;
                    } else {
                        String str4 = this.A01;
                        AbstractCollection abstractCollection = (AbstractCollection) btp2.A01;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(abstractCollection);
                        Iterator it = abstractCollection.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(((Sticker) it.next()).A0D);
                        }
                        C24750yX.A0G(str4, 0);
                        if (NLJ.A01()) {
                            NLJ.A00(new BSi(C0RG.A00, str4, null, arrayListA1R, 16, C273418w.A00(nlj.A00)), nlj);
                        }
                        quickPerformanceLoggerA0C = C273418w.A0C(c71t.A02);
                        iHashCode = str4.hashCode();
                        s = 2;
                    }
                    quickPerformanceLoggerA0C.markerEnd(625161889, iHashCode, s);
                    return;
                }
                return;
        }
    }
}
