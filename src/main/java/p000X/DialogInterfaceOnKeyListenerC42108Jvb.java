package p000X;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.business.inboxads.postclick.fragment.InboxAdsPostClickFragment;
import com.facebook.orca.R;

/* renamed from: X.Jvb */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnKeyListenerC42108Jvb implements DialogInterface.OnKeyListener {

    /* renamed from: $t */
    public final int f2295$t;
    public final Object A00;

    public DialogInterfaceOnKeyListenerC42108Jvb(Object obj, int i) {
        this.f2295$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        switch (this.f2295$t) {
            case 0:
                if (!keyEvent.isCanceled() && i == 4 && keyEvent.getAction() == 1) {
                    ((AbstractC51756P0o) this.A00).A1K();
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    InboxAdsPostClickFragment inboxAdsPostClickFragment = (InboxAdsPostClickFragment) this.A00;
                    ((InputMethodManager) inboxAdsPostClickFragment.A07.get()).hideSoftInputFromWindow(inboxAdsPostClickFragment.A02.getWindowToken(), 0);
                    ((JUN) inboxAdsPostClickFragment.A09.get()).A04 = C0RG.A01;
                    C40985JaF c40985JaF = ((JUX) inboxAdsPostClickFragment.A06.get()).A05;
                    if (c40985JaF != null) {
                        c40985JaF.A00();
                        break;
                    }
                }
                break;
            case 2:
                if (i == 4 && keyEvent.getAction() == 1) {
                    ((AbstractC48312Ay) this.A00).Bqr();
                    break;
                }
                break;
            default:
                if (i == 4 && keyEvent.getRepeatCount() == 0) {
                    LLC llc = (LLC) this.A00;
                    LifecycleOwner lifecycleOwnerA0X = llc.getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b018f);
                    if (!(lifecycleOwnerA0X instanceof OV9) || !((OV9) lifecycleOwnerA0X).Bqr()) {
                        llc.AUg(null, null, new OKH());
                        break;
                    }
                }
                break;
        }
        return false;
    }
}
