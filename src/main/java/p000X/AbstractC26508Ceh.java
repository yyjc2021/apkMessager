package p000X;

import android.content.Context;
import com.facebook.messaging.media.mediatraydialogfragment.SharedAlbumMediaTrayDialogFragment;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;

/* renamed from: X.Ceh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26508Ceh {
    public static final void A00(Context context, C0X0 c0x0, SharedAlbumArgs sharedAlbumArgs, boolean z, boolean z2) {
        AbstractC93754aD.A1K(context, c0x0);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 66735);
        SharedAlbumMediaTrayDialogFragment sharedAlbumMediaTrayDialogFragment = new SharedAlbumMediaTrayDialogFragment();
        sharedAlbumMediaTrayDialogFragment.setArguments(AbstractC071909t.A00(C18N.A17("shared_album_args", sharedAlbumArgs), C18N.A17("thread_summary", null), AbstractC22357AkI.A13("from_empty_album_list", z2)));
        if (c0x0.A0a("SharedAlbumMediaTrayDialogFragment") == null) {
            sharedAlbumMediaTrayDialogFragment.A0x(c0x0, "SharedAlbumMediaTrayDialogFragment");
            if (z) {
                return;
            }
            AbstractC93754aD.A13(context);
            ((A28) c271918dA0J.get()).A01(c0x0, sharedAlbumArgs.A01);
        }
    }
}
