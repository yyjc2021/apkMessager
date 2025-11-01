package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.6yf */
/* loaded from: classes4.dex */
public final class C150016yf {
    public final C273418w A00 = C273518x.A00(49287);

    public final MediaResource A00(FbUserSession fbUserSession, Photo photo, boolean z) {
        C24750yX.A0G(photo, 1);
        MediaResource mediaResourceA0p = photo.A06;
        if (mediaResourceA0p == null) {
            try {
                Uri uriA04 = C0C4.A04(photo.A0G);
                if (uriA04 != null) {
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A0G = uriA04;
                    c5vsA00.A00 = photo.A01;
                    c5vsA00.A04 = photo.A02;
                    String str = photo.A0F;
                    c5vsA00.A0x = str;
                    boolean z2 = photo.A0M;
                    c5vsA00.A0D = z2 ? uriA04 : null;
                    c5vsA00.A1A = z2;
                    c5vsA00.A05 = photo.A05;
                    String str2 = photo.A0H;
                    if (str2 != null && str2.length() != 0) {
                        try {
                            Uri uriA042 = C0C4.A04(str2);
                            if (uriA042 != null) {
                                uriA04 = uriA042;
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    c5vsA00.A0F = uriA04;
                    c5vsA00.A0R = C24750yX.areEqual(str, "video/mp4") ? C5VO.A03 : C5VO.A0G;
                    c5vsA00.A0U = new MediaUploadResult(photo.A0D);
                    mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                }
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            throw AnonymousClass001.A0O();
        }
        return z ? ((C5VN) this.A00.A00.get()).A09(fbUserSession, mediaResourceA0p) : mediaResourceA0p;
    }
}
