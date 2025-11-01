package p000X;

import com.facebook.xapp.messaging.threadview.renderer.photo.components.FullScreenPhotoFragment;

/* loaded from: classes8.dex */
public final class KIA implements InterfaceC44358KvL {
    public final /* synthetic */ FullScreenPhotoFragment A00;

    public KIA(FullScreenPhotoFragment fullScreenPhotoFragment) {
        this.A00 = fullScreenPhotoFragment;
    }

    @Override // p000X.InterfaceC44358KvL
    public final void onDismiss() {
        this.A00.A10();
    }
}
