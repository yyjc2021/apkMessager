package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.MoreObjects;

/* renamed from: X.27u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C476327u {
    public final FbUserSession A00;
    public final EnumC476227t A01;
    public final boolean A02;
    public final boolean A03;

    public C476327u(FbUserSession fbUserSession, EnumC476227t enumC476227t, boolean z, boolean z2) {
        C24750yX.A0G(enumC476227t, 4);
        this.A03 = z;
        this.A02 = z2;
        this.A01 = enumC476227t;
        this.A00 = fbUserSession;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("loadWasFromUserAction", this.A03);
        stringHelper.add("queryStaleData", false);
        return C24750yX.A03(stringHelper);
    }
}
