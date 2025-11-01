package p000X;

import android.content.Context;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;

/* renamed from: X.ATy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21626ATy implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumAdditionCallToActionHandlerImpl$handleCTAClicked$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ SharedAlbumArgs A02;

    public RunnableC21626ATy(Context context, C0X0 c0x0, SharedAlbumArgs sharedAlbumArgs) {
        this.A00 = context;
        this.A02 = sharedAlbumArgs;
        this.A01 = c0x0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC26508Ceh.A00(this.A00, this.A01, this.A02, false, false);
    }
}
