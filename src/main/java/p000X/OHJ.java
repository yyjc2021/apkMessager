package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.bugreporter.core.model.BugReport;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OHJ implements Callable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ C52W A03;
    public final /* synthetic */ FN1 A04;
    public final /* synthetic */ ImmutableMap A05;
    public final /* synthetic */ ImmutableSet A06;
    public final /* synthetic */ ImmutableSet A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ List A0A;
    public final /* synthetic */ Map A0B;

    public OHJ(Context context, Uri uri, C52W c52w, FN1 fn1, ImmutableMap immutableMap, ImmutableSet immutableSet, ImmutableSet immutableSet2, String str, String str2, List list, Map map, long j) {
        this.A03 = c52w;
        this.A00 = j;
        this.A08 = str;
        this.A04 = fn1;
        this.A09 = str2;
        this.A0A = list;
        this.A02 = uri;
        this.A01 = context;
        this.A05 = immutableMap;
        this.A06 = immutableSet;
        this.A07 = immutableSet2;
        this.A0B = map;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        C52W c52w = this.A03;
        C48409N3p c48409N3pA01 = C52W.A01(c52w);
        long j = this.A00;
        String str = this.A08;
        FN1 fn1 = this.A04;
        c48409N3pA01.A05(fn1, str, this.A09, j);
        ArrayList arrayListA06 = C52W.A06(this.A0A);
        NP9 np9 = (NP9) C273418w.A0D(c52w.A0A);
        Context context = this.A01;
        ImmutableMap immutableMap = this.A05;
        ImmutableSet immutableSet = this.A06;
        ImmutableSet immutableSet2 = this.A07;
        ImmutableSet immutableSetA08 = ImmutableSet.A08(c52w.A0Q);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableSetA08);
        AbstractC22360AkL.A1P(immutableSet, immutableSet2);
        C24750yX.A0G(fn1, 9);
        C24750yX.A0G(str, 14);
        C48677NGu c48677NGuA05 = np9.A05(context, null, fn1, immutableMap, immutableSet, immutableSet2, immutableSetA08, null, "624618737631578", "", "", str, arrayListA06, arrayListA0y, j);
        c48677NGuA05.A05(this.A0B);
        return new BugReport(c48677NGuA05);
    }
}
