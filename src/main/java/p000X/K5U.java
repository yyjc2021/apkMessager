package p000X;

import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;

/* loaded from: classes8.dex */
public final class K5U implements InterfaceC44420KwO {
    public final /* synthetic */ CircularArtPickerView A00;
    public final /* synthetic */ Runnable A01;
    public final /* synthetic */ Runnable A02;

    public K5U(CircularArtPickerView circularArtPickerView, Runnable runnable, Runnable runnable2) {
        this.A00 = circularArtPickerView;
        this.A01 = runnable;
        this.A02 = runnable2;
    }

    @Override // p000X.InterfaceC44420KwO
    public void Bxh(EnumC39760IuT enumC39760IuT) {
        CircularArtPickerView circularArtPickerView;
        Runnable runnable;
        int iOrdinal = enumC39760IuT.ordinal();
        if (iOrdinal != 0) {
            circularArtPickerView = this.A00;
            if (iOrdinal != 1) {
                circularArtPickerView.A0O = false;
                circularArtPickerView.A04 = null;
            } else {
                C41753Jmy c41753Jmy = (C41753Jmy) ECG.A0t(circularArtPickerView.A0A);
                C41753Jmy.A00(c41753Jmy).A00(EnumC40006IyV.WITHDRAWN);
                circularArtPickerView.A0O = false;
                runnable = this.A02;
            }
        } else {
            circularArtPickerView = this.A00;
            C41753Jmy c41753Jmy2 = (C41753Jmy) ECG.A0t(circularArtPickerView.A0A);
            C41753Jmy.A00(c41753Jmy2).A00(EnumC40006IyV.CONSENTED);
            circularArtPickerView.A0O = false;
            runnable = this.A01;
        }
        runnable.run();
        circularArtPickerView.A04 = null;
    }

    @Override // p000X.InterfaceC44420KwO
    public void C4B() {
        C09Z c09z = this.A00.A04;
        if (c09z != null) {
            c09z.A0z();
        }
    }
}
