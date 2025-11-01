package p000X;

import com.facebook.graphservice.interfaces.GraphQLService;

/* renamed from: X.4l1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99624l1 implements GraphQLService.Token {
    public final GraphQLService.Token A00;
    public volatile GraphQLService.DataCallbacks mStrongCallbacks;

    public C99624l1(GraphQLService.DataCallbacks dataCallbacks, GraphQLService.Token token) {
        this.A00 = token;
        this.mStrongCallbacks = dataCallbacks;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.Token, p000X.InterfaceC44248KtU
    public void cancel() {
        this.A00.cancel();
        this.mStrongCallbacks = null;
    }
}
