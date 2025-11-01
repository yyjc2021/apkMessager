package p000X;

import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.xma.template.activity.youtube.GenericXmaYoutubePlayerScreenActivity;

/* renamed from: X.Dbw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28506Dbw implements InterfaceC30143EAd {
    public final /* synthetic */ B4W A00;

    public C28506Dbw(B4W b4w) {
        this.A00 = b4w;
    }

    @Override // p000X.InterfaceC30143EAd
    public void CKt() {
        InterfaceC30050E6n interfaceC30050E6n;
        B4W b4w = this.A00;
        int i = B4W.A07;
        FragmentActivity activity = b4w.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new RunnableC28644DeT(b4w));
        }
        LayoutInflater.Factory activity2 = b4w.getActivity();
        if (!(activity2 instanceof InterfaceC30050E6n) || (interfaceC30050E6n = (InterfaceC30050E6n) activity2) == null) {
            return;
        }
        GenericXmaYoutubePlayerScreenActivity.A1D(new ECa(interfaceC30050E6n, 33));
    }

    @Override // p000X.InterfaceC30143EAd
    public void CKu() {
        InterfaceC30050E6n interfaceC30050E6n;
        B4W b4w = this.A00;
        int i = B4W.A07;
        LayoutInflater.Factory activity = b4w.getActivity();
        if (!(activity instanceof InterfaceC30050E6n) || (interfaceC30050E6n = (InterfaceC30050E6n) activity) == null) {
            return;
        }
        GenericXmaYoutubePlayerScreenActivity.A1D(new ECa(interfaceC30050E6n, 34));
    }

    @Override // p000X.InterfaceC30143EAd
    public void CL1(CKN ckn) {
        B4W b4w = this.A00;
        int i = B4W.A07;
        AbstractC22363AkO.A0f(b4w.A05).A01(ckn);
    }

    @Override // p000X.InterfaceC30143EAd
    public void CL5(Integer num) {
        B4W b4w = this.A00;
        int i = B4W.A07;
        AbstractC22363AkO.A0f(b4w.A05).A02(num);
    }
}
