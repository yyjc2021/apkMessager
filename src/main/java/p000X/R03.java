package p000X;

/* loaded from: classes10.dex */
public final class R03 implements InterfaceC56064RvE {
    public final C54322R0r A00 = new C54322R0r();

    @Override // p000X.InterfaceC56064RvE
    public boolean DEF(C132756Mc c132756Mc) {
        String str = c132756Mc.A0b;
        return this.A00.DEF(c132756Mc) || AbstractC57752iI.A00(str, "application/cea-608") || AbstractC57752iI.A00(str, "application/x-mp4-cea-608") || AbstractC57752iI.A00(str, "application/cea-708");
    }
}
