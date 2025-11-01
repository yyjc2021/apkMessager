package p000X;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import com.facebook.browser.lite.tabs.file.TabsFileRepository$compressAndSaveBitmapToFile$1;
import java.io.File;

/* renamed from: X.Nb3, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class PixelCopyOnPixelCopyFinishedListenerC48790Nb3 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Bitmap A02;
    public final /* synthetic */ NM0 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public PixelCopyOnPixelCopyFinishedListenerC48790Nb3(Bitmap bitmap, NM0 nm0, String str, String str2, String str3, float f, int i) {
        this.A03 = nm0;
        this.A06 = str;
        this.A05 = str2;
        this.A04 = str3;
        this.A01 = i;
        this.A02 = bitmap;
        this.A00 = f;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        NM0 nm0 = this.A03;
        String str = this.A06;
        NM0.A00(nm0, null, "ACTION_TABS_CAPTURE_SCREENSHOT_SUCCEEDED", "CALL_EXTENSION_BROWSER_TABS_SCREENSHOT_CAPTURE_SUCCEEDED", str, this.A05, this.A04, this.A01);
        Bitmap bitmap = this.A02;
        File fileA0F = AnonymousClass001.A0F(nm0.A02.A00(), AbstractC10760Rg.A0Z(str, "_web_view_capture.jpg"));
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        float f = this.A00;
        AbstractC42681u7.A02(null, null, new TabsFileRepository$compressAndSaveBitmapToFile$1(compressFormat, bitmap, fileA0F, null, f), nm0.A03, 3);
    }
}
