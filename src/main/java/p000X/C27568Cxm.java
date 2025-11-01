package p000X;

import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.Cxm */
/* loaded from: classes6.dex */
public final class C27568Cxm {
    public final /* synthetic */ C39224Ijo A00;

    public C27568Cxm(C39224Ijo c39224Ijo) {
        this.A00 = c39224Ijo;
    }

    public void A00(Emoji emoji) {
        C39224Ijo c39224Ijo = this.A00;
        c39224Ijo.performHapticFeedback(3);
        C26147CUc c26147CUc = c39224Ijo.A0R;
        if (c26147CUc != null) {
            C24750yX.A0G(emoji, 0);
            ((C40371pX) C273418w.A0D(c26147CUc.A01)).A00(AnonymousClass001.A0Z(emoji, "Select emoji: ", AnonymousClass001.A0k()), C0RG.A15);
            ((A25) AbstractC29061Hl.A06(c26147CUc.A00, 69442)).A00(c26147CUc.A03, "EMOJI");
            c26147CUc.A04.CqJ(emoji.A00());
        }
        C39224Ijo.A05(c39224Ijo, emoji);
    }

    public void A01(Emoji emoji) {
        C39224Ijo c39224Ijo = this.A00;
        C26147CUc c26147CUc = c39224Ijo.A0R;
        if (c26147CUc != null) {
            C24750yX.A0G(emoji, 0);
            C136646ar c136646ar = c26147CUc.A02.A00.A0H.A00;
            if (c136646ar.A0G != null && c136646ar.A20()) {
                c136646ar.A0G.CVw(emoji);
            }
        }
        C39224Ijo.A05(c39224Ijo, emoji);
    }
}
