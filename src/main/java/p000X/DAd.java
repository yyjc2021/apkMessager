package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.media.viewer.receiver.MessengerChosenComponentReceiver;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* loaded from: classes6.dex */
public final class DAd {
    public static final DAd A00 = new DAd();

    private final Intent A00(Context context, Intent intent) {
        Intent intentA0E = C18N.A0E(context, MessengerChosenComponentReceiver.class);
        intentA0E.setAction("com.facebook.messaging.media.viewer.SHARED_MEDIA_DESTINATION");
        intentA0E.setType(intent.getType());
        C072409y c072409y = new C072409y();
        c072409y.A0D(intentA0E, context.getClassLoader());
        PendingIntent pendingIntentA02 = c072409y.A02(context, 0, 1342177280);
        Resources resources = context.getResources();
        if (pendingIntentA02 == null) {
            Intent intentCreateChooser = Intent.createChooser(intent, resources.getString(2132033027));
            C24750yX.A0C(intentCreateChooser);
            return intentCreateChooser;
        }
        Intent intentCreateChooser2 = Intent.createChooser(intent, resources.getString(2132033027), pendingIntentA02.getIntentSender());
        C24750yX.A0F(intentCreateChooser2);
        return intentCreateChooser2;
    }

    public static final Uri A01(Context context, DownloadedMedia downloadedMedia) {
        String path;
        C24750yX.A0G(downloadedMedia, 2);
        if (!C18O.A1U(context.getApplicationInfo().targetSdkVersion, 24)) {
            return downloadedMedia.A00;
        }
        try {
            Uri uri = downloadedMedia.A00;
            if (uri != null && (path = uri.getPath()) != null) {
                new File(path);
                C0MD c0md = new C0MD();
                c0md.A0H(path);
                return c0md.A0A().A00().A00(context);
            }
        } catch (IOException unused) {
        }
        return null;
    }

    public static final void A02(Context context, Uri uri, String str) {
        if (uri == null) {
            AbstractC165617oR.A1T(AbstractC22359AkK.A0s(context), 2132022332);
            return;
        }
        Intent intentA08 = AnonymousClass001.A08("android.intent.action.SEND");
        intentA08.setType(str);
        intentA08.putExtra(AnonymousClass000.A00(1), uri);
        C09a.A00().A0A().A0B(context, A00.A00(context, intentA08));
    }

    public static final void A03(Context context, String str, List list) {
        if (list.isEmpty()) {
            AbstractC165617oR.A1T(AbstractC22359AkK.A0s(context), 2132022332);
            return;
        }
        Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(109));
        intentA08.setType(str);
        intentA08.putParcelableArrayListExtra(AnonymousClass000.A00(1), AnonymousClass001.A0v(list));
        C09a.A00().A0A().A0B(context, A00.A00(context, intentA08));
    }
}
