package p000X;

import com.facebook.rsys.reactions.gen.ReactionsApi;
import com.facebook.rsys.reactions.gen.ReactionsProxy;

/* renamed from: X.8OG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8OG extends ReactionsProxy {
    public ReactionsApi A00;

    @Override // com.facebook.rsys.reactions.gen.ReactionsProxy
    public ReactionsApi getApi() {
        ReactionsApi reactionsApi = this.A00;
        if (reactionsApi != null) {
            return reactionsApi;
        }
        C24750yX.A0O("reactionsApi");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.rsys.reactions.gen.ReactionsProxy
    public void setApi(ReactionsApi reactionsApi) {
        C24750yX.A0G(reactionsApi, 0);
        this.A00 = reactionsApi;
    }
}
