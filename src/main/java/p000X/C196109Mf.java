package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.9Mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196109Mf extends C1H4 {
    public static final CallerContext A01 = CallerContext.A0B("AvatarHeartPowerUpComponent");
    public Uri A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C53F c53f = (C53F) C2J4.A00(c479229a, AZ6.A00, new Object[0]);
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A2P(this.A00);
        c53eA06.A0a(130.0f);
        c53eA06.A0G();
        c53eA06.A2R(c53f);
        c53eA06.A2T(A01);
        c53eA06.A2C("avatar_power_up");
        return AbstractC165617oR.A0E(c53eA06);
    }
}
