package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.H5z, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35887H5z implements InterfaceC44471KxD {
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Sticker A02;
    public final /* synthetic */ C32937FfT A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ InterfaceC89104Dm A06;
    public final /* synthetic */ boolean A07;

    public C35887H5z(Uri uri, FbUserSession fbUserSession, Sticker sticker, C32937FfT c32937FfT, String str, String str2, InterfaceC89104Dm interfaceC89104Dm, boolean z) {
        this.A02 = sticker;
        this.A01 = fbUserSession;
        this.A03 = c32937FfT;
        this.A07 = z;
        this.A05 = str;
        this.A00 = uri;
        this.A04 = str2;
        this.A06 = interfaceC89104Dm;
    }

    @Override // p000X.InterfaceC44471KxD
    public void BQH(Throwable th) {
        this.A06.resumeWith(null);
    }

    @Override // p000X.InterfaceC44471KxD
    public void BR2(Bitmap bitmap, C2D2 c2d2, String str) {
        String str2 = str;
        C24750yX.A0I(bitmap, str);
        Sticker sticker = this.A02;
        String str3 = sticker.A0D;
        if (C5x9.A01(sticker) && sticker.A01 != null && C18N.A1X(C1CO.A03(), 72339988138037074L)) {
            str2 = "image/webp";
        } else {
            C32937FfT c32937FfT = this.A03;
            if (this.A07 && ((C139276fd) C273418w.A0D(c32937FfT.A04)).A06(sticker) != null) {
                str2 = "text/json";
            }
        }
        this.A06.resumeWith(new C46119Lqo(bitmap, this.A00, c2d2, str3, str2, this.A05, this.A04));
    }
}
