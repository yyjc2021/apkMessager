package p000X;

/* renamed from: X.NqB */
/* loaded from: classes9.dex */
public abstract class AbstractC49534NqB implements C44F, C4AQ, C4BA, Cloneable {
    public C46135Lrp A02;
    public AbstractC64162vT A01 = A03();
    public InterfaceC49842Hl A00 = A02();

    public abstract C1GB A00(C46135Lrp c46135Lrp);

    public abstract C1GB A01(C46135Lrp c46135Lrp, Object obj);

    public InterfaceC49842Hl A02() {
        return null;
    }

    public abstract AbstractC64162vT A03();

    public AbstractC49534NqB A04() {
        try {
            return (AbstractC49534NqB) super.clone();
        } catch (CloneNotSupportedException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public Object A05(C52052Sj c52052Sj, Object obj) {
        return null;
    }

    public void A06() {
    }

    public void A07() {
    }

    public void A08() {
    }

    public void A09(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
    }

    public abstract void A0A(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2);

    public void A0B(C46135Lrp c46135Lrp) {
    }

    @Override // p000X.C4BA
    public final Object A3h(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        return A05(c52052Sj, obj);
    }

    @Override // p000X.C44F
    public final Object AOy(C89744Gn c89744Gn, Object obj) {
        return null;
    }

    @Override // p000X.C4AQ
    public C44F Amq() {
        return this;
    }
}
