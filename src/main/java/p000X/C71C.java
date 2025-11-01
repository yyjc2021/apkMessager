package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;

/* renamed from: X.71C, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71C implements InterfaceC30108E8u {
    public final C4A5 A00;
    public final InterfaceC90084Ig A01;

    public C71C(InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(interfaceC90084Ig, 3);
        this.A01 = interfaceC90084Ig;
        this.A00 = C1CO.A03();
    }

    @Override // p000X.InterfaceC30108E8u
    public void AEt(Context context, FbUserSession fbUserSession, InterfaceC30137E9x interfaceC30137E9x, GalleryMediaItem galleryMediaItem) {
        if (!galleryMediaItem.A0B) {
            String str = galleryMediaItem.A09;
            C24750yX.A0C(str);
            if (!C24750yX.A0W("image/", 1, str)) {
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 49369);
                C0X0 c0x0BjJ = this.A01.BjJ();
                if (c0x0BjJ != null) {
                    ((C137946dB) C273418w.A0D(c273418wA02)).A02(c0x0BjJ, new DJA(c273418wA02, this, interfaceC30137E9x), null, null, "upload_video_interstitial");
                    return;
                }
                return;
            }
        }
        interfaceC30137E9x.C2f();
    }
}
