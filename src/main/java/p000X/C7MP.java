package p000X;

/* renamed from: X.7MP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7MP extends AbstractC90344Jm {
    public String rawJSON;

    @Override // p000X.AbstractC38141kx
    public EnumC56012eo A0I() {
        return EnumC56012eo.STRING;
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        return this.rawJSON;
    }

    @Override // p000X.AbstractC90344Jm, p000X.InterfaceC89754Go
    public EnumC39391nP AAH() {
        return EnumC39391nP.A06;
    }

    @Override // p000X.C45C, p000X.C4L4
    public final void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        c4mk.A19(this.rawJSON);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p000X.C45C
    public int hashCode() {
        return this.rawJSON.hashCode();
    }
}
