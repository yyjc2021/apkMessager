package p000X;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.HashMap;

/* renamed from: X.DJi */
/* loaded from: classes6.dex */
public final class C28037DJi implements InterfaceC44263Ktk {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public HashMap A04;

    @Override // p000X.InterfaceC44263Ktk
    public void ChF(InterfaceC36416HRw interfaceC36416HRw, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.A04;
        if (map.containsKey(str) && jElapsedRealtime - AnonymousClass001.A07(map.get(str)) < C18N.A0B(AbstractC93744aC.A0L(((C41593Jk9) this.A02.get()).A00), 36594564473358654L)) {
            interfaceC36416HRw.onSuccess();
            return;
        }
        map.put(str, Long.valueOf(jElapsedRealtime));
        String strA0g = C18O.A0g(C8A2.A01(str));
        C1OB c1obA02 = C1O9.A02(this.A01);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA0g, "thread_key"), graphQlQueryParamSetA0U, "data");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23620BFh.class, null, "LocationSharingOnDemandQuery", null, "fbandroid", null, -1277652884, 0, 981871341L, 981871341L, false, true));
        AbstractC93734aB.A1N(c84793wtA0F, 1645341882290020L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
        C1E6.A0C(this.A03, new C28533DcN(this, interfaceC36416HRw, 18), c85303yDA03);
    }
}
