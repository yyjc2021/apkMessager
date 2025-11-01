package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ked */
/* loaded from: classes8.dex */
public final class C43391Ked extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2555$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43391Ked(Object obj, Object obj2, Object obj3, String str, int i, boolean z) {
        super(0);
        this.f2555$t = i;
        this.A02 = obj;
        this.A04 = z;
        this.A01 = obj2;
        this.A00 = obj3;
        this.A03 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f2555$t) {
            case 0:
                C2JG c2jg = (C2JG) this.A01;
                c2jg.A00();
                C2JG c2jg2 = (C2JG) this.A00;
                boolean z = !C24750yX.areEqual(c2jg2.A00(), "");
                String str = this.A04 ? "" : this.A03;
                c2jg.A03(str);
                List listA0y = AbstractC165617oR.A0y((String) c2jg2.A00(), str);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : listA0y) {
                    if (((String) obj).length() > 0) {
                        arrayListA0t.add(obj);
                    }
                }
                AbstractC22354AkF.A1Y(AbstractC12100Xa.A0w(arrayListA0t), ((IKU) this.A02).A01, z);
                break;
            case 1:
                JWR jwr = (JWR) this.A02;
                if (this.A04) {
                    Context context = (Context) this.A01;
                    HYA hya = (HYA) this.A00;
                    String str2 = this.A03;
                    boolean zA1a = AbstractC22361AkM.A1a(context, hya, str2);
                    HXU.A00(context);
                    C37876HzS c37876HzSA00 = jwr.A00();
                    String str3 = jwr.A01;
                    if (str3 == null) {
                        str3 = "NULL";
                    }
                    String str4 = jwr.A00;
                    C273418w.A0C(c37876HzSA00.A00).markerStart(231933580);
                    C273418w.A0C(c37876HzSA00.A00).markerPoint(231933580, "editor_native_prefetch_start");
                    C273418w.A0C(c37876HzSA00.A00).markerAnnotate(231933580, "prefetch_session_id", "");
                    C273418w.A0C(c37876HzSA00.A00).markerAnnotate(231933580, "surface", str2);
                    QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c37876HzSA00.A00);
                    String strA00 = AbstractC93724aA.A00(309);
                    quickPerformanceLoggerA0C.markerAnnotate(231933580, strA00, str3);
                    C273418w.A0C(c37876HzSA00.A00).markerAnnotate(231933580, "cache_state", str4);
                    long jNanoTime = System.nanoTime() - AbstractC41546JjO.A00;
                    KQB kqb = new KQB();
                    kqb.A00 = jNanoTime;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String str5 = jwr.A02;
                    if (str5 != null) {
                        C08540Fu c08540FuA0E = C05A.A0E();
                        C24750yX.A0G(c08540FuA0E, zA1a ? 1 : 0);
                        Map mapA0y = AbstractC93754aD.A0y(AbstractC22351AkC.A00(68), c08540FuA0E, C18N.A17("launch_data_serialized", str5));
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        Boolean boolValueOf = Boolean.valueOf(zA1a);
                        linkedHashMapA10.putAll(mapA0y);
                        BitSet bitSetA1D = AbstractC93734aB.A1D(0);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (bitSetA1D.nextClearBit(0) < 0) {
                            throw AnonymousClass001.A0P("Missing required params");
                        }
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, K3H.A00);
                        }
                        C48944Ndo c48944Ndo = new C48944Ndo(boolValueOf, "com.bloks.www.screen_query.AEVTwoScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 86400L, zA1a);
                        C43432KfN c43432KfN = C43432KfN.A00;
                        C24750yX.A0G(c43432KfN, zA1a ? 1 : 0);
                        MJA mja = LG4.A0Y;
                        MJ6 mj6 = LG4.A0a;
                        Integer num = C0RG.A0C;
                        EnumC44982LFw enumC44982LFw = EnumC44982LFw.A06;
                        LFq lFq = LFq.A04;
                        c48944Ndo.A02(L7U.A02(mja, mj6, enumC44982LFw, new CdsOpenScreenCallerDismissCallback(new KKF(c43432KfN, 0)), num), hya, new C42745KJs(context, jwr, kqb), zA1a);
                    }
                    LAo lAoA00 = AbstractC44889LAi.A00(context, AbstractC93764aE.A08(context));
                    C37876HzS c37876HzSA002 = jwr.A00();
                    String str6 = jwr.A01;
                    if (str6 == null) {
                        str6 = "NULL";
                    }
                    String str7 = jwr.A00;
                    C273418w.A0C(c37876HzSA002.A00).markerStart(231933580, 10);
                    C273418w.A0C(c37876HzSA002.A00).markerPoint(231933580, 10, "editor_native_async_components_fetch_action_start");
                    C273418w.A0C(c37876HzSA002.A00).markerAnnotate(231933580, 10, "prefetch_session_id", "");
                    C273418w.A0C(c37876HzSA002.A00).markerAnnotate(231933580, 10, "surface", str2);
                    C273418w.A0C(c37876HzSA002.A00).markerAnnotate(231933580, 10, strA00, str6);
                    C273418w.A0C(c37876HzSA002.A00).markerAnnotate(231933580, 10, "cache_state", str7);
                    QuickPerformanceLogger quickPerformanceLoggerA0C2 = C273418w.A0C(c37876HzSA002.A00);
                    String strA002 = ECE.A00(651);
                    quickPerformanceLoggerA0C2.markerAnnotate(231933580, 10, strA002, "FROM_ENTRYPOINT");
                    HashMap mapA0w = AnonymousClass001.A0w();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
                    mapA0w.put(strA002, "FROM_ENTRYPOINT");
                    bitSetA1D2.set(0);
                    C42740KJn c42740KJn = new C42740KJn(0, context, jwr, kqb);
                    if (bitSetA1D2.nextClearBit(0) < 1) {
                        throw AnonymousClass001.A0P("Missing Required Props");
                    }
                    AbstractC165637oT.A0s(c42740KJn, "com.bloks.www.avatar.editor.native_prefetch.async", mapA0w, mapA0w2).A00(context, lAoA00);
                    break;
                }
                break;
            default:
                C41870Jqq.A01("aymh_log_into_another_account_clicked");
                C41968Jsf c41968Jsf = (C41968Jsf) this.A00;
                Context context2 = (Context) this.A01;
                boolean z2 = this.A04;
                String str8 = this.A03;
                C24750yX.A0G(context2, 0);
                Activity activityA00 = C41968Jsf.A00(context2);
                HashMap mapA0w3 = AnonymousClass001.A0w();
                Locale locale = AbstractC165617oR.A0A(activityA00).getLocales().get(0);
                C24750yX.A0F(locale);
                mapA0w3.put(C18M.A00(43), locale.toString());
                mapA0w3.put("is_caa_perf_enabled", true);
                mapA0w3.put("should_show_nested_nta_from_aymh", true);
                mapA0w3.put("family_device_id", AbstractC33121bL.A0B(activityA00));
                mapA0w3.put("device_id", AbstractC33121bL.A09());
                C273418w.A0G(AbstractC48598NBo.A00);
                mapA0w3.put("waterfall_id", C41599JkF.A00());
                String str9 = c41968Jsf.A02.A00;
                mapA0w3.put("calling_screen_id", str9);
                mapA0w3.put("should_use_caa_reg_experience", true);
                mapA0w3.put("layered_homepage_experiment_group", str8);
                MJA mja2 = LG4.A0Y;
                MJ6 mj62 = LG4.A0a;
                EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
                Integer num2 = C0RG.A0C;
                EnumC44982LFw enumC44982LFw2 = EnumC44982LFw.A06;
                LFq lFq2 = LFq.A04;
                LG4 lg4A00 = L7U.A00(mja2, mj62, lFq2, enumC44982LFw2, null, enumC39955Ixc, num2, false, true, false);
                if (z2) {
                    lg4A00 = L7U.A00(mja2, mj62, lFq2, EnumC44982LFw.A0A, null, enumC39955Ixc, num2, false, true, false);
                }
                C49946O5f c49946O5fA0a = AbstractC36438HSt.A0a(lg4A00);
                C36537HXq c36537HXq = new C36537HXq(null, 13784, 10);
                HashMap mapA01 = C3K5.A01(mapA0w3);
                HashMap mapA0w4 = AnonymousClass001.A0w();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                HashMap mapA0w5 = AnonymousClass001.A0w();
                c36537HXq.A0K();
                L7Y.A00(activityA00, c49946O5fA0a, c36537HXq, null, null, "com.bloks.www.caa.login.login_homepage", str9, arrayListA0t2, mapA0w5, mapA0w4, mapA01, 719983200, 32, false);
                break;
        }
        return C0Es.A00;
    }
}
