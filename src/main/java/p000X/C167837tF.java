package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.7tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167837tF implements InterfaceC44631Kzp {
    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        Photo photo = (Photo) AbstractC12100Xa.A0V(((C5WZ) ((C131016Ek) interfaceC21908AcS).A00).A01);
        return photo != null && photo.A0K && C24750yX.areEqual(photo.A0F, "video/mp4");
    }
}
