package p000X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.Gc4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34593Gc4 implements InterfaceC36325HOa {
    public final /* synthetic */ F4H A00;

    public C34593Gc4(F4H f4h) {
        this.A00 = f4h;
    }

    @Override // p000X.InterfaceC36325HOa
    public void C3C(int i, String str) {
        Activity activityA1Q;
        C24750yX.A0G(str, 1);
        F4H f4h = this.A00;
        ((GDC) C273418w.A0D(f4h.A03)).A01(false, C18N.A0l(i), str, false);
        if (i == 10 || (activityA1Q = f4h.A1Q()) == null) {
            return;
        }
        FhL.A00(activityA1Q, (FuH) C273418w.A0D(f4h.A05), 211);
    }

    @Override // p000X.InterfaceC36325HOa
    public void onSuccess() {
        F4H f4h = this.A00;
        F4H.A01(f4h).A00(true);
        C0M4 c0m4 = f4h.A03.A00;
        ((GDC) c0m4.get()).A01(true, null, null, false);
        GDC gdc = (GDC) c0m4.get();
        if (f4h.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        gdc.A00(-1L, C273418w.A0B(F4H.A01(f4h).A03).Atr(C1UP.A04, 60));
        FragmentActivity activity = f4h.getActivity();
        if (activity != null) {
            ((C461120t) C273418w.A0D(f4h.A04)).A04(activity);
        }
    }
}
