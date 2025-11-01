package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.provider.MediaStore;

/* loaded from: classes8.dex */
public final class IYC extends KBI implements InterfaceC44572Kys {
    public int A00;

    @Override // p000X.InterfaceC44572Kys
    public Bitmap DEv() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap thumbnail = MediaStore.Images.Thumbnails.getThumbnail(this.A02, this.A01, 1, options);
        return thumbnail != null ? C42002Jta.A01(thumbnail, this.A00) : thumbnail;
    }
}
