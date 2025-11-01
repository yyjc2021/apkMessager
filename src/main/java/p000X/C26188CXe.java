package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CXe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26188CXe {
    public Context A00;
    public LiveData A01;
    public LiveData A02;
    public LiveData A03;
    public FbUserSession A04;
    public C23J A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public ThreadKey A09;
    public String A0A;

    public final void A00() {
        long jAxM = C273418w.A0B(this.A08).AxM(C18O.A0K(C1DM.A0x, AbstractC22353AkE.A0x(this.A09)), 0L);
        if (jAxM == 0) {
            AbstractC22357AkI.A0G(this.A07).A01(this.A05, AnonymousClass001.A0K());
            return;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("chatsTabLastSeenTimestampMs", String.valueOf(jAxM));
        graphQlQueryParamSetA0U.A06("groupId", this.A0A);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BBI.class, null, "ShouldBadgeAdminHomeChatsTabQuery", null, "fbandroid", null, -985753335, 0, 1984878415L, 1984878415L, false, true));
        C1O9.A02(this.A04).ASc(new C28014DIl(this, 12), new C28018DIp(this, 12), c84793wtA0F, AbstractC93734aB.A1F(16437));
    }
}
