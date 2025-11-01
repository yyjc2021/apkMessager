package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;

/* renamed from: X.71D, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71D implements InterfaceC30108E8u {
    public final C273418w A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final C0K4 A03;
    public final FbUserSession A04;

    public C71D(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadKey, 2);
        this.A04 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = AnonymousClass016.A00(C0RG.A0C, C71E.A00);
        this.A01 = C273518x.A00(16436);
        this.A00 = C273518x.A00(69506);
    }

    @Override // p000X.InterfaceC30108E8u
    public void AEt(Context context, FbUserSession fbUserSession, InterfaceC30137E9x interfaceC30137E9x, GalleryMediaItem galleryMediaItem) {
        String str = galleryMediaItem.A09;
        if (str == null || !str.startsWith("video/")) {
            interfaceC30137E9x.C2f();
        } else {
            C273418w.A0E(this.A01).execute(new RunnableC43123KYt(context, fbUserSession, this, interfaceC30137E9x, galleryMediaItem));
        }
    }
}
