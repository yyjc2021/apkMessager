package p000X;

import com.facebook.payments.p2p.model.Amount;
import com.google.common.base.Preconditions;

/* renamed from: X.JSm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40792JSm {
    public final C48049Msj A00;
    public final Amount A01;
    public final String A02;
    public final boolean A03;

    public C40792JSm(C48049Msj c48049Msj, Amount amount, Boolean bool, Integer num, String str) {
        Preconditions.checkNotNull(num);
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(amount);
        Preconditions.checkNotNull(c48049Msj);
        Preconditions.checkNotNull(bool);
        this.A02 = str;
        this.A01 = amount;
        this.A00 = c48049Msj;
        this.A03 = bool.booleanValue();
    }
}
