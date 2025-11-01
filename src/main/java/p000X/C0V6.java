package p000X;

/* renamed from: X.0V6, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0V6 extends C0V5 implements C0RP {
    public final int arity;

    @Override // p000X.C0RP
    public int getArity() {
        return this.arity;
    }

    @Override // p000X.AbstractC09620Lt
    public String toString() {
        if (this.completion != null) {
            return super.toString();
        }
        String strA00 = C0w5.A00(this);
        C24750yX.A0C(strA00);
        return strA00;
    }

    public C0V6(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.arity = i;
    }
}
