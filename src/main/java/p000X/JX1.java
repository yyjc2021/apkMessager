package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.renderer.photo.components.FullScreenPhotoFragment;
import com.facebook.xapp.messaging.threadview.renderer.photo.components.FullScreenPhotoParams;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JX1 {
    public final InterfaceC22136AgM A00;
    public final ThreadKey A01;
    public final InterfaceC44356KvJ A02;
    public final InterfaceC90084Ig A03;
    public final boolean A04;
    public final boolean A05;

    @NeverInline
    public JX1(ThreadKey threadKey, InterfaceC44356KvJ interfaceC44356KvJ, InterfaceC22136AgM interfaceC22136AgM, InterfaceC90084Ig interfaceC90084Ig, boolean z, boolean z2) {
        C18P.A1J(interfaceC90084Ig, interfaceC44356KvJ);
        this.A03 = interfaceC90084Ig;
        this.A00 = interfaceC22136AgM;
        this.A02 = interfaceC44356KvJ;
        this.A01 = threadKey;
        this.A04 = z;
        this.A05 = z2;
    }

    public void A00(InterfaceC164647mX interfaceC164647mX, Photo photo) {
        FullScreenPhotoFragment fullScreenPhotoFragment;
        C24750yX.A0G(photo, 3);
        C0X0 c0x0BjJ = this.A03.BjJ();
        if (c0x0BjJ == null || c0x0BjJ.A1S() || interfaceC164647mX == null || !(interfaceC164647mX instanceof C5WZ)) {
            return;
        }
        String str = photo.A0D;
        C2N6.A07(str, "photoId");
        String str2 = photo.A0G;
        C2N6.A07(str2, "photoUri");
        String str3 = photo.A0H;
        boolean z = photo.A0I;
        String str4 = photo.A0F;
        boolean z2 = this.A04;
        boolean z3 = this.A05;
        FullScreenPhotoParams fullScreenPhotoParams = new FullScreenPhotoParams();
        fullScreenPhotoParams.A05 = z3;
        fullScreenPhotoParams.A06 = z2;
        fullScreenPhotoParams.A00 = null;
        C2N6.A07(str, "photoId");
        fullScreenPhotoParams.A01 = str;
        fullScreenPhotoParams.A02 = str4;
        C2N6.A07(str2, "photoUri");
        fullScreenPhotoParams.A03 = str2;
        fullScreenPhotoParams.A07 = z;
        fullScreenPhotoParams.A04 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ThreadKey threadKey = this.A01;
        if (threadKey == null) {
            fullScreenPhotoFragment = new FullScreenPhotoFragment();
            fullScreenPhotoFragment.A06 = fullScreenPhotoParams;
        } else {
            fullScreenPhotoFragment = new FullScreenPhotoFragment();
            fullScreenPhotoFragment.A04 = (C5WZ) interfaceC164647mX;
            fullScreenPhotoFragment.A02 = threadKey;
            fullScreenPhotoFragment.A06 = fullScreenPhotoParams;
            fullScreenPhotoFragment.A08 = false;
        }
        fullScreenPhotoFragment.A03 = this.A02;
        fullScreenPhotoFragment.A1G(new C0A7(c0x0BjJ), "full_screen_photo_fragment", true);
    }
}
