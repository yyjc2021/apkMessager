package com.facebook.messaging.media.mediatraydialogfragment;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import p000X.AbstractC08260Ek;
import p000X.AbstractC22351AkC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18M;
import p000X.C24750yX;
import p000X.KCL;

/* loaded from: classes8.dex */
public final class SharedAlbumMediaTrayDialogFragment extends MediaTrayDialogFragment {
    public long A00;
    public boolean A01;

    @Override // com.facebook.messaging.media.mediatraydialogfragment.MediaTrayDialogFragment
    public void A1c() {
        super.A1c();
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = ((MediaTrayDialogFragment) this).A01;
        if (swipeableMediaTrayContainerView != null) {
            swipeableMediaTrayContainerView.A0U().A0j = Long.valueOf(this.A00);
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 0);
            swipeableMediaTrayContainerView.A0U().A0V(num);
            swipeableMediaTrayContainerView.A0U().A0Y = new KCL(this);
            swipeableMediaTrayContainerView.A0U().A0n = this.A01;
        }
    }

    @Override // com.facebook.messaging.media.mediatraydialogfragment.MediaTrayDialogFragment, com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1453868153);
        super.onCreate(bundle);
        SharedAlbumArgs sharedAlbumArgs = (SharedAlbumArgs) requireArguments().getParcelable(AbstractC22351AkC.A00(737));
        if (sharedAlbumArgs == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(841202593, iA02);
            throw illegalStateExceptionA0O;
        }
        ((MediaTrayDialogFragment) this).A02 = sharedAlbumArgs.A01;
        this.A00 = sharedAlbumArgs.A00;
        Parcelable parcelable = requireArguments().getParcelable(C18M.A00(36));
        Parcelable.Creator creator = ThreadSummary.CREATOR;
        C24750yX.A0D(creator);
        this.A03 = (ThreadSummary) AbstractC08260Ek.A01(creator, parcelable, ThreadSummary.class);
        this.A01 = requireArguments().getBoolean(AbstractC22351AkC.A00(532));
        C0DX.A08(1440207214, iA02);
    }
}
