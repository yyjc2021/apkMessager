package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176298Ky extends AbstractC191338zW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C4I1 A05;
    public String A06;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C176298Ky c176298Ky) {
        boolean z;
        C8MA c8ma;
        String str = c176298Ky.A06;
        if (str != null) {
            C8MC c8mcAkI = AbstractC165617oR.A0V(c176298Ky.A04).AkI();
            boolean zAreEqual = C24750yX.areEqual((c8mcAkI == null || (c8ma = c8mcAkI.A03) == null) ? null : c8ma.A03, str);
            boolean zA01 = C8JG.A01(C8r3.A0M(c176298Ky), str);
            if (zA01 || !zAreEqual) {
                z = false;
            } else {
                z = true;
                if (!AbstractC165637oT.A0m(c176298Ky.A04).A0M) {
                }
            }
            C21222ADd c21222ADd = new C21222ADd();
            c21222ADd.A01 = zAreEqual;
            c21222ADd.A02 = z;
            c21222ADd.A03 = zA01;
            c21222ADd.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c176298Ky.A0a(c21222ADd);
        }
    }
}
