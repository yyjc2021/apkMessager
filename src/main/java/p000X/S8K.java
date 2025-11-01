package p000X;

/* loaded from: classes11.dex */
public final class S8K extends C7TF {
    @Override // p000X.C7TF
    public /* bridge */ /* synthetic */ float A00(Object obj) {
        C56353S2i c56353S2i = (C56353S2i) obj;
        C24750yX.A0G(c56353S2i, 0);
        return c56353S2i.A00;
    }

    @Override // p000X.C7TF
    public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
        C56353S2i c56353S2i = (C56353S2i) obj;
        C24750yX.A0G(c56353S2i, 0);
        if (c56353S2i.A00 != f) {
            c56353S2i.A00 = f;
            c56353S2i.invalidateSelf();
        }
    }
}
