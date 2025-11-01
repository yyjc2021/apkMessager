package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import java.util.Locale;

/* renamed from: X.839, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class AnonymousClass839 {
    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C83A A00(Context context, Uri uri) {
        String mimeTypeFromExtension;
        if (uri == null) {
            mimeTypeFromExtension = "";
        } else {
            String scheme = uri.getScheme();
            if (scheme == null || !scheme.equals("content")) {
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                if (fileExtensionFromUrl == null) {
                    C24750yX.A0F(fileExtensionFromUrl);
                }
                Locale locale = Locale.US;
                C24750yX.A0D(locale);
                String lowerCase = fileExtensionFromUrl.toLowerCase(locale);
                C24750yX.A0C(lowerCase);
                mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
            } else {
                mimeTypeFromExtension = context.getContentResolver().getType(uri);
            }
            if (mimeTypeFromExtension == null) {
            }
        }
        return A01(uri, mimeTypeFromExtension, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C83A A01(Uri uri, String str, boolean z) {
        String scheme;
        int i;
        Integer num;
        Integer numValueOf;
        String scheme2;
        C83A c83a = new C83A();
        c83a.A07 = str;
        c83a.A08 = z;
        if (uri != null) {
            if (!C66I.A01(uri) || (scheme2 = uri.getScheme()) == null) {
                if (C66I.A01(uri) && (scheme = uri.getScheme()) != null) {
                    boolean zEquals = scheme.equals("content");
                    i = 1;
                    if (zEquals) {
                        num = C0RG.A0C;
                        if (1 - num.intValue() != 0) {
                            i = 3;
                        }
                        numValueOf = Integer.valueOf(i);
                        if (numValueOf != null) {
                            c83a.A02 = numValueOf;
                        }
                    }
                }
                if (!C66I.A01(uri)) {
                    c83a.A03 = 0;
                }
            } else {
                boolean zEquals2 = scheme2.equals(DGWRegionHintManager.SERVICE_KEY_MSYS);
                i = 1;
                if (zEquals2) {
                    num = C0RG.A01;
                }
                if (1 - num.intValue() != 0) {
                }
                numValueOf = Integer.valueOf(i);
                if (numValueOf != null) {
                }
                if (!C66I.A01(uri)) {
                }
            }
        }
        return c83a;
    }
}
