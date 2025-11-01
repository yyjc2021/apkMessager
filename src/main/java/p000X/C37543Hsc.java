package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;

/* renamed from: X.Hsc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37543Hsc extends C4CK {
    public final /* synthetic */ int A00;
    public final /* synthetic */ CircularArtPickerView A01;
    public final /* synthetic */ boolean A02;

    public C37543Hsc(CircularArtPickerView circularArtPickerView, int i, boolean z) {
        this.A01 = circularArtPickerView;
        this.A02 = z;
        this.A00 = i;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        boolean z = this.A02;
        int i = this.A00;
        if (z) {
            rect.top = i;
        } else {
            rect.left = i;
        }
    }
}
