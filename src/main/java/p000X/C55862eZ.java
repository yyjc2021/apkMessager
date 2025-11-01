package p000X;

/* renamed from: X.2eZ */
/* loaded from: classes2.dex */
public final class C55862eZ extends AbstractC88684Bk {
    public Boolean A00;

    @Override // p000X.AbstractC88684Bk
    public Integer A00() {
        return C0RG.A01;
    }

    @Override // p000X.C46U
    public boolean BXT() {
        Boolean bool = this.A00;
        if (bool == null) {
            bool = (Boolean) AbstractC272018e.A05(16675);
            this.A00 = bool;
            if (bool == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        }
        return bool.booleanValue();
    }
}
