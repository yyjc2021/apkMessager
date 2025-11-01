package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.reactions.gen.EmojiReactionsModel;

/* renamed from: X.8xC */
/* loaded from: classes5.dex */
public final class C189988xC {
    public G8Q A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C4BO A09;

    public C189988xC(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A05 = C273318u.A00(68147);
        this.A07 = AbstractC165607oQ.A0T(fbUserSession);
        this.A04 = C273318u.A00(68171);
        this.A03 = C273318u.A00(67836);
        this.A08 = AbstractC165607oQ.A0S(fbUserSession);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66503);
        this.A09 = new C188518uc(this, 7);
    }

    public final void A00(G8Q g8q) {
        C24750yX.A0G(g8q, 0);
        if (C18N.A1X(C273418w.A09(this.A05), 36314575554224699L)) {
            this.A00 = g8q;
            AbstractC165617oR.A0M(this.A07).A03(this.A09, C18170lm.A00);
        }
    }

    public final boolean A01(AbstractC186988qx abstractC186988qx) {
        C24750yX.A0G(abstractC186988qx, 0);
        EmojiReactionsModel emojiReactionsModel = (EmojiReactionsModel) AbstractC186988qx.A04(EmojiReactionsModel.CONVERTER, abstractC186988qx);
        boolean z = false;
        boolean z2 = emojiReactionsModel != null ? emojiReactionsModel.isEmojiReactionsFeatureEnabled : false;
        C0M4 c0m4 = this.A04.A00;
        C8BV c8bv = (C8BV) c0m4.get();
        Integer num = C0RG.A05;
        FbUserSession fbUserSession = this.A02;
        boolean zA01 = c8bv.A01(fbUserSession, num);
        if (C18N.A1X(C273418w.A09(this.A05), 36314575554224699L) && z2 && zA01 && ((C8BV) c0m4.get()).A01(fbUserSession, C0RG.A1G)) {
            C0M4 c0m42 = this.A08.A00;
            if (((C49W) c0m42.get()).B7d().A03 && !((C125315v5) C273418w.A0D(this.A03)).A01(fbUserSession, AbstractC165627oS.A0u(c0m42).A05) && ((C190238xc) C273418w.A0D(this.A06)).A02) {
                z = true;
            }
        }
        this.A01 = z;
        return z;
    }
}
