package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;

/* loaded from: classes9.dex */
public final class N0R {
    public final NNL A00 = (NNL) AbstractC272018e.A05(132417);
    public final NNX A04 = (NNX) C272118f.A01(132447);
    public final C0M4 A01 = AbstractC93744aC.A0H();
    public final C0M4 A02 = C271818c.A00(16960);
    public final C0M4 A03 = ECK.A0N();

    public boolean A00(Context context, Uri uri) {
        String strA0h;
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equals("content")) {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
            if (fileExtensionFromUrl == null) {
                return false;
            }
            strA0h = AbstractC44811L6q.A0h(fileExtensionFromUrl);
        } else {
            strA0h = context.getContentResolver().getType(uri);
        }
        return strA0h != null && strA0h.equals("video/mp4");
    }
}
