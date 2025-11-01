package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.98c */
/* loaded from: classes5.dex */
public final class C1928898c {
    public static final long A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public static final C28061Ce A08;
    public static final C28061Ce A09;
    public static final C28061Ce A0A;
    public static final C28061Ce A0B;
    public static final C28061Ce A0C;
    public static final C28061Ce A0D;
    public static final C28061Ce A0E;
    public static final C28061Ce A0F;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    static {
        C28061Ce c28061CeA02 = C28081Cg.A02(AbstractC28041Cc.A0B, "messenger_rtc_avatar_metadata/");
        A0E = c28061CeA02;
        A0A = c28061CeA02.A06("has_tried_prefetch_metadata");
        A0F = c28061CeA02.A06("metadata_prefetch_time");
        A06 = c28061CeA02.A06("avatar_end_call_upsell_shown_count");
        A07 = c28061CeA02.A06("avatar_in_call_upsell_shown_count");
        A0D = c28061CeA02.A06("previous_in_call_nux_shown_time_ms");
        A0C = c28061CeA02.A06("previous_in_call_nux_shown_time_ms");
        A0B = c28061CeA02.A06("new_badge_promo_count");
        A09 = c28061CeA02.A06("has_shown_group_avatar_dialog");
        A05 = TimeUnit.DAYS.toMillis(2L);
        A08 = c28061CeA02.A06("effect_compatibility_version");
    }

    @NeverInline
    public static final int A00(C1928898c c1928898c, C28061Ce c28061Ce) {
        return C273418w.A0B(c1928898c.A03).Atr(C28061Ce.A01.A03(c28061Ce, ((FbUserSessionImpl) c1928898c.A00).A00), 0);
    }

    public static final void A01(C1928898c c1928898c, C28061Ce c28061Ce) {
        C18N.A1I(C273418w.A0A(c1928898c.A03), C28061Ce.A01.A03(c28061Ce, ((FbUserSessionImpl) c1928898c.A00).A00), true);
    }

    @NeverInline
    public static final void A02(C1928898c c1928898c, C28061Ce c28061Ce, int i) {
        String str = ((FbUserSessionImpl) c1928898c.A00).A00;
        C48c c48cA0A = C273418w.A0A(c1928898c.A03);
        c48cA0A.Ck8(C28061Ce.A01.A03(c28061Ce, str), i);
        c48cA0A.commit();
    }

    public final boolean A03(long j) {
        if (A00(this, A07) >= 3) {
            return false;
        }
        if (j - C273418w.A0B(this.A03).AxM(C28061Ce.A01.A03(A0D, ((FbUserSessionImpl) this.A00).A00), 0L) < A05) {
            return false;
        }
        C123985sb c123985sb = (C123985sb) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0G(c123985sb.A00);
        return C18N.A1X(C1CO.A08(), !C8BV.A00(fbUserSession) ? 36313901247700922L : 36313901248094140L);
    }
}
