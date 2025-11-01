package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stash.core.Stash;
import com.facebook.video.analytics.cache.data.CacheItemTrackingData;
import java.io.IOException;

/* renamed from: X.RUr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54964RUr implements Runnable {
    public static final String __redex_internal_original_name = "CacheInstrumentationEventHandler$putKeyToCache$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C111215Jj A01;
    public final /* synthetic */ CacheItemTrackingData A02;
    public final /* synthetic */ String A03;

    public RunnableC54964RUr(FbUserSession fbUserSession, C111215Jj c111215Jj, CacheItemTrackingData cacheItemTrackingData, String str) {
        this.A01 = c111215Jj;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A02 = cacheItemTrackingData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Stash stash;
        C111215Jj c111215Jj = this.A01;
        String str = this.A03;
        CacheItemTrackingData cacheItemTrackingData = this.A02;
        try {
            C0M4 c0m4 = c111215Jj.A01;
            if (c0m4 == null || (stash = (Stash) c0m4.get()) == null) {
                return;
            }
            byte[] bArrA0Z = ((C47P) C273418w.A0D(c111215Jj.A04)).A0Z(cacheItemTrackingData);
            C24750yX.A0C(bArrA0Z);
            stash.write(str, bArrA0Z);
        } catch (IOException unused) {
        }
    }
}
