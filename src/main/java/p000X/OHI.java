package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.core.model.BugReport;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OHI implements Callable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Bundle A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ NE8 A03;
    public final /* synthetic */ C52W A04;
    public final /* synthetic */ InterfaceC50562OYs A05;
    public final /* synthetic */ ImmutableMap A06;
    public final /* synthetic */ ImmutableSet A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ Map A0A;

    public OHI(Bundle bundle, FbUserSession fbUserSession, NE8 ne8, C52W c52w, InterfaceC50562OYs interfaceC50562OYs, ImmutableMap immutableMap, ImmutableSet immutableSet, String str, String str2, Map map, long j) {
        this.A04 = c52w;
        this.A02 = fbUserSession;
        this.A00 = j;
        this.A05 = interfaceC50562OYs;
        this.A03 = ne8;
        this.A01 = bundle;
        this.A06 = immutableMap;
        this.A07 = immutableSet;
        this.A08 = str;
        this.A0A = map;
        this.A09 = str2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        C52W c52w = this.A04;
        NKY nky = (NKY) C273418w.A0D(c52w.A08);
        long j = this.A00;
        AbstractC93744aC.A0O(nky.A00).flowMarkPoint(NKY.A00(nky, j), "BuildReportWriter");
        C0M4 c0m4 = c52w.A09.A00;
        AbstractC44813L6s.A0D(c0m4).A02(j, "bug_report_build_start");
        NP9 np9 = (NP9) C273418w.A0D(c52w.A0A);
        String strAfl = this.A05.Afl();
        if (strAfl == null) {
            strAfl = "";
        }
        NE8 ne8 = this.A03;
        List list = ne8.A0R;
        C24750yX.A0B(list);
        Bundle bundle = this.A01;
        Object obj = ne8.A0N.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableMap immutableMap = this.A06;
        C24750yX.A0F(immutableMap);
        ImmutableSet immutableSet = this.A07;
        C24750yX.A0F(immutableSet);
        ImmutableSet immutableSet2 = ne8.A0A;
        C24750yX.A0B(immutableSet2);
        ImmutableSet immutableSetA08 = ImmutableSet.A08(c52w.A0Q);
        C24750yX.A0C(immutableSetA08);
        FN1 fn1 = ne8.A05;
        C24750yX.A0B(fn1);
        String str = ne8.A0H;
        C48677NGu c48677NGuA05 = np9.A05((Context) obj, bundle, fn1, immutableMap, immutableSet, immutableSet2, immutableSetA08, ne8.A0B, strAfl, str, ne8.A0K, this.A08, list, ne8.A0S, j);
        c48677NGuA05.A0r = ne8.A0L;
        c48677NGuA05.A05 = ne8.A01;
        c48677NGuA05.A0A = ne8.A04;
        c48677NGuA05.A05(this.A0A);
        c48677NGuA05.A0Z = this.A09;
        c48677NGuA05.A14 = ne8.A0U;
        c48677NGuA05.A0K = ne8.A0C;
        c48677NGuA05.A04 = ne8.A00;
        BugReport bugReport = new BugReport(c48677NGuA05);
        AbstractC44813L6s.A0D(c0m4).A02(j, "bug_report_build_end");
        return bugReport;
    }
}
