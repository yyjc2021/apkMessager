package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.MimeType;

/* loaded from: classes9.dex */
public final class NjH implements CallerContextable {
    public Uri A00;
    public Uri A01;
    public C2D2 A02;
    public C2D2 A03;
    public final C273418w A04 = C273518x.A00(32785);
    public final C273418w A05 = AbstractC165607oQ.A0K();
    public final C273418w A06 = C273518x.A00(16449);
    public static final String __redex_internal_original_name = "InspirationPhotoCaptureCache";
    public static final CallerContext A07 = CallerContext.A0B(__redex_internal_original_name);

    public final MediaItem A00(Uri uri, FbUserSession fbUserSession, C2D2 c2d2, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C2D2 c2d22 = this.A02;
        if (c2d22 != null) {
            c2d22.close();
        }
        this.A02 = c2d2.A07();
        this.A00 = uri;
        QlH qlH = new QlH();
        qlH.A0O = str;
        qlH.A0E = PeB.A03;
        qlH.A04(uri);
        qlH.A05(MimeType.A05);
        qlH.A08 = ((Bitmap) c2d2.A09()).getWidth();
        qlH.A05 = ((Bitmap) c2d2.A09()).getHeight();
        return new MediaItem(new MediaData(qlH));
    }

    public final void A01() {
        C2D2 c2d2 = this.A02;
        if (c2d2 != null) {
            c2d2.close();
            this.A02 = null;
            this.A00 = null;
        }
        C2D2 c2d22 = this.A03;
        if (c2d22 != null) {
            c2d22.close();
        }
        this.A03 = null;
    }

    public final void A02(Uri uri) {
        C2D2 c2d2 = this.A02;
        if (c2d2 != null && uri == this.A00) {
            c2d2.close();
            this.A02 = null;
            this.A00 = null;
        }
        C2D2 c2d22 = this.A03;
        if (c2d22 != null) {
            c2d22.close();
        }
        this.A03 = null;
    }

    public final void A03(FbUserSession fbUserSession, C2CD c2cd, InterfaceC44508Kxq interfaceC44508Kxq, MediaData mediaData, boolean z) {
        C2D2 c2d2;
        C2D2 c2d22;
        C24750yX.A0G(fbUserSession, 0);
        C1C7.A02(null, fbUserSession, 132666);
        String str = mediaData.f3526id;
        if (!"dummy_inspiration_capture_id".equals(str)) {
            C24750yX.areEqual(str, "ar_ads_capture_id");
            if (!C24750yX.areEqual(mediaData.A03(), this.A00) || (c2d2 = this.A02) == null || !c2d2.A0A()) {
                if (z) {
                    interfaceC44508Kxq.onFailure(AnonymousClass001.A0T("No matching bitmap is cached"));
                    return;
                } else {
                    if (c2cd == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    this.A01 = c2cd.A05;
                    ((C2DT) C273418w.A0D(this.A04)).A09(c2cd, A07).DDv(new C37848Hyn(1, interfaceC44508Kxq, c2cd, this), C273418w.A0E(C18N.A1X(C1CO.A03(), 72340683922740962L) ? this.A06 : this.A05));
                    return;
                }
            }
            c2d22 = this.A02;
            if (c2d22 == null || !c2d22.A0A()) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            c2d22 = this.A02;
            if (c2d22 == null || !c2d22.A0A()) {
                interfaceC44508Kxq.onFailure(AnonymousClass001.A0T("Bitmap reference unavailable."));
                return;
            }
        }
        interfaceC44508Kxq.CXh(c2d22);
    }
}
