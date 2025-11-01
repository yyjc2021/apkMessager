package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dfx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28736Dfx implements Runnable {
    public static final String __redex_internal_original_name = "MediaViewTopBarMoreButtonController$updateAlbumCountAndShowBottomSheet$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ KCQ A01;

    @NeverInline
    public RunnableC28736Dfx(FbUserSession fbUserSession, KCQ kcq) {
        this.A01 = kcq;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        KCQ.A01(this.A00, this.A01);
    }
}
