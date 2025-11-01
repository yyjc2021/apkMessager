package p000X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;

/* loaded from: classes6.dex */
public final class CHO extends AbstractC40250J6n {

    /* renamed from: $t */
    public final int f1141$t;
    public final Object A00;

    public CHO(Object obj, int i) {
        this.f1141$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC40250J6n
    public /* bridge */ /* synthetic */ void A00(Object obj, int i) {
        if (this.f1141$t == 0) {
            ((BaseFragment) this.A00).A1j();
            return;
        }
        FragmentActivity activity = ((Fragment) this.A00).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
