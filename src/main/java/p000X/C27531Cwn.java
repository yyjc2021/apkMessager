package p000X;

import android.text.TextUtils;

/* renamed from: X.Cwn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27531Cwn {
    public int A00 = 0;
    public String A01;
    public String A02;
    public boolean A03;

    public C27206Cqb A00() {
        boolean z = true;
        if (TextUtils.isEmpty(this.A01) && TextUtils.isEmpty(null)) {
            z = false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.A02);
        if (z && !zIsEmpty) {
            throw AnonymousClass001.A0L("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
        }
        if (!this.A03 && !z && zIsEmpty) {
            throw AnonymousClass001.A0L("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        C27206Cqb c27206Cqb = new C27206Cqb();
        c27206Cqb.A00 = 0;
        c27206Cqb.A01 = this.A01;
        c27206Cqb.A00 = this.A00;
        c27206Cqb.A02 = this.A02;
        return c27206Cqb;
    }
}
