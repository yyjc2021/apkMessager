package p000X;

import android.view.animation.DecelerateInterpolator;
import com.facebook.litho.annotations.Comparable;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.42u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C869742u extends AbstractC64162vT implements InterfaceC1079254u {

    @Comparable(type = 3)
    public boolean A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (A9F(c52122Sr) != null) {
            throw AnonymousClass001.A0p();
        }
    }

    @Override // p000X.InterfaceC1079254u
    public AbstractC51872Rq A9F(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 != 0) {
            return null;
        }
        Boolean bool = (Boolean) objArr[0];
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(EnumC51922Rv.GLOBAL, "montage_press");
        c51932RwA00.A03(C2IU.A03);
        c51932RwA00.A02 = new C2S0(new DecelerateInterpolator(), MapboxConstants.ANIMATION_DURATION_SHORT);
        this.A00 = bool.booleanValue();
        return c51932RwA00;
    }
}
