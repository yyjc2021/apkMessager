package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class GmO implements C4KW {
    public static final String __redex_internal_original_name = "GqlMontageListLoader";
    public Context A00;
    public C4G2 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public AtomicBoolean A08;

    public static final void A00(FbUserSession fbUserSession, C476327u c476327u, GmO gmO, C64N c64n) {
        MontageMetadata montageMetadata;
        AtomicBoolean atomicBoolean = gmO.A08;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        H98 h98A00 = C64N.A02(c64n).A00();
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            h98A00 = C64N.A02(c64n).A00();
            try {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                Iterator itA0u = C18O.A0u(c64n.A07);
                while (itA0u.hasNext()) {
                    C32746Faj c32746Faj = (C32746Faj) itA0u.next();
                    if (!((C57792iM) c64n.A02.get()).A04(c32746Faj.A03.f3830id)) {
                        builderA0x.add((Object) c32746Faj);
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                if (h98A00 != null) {
                    h98A00.close();
                }
                C4GG c4ggA0e = C18N.A0e(immutableListA01);
                while (c4ggA0e.hasNext()) {
                    MontageBucketPreview montageBucketPreview = ((C32746Faj) c4ggA0e.next()).A02;
                    if (montageBucketPreview != null) {
                        builder.add((Object) montageBucketPreview);
                    }
                }
                ImmutableList immutableListA012 = C1C4.A01(builder);
                if (h98A00 != null) {
                    h98A00.close();
                }
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                C6GH c6gh = (C6GH) AbstractC93744aC.A0c((Context) AbstractC93744aC.A0f(gmO.A02, 66026), 1, 68048);
                C4GG c4ggA0e2 = C18N.A0e(immutableListA012);
                while (c4ggA0e2.hasNext()) {
                    MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) c4ggA0e2.next();
                    MontageCard montageCard = montageBucketPreview2.A04;
                    if (!c6gh.A0I(montageCard) && ((montageMetadata = montageCard.A0A) == null || montageMetadata.A0X)) {
                        builderA0x2.add((Object) montageBucketPreview2);
                    }
                }
                ((GK6) C273418w.A0D(gmO.A06)).A00(fbUserSession, new EWn(10, gmO, c476327u, fbUserSession), C1C4.A01(builderA0x2));
                atomicBoolean.set(false);
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // p000X.C4EX
    /* renamed from: A01 */
    public void DCN(C476327u c476327u) {
        C24750yX.A0G(c476327u, 0);
        FbUserSession fbUserSession = c476327u.A00;
        if (C273418w.A07(this.A03).A0A() && C18N.A1X(C1CO.A03(), 72341693240647164L)) {
            C273418w.A0E(this.A07).execute(new HCB(c476327u, this));
            return;
        }
        C64N c64n = (C64N) AbstractC165617oR.A0m(this.A02, fbUserSession, 100792);
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        if (C0RG.A01 == c64n.A00) {
            A00(fbUserSession, c476327u, this, c64n);
            return;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A04("fetch_all_cards", Boolean.valueOf(ECG.A1a(C1CO.A03(), 72341693240450554L)));
        C84783ws c84783ws = new C84783ws(C31142Ehk.class, null, "FetchStoryBucketsQuery", null, "fbandroid", null, 774593183, 0, 2979021947L, 2979021947L, false, true);
        AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
        SettableFuture settableFutureA06 = c1obA0M.A06(AbstractC22354AkF.A07(c84783ws));
        C273418w.A0J(this.A04, new C30357EJp(9, fbUserSession, this, c64n, c476327u), settableFutureA06);
    }

    @Override // p000X.C4EX
    public void AEA() {
    }

    @Override // p000X.C4KW
    public void BeG(FbUserSession fbUserSession, C4GB c4gb, Executor executor) {
        throw AnonymousClass001.A0q("Method loadMontageRankedPreviewsCallback is not implemented");
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A01 = c4g2;
    }
}
