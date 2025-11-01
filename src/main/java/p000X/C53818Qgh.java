package p000X;

import android.net.Uri;
import com.facebook.ipc.media.data.MediaData;

/* renamed from: X.Qgh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53818Qgh {
    public static final C54073Qnk A00 = new C54073Qnk();

    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C53727QZq A00(PhT phT, MediaData mediaData) {
        boolean z;
        C24750yX.A0G(mediaData, 0);
        Uri uriA03 = mediaData.A03();
        if (uriA03.getPath() != null) {
            z = NDF.A04.matcher(uriA03.getPath()).find();
        }
        return C54073Qnk.A04(phT, mediaData, z);
    }
}
