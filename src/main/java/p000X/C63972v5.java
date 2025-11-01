package p000X;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.xapp.messaging.message.multiselect.event.ExitBulkDeleteEvent;
import com.google.common.base.Preconditions;

/* renamed from: X.2v5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63972v5 implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f257$t;
    public final Object A00;

    public C63972v5(Object obj, int i) {
        this.f257$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36401HRb
    public final void CcD() {
        Context context;
        FbUserSession fbUserSession;
        C0X0 c0x0;
        switch (this.f257$t) {
            case 0:
                C34491e2 c34491e2 = (C34491e2) this.A00;
                context = c34491e2.getContext();
                if (context != null && (fbUserSession = c34491e2.A01) != null) {
                    c0x0 = c34491e2.mFragmentManager;
                    break;
                } else {
                    return;
                }
                break;
            case 1:
                LifecycleOwner lifecycleOwner = (Fragment) this.A00;
                C24750yX.A0K(lifecycleOwner, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.event.CanEnqueueComposerEvent");
                ((C4H5) lifecycleOwner).ARf(ExitBulkDeleteEvent.A00);
                return;
            case 2:
                C34271dg c34271dg = (C34271dg) this.A00;
                c34271dg.getChildFragmentManager().A0v();
                C34271dg.A04(c34271dg);
                if (c34271dg.mView != null) {
                    Object systemService = c34271dg.requireContext().getSystemService(AnonymousClass000.A00(133));
                    Preconditions.checkNotNull(systemService);
                    ((InputMethodManager) systemService).toggleSoftInput(2, 1);
                    return;
                }
                return;
            case 3:
                MessageRequestsHomeFragment messageRequestsHomeFragment = (MessageRequestsHomeFragment) this.A00;
                if (messageRequestsHomeFragment.A01 != null) {
                    AbstractC35411fv.A02(messageRequestsHomeFragment.requireContext(), false);
                    C34491e2 c34491e22 = messageRequestsHomeFragment.A05;
                    if (c34491e22 != null) {
                        c34491e22.A1Z();
                        return;
                    }
                    return;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            default:
                MessageRequestsHomeFragment messageRequestsHomeFragment2 = (MessageRequestsHomeFragment) this.A00;
                context = messageRequestsHomeFragment2.getContext();
                if (context != null) {
                    fbUserSession = messageRequestsHomeFragment2.A01;
                    if (fbUserSession != null) {
                        c0x0 = messageRequestsHomeFragment2.mFragmentManager;
                        C24750yX.A0C(c0x0);
                        break;
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                return;
        }
        C3E1.A00(context, c0x0, fbUserSession);
    }
}
