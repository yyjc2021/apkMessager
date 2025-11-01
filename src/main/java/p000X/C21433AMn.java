package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.AMn */
/* loaded from: classes5.dex */
public final class C21433AMn implements InterfaceC22152Agc {
    public final AnonymousClass709 A00 = AnonymousClass709.A0Y;
    public final LifecycleOwner A01;

    @NeverInline
    public C21433AMn(LifecycleOwner lifecycleOwner) {
        this.A01 = lifecycleOwner;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, c6ba);
        C18O.A1M(interfaceC21908AcS, 2, list);
        C6EA c6ea = (C6EA) ((C131016Ek) interfaceC21908AcS).A00;
        Photo photo = c6ea.A00;
        String str = photo.A0G;
        C24750yX.A0C(str);
        String strA0Y = AbstractC18140lj.A0Y(str, "msys://", "content://");
        LifecycleOwner lifecycleOwner = this.A01;
        String str2 = photo.A0D;
        C24750yX.A0C(str2);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A00, 0, AbstractC165617oR.A07(photo.A02));
        String strA0P = c6ea.A01;
        if (strA0P == null) {
            boolean z = c6ea.A0F;
            int i2 = C0424R.string.mapbox_style_light;
            if (z) {
                i2 = 2132032905;
            }
            strA0P = c44101wk.A0P(i2);
        }
        if (strA0P != null) {
            c29xA00 = AbstractC165637oT.A0U(c29xA00, strA0P, 0);
        }
        return new C25004Bov(lifecycleOwner, AbstractC165637oT.A0R(c29xA00, C0RG.A0u, 2, zA0Q), str2, strA0Y, 1.0f);
    }
}
