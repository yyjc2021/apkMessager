package p000X;

import com.google.common.base.Predicate;

/* renamed from: X.H7i */
/* loaded from: classes7.dex */
public final class C35918H7i implements Predicate {
    public C1Ae A00;
    public C273418w A01;
    public C30424EMn A02;
    public String A03;

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        Boolean bool;
        C30246EEu c30246EEu = (C30246EEu) obj;
        if (c30246EEu == null || (bool = (Boolean) c30246EEu.A08(this.A02)) == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
