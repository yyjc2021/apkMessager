package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;

/* renamed from: X.Ctc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27370Ctc {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public AiBotProactiveNudgingRepository A06;
    public Boolean A07;
    public Object A08;
    public C4D0 A09;
    public InterfaceC880948m A0A;
    public boolean A0B;

    public static final void A00(C27370Ctc c27370Ctc) {
        if (!AbstractC22359AkK.A1Y(c27370Ctc.A07) || c27370Ctc.A0B) {
            return;
        }
        InterfaceC880948m interfaceC880948m = c27370Ctc.A0A;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
            c27370Ctc.A0A = null;
        }
        c27370Ctc.A0A = AbstractC22353AkE.A16(AbstractC22353AkE.A14(), new C22436Ala(c27370Ctc, null, 33), c27370Ctc.A09);
    }
}
