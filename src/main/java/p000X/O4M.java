package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Supplier;

/* loaded from: classes9.dex */
public final class O4M implements Supplier {

    /* renamed from: $t */
    public final int f2990$t;
    public final Object A00;
    public final Object A01;

    public O4M(FbUserSession fbUserSession, NG5 ng5, int i) {
        this.f2990$t = i;
        this.A00 = ng5;
        this.A01 = fbUserSession;
    }

    @Override // com.google.common.base.Supplier
    public /* bridge */ /* synthetic */ Object get() {
        int i = this.f2990$t;
        NG5 ng5 = (NG5) this.A00;
        if (i == 0) {
            return ng5.A06.A01((FbUserSession) this.A01);
        }
        NjG njG = ng5.A06;
        return NjG.A00(C18N.A0G(), (FbUserSession) this.A01, njG, "disable_fingerprint_nonce");
    }
}
