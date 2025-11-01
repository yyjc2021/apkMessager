package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.EOe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30456EOe extends C0X6 {
    public final /* synthetic */ C30229EEa A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C30456EOe(C0X0 c0x0, C30229EEa c30229EEa) {
        super(c0x0);
        this.A00 = c30229EEa;
    }

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        C30229EEa c30229EEa = this.A00;
        return AbstractC93744aC.A0k(AbstractC93744aC.A06(c30229EEa.A15), C30229EEa.A0Y(c30229EEa)[i].titleResId);
    }

    @Override // p000X.C0X5
    public int A0D() {
        return C30229EEa.A0Y(this.A00).length;
    }

    @Override // p000X.C0X6
    public Fragment A0K(int i) {
        C30229EEa c30229EEa = this.A00;
        FN5 fn5 = C30229EEa.A0Y(c30229EEa)[i];
        Fragment fragment = (Fragment) c30229EEa.A0v.get(fn5);
        return fragment == null ? ECJ.A0M(fn5) : fragment;
    }
}
