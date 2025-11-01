package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class CWI {
    public C273418w A00;

    public final void A00(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0G(fbUserSession, 3);
        C135276Vx c135276Vx = (C135276Vx) ((HRJ) C273418w.A0D(this.A00));
        C6W0 c6w0 = c135276Vx.A06;
        GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
        gd9A0b.A08 = EnumC113315Th.A0M;
        gd9A0b.A00 = EnumC113335Tj.A0F;
        gd9A0b.A0B = str;
        gd9A0b.A04 = threadKey;
        gd9A0b.A0H = true;
        c6w0.A03(c0x0, fbUserSession, new FRXParams(gd9A0b));
    }
}
