package p000X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: X.3lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC78843lT {
    public static final Uri A00(Context context, Uri uri) throws IOException {
        String str;
        C24750yX.A0G(context, 0);
        if (uri != null) {
            String scheme = uri.getScheme();
            if (scheme != null && !scheme.equals("file")) {
                String string = uri.toString();
                C24750yX.A0C(string);
                if (!AbstractC18130li.A0V(string, "content://media/internal/audio/media/", false)) {
                    String string2 = uri.toString();
                    C24750yX.A0C(string2);
                    if (!AbstractC18130li.A0V(string2, "system", false)) {
                        try {
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                try {
                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                    return uri;
                                } catch (IOException e) {
                                    AbstractC19000nL.A04("MessagingSoundUtil", "Failed to close asset file descriptor", e);
                                    return uri;
                                }
                            }
                        } catch (FileNotFoundException e2) {
                            e = e2;
                            str = "File not found while opening asset file descriptor";
                            AbstractC19000nL.A04("MessagingSoundUtil", str, e);
                            return null;
                        } catch (SecurityException e3) {
                            e = e3;
                            str = "Security exception while opening asset file descriptor";
                            AbstractC19000nL.A04("MessagingSoundUtil", str, e);
                            return null;
                        } catch (Throwable th) {
                            e = th;
                            str = "Unexpected exception while opening asset file descriptor";
                            AbstractC19000nL.A04("MessagingSoundUtil", str, e);
                            return null;
                        }
                    }
                }
                return uri;
            }
            if (new File(uri.getPath()).exists()) {
                return uri;
            }
        }
        return null;
    }
}
