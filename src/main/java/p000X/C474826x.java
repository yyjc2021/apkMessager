package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.26x */
/* loaded from: classes2.dex */
public final class C474826x {
    public final Context A00;
    public final C273418w A02 = C273518x.A00(131141);
    public final C273418w A01 = C273518x.A00(131142);

    public C474826x() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00() {
        Integer num;
        FbUserSession fbUserSessionA00 = AbstractC89294Ek.A00();
        if (!A01()) {
            return false;
        }
        if (!C18N.A1X(C1CO.A0A(fbUserSessionA00), 36315138193630726L)) {
            num = C0RG.A01;
        } else if (C18N.A1X(C1CO.A08(), 36315138194286094L)) {
            Context context = this.A00;
            num = (context.getPackageManager() == null || !C0Nt.A04(context.getPackageManager(), "com.facebook.workchat")) ? C0RG.A00 : C0RG.A0C;
        }
        return num == C0RG.A00;
    }

    @NeverInline
    public final boolean A01() {
        return this.A02.A00.get() == C02P.A0D && C273418w.A0K(this.A01);
    }

    public final boolean A02() {
        AbstractC89294Ek.A00();
        if (A00()) {
            return C18N.A1X(C1CO.A08(), 36315138194286094L) || C18N.A1X(C1CO.A08(), 36315138193958409L);
        }
        return false;
    }
}
