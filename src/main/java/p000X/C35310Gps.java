package p000X;

/* renamed from: X.Gps, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35310Gps implements HNW {
    public final /* synthetic */ C30229EEa A00;

    public C35310Gps(C30229EEa c30229EEa) {
        this.A00 = c30229EEa;
    }

    public void A00(boolean z, boolean z2) {
        C30229EEa c30229EEa = this.A00;
        String str = c30229EEa.A0f;
        if (str == null || AbstractC18130li.A0Q(str)) {
            return;
        }
        c30229EEa.A0k = z;
        C30229EEa.A0K(c30229EEa);
        c30229EEa.A0l = z2;
    }

    @Override // p000X.HNW
    public /* bridge */ /* synthetic */ void CD6(boolean z) {
        HSX hsxA1Z = this.A00.A1Z();
        boolean z2 = false;
        if (hsxA1Z != null && hsxA1Z.AuY()) {
            z2 = true;
        }
        A00(!z, z2);
    }
}
