package p000X;

import android.content.Context;

/* renamed from: X.MYl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46966MYl {
    public Context A00;
    public C02S A01;

    public Integer A00() {
        if (this.A01.A02 == C02P.A0Q) {
            return C0RG.A01;
        }
        throw AnonymousClass001.A0T("Product not supported or wrong dependency is used!");
    }

    public String A01(Integer num) {
        return this.A00.getResources().getString(num.intValue() != 0 ? 2132022696 : 2132022693);
    }
}
