package p000X;

import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;

/* renamed from: X.AMi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21428AMi implements InterfaceC22152Agc {
    public final LifecycleOwner A00;

    public C21428AMi(LifecycleOwner lifecycleOwner) {
        this.A00 = lifecycleOwner;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return AnonymousClass709.A0Z;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        C6EA c6ea = (C6EA) ((C131016Ek) interfaceC21908AcS).A00;
        Photo photo = c6ea.A00;
        String str = photo.A0G;
        C24750yX.A0C(str);
        String strA0Y = AbstractC18140lj.A0Y(str, "msys://", "content://");
        LifecycleOwner lifecycleOwner = this.A00;
        String str2 = photo.A0D;
        C24750yX.A0C(str2);
        C29Y c29y = C29X.A02;
        Resources resourcesA09 = AbstractC165607oQ.A09(c44101wk);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A00, 0, resourcesA09.getDimensionPixelSize(2132344848) | 9221401712017801216L), C0RG.A0C, 0, 9221401712017801216L | resourcesA09.getDimensionPixelSize(2132344848));
        boolean z = c6ea.A0F;
        int i2 = C0424R.string.mapbox_style_light;
        if (z) {
            i2 = 2132032905;
        }
        return new C25004Bov(lifecycleOwner, AbstractC165637oT.A0U(c29xA00, c44101wk.A0P(i2), 0), str2, strA0Y, 0.6f);
    }
}
