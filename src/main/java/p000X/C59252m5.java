package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.rewritenative.ZeroNativeRequestInterceptor;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2m5 */
/* loaded from: classes2.dex */
public final class C59252m5 implements InterfaceC89504Fm {
    public ZeroNativeRequestInterceptor A00 = null;
    public final C0M4 A01 = new C271818c(68604);

    @Override // p000X.InterfaceC89504Fm
    public boolean CQz(FbUserSession fbUserSession, ImmutableList immutableList) {
        if (this.A00 == null) {
            return false;
        }
        this.A01.get();
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313609185402338L)) {
            return false;
        }
        this.A00.rulesChanged(fbUserSession, immutableList);
        return false;
    }
}
