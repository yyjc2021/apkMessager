package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2PC */
/* loaded from: classes2.dex */
public final class C2PC {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final String A09;

    public C2PC() throws Resources.NotFoundException {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A04 = C273318u.A00(66967);
        this.A05 = C273318u.A00(66084);
        this.A06 = C273318u.A00(66873);
        this.A02 = C273318u.A00(66155);
        this.A01 = C273318u.A00(66156);
        this.A03 = C273318u.A00(67697);
        this.A07 = C273518x.A00(3);
        this.A08 = C273518x.A00(100108);
        String string = contextA00.getResources().getString(2132035193);
        C24750yX.A0C(string);
        this.A09 = string;
    }

    public static final C79003lo A00(C4AX c4ax, String str, String str2, String str3) {
        C79003lo c79003lo = new C79003lo(str, str2, str3);
        c79003lo.A02 = c4ax;
        c79003lo.A01 = EnumC79023lq.A02;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324750331107195L)) {
            c79003lo.A00 = -14384340;
        }
        return c79003lo;
    }
}
