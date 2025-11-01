package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.H5y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35886H5y implements InterfaceC44471KxD {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GalleryMediaItem A01;
    public final /* synthetic */ Map A02;

    @NeverInline
    public C35886H5y(FbUserSession fbUserSession, GalleryMediaItem galleryMediaItem, Map map) {
        this.A00 = fbUserSession;
        this.A02 = map;
        this.A01 = galleryMediaItem;
    }

    @Override // p000X.InterfaceC44471KxD
    public void BQH(Throwable th) {
    }

    @Override // p000X.InterfaceC44471KxD
    public void BR2(Bitmap bitmap, C2D2 c2d2, String str) throws IOException {
        Uri uriFromFile;
        C24750yX.A0I(bitmap, str);
        File fileA01 = GQ4.A00.A01(bitmap, "", str, "GalleryPreFetchPlugin");
        if (fileA01 == null || (uriFromFile = Uri.fromFile(fileA01)) == null) {
            return;
        }
        this.A02.put(C24750yX.A03(this.A01.A06), uriFromFile);
    }
}
