package p000X;

import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import java.util.List;

/* loaded from: classes8.dex */
public final class JTU {
    public boolean A00;
    public final Uri A01;
    public final String A02;
    public final String A03;
    public final List A04;

    public JTU(List list, int i) {
        Uri contentUri;
        if (i != 2) {
            this.A03 = Environment.DIRECTORY_DOWNLOADS;
            if (Build.VERSION.SDK_INT >= 29) {
                contentUri = MediaStore.Downloads.getContentUri("external_primary");
                C24750yX.A0C(contentUri);
            } else {
                contentUri = Uri.EMPTY;
                C24750yX.A0D(contentUri);
            }
            this.A01 = contentUri;
        } else {
            this.A03 = Environment.DIRECTORY_PICTURES;
            this.A01 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            this.A02 = "image/*";
            this.A00 = true;
        }
        this.A04 = list;
    }
}
