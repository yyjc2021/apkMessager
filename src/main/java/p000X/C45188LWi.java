package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;

/* renamed from: X.LWi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45188LWi extends C45I {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MY7 A02;
    public final /* synthetic */ C199489bn A03;
    public final /* synthetic */ C179048bI A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C45188LWi(Context context, FbUserSession fbUserSession, MY7 my7, C199489bn c199489bn, C179048bI c179048bI, String str, String str2) {
        this.A06 = str;
        this.A02 = my7;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = c179048bI;
        this.A03 = c199489bn;
        this.A05 = str2;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C18N.A0G().putString("message_reaction_type", this.A06);
        C273418w.A0G(this.A02.A06);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
        if (graphQLErrorFromException != null) {
            MY7 my7 = this.A02;
            Context context = this.A00;
            if (graphQLErrorFromException.code == 1545100) {
                String str = graphQLErrorFromException.summary;
                String strA03 = graphQLErrorFromException.A03();
                C24750yX.A0F(str);
                C273418w.A0E(my7.A07).execute(new RunnableC50152OEm(context, my7, str, strA03));
            }
            this.A04.A05(this.A03, this.A05);
            return;
        }
        C179048bI c179048bI = this.A04;
        C199489bn c199489bn = this.A03;
        String str2 = this.A05;
        if (!c179048bI.A05(c199489bn, str2)) {
            c179048bI.A03(str2);
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("message_id", str2);
        bundleA0G.putSerializable("exception", th);
        C273418w.A0G(this.A02.A06);
    }
}
