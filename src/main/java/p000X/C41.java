package p000X;

/* loaded from: classes6.dex */
public final class C41 extends AbstractC26035CPe {
    public final Exception A00;

    public C41(Exception exc) {
        C24750yX.A0G(exc, 1);
        this.A00 = exc;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C41) && AbstractC18140lj.A0c(((C41) obj).A00.getMessage(), this.A00.getMessage(), false);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
