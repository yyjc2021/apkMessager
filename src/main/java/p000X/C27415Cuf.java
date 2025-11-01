package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;

/* renamed from: X.Cuf */
/* loaded from: classes6.dex */
public final class C27415Cuf {
    public final void A00(C0X0 c0x0, ThreadKey threadKey, boolean z) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("should_count_impression", z);
        AbstractC22364AkP.A0o(bundleA0G, threadKey);
        SharedAlbumNuxFragment sharedAlbumNuxFragment = new SharedAlbumNuxFragment();
        sharedAlbumNuxFragment.setArguments(bundleA0G);
        C0A7 c0a7 = new C0A7(c0x0);
        c0a7.A0R(sharedAlbumNuxFragment, "SharedAlbumNuxFragment");
        c0a7.A07();
    }
}
