package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.4xM */
/* loaded from: classes4.dex */
public final class C105504xM extends AbstractC90344Jm {
    public static final C105504xM A00 = new C105504xM();
    public static final long serialVersionUID = 1;

    public static C105504xM A00() {
        return A00;
    }

    @Override // p000X.AbstractC38141kx
    public EnumC56012eo A0I() {
        return EnumC56012eo.NULL;
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        return StrictModeDI.empty;
    }

    @Override // p000X.AbstractC90344Jm, p000X.InterfaceC89754Go
    public EnumC39391nP AAH() {
        return EnumC39391nP.A09;
    }

    @Override // p000X.C45C, p000X.C4L4
    public final void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        abstractC90784Lo.A0W(c4mk);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        return obj == this || (obj instanceof C105504xM);
    }

    @Override // p000X.C45C
    public int hashCode() {
        return 4;
    }

    public Object readResolve() {
        return A00;
    }
}
