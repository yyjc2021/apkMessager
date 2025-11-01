package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.8Vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177558Vo extends C1H4 {
    public final AbstractC90674Kz A00;
    public final Message A01;
    public final FbUserSession A02;
    public final InterfaceC187048r6 A03;
    public final ImmutableList A04;

    public C177558Vo(FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, Message message, ImmutableList immutableList) {
        this.A02 = fbUserSession;
        this.A00 = abstractC90674Kz;
        this.A01 = message;
        this.A04 = immutableList;
        this.A03 = interfaceC187048r6;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C186298pl c186298pl = (C186298pl) AbstractC12100Xa.A0a(this.A04, 0);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(4.0d);
        C29X c29x = new C29X(new C29X(null, new C61682qx(C0RG.A0A, 0, jDoubleToRawLongBits)), new C61682qx(C0RG.A0B, 0, Double.doubleToRawLongBits(12.0d)));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        if (c186298pl != null) {
            FbUserSession fbUserSession = this.A02;
            UserKey userKey = (UserKey) c186298pl.A01;
            InterfaceC187048r6 interfaceC187048r6 = this.A03;
            C29X c29x2 = new C29X(null, new C123305rI(c2h4.A00, EnumC51922Rv.GLOBAL, "seen_head"));
            Integer num = C0RG.A1G;
            c2h4.A00(new C177568Vq(fbUserSession, new C29X(new C29X(c29x2, new C80U(num, jDoubleToRawLongBits)), new C61692qy(num, new C186668qQ(33, c2h4, this), 2)), interfaceC187048r6, userKey));
        }
        return C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, enumC49622Gn, null, false);
    }
}
