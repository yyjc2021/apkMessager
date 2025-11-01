package p000X;

import android.view.View;
import com.facebook.messaging.sharedalbum.plugins.renameadmincta.SharedAlbumRenameAdminCta;

/* renamed from: X.AUk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21638AUk implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumRenameAdminCta$onClick$1$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ SharedAlbumRenameAdminCta A01;
    public final /* synthetic */ C27612Cya A02;
    public final /* synthetic */ String A03;

    public RunnableC21638AUk(View view, SharedAlbumRenameAdminCta sharedAlbumRenameAdminCta, C27612Cya c27612Cya, String str) {
        this.A02 = c27612Cya;
        this.A01 = sharedAlbumRenameAdminCta;
        this.A00 = view;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A00(AbstractC93734aB.A0B(this.A00), this.A01.A01, this.A03);
    }
}
