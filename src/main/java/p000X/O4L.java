package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Supplier;

/* loaded from: classes9.dex */
public final class O4L implements Supplier {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NG5 A01;
    public final /* synthetic */ String A02;

    public O4L(FbUserSession fbUserSession, NG5 ng5, String str) {
        this.A01 = ng5;
        this.A02 = str;
        this.A00 = fbUserSession;
    }

    @Override // com.google.common.base.Supplier
    public /* bridge */ /* synthetic */ Object get() {
        return this.A01.A06.A02(this.A00, this.A02);
    }
}
