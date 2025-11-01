package p000X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;

/* loaded from: classes7.dex */
public abstract class GRE {
    public static final VideoEdits A00(MediaResource mediaResource) {
        Uri uri = mediaResource.A0E;
        String path = uri != null ? uri.getPath() : null;
        Integer num = mediaResource.A0h;
        boolean z = mediaResource.A18;
        double d = mediaResource.A02 / 1000.0d;
        Double dValueOf = Double.valueOf(d);
        double d2 = mediaResource.A01 / 1000.0d;
        Double dValueOf2 = Double.valueOf(d2);
        String str = mediaResource.A12;
        if (z || !((dValueOf == null || d == (-1.0d) / 1000.0d) && ((dValueOf2 == null || d2 == (-2.0d) / 1000.0d) && ((path == null || path.trim().isEmpty()) && (str == null || str.trim().isEmpty()))))) {
            return new VideoEdits(VideoEdits.initNativeHolder(path, num, z, dValueOf, dValueOf2, false, str));
        }
        return null;
    }

    public static final MailboxSDK$MediaSendOptions A01(ThreadKey threadKey, Integer num, boolean z, boolean z2) {
        MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions = new MailboxSDK$MediaSendOptions();
        mailboxSDK$MediaSendOptions.shouldTranscode = true;
        mailboxSDK$MediaSendOptions.sendByServer = Boolean.valueOf((threadKey.A19() || !((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342155815243028262L, true) || z) ? false : true);
        mailboxSDK$MediaSendOptions.shouldDedupe = true;
        mailboxSDK$MediaSendOptions.useFilePathUpload = true;
        mailboxSDK$MediaSendOptions.visualMessageEphemeralityType = num;
        mailboxSDK$MediaSendOptions.performActionAsPage = Boolean.valueOf(z);
        mailboxSDK$MediaSendOptions.isHD = Boolean.valueOf(z2);
        return mailboxSDK$MediaSendOptions;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(Context context, MediaResource mediaResource) throws Throwable {
        Cursor cursorA01;
        Uri uri = mediaResource.A0G;
        if (uri == null) {
            return "";
        }
        String path = uri.getPath();
        if (path == null) {
            throw AnonymousClass001.A0P("The path of attachment's uri is Null");
        }
        if (GGQ.A01(uri) == C0RG.A01) {
            return path;
        }
        String string = null;
        string = null;
        string = null;
        string = null;
        Cursor cursor = null;
        if (GGQ.A01(uri) == C0RG.A00) {
            try {
                cursorA01 = C09J.A01(context.getContentResolver(), uri, null, null, null, null, -1806290261);
            } catch (SecurityException unused) {
                cursorA01 = null;
            } catch (Throwable th) {
                th = th;
            }
            if (cursorA01 != null) {
                try {
                    cursorA01.moveToFirst();
                    string = cursorA01.getString(0);
                } catch (SecurityException unused2) {
                    if (cursorA01 != null) {
                        cursorA01.close();
                    }
                    if (string == null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorA01;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
                cursorA01.close();
            }
        }
        return string == null ? string : path;
    }

    public static final String A03(Uri uri) {
        String lastPathSegment = uri != null ? uri.getLastPathSegment() : null;
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(lastPathSegment));
        return mimeTypeFromExtension == null ? "" : mimeTypeFromExtension;
    }
}
