package p000X;

/* renamed from: X.0Od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10070Od {
    public AbstractC14600ds A00;
    public boolean A01 = true;
    public AbstractC14600ds A02;
    public final AbstractC14600ds A03;
    public final C0Kd A04;

    public AbstractC14600ds A00() {
        boolean zA04 = this.A01 & this.A04.A04(this.A02);
        this.A01 = zA04;
        if (!zA04) {
            return null;
        }
        AbstractC14600ds abstractC14600ds = this.A02;
        AbstractC14600ds abstractC14600ds2 = this.A00;
        AbstractC14600ds abstractC14600ds3 = this.A03;
        abstractC14600ds.A08(abstractC14600ds2, abstractC14600ds3);
        return abstractC14600ds3;
    }

    public C10070Od(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2, AbstractC14600ds abstractC14600ds3, C0Kd c0Kd) {
        this.A04 = c0Kd;
        this.A02 = abstractC14600ds;
        this.A00 = abstractC14600ds2;
        this.A03 = abstractC14600ds3;
    }

    public AbstractC14600ds A01() {
        if (A00() == null) {
            return null;
        }
        AbstractC14600ds abstractC14600ds = this.A00;
        this.A00 = this.A02;
        this.A02 = abstractC14600ds;
        return this.A03;
    }
}
