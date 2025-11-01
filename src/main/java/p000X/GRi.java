package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GRi {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public LiveData A05;
    public LiveData A06;
    public FbUserSession A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public FSY A0M;
    public ThreadKey A0N;
    public ThreadKey A0O;
    public C33856Fwz A0P;
    public HNN A0Q;
    public C34418GQk A0R;
    public C33236FmC A0S;
    public C2BO A0T;
    public C2B8 A0U;
    public ImmutableList A0V;
    public ImmutableList A0W;
    public ImmutableList A0X;
    public String A0Y;
    public ArrayList A0Z;
    public Map A0a;
    public Set A0b;
    public Set A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;

    public static ThreadSummary A00(GRi gRi) {
        return (ThreadSummary) gRi.A06.getValue();
    }

    public static final void A01(GRi gRi) {
        ImmutableList immutableListA0n = ECH.A0n(gRi.A0W, gRi.A0Z);
        if (immutableListA0n.size() < 2) {
            gRi.A0N = null;
            return;
        }
        ((C34665GdJ) C273418w.A0D(gRi.A0J)).A01();
        ((C34665GdJ) C273418w.A0D(gRi.A0J)).A02(gRi.A07, AbstractC33099Fjv.A00(ECH.A0i(gRi.A0C), immutableListA0n, false, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(GRi gRi, Integer num) {
        boolean z;
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        ThreadSummary threadSummaryA00 = A00(gRi);
        if (threadSummaryA00 == null) {
            throw AnonymousClass001.A0O();
        }
        C4GG c4ggA0m = ECI.A0m(threadSummaryA00.A1B);
        while (c4ggA0m.hasNext()) {
            ThreadParticipant threadParticipantA0O = ECH.A0O(c4ggA0m);
            builder.add((Object) C2NN.A00(threadParticipantA0O));
            User userA00 = ((C48332Ba) C273418w.A0D(gRi.A0L)).A00(C2NN.A00(threadParticipantA0O));
            if (userA00 != null) {
                builder2.add((Object) userA00);
                if (userA00.A0C()) {
                    gRi.A03++;
                } else if (!C2BO.A01(userA00)) {
                    gRi.A01++;
                }
            }
        }
        gRi.A0V = builder.build();
        gRi.A0W = builder2.build();
        G2u g2u = (G2u) C273318u.A05(gRi.A04, 98771);
        FbUserSession fbUserSession = gRi.A07;
        String strA0g = C18O.A0g(gRi.A0O);
        C33856Fwz c33856Fwz = gRi.A0P;
        if (c33856Fwz == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(fbUserSession, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("thread_id", strA0g);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30989EfG.class, null, "GroupNonAddableRecipientsQuery", null, "fbandroid", null, -359478784, 0, 2985692693L, 2985692693L, false, true));
        long j = G2u.A03;
        c84793wtA0F.A0C(j);
        c84793wtA0F.A0B(j);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA0F, 1365574523639082L);
        C273418w.A0J(g2u.A02, ED8.A00(fbUserSession, c33856Fwz, 23), c1obA02.A03(c84793wtA0F));
        ((C140206hE) C273318u.A05(gRi.A04, 66870)).A00(ECr.A00(gRi, 27), AbstractC22356AkH.A0k(gRi.A0O));
        if (((C34421dv) C273418w.A0D(gRi.A0I)).A02()) {
            FbUserSession fbUserSession2 = gRi.A07;
            C34446GSu c34446GSu = (C34446GSu) AbstractC29061Hl.A06(fbUserSession2, 99213);
            C32852FdP c32852FdP = (C32852FdP) AbstractC29061Hl.A06(fbUserSession2, 99077);
            c34446GSu.A09(gRi.A0U._loggingName);
            c32852FdP.A00(new C29706Dwz(37, c34446GSu, gRi));
        }
        C34418GQk c34418GQk = gRi.A0R;
        HNN hnn = gRi.A0Q;
        if (hnn == null) {
            throw AnonymousClass001.A0O();
        }
        c34418GQk.A01(gRi.A07, hnn);
        c34418GQk.A04(num);
        c34418GQk.A02(gRi.A0V);
        String str = gRi.A0Y;
        if (str != null) {
            z = str.length() == 0;
        }
        gRi.A0g = !z;
        if (z) {
            A03(gRi, true);
        } else if (str != null) {
            C273418w.A0G(gRi.A0H);
            ImmutableList.Builder builder3 = ImmutableList.builder();
            builder3.addAll(gRi.A0Z);
            C24750yX.A0C(C1C4.A02(builder3, gRi.A0W));
        }
        c34418GQk.A03(C18N.A0c(), gRi.A0Y);
        gRi.A0h = c34418GQk.A02;
    }

    public static final void A03(GRi gRi, boolean z) {
        if (!z && !gRi.A0g) {
            if (GLR.A00(gRi.A07, (GLR) C273418w.A0D(gRi.A0G)) && C18N.A1X(C1CO.A08(), 36313948488409062L)) {
                return;
            }
        }
        GQG gqg = (GQG) C273418w.A0D(gRi.A0H);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(gRi.A0Z);
        ImmutableList immutableListA0k = ECI.A0k(builder, gRi.A0W);
        GLR glr = (GLR) C273418w.A0D(gqg.A02);
        FbUserSession fbUserSession = gqg.A00;
        if (glr.A01(fbUserSession) && ((GLR) C273418w.A0D(gqg.A02)).A02(fbUserSession) && ((GLR) C273418w.A0D(gqg.A02)).A04(fbUserSession)) {
            GQG.A01(FO1.GROUP_THREAD_DETAIL_ADD_BUTTON, gqg, immutableListA0k);
        }
    }

    public final GroupThreadData A04() {
        ThreadSummary threadSummaryA00 = A00(this);
        if (threadSummaryA00 == null) {
            throw AnonymousClass001.A0O();
        }
        GroupThreadData groupThreadDataAqk = threadSummaryA00.Aqk();
        C24750yX.A0C(groupThreadDataAqk);
        return groupThreadDataAqk;
    }

    public final void A05() {
        this.A0f = true;
        C34418GQk c34418GQk = this.A0R;
        c34418GQk.A03(C18N.A0c(), null);
        this.A0h = c34418GQk.A02;
    }

    public final void A06(String str) {
        if (str != null) {
            if (str.length() != 0 && !this.A0g) {
                this.A0g = true;
            }
            C273418w.A0G(this.A0H);
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(this.A0Z);
            C24750yX.A0C(C1C4.A02(builder, this.A0W));
        }
        C34418GQk c34418GQk = this.A0R;
        c34418GQk.A03(C18N.A0c(), str);
        this.A0h = c34418GQk.A02;
    }

    public final boolean A07() {
        int i;
        int size = this.A0Z.size() + this.A0V.size();
        synchronized (C5QC.A01) {
            i = C5QC.A00;
        }
        return size >= i;
    }

    public final boolean A08() {
        if (!this.A0T.A07(this.A0O) && !C2BO.A02(this.A0Z)) {
            return false;
        }
        int size = this.A0Z.size() + this.A0V.size();
        C273418w.A0G(this.A0F);
        return size >= C18N.A08(C1CO.A0A(this.A07), 36594238056302686L);
    }
}
