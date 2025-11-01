package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.346, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass346 extends C4BN {
    public final FbUserSession A00;
    public final C273418w A01;

    @NeverInline
    public AnonymousClass346(C4H2 c4h2) {
        super(null);
        this.A01 = C273518x.A00(67656);
        this.A00 = C18P.A0K();
    }

    @Override // p000X.C4H2
    public Boolean BZU(String str) {
        boolean z;
        if (C18N.A1X(C1CO.A08(), 36325914266590028L) && ((C1YA) C273418w.A0D(this.A01)).A00()) {
            if (!AbstractC204539nG.A00.contains(str)) {
                z = AbstractC204529nF.A00.contains(str);
            }
            return Boolean.valueOf(z);
        }
        C4H2 c4h2 = super.A00;
        if (c4h2 != null) {
            return c4h2.BZU(str);
        }
        return null;
    }

    public AnonymousClass346() {
        super(null);
        this.A01 = C273518x.A00(67656);
        this.A00 = C18P.A0K();
    }
}
