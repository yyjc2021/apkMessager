package p000X;

import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;

/* renamed from: X.CDo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25802CDo extends C25804CDq implements EC6 {
    public ErrorType A00;

    @Override // p000X.EC6
    public ErrorType Amm() {
        return this.A00;
    }

    @Override // p000X.C25804CDq, p000X.DU2
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof AbstractC25801CDn) && super.equals(obj) && this.A00 == ((AbstractC25801CDn) obj).A00);
    }

    @Override // p000X.C25804CDq, p000X.DU2
    public int hashCode() {
        return AbstractC93744aC.A03(Integer.valueOf(super.hashCode()), this.A00);
    }
}
