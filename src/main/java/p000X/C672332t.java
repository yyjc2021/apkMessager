package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.32t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672332t extends C0JW {
    public AbstractC38141kx A00;
    public AbstractC38141kx A01;
    public Boolean A02;
    public Boolean A03;
    public Integer A04;
    public Integer A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C672332t A00(HashMap map) {
        Long lA0l;
        boolean z;
        LN9 ln9;
        LNA lna;
        LNA lna2;
        LN9 ln92;
        LN9 ln93;
        String strA02 = A02("callsite_action_path", map);
        String strA022 = A02("callsite_infra_version", map);
        String strA023 = A02("callsite_tracking_code_path", map);
        String strA024 = A02("component_stack", map);
        String strA025 = A02("pigeon_reserved_keyword_module", map);
        String strA026 = A02(TraceFieldType.AdhocEventName, map);
        String strA027 = A02("event_trace_id", map);
        String strA028 = A02("graphql_comment_id", map);
        Boolean boolA01 = A01("has_impression", map);
        Object obj = map.get("impression_to_click_delta");
        Integer numValueOf = null;
        if ((obj instanceof LN9) && (ln93 = (LN9) obj) != null) {
            numValueOf = Integer.valueOf(ln93.A00);
        }
        Boolean boolA012 = A01("is_from_wrapper_handler", map);
        boolean zBooleanValue = boolA012 != null ? boolA012.booleanValue() : false;
        Boolean boolA013 = A01("is_konmari_migration", map);
        Boolean boolA014 = A01("is_open_application", map);
        boolean zBooleanValue2 = boolA014 != null ? boolA014.booleanValue() : false;
        String strA029 = A02("browser_metrics_join_key", map);
        Object obj2 = map.get("log_context_hash");
        if (!(obj2 instanceof LN9) || (ln92 = (LN9) obj2) == null) {
            lA0l = null;
        } else {
            int i = ln92.A00;
            if (Integer.valueOf(i) != null) {
                lA0l = C18N.A0l(i);
            }
        }
        String strA0210 = A02("log_context_keys", map);
        String strA0211 = A02("pigeon_reserved_keyword_obj_id", map);
        String strA0212 = A02("pigeon_reserved_keyword_obj_type", map);
        Object obj3 = map.get("tracking");
        AbstractC38141kx abstractC38141kx = null;
        if ((obj3 instanceof LNA) && (lna2 = (LNA) obj3) != null) {
            abstractC38141kx = lna2.A00;
        }
        Object obj4 = map.get("tracking_nodes");
        AbstractC38141kx abstractC38141kx2 = null;
        if ((obj4 instanceof LNA) && (lna = (LNA) obj4) != null) {
            abstractC38141kx2 = lna.A00;
        }
        String strA0213 = A02("ads_navigation_url", map);
        String strA0214 = A02("use_shadow_click", map);
        String strA0215 = A02("view_model_provider", map);
        Boolean boolA015 = A01("enable_inline_comment_data", map);
        boolean zBooleanValue3 = boolA015 != null ? boolA015.booleanValue() : false;
        Object obj5 = map.get("video_click_video_elapsed_time");
        Integer numValueOf2 = null;
        if ((obj5 instanceof LN9) && (ln9 = (LN9) obj5) != null) {
            numValueOf2 = Integer.valueOf(ln9.A00);
        }
        AbstractC38141kx abstractC38141kx3 = null;
        String str = null;
        C672332t c672332t = new C672332t();
        c672332t.A07 = strA02;
        c672332t.A08 = strA022;
        c672332t.A09 = strA023;
        c672332t.A0A = strA024;
        c672332t.A0B = strA025;
        c672332t.A0C = strA026;
        c672332t.A0D = strA027;
        c672332t.A0E = strA028;
        c672332t.A02 = boolA01;
        c672332t.A04 = numValueOf;
        c672332t.A0F = null;
        c672332t.A0O = zBooleanValue;
        c672332t.A03 = boolA013;
        c672332t.A0P = zBooleanValue2;
        c672332t.A0G = strA029;
        c672332t.A06 = lA0l;
        c672332t.A0H = strA0210;
        c672332t.A0I = strA0211;
        c672332t.A0J = strA0212;
        c672332t.A00 = abstractC38141kx;
        c672332t.A01 = abstractC38141kx2;
        c672332t.A0K = strA0213;
        c672332t.A0L = strA0214;
        c672332t.A0M = strA0215;
        c672332t.A05 = numValueOf2;
        c672332t.A0N = zBooleanValue3;
        if (abstractC38141kx != null) {
            str = "tracking";
            abstractC38141kx3 = abstractC38141kx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            z = true;
        } else {
            z = false;
        }
        boolean z2 = false;
        if (z && "tracking".equalsIgnoreCase(str) && abstractC38141kx3 != null && abstractC38141kx3.A08() != 0) {
            AbstractC38141kx abstractC38141kxA0E = abstractC38141kx3.A0E(0);
            if (abstractC38141kxA0E != null) {
                if (C18N.A18(abstractC38141kxA0E.A0L()).getString("ei") == null) {
                    AbstractC38141kx abstractC38141kxA0E2 = abstractC38141kx3.A0E(abstractC38141kx3.A08() - 1);
                    if (abstractC38141kxA0E2 != null) {
                        try {
                            if (C18N.A18(abstractC38141kxA0E2.A0L()).getString("ei") != null) {
                            }
                        } catch (JSONException unused) {
                        }
                    }
                }
                z2 = true;
            }
        }
        c672332t.A0Q = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c672332t;
    }

    public static final Boolean A01(String str, HashMap map) {
        LN8 ln8;
        Object obj = map.get(str);
        if (!(obj instanceof LN8) || (ln8 = (LN8) obj) == null) {
            return null;
        }
        return Boolean.valueOf(ln8.A00);
    }

    public static final String A02(String str, HashMap map) {
        LNC lnc;
        Object obj = map.get(str);
        if (!(obj instanceof LNC) || (lnc = (LNC) obj) == null) {
            return null;
        }
        return lnc.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C672332t) {
                C672332t c672332t = (C672332t) obj;
                if (!C24750yX.areEqual(this.A07, c672332t.A07) || !C24750yX.areEqual(this.A08, c672332t.A08) || !C24750yX.areEqual(this.A09, c672332t.A09) || !C24750yX.areEqual(this.A0A, c672332t.A0A) || !C24750yX.areEqual(this.A0B, c672332t.A0B) || !C24750yX.areEqual(this.A0C, c672332t.A0C) || !C24750yX.areEqual(this.A0D, c672332t.A0D) || !C24750yX.areEqual(this.A0E, c672332t.A0E) || !C24750yX.areEqual(this.A02, c672332t.A02) || !C24750yX.areEqual(this.A04, c672332t.A04) || !C24750yX.areEqual(this.A0F, c672332t.A0F) || this.A0O != c672332t.A0O || !C24750yX.areEqual(this.A03, c672332t.A03) || this.A0P != c672332t.A0P || !C24750yX.areEqual(this.A0G, c672332t.A0G) || !C24750yX.areEqual(this.A06, c672332t.A06) || !C24750yX.areEqual(this.A0H, c672332t.A0H) || !C24750yX.areEqual(this.A0I, c672332t.A0I) || !C24750yX.areEqual(this.A0J, c672332t.A0J) || !C24750yX.areEqual(this.A00, c672332t.A00) || !C24750yX.areEqual(this.A01, c672332t.A01) || !C24750yX.areEqual(this.A0K, c672332t.A0K) || !C24750yX.areEqual(this.A0L, c672332t.A0L) || !C24750yX.areEqual(this.A0M, c672332t.A0M) || !C24750yX.areEqual(this.A05, c672332t.A05) || this.A0N != c672332t.A0N) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (((((((((((((((((((AbstractC56782gY.A01((AbstractC56782gY.A01(((((((((((((((((((((((C18P.A05(this.A07) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0E)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A0F)) * 31) + AbstractC56782gY.A00()) * 31, this.A0O) + AnonymousClass001.A00(this.A03)) * 31, this.A0P) + C18P.A05(this.A0G)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0J)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A0K)) * 31) + C18P.A05(this.A0L)) * 31) + C18P.A05(this.A0M)) * 31;
        Integer num = this.A05;
        return ((iA01 + (num != null ? num.hashCode() : 0)) * 31) + AbstractC56782gY.A02(this.A0N);
    }
}
