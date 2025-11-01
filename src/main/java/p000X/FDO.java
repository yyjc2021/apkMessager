package p000X;

import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class FDO extends C9Ue {
    public WeakReference A00;

    @Override // p000X.C9Ue
    public void A00() {
        PickMediaDialogFragment pickMediaDialogFragment = (PickMediaDialogFragment) this.A00.get();
        if (pickMediaDialogFragment != null) {
            PickMediaDialogFragment.A08(pickMediaDialogFragment);
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        PickMediaDialogFragment pickMediaDialogFragment = (PickMediaDialogFragment) this.A00.get();
        if (pickMediaDialogFragment != null) {
            ListenableFuture listenableFutureSubmit = pickMediaDialogFragment.A0E.submit(new HA6(pickMediaDialogFragment));
            pickMediaDialogFragment.A0D = listenableFutureSubmit;
            C1E6.A0E(new H91(0, pickMediaDialogFragment, AnonymousClass001.A1S(pickMediaDialogFragment.A03)), listenableFutureSubmit, pickMediaDialogFragment.A0F);
        }
    }
}
