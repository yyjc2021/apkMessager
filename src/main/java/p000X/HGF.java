package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGF implements Callable {

    /* renamed from: $t */
    public final int f2060$t;
    public final Object A00;
    public final String A01;

    public HGF(String str, Object obj, int i) {
        this.f2060$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        if (this.f2060$t != 0) {
            return ((GJ4) this.A00).A04.D02(null, this.A01);
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        try {
            C35317Gpz c35317Gpz = (C35317Gpz) this.A00;
            FbUserSession fbUserSession = c35317Gpz.A01;
            String str = this.A01;
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            try {
                GHt gHt = c35317Gpz.A03;
                Context context = c35317Gpz.A00;
                String str2 = c35317Gpz.A06;
                String str3 = c35317Gpz.A05;
                C24750yX.A0G(fbUserSession, 0);
                AbstractC93764aE.A0k(1, context, str2, str3);
                ListenableFuture listenableFuture = gHt.A00;
                if (listenableFuture != null && AbstractC85763z2.A02(listenableFuture)) {
                    listenableFuture.cancel(true);
                }
                AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16397);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(28);
                c58472jeA0H.A0A("query", str);
                c58472jeA0H.A09("limit", 30);
                c58472jeA0H.A0B("searchable_entity_types", C24750yX.A07(str2));
                c58472jeA0H.A07("verified_entities_only", true);
                c58472jeA0H.A0A("reportable_entity_id", str3);
                C64352vo c64352voA00 = C64352vo.A00(50);
                c64352voA00.A02(c58472jeA0H, "input");
                C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                long j = GHt.A01;
                c84793wtA00.A0C(j);
                c84793wtA00.A0B(j);
                C85303yD c85303yDA0A = ECG.A0A(fbUserSession, c84793wtA00);
                gHt.A00 = c85303yDA0A;
                immutableListM410of2 = (ImmutableList) C2AA.A02(ECW.A01(new C22383Akj(29, fbUserSession, gHt), 20), c85303yDA0A, anonymousClass469).get();
            } catch (Exception e) {
                C18960nH.A0I("EvidenceProfileServerDataSource", "Exception during filtering", e);
            }
            C24750yX.A0F(immutableListM410of2);
            immutableListM410of = immutableListM410of2;
        } catch (Exception e2) {
            C18960nH.A0H("EvidenceProfileServerDataSource", "Exception loading non contacts", e2);
        }
        C35317Gpz c35317Gpz2 = (C35317Gpz) this.A00;
        c35317Gpz2.A04.BzG(ECG.A0Z(immutableListM410of), c35317Gpz2, null, this.A01);
        return null;
    }
}
