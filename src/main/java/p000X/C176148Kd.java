package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.8Kd */
/* loaded from: classes5.dex */
public final class C176148Kd extends AbstractC191338zW {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final AbstractC200799fs A0A;
    public final InterfaceC90164Io A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176148Kd(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A06 = C27791Ba.A00(context, 68139);
        this.A03 = C273318u.A01(context, 68444);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 68135);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68165);
        this.A0A = new C1916591g(this, 6);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68174);
        this.A0B = C1CO.A08();
    }

    public static final C207049rw A00(C176148Kd c176148Kd) {
        if (!Optional.fromNullable(((C8r3) c176148Kd).A01).isPresent()) {
            return new C207049rw();
        }
        C1928297w c1928297w = (C1928297w) C8r3.A0O(c176148Kd);
        C207049rw c207049rw = new C207049rw();
        C2N6.A06(c1928297w);
        c207049rw.A00 = c1928297w.A00;
        c207049rw.A01 = c1928297w.A01;
        return c207049rw;
    }

    public void A0d(String str) {
        C191188zH c191188zHA0l;
        ImmutableMap immutableMapM424of;
        String str2;
        if (AbstractC165637oT.A0m(this.A04).A00 != 0) {
            C8J3 c8j3 = (C8J3) C273418w.A0D(this.A06);
            FbUserSession fbUserSession = this.A01;
            if (c8j3.A00(fbUserSession)) {
                return;
            }
            if (str.equals("Incoming call view declined by user")) {
                c191188zHA0l = AbstractC165627oS.A0l(this.A09);
                immutableMapM424of = ImmutableMap.m424of((Object) "tag_incomingCallSurface", (Object) "INCOMING_CALL_SCREEN");
                str2 = "DECLINE_CALL";
            } else if (!str.equals("Incoming call view declined by user quick replying")) {
                C78343kV.A03.A06("IncomingCallPresenter", "Unexpected subReason: %s", str);
                C273418w.A0G(this.A03);
                C1929998q.A00(fbUserSession, str);
            } else {
                c191188zHA0l = AbstractC165627oS.A0l(this.A09);
                immutableMapM424of = ImmutableMap.m424of((Object) "tag_incomingCallSurface", (Object) "INCOMING_CALL_SCREEN");
                str2 = "QUICK_RESPONSE";
            }
            c191188zHA0l.BfQ(str2, immutableMapM424of);
            C273418w.A0G(this.A03);
            C1929998q.A00(fbUserSession, str);
        }
    }
}
