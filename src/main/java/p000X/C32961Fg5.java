package p000X;

/* renamed from: X.Fg5 */
/* loaded from: classes7.dex */
public final class C32961Fg5 {
    public C06A A00;

    public final synchronized G4C A00(C34222GDf c34222GDf, String str) {
        C06A c06a;
        StringBuilder sbA0n;
        C24750yX.A0G(str, 0);
        c06a = this.A00;
        sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(':');
        return (G4C) c06a.get(AnonymousClass001.A0b(c34222GDf, sbA0n));
    }

    public final synchronized void A01(C34222GDf c34222GDf, G4C g4c, String str) {
        C06A c06a = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(':');
        c06a.put(AnonymousClass001.A0b(c34222GDf, sbA0n), g4c);
    }
}
