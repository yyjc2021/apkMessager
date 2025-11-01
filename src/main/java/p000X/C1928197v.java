package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.97v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1928197v {
    public final /* synthetic */ C1927997q A00;

    public C1928197v(C1927997q c1927997q) {
        this.A00 = c1927997q;
    }

    public void A00() {
        C1927997q c1927997q = this.A00;
        if (!(AbstractC189448wA.A00(AbstractC165627oS.A0q(C8J1.A02(c1927997q))) instanceof C197679Ty)) {
            C176148Kd c176148Kd = (C176148Kd) c1927997q.A09.getValue();
            if (c176148Kd == null) {
                throw AnonymousClass001.A0O();
            }
            c176148Kd.A0d("Incoming call view declined by user");
            return;
        }
        C97r c97r = c1927997q.A02;
        if (c97r != null) {
            C8G2 c8g2 = c97r.A00;
            C8G2.A02(c8g2);
            C8G2.A03(c8g2);
        }
    }

    public void A01(boolean z) {
        C1927997q c1927997q = this.A00;
        String string = c1927997q.requireArguments().getString("answer_source");
        boolean z2 = AbstractC189448wA.A00(AbstractC165627oS.A0q(C8J1.A02(c1927997q))) instanceof C197679Ty;
        C176148Kd c176148Kd = (C176148Kd) c1927997q.A09.getValue();
        if (z2) {
            if (c176148Kd == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC91244Nt abstractC91244NtA02 = ((C8GN) C273418w.A0D(c176148Kd.A08)).A02(((AbstractC191338zW) c176148Kd).A01);
            if (abstractC91244NtA02 != null) {
                FbUserSession fbUserSession = c176148Kd.A01;
                Context context = c176148Kd.A00;
                ((AnonymousClass463) AbstractC29061Hl.A04(context, fbUserSession, 66124)).A0F(context, fbUserSession, abstractC91244NtA02);
                return;
            }
            return;
        }
        if (c176148Kd == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (C8r3.A0S(c176148Kd)) {
            C8J3 c8j3 = (C8J3) C273418w.A0D(c176148Kd.A06);
            FbUserSession fbUserSession2 = c176148Kd.A01;
            if (c8j3.A00(fbUserSession2)) {
                return;
            }
            ((C191188zH) AbstractC165627oS.A0m(c176148Kd.A09)).BfQ("ACCEPT_CALL", ImmutableMap.m424of((Object) "tag_incomingCallSurface", (Object) "INCOMING_CALL_SCREEN"));
            AnonymousClass993 anonymousClass993 = (AnonymousClass993) AnonymousClass993.A00.get(string);
            if (anonymousClass993 == null) {
                anonymousClass993 = AnonymousClass993.A05;
            }
            ((C1929998q) C273418w.A0D(c176148Kd.A03)).A01(((C62082rd) C8r3.A0N(c176148Kd)).A1Q(), fbUserSession2, anonymousClass993, z);
        }
    }
}
