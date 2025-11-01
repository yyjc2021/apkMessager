package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204259mk {
    @NeverInline
    public static final boolean A00(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!(interfaceC164647mX instanceof C5WZ)) {
            return false;
        }
        Photo photo = (Photo) AbstractC12100Xa.A0V(((C5WZ) interfaceC164647mX).A01);
        return C24750yX.areEqual(photo != null ? photo.A0F : null, "video/mp4");
    }
}
