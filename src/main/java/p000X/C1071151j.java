package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.DataSourceIdentifier;

/* renamed from: X.51j */
/* loaded from: classes4.dex */
public final class C1071151j {
    public final Context A00;
    public final FbUserSession A01;

    public C1071151j(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 2);
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    public final void A00(FbUserSession fbUserSession, EnumC32530FOg enumC32530FOg, DataSourceIdentifier dataSourceIdentifier, C2B8 c2b8, Long l, String str, String str2, int i, long j, long j2, boolean z) {
        C100454mZ c100454mZ = (C100454mZ) AbstractC29061Hl.A04(this.A00, fbUserSession, 98459);
        String str3 = c2b8._loggingName;
        String strAxF = dataSourceIdentifier.AxF();
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = Long.valueOf(j2);
        c100454mZ.A00("DataSourceLoadedLogger", "logDataSourceLoaded search_surface: %s search_funnel_id: %s query_string: %s data_source: %s start_time_ms: %d end_time_ms: %d load_status: %s results_count: %d is_result_used: %b", str3, l, str, strAxF, lValueOf, lValueOf2, enumC32530FOg._loggingName, Integer.valueOf(i), Boolean.valueOf(z));
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1748));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X(AbstractC50862Ofx.A00(5), lValueOf2);
            c62112rgA0A.A0L("is_result_used", Integer.valueOf(z ? 1 : 0));
            c62112rgA0A.A7f("load_status", enumC32530FOg._loggingName);
            c62112rgA0A.A6X("results_count", C18N.A0l(i));
            c62112rgA0A.A7f(C18M.A00(570), c2b8._loggingName);
            c62112rgA0A.A6X("start_time_ms", lValueOf);
            c62112rgA0A.A7f(C18M.A00(175), dataSourceIdentifier.AxF());
            c62112rgA0A.A7f("query_string", null);
            c62112rgA0A.A6X("search_funnel_id", l);
            c62112rgA0A.A7f("error_msg", str2);
            c62112rgA0A.A6X("query_string_length", Long.valueOf(str == null ? 0L : str.length()));
            c62112rgA0A.Beo();
        }
    }
}
