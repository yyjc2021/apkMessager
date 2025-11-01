package p000X;

/* renamed from: X.GjZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35042GjZ implements EA6 {
    public final /* synthetic */ C30229EEa A00;
    public final /* synthetic */ C30246EEu A01;

    public C35042GjZ(C30229EEa c30229EEa, C30246EEu c30246EEu) {
        this.A00 = c30229EEa;
        this.A01 = c30246EEu;
    }

    @Override // p000X.EA6
    public void CAk() {
        C30229EEa c30229EEa = this.A00;
        C30229EEa.A02(c30229EEa);
        if (c30229EEa.A05 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (C18N.A1X(C1CO.A03(), 72343445586388944L)) {
            return;
        }
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c5tv.A0C(this.A01.A08);
    }

    @Override // p000X.EA6
    public void CAl() {
        C5TV c5tv;
        C30229EEa c30229EEa = this.A00;
        C30229EEa.A02(c30229EEa);
        if (c30229EEa.A05 == null) {
            throw AnonymousClass001.A0O();
        }
        if (C18N.A1X(C1CO.A03(), 72343445586388944L) && (c5tv = c30229EEa.A0A) != null && c5tv.A0R()) {
            EFF.A00((EFF) c5tv.A0F.get());
        }
    }

    @Override // p000X.EA6
    public void Ccs() {
        C5TV c5tv = this.A00.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0O();
        }
        if (c5tv.A0R()) {
            C5UK c5ukA01 = C5TV.A01(c5tv);
            C5UK.A08(C4SM.DWELL, c5ukA01, c5ukA01.A08, null, null);
        }
    }
}
