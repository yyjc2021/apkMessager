package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tkl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59242Tkl implements OXq {
    public C47391MhM A00;
    public C47392MhN A01;
    public TC5 A02;
    public C57682StH A03;

    public static void A00(NFD nfd, SX7 sx7, Object obj, int i) {
        nfd.A01(sx7, new LAp(obj, i));
    }

    @Override // p000X.OXq
    public void A5v(Context context, NFD nfd) {
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(context, fbUserSessionA0N, 67005);
        C271818c c271818cA0F = AbstractC93744aC.A0F();
        Object objA04 = C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 131496);
        nfd.A01(SX7.A01, new L7R(context, this, 33));
        A00(nfd, SX7.A0I, this, 40);
        nfd.A01(SX7.A0u, new L7R(c29931Lm, this, 32));
        A00(nfd, SX7.A0x, this, 39);
        A00(nfd, SX7.A0z, this, 38);
        A00(nfd, SX7.A10, this, 37);
        A00(nfd, SX7.A11, this, 36);
        A00(nfd, SX7.A13, this, 35);
        A00(nfd, SX7.A14, this, 34);
        A00(nfd, SX7.A12, this, 45);
        A00(nfd, SX7.A18, this, 44);
        A00(nfd, SX7.A1E, this, 43);
        A00(nfd, SX7.A17, this, 42);
        A00(nfd, SX7.A19, this, 41);
        nfd.A01(SX7.A1G, new L7R(context, this, 34));
        nfd.A01(SX7.A06, new OHE(7, this, fbUserSessionA0N, objA04, c271818cA0F));
        nfd.A01(SX7.A07, new OHB(10, c271818cA0F, objA04, this));
        nfd.A01(SX7.A08, new OHB(9, c271818cA0F, objA04, this));
    }

    @Override // p000X.OXq
    public Activity AU1(Context context) {
        return (Activity) AnonymousClass039.A00(context, Activity.class);
    }

    @Override // p000X.OXq
    public TC5 B2C() {
        return this.A02;
    }
}
