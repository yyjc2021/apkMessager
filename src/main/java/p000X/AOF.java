package p000X;

import android.net.Uri;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes5.dex */
public final class AOF implements C4LW {
    public int A00;
    public InputContentInfoCompat A01;
    public FbUserSession A02;
    public C5VN A03;
    public AnonymousClass469 A04;
    public SettableFuture A05;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C0TW c0tw = C0TW.$redex_init_class;
        if ((this.A00 & 1) != 0) {
            try {
                this.A01.releasePermission();
            } catch (Exception unused) {
            }
        }
        C18960nH.A0K(C137356c9.__redex_internal_original_name, "Error downloading commit content uri %s", th, this.A01.getContentUri());
        this.A05.setException(th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        DownloadedMedia downloadedMedia = (DownloadedMedia) obj;
        C0TW c0tw = C0TW.$redex_init_class;
        if ((this.A00 & 1) != 0) {
            try {
                this.A01.releasePermission();
            } catch (Exception unused) {
            }
        }
        if (downloadedMedia == null || downloadedMedia.A00 == null) {
            C18960nH.A0N(C137356c9.__redex_internal_original_name, "Error downloading commit content uri %s, media result %s", this.A01.getContentUri(), downloadedMedia != null ? AbstractC33147Fkk.A00(downloadedMedia.A01) : "n/a");
            this.A05.setException(AnonymousClass001.A0T("Media not found"));
            return;
        }
        C5VS c5vs = new C5VS();
        c5vs.A02();
        Uri uri = downloadedMedia.A00;
        if (uri == null) {
            throw AnonymousClass001.A0O();
        }
        c5vs.A0G = uri;
        c5vs.A0Z = new MediaResourceSendSource(C5VY.A0e, C5VZ.A07);
        InputContentInfoCompat inputContentInfoCompat = this.A01;
        if (inputContentInfoCompat.getDescription().getMimeTypeCount() > 0) {
            c5vs.A0x = inputContentInfoCompat.getDescription().getMimeType(0);
        }
        this.A05.setFuture(this.A04.submit(new C90V(c5vs, this, 2)));
    }
}
