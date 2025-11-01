package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;

/* loaded from: classes7.dex */
public final class GUV implements DialogInterface.OnShowListener {

    /* renamed from: $t */
    public final int f1770$t;
    public final Object A00;

    public GUV(Object obj, int i) {
        this.f1770$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        switch (this.f1770$t) {
            case 0:
                if (dialogInterface != null) {
                    MuteCommunityNotificationDialogFragment.A06(dialogInterface);
                    break;
                }
                break;
            case 1:
            case 2:
            default:
                ((EGJ) this.A00).A1b();
                break;
            case 3:
                if (dialogInterface != null) {
                    GJ8.A00(dialogInterface, (GJ8) this.A00);
                    break;
                }
                break;
        }
    }
}
