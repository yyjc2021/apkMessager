package p000X;

/* renamed from: X.Hfr */
/* loaded from: classes8.dex */
public final class C36941Hfr implements InterfaceC44379Kvh {
    public final String A00;

    public C36941Hfr(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC44379Kvh
    public boolean DEn(HTZ htz) {
        return htz.getId() != null && htz.getId().equals(this.A00);
    }
}
