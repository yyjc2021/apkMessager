package p000X;

import android.view.autofill.AutofillValue;

/* renamed from: X.9hE */
/* loaded from: classes5.dex */
public final class C201459hE {
    public THB A00;
    public C56376S3v A01;
    public C58734Tbl A02;
    public S6E A03;

    public final C58572TUr A00() {
        return new C58572TUr(this.A03, this.A02, new C59567Tsa(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(C59567Tsa c59567Tsa, InterfaceC21921Acf interfaceC21921Acf) {
        boolean z;
        C59557TsM c59557TsM;
        C59557TsM c59557TsM2;
        C56376S3v c56376S3v = this.A01;
        Object[] objArr = c56376S3v.A01;
        int i = c56376S3v.A00;
        for (int i2 = 0; i2 < i; i2++) {
            A8Q a8q = (A8Q) ((InterfaceC21864Abj) objArr[i2]);
            C59567Tsa c59567TsaBCx = interfaceC21921Acf.BCx();
            int i3 = ((C58734Tbl) interfaceC21921Acf).A02;
            String str = null;
            String str2 = (c59567Tsa == null || (c59557TsM2 = (C59557TsM) AbstractC58467THl.A01(c59567Tsa, T9h.A0D)) == null) ? null : c59557TsM2.A00;
            if (c59567TsaBCx != null && (c59557TsM = (C59557TsM) AbstractC58467THl.A01(c59567TsaBCx, T9h.A0D)) != null) {
                str = c59557TsM.A00;
            }
            if (str2 != str) {
                if (str2 == null) {
                    ((C58645TaI) a8q.A04).A00.notifyViewVisibilityChanged(a8q.A01, i3, true);
                } else if (str == null) {
                    ((C58645TaI) a8q.A04).A00.notifyViewVisibilityChanged(a8q.A01, i3, false);
                } else if (C24750yX.areEqual(AbstractC58467THl.A01(c59567TsaBCx, T9h.A02), A08.A00)) {
                    ((C58645TaI) a8q.A04).A00.notifyValueChanged(a8q.A01, i3, AutofillValue.forText(str));
                }
            }
            if (c59567Tsa != null) {
                z = c59567Tsa.A03.A05(T9h.A04);
            }
            boolean z2 = c59567TsaBCx != null && c59567TsaBCx.A03.A05(T9h.A04);
            if (z != z2) {
                S1G s1g = a8q.A03;
                if (z2) {
                    s1g.A05(i3);
                } else {
                    s1g.A06(i3);
                }
            }
        }
    }
}
