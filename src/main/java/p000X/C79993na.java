package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79993na {
    public final /* synthetic */ FbUserSession A04;
    public final boolean A03 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319128218909643L);
    public final boolean A00 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319128218844106L);
    public final boolean A02 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319128219040716L);
    public final boolean A01 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319128219433934L);

    public C79993na(FbUserSession fbUserSession) {
        this.A04 = fbUserSession;
    }

    public boolean A00() {
        return this.A00;
    }

    public boolean A01() {
        return this.A02;
    }

    public boolean A02() {
        return this.A03;
    }

    public boolean A03() {
        C1DO c1do = C1DO.A0A;
        C24750yX.A0D(c1do);
        return AbstractC189458wB.A01(c1do) || AbstractC189458wB.A00(this.A04, c1do);
    }
}
