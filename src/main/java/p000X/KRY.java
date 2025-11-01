package p000X;

import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;

/* loaded from: classes8.dex */
public final class KRY implements Runnable {
    public static final String __redex_internal_original_name = "MediaEditingController$5";
    public final /* synthetic */ C42041JuR A00;

    public KRY(C42041JuR c42041JuR) {
        this.A00 = c42041JuR;
    }

    @Override // java.lang.Runnable
    public void run() {
        CircularArtPickerView circularArtPickerView = this.A00.A0V;
        if (circularArtPickerView != null) {
            circularArtPickerView.A0V();
        }
    }
}
