package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.6pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144806pQ extends C0RQ implements Function0 {
    public static final C144806pQ A00 = new C144806pQ();

    public C144806pQ() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        AbstractC272018e.A05(68485);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        AK6 ak6 = (AK6) AbstractC29061Hl.A06(fbUserSessionA02, 67626);
        if (!C18N.A1V(C1DO.A07, C1CO.A0A(fbUserSessionA02), 2342159457373990000L)) {
            z = C31481Sx.A01();
        }
        C24750yX.A0G(ak6, 1);
        C159427dc c159427dc = new C159427dc();
        c159427dc.A00 = ak6;
        c159427dc.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c159427dc;
    }
}
