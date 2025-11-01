package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucket;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.EIo */
/* loaded from: classes7.dex */
public final class RunnableC30332EIo implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerLoaderController$maybePrefetchMedia$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MontageBucket A02;
    public final /* synthetic */ EH2 A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    @NeverInline
    public RunnableC30332EIo(FbUserSession fbUserSession, MontageBucket montageBucket, EH2 eh2, int i, boolean z, boolean z2) {
        this.A03 = eh2;
        this.A02 = montageBucket;
        this.A01 = fbUserSession;
        this.A04 = z;
        this.A00 = i;
        this.A05 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EH2 eh2 = this.A03;
        MontageBucket montageBucket = this.A02;
        EH2.A02(this.A01, montageBucket, eh2, this.A00, this.A04, this.A05);
    }
}
