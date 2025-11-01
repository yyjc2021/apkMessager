package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import p000X.AbstractC22355AkG;
import p000X.ECH;
import p000X.F4K;

/* renamed from: X.Gnf */
/* loaded from: classes7.dex */
public final class C35220Gnf implements HPH {
    public final /* synthetic */ F4K A00;

    public C35220Gnf(F4K f4k) {
        this.A00 = f4k;
    }

    @Override // p000X.HPH
    public void C4r() {
        F4K f4k = this.A00;
        AbstractC22355AkG.A1V(ECH.A0e(f4k.A0D), AbstractC22354AkF.A0x(f4k, 2132019149));
    }

    @Override // p000X.HPH
    public void onSuccess() {
        final F4K f4k = this.A00;
        final String strA0x = AbstractC22354AkF.A0x(f4k, 2132019153);
        InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(f4k.requireContext());
        View view = f4k.mView;
        if (view != null) {
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            final Handler handlerA09 = AnonymousClass001.A09();
            if (inputMethodManagerA07.hideSoftInputFromWindow(applicationWindowToken, 0, new ResultReceiver(handlerA09) { // from class: com.facebook.messaging.nativepagereply.faq.creation.BusinessInboxFAQCreationFragment$dismissKeyboardShowToastAndFinishActivity$isHiding$1
                @Override // android.os.ResultReceiver
                public void onReceiveResult(int i, Bundle bundle) {
                    super.onReceiveResult(i, bundle);
                    F4K f4k2 = f4k;
                    AbstractC22355AkG.A1V(ECH.A0e(f4k2.A0D), strA0x);
                    FragmentActivity activity = f4k2.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            })) {
                return;
            }
            AbstractC22355AkG.A1V(ECH.A0e(f4k.A0D), strA0x);
            FragmentActivity activity = f4k.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
