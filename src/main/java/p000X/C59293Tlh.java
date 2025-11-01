package p000X;

/* renamed from: X.Tlh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59293Tlh implements U8X {
    public String A00;

    @Override // p000X.U8X
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        boolean zContains;
        C59351Tmn c59351Tmn = (C59351Tmn) T85.A00.get(obj);
        if (c59351Tmn != null) {
            zContains = c59351Tmn.A00.contains(this.A00);
        } else {
            zContains = false;
        }
        return Boolean.valueOf(zContains);
    }
}
