package p000X;

/* renamed from: X.DJw */
/* loaded from: classes6.dex */
public final class C28051DJw implements E9H {
    public final /* synthetic */ C08 A00;
    public final /* synthetic */ C4CP A01;

    public C28051DJw(C08 c08, C4CP c4cp) {
        this.A00 = c08;
        this.A01 = c4cp;
    }

    @Override // p000X.E9H
    public void CeI() {
        C08 c08 = this.A00;
        if (c08.A02) {
            return;
        }
        c08.A02 = true;
        C07 c07 = ((B5K) c08).A02;
        if (c07 != null) {
            c07.A01(C2ON.A04);
        }
    }

    @Override // p000X.E9H
    public void onBackPressed() {
        C2ON c2onA1X = this.A00.A1X();
        C2ON c2on = C2ON.A0d;
        C4CP c4cp = this.A01;
        if (c2onA1X == c2on) {
            if (c4cp != null) {
                c4cp.AGS(EnumC680738j.MENU_TAB);
            }
        } else if (c4cp != null) {
            c4cp.CfX(C0RG.A00);
        }
    }
}
