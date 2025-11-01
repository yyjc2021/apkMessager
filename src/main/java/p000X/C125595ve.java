package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;

/* renamed from: X.5ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125595ve implements InterfaceC30108E8u {
    @Override // p000X.InterfaceC30108E8u
    public void AEt(Context context, FbUserSession fbUserSession, InterfaceC30137E9x interfaceC30137E9x, GalleryMediaItem galleryMediaItem) {
        C34160G9x c34160G9x = (C34160G9x) AbstractC272018e.A07(context, 101090);
        String str = galleryMediaItem.A09;
        C24750yX.A0C(str);
        if (c34160G9x.A00(fbUserSession, str)) {
            C34170GAm c34170GAm = (C34170GAm) AbstractC272018e.A07(context, 101091);
            Uri uri = galleryMediaItem.A06;
            C24750yX.A0C(uri);
            if (c34170GAm.A00(uri, fbUserSession, "e2ee_media_picker")) {
                interfaceC30137E9x.C2f();
            }
        }
    }
}
