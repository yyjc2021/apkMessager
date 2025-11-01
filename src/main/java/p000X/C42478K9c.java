package p000X;

/* renamed from: X.K9c, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42478K9c implements C44F {
    public final /* synthetic */ IZM A00;

    public C42478K9c(IZM izm) {
        this.A00 = izm;
    }

    @Override // p000X.C44F
    public Object AOy(C89744Gn c89744Gn, Object obj) {
        IZM izm = this.A00;
        if (izm.A08 == null) {
            return null;
        }
        KDA kda = izm.A0A;
        kda.A09(!kda.A0W.A01, true);
        izm.A09.A00();
        izm.A08.A10(IZM.A00(izm, Boolean.valueOf(kda.A0W.A01)));
        return null;
    }
}
