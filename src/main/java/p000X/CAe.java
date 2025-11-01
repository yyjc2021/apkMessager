package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class CAe extends AbstractC93944aY {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public boolean A03;

    @Override // p000X.AbstractC93944aY
    public C1GB A03(C41681s6 c41681s6, int i, int i2) {
        return new C24960BoD(this.A00, this.A01, this.A02, this.A03);
    }

    @Override // p000X.AbstractC93944aY
    public String A04() {
        String strA0X = AnonymousClass001.A0X(this);
        C24750yX.A0C(strA0X);
        return strA0X;
    }
}
