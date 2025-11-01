package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;

/* renamed from: X.2Bv */
/* loaded from: classes2.dex */
public final class C48542Bv implements AnonymousClass452 {
    @Override // p000X.AnonymousClass452
    public void C6p(Fragment fragment, boolean z) {
        E6S e6s;
        if (fragment.getContext() == null || !(fragment instanceof ThreadCustomizationPickerFragment) || (e6s = ((C26823Ck8) AbstractC29061Hl.A06(C18P.A0L(fragment), 82487)).A00) == null) {
            return;
        }
        C3RQ c3rq = (C3RQ) e6s;
        if (z) {
            C25439Bwd.A05(c3rq.A00, c3rq.A01);
        }
    }
}
