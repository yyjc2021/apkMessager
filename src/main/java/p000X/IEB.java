package p000X;

import android.graphics.Canvas;
import android.graphics.Rect;
import com.facebook.common.util.ExifOrientation;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class IEB extends AbstractC37843Hyi {
    public final /* synthetic */ Canvas A00;
    public final /* synthetic */ Rect A01;
    public final /* synthetic */ ExifOrientation A02;
    public final /* synthetic */ C5VN A03;
    public final /* synthetic */ SettableFuture A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public IEB(Canvas canvas, Rect rect, ExifOrientation exifOrientation, C5VN c5vn, SettableFuture settableFuture, boolean z, boolean z2) {
        this.A03 = c5vn;
        this.A04 = settableFuture;
        this.A06 = z;
        this.A00 = canvas;
        this.A01 = rect;
        this.A02 = exifOrientation;
        this.A05 = z2;
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        this.A04.cancel(false);
    }
}
