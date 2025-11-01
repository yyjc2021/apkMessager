package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public final class NP1 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public boolean A05;

    public static final C49409Nnc A00() throws Exception {
        try {
            Object objA0n = AbstractC93754aD.A0n(N5F.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EbPinReminderUpdateLatestImpressionTimestampMutation.BuilderForLatestImpressionTimestampStr");
            return (C49409Nnc) objA0n;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }

    public static final C462721s A01(NP1 np1) {
        return (C462721s) C273418w.A0D(np1.A04);
    }

    public static C48c A02(NP1 np1, ListenableFuture listenableFuture, int i) {
        C1E6.A0E(new O4Y(i), listenableFuture, C4aJ.A00);
        return A03(np1).edit();
    }

    public static final FbSharedPreferences A03(NP1 np1) {
        return C273418w.A0B(np1.A02);
    }

    public static C28061Ce A04(NP1 np1, C28061Ce c28061Ce) {
        return AbstractC462821t.A01(A01(np1), c28061Ce);
    }

    public static final void A05(NP1 np1, long j) throws Exception {
        FbUserSession fbUserSession = np1.A00;
        FbInjector.A00();
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        C49409Nnc c49409NncA00 = A00();
        c49409NncA00.A01.A06("latest_impression_timestamp_str", String.valueOf(j));
        C48c c48cA02 = A02(np1, c1obA0M.A06(C49409Nnc.A00(c49409NncA00)), 3);
        c48cA02.CkB(A04(np1, C1DM.A66), j);
        c48cA02.commitImmediately();
    }

    @NeverInline
    public final int A06() {
        return C18N.A05(C273418w.A0B(this.A02), A04(this, C1DM.A65));
    }

    @NeverInline
    public final int A07() {
        return C18N.A05(C273418w.A0B(this.A02), A04(this, C1DM.A67));
    }

    @NeverInline
    public final long A08() {
        return C18O.A06(C273418w.A0B(this.A02), A04(this, C1DM.A66));
    }

    public final void A09() {
        FbUserSession fbUserSession = this.A00;
        FbInjector.A00();
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        try {
            Object objA0n = AbstractC93754aD.A0n(N5E.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EbPinReminderIncrementContinuousImpressionCountMutation.Builder");
            C1E6.A0E(new O4Y(1), c1obA0M.A06(C49408Nnb.A00((C49408Nnb) objA0n)), C4aJ.A00);
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A02);
            C28061Ce c28061Ce = C1DM.A65;
            int iA05 = C18N.A05(fbSharedPreferencesA0B, A04(this, c28061Ce)) + 1;
            C48c c48cEdit = C273418w.A0B(this.A02).edit();
            c48cEdit.Ck8(A04(this, c28061Ce), iA05);
            c48cEdit.commitImmediately();
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    public final void A0A() {
        FbUserSession fbUserSession = this.A00;
        FbInjector.A00();
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        try {
            Object objA0n = AbstractC93754aD.A0n(N5C.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EbPinReminderClearContinuousImpressionCountMutation.Builder");
            C48c c48cA02 = A02(this, c1obA0M.A06(C49406NnZ.A00((C49406NnZ) objA0n)), 2);
            c48cA02.Ck8(A04(this, C1DM.A65), 0);
            c48cA02.commitImmediately();
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    public final void A0B() {
        if (this.A05) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        FbInjector.A00();
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        try {
            Object objA0n = AbstractC93754aD.A0n(N5B.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EbFetchPinRemindersQuery.Builder");
            C1E6.A0E(LFk.A00(this, 16), c1obA0M.A06(((C49390NnH) objA0n).ACR()), C4aJ.A00);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    public final void A0C() {
        FbUserSession fbUserSession = this.A00;
        FbInjector.A00();
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        C49409Nnc c49409NncA00 = A00();
        c49409NncA00.A01.A06("latest_impression_timestamp_str", String.valueOf(C273418w.A00(this.A01)));
        C48c c48cA02 = A02(this, c1obA0M.A06(C49409Nnc.A00(c49409NncA00)), 5);
        c48cA02.CkB(A04(this, C1DM.A66), C273418w.A00(this.A01));
        c48cA02.commitImmediately();
    }

    public final void A0D(int i) {
        FbUserSession fbUserSession = this.A00;
        FbInjector.A00();
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        try {
            Object objA0n = AbstractC93754aD.A0n(N5G.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EbPinReminderUpdateRiskMutation.BuilderForRisk");
            C49410Nnd c49410Nnd = (C49410Nnd) objA0n;
            c49410Nnd.A01.A05("risk", Integer.valueOf(i));
            C48c c48cA02 = A02(this, c1obA0M.A06(C49410Nnd.A00(c49410Nnd)), 4);
            c48cA02.Ck8(A04(this, C1DM.A67), i);
            c48cA02.commitImmediately();
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    public final void A0E(long j, int i, int i2) {
        FbUserSession fbUserSession = this.A00;
        FbInjector.A00();
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        try {
            Object objA0n = AbstractC93754aD.A0n(N5D.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.graphql.EbPinReminderCreateOrUpdateReminderMutation.BuilderForLatestImpressionTimestampStr");
            C49407Nna c49407Nna = (C49407Nna) objA0n;
            String strValueOf = String.valueOf(j);
            GraphQlQueryParamSet graphQlQueryParamSet = c49407Nna.A01;
            graphQlQueryParamSet.A06("latest_impression_timestamp_str", strValueOf);
            graphQlQueryParamSet.A05("continuous_impression_count", Integer.valueOf(i));
            graphQlQueryParamSet.A05("risk", Integer.valueOf(i2));
            C1E6.A0E(new O4Y(0), c1obA0M.A06(C49407Nna.A00(c49407Nna)), C4aJ.A00);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
