package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.CWp */
/* loaded from: classes6.dex */
public final class C26181CWp {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public void A00(Parcelable parcelable, C0X0 c0x0, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0G(c0x0, 0);
        C18Q.A0W(threadKey, parcelable, str);
        CHG chg = MigBottomSheetDialogFragment.A00;
        if (C0A8.A01(c0x0)) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_data", parcelable);
            bundleA0G.putString("id", str);
            bundleA0G.putParcelable("thread_key", threadKey);
            bundleA0G.putString("entry_point", str2);
            SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment = new SharedAlbumBottomSheetFragment();
            sharedAlbumBottomSheetFragment.setArguments(bundleA0G);
            sharedAlbumBottomSheetFragment.A0x(c0x0, "SharedAlbumBottomSheetFragment");
        }
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A02);
        ((A28) C273418w.A0D(this.A01)).A01(c0x0, threadKey);
    }
}
