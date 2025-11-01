package p000X;

import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.p016fb.GraphQLServiceJNI;
import com.facebook.pando.IPandoGraphQLService;

/* renamed from: X.4WT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4WT implements GraphQLService.Token {
    public final IPandoGraphQLService.Token A00;
    public final /* synthetic */ GraphQLServiceJNI A01;

    public C4WT(GraphQLServiceJNI graphQLServiceJNI, IPandoGraphQLService.Token token) {
        C24750yX.A0G(token, 2);
        this.A01 = graphQLServiceJNI;
        this.A00 = token;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.Token, p000X.InterfaceC44248KtU
    public void cancel() {
        this.A00.cancel();
    }
}
