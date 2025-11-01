package p000X;

import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;

/* renamed from: X.JjV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41553JjV {
    public static final Uri A00 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    public static final Uri A01 = MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI;

    static {
        synchronized (C0RC.class) {
        }
        Environment.getExternalStorageDirectory().toString();
    }
}
