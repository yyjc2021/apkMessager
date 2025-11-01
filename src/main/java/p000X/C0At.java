package p000X;

/* renamed from: X.0At */
/* loaded from: classes.dex */
public final class C0At extends C07370Ao implements C0WF {
    public final void A0G(int i) {
        synchronized (this) {
            Object[] objArr = this.A04;
            if (objArr == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            DG3(Integer.valueOf(((Number) objArr[(objArr.length - 1) & ((int) ((((C07370Ao) this).A03 + ((int) ((Math.min(((C07370Ao) this).A02, r2) + ((C07370Ao) this).A00) - r2))) - 1))]).intValue() + i));
        }
    }

    @Override // p000X.C0WF
    public /* bridge */ /* synthetic */ Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.A04;
            if (objArr == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            numValueOf = Integer.valueOf(AnonymousClass001.A01(objArr[(objArr.length - 1) & ((int) ((((C07370Ao) this).A03 + ((int) ((Math.min(((C07370Ao) this).A02, r2) + ((C07370Ao) this).A00) - r2))) - 1))]));
        }
        return numValueOf;
    }
}
