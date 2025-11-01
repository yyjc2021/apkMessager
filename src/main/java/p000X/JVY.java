package p000X;

import android.net.Uri;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.BaseItem;

/* loaded from: classes8.dex */
public final class JVY {
    public final /* synthetic */ CircularArtPickerView A00;

    public JVY(CircularArtPickerView circularArtPickerView) {
        this.A00 = circularArtPickerView;
    }

    public void A00(BaseItem baseItem) {
        C39199Iix c39199Iix = this.A00.A0G;
        if (c39199Iix == null || baseItem == null) {
            return;
        }
        Uri uri = baseItem.A01;
        if (uri == null) {
            uri = baseItem.A02;
        }
        c39199Iix.A0U(uri);
    }
}
