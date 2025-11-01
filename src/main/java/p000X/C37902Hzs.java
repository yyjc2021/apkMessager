package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.messaging.media.editing.photo.image.MultimediaEditorDraweeView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.Hzs */
/* loaded from: classes8.dex */
public final class C37902Hzs extends C3CN {

    /* renamed from: $t */
    public final int f2236$t;
    public final Object A00;
    public final Object A01;

    public C37902Hzs(Object obj, Object obj2, int i) {
        this.f2236$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C3CN
    public void A00(C2D2 c2d2) throws IOException {
        switch (this.f2236$t) {
            case 0:
                C24750yX.A0G(c2d2, 0);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(((Context) this.A00).getResources(), AbstractC22353AkE.A0D(c2d2));
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                bitmapDrawable.setTileModeXY(tileMode, tileMode);
                ((MultimediaEditorDraweeView) ((ImageView) this.A01)).A00 = bitmapDrawable;
                break;
            case 1:
                C24750yX.A0G(c2d2, 0);
                Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
                try {
                    File file = (File) this.A00;
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmapA0C.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                    fileOutputStream.close();
                    ((AbstractC62992t9) this.A01).set(Uri.fromFile(file));
                    break;
                } catch (IOException unused) {
                    ((AbstractC62992t9) this.A01).set(Uri.EMPTY);
                    return;
                }
        }
    }
}
