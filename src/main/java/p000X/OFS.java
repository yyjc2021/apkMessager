package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class OFS implements Runnable {
    public static final String __redex_internal_original_name = "InspirationLoggingOverlayEventListener$onEventReceivedWithParamsCollectionMap$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C99314kT A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    @NeverInline
    public OFS(FbUserSession fbUserSession, C99314kT c99314kT, String str, String str2, String str3) {
        this.A01 = c99314kT;
        this.A00 = fbUserSession;
        this.A02 = str;
        this.A04 = str2;
        this.A03 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00(new C46118Lqn((ImmutableMap) null, this.A02, (String) null, this.A04, this.A03));
    }
}
