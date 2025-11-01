package p000X;

import com.facebook.pando.IPandoGraphQLService;

/* loaded from: classes8.dex */
public final class KQG implements Runnable {
    public static final String __redex_internal_original_name = "PandoGraphQLModule$BloksPandoToken";
    public IPandoGraphQLService.Token A00;

    @Override // java.lang.Runnable
    public void run() {
        this.A00.cancel();
    }
}
