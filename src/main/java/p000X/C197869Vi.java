package p000X;

import java.util.Map;

/* renamed from: X.9Vi */
/* loaded from: classes5.dex */
public final class C197869Vi extends C197879Vj implements InterfaceC55821RqH, C8DJ, InterfaceC22338Ajz {
    public C197869Vi() {
        super(new A27("default", 0.0f, 0.0f));
    }

    @Override // p000X.C197879Vj, p000X.C8DJ
    public Map AxG() {
        super.AxG();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C197879Vj, p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        C24750yX.A0G(c8df, 0);
        A27 a27 = this.A00;
        if (a27.saturation == 0.0f && a27.brightness == 0.0f && a27.contrast == 0.0f && a27.hue == 0.0f) {
            return false;
        }
        return super.C24(c8df, j);
    }
}
