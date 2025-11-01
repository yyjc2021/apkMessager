package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2SN */
/* loaded from: classes2.dex */
public final class C2SN {
    public static final C28061Ce A01;
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public static final C28061Ce A08;
    public static final C28061Ce A09;
    public static final C28061Ce A0A;
    public static final C28061Ce A0B;
    public static final C28061Ce A0C;
    public static final C28061Ce A0D;
    public static final C28061Ce A0E;
    public final C273418w A00 = C273518x.A00(65663);

    static {
        C28061Ce c28061Ce = C1DM.A6d;
        A0B = c28061Ce.A06("request_id/");
        A0A = c28061Ce.A06("refresh_time/");
        A09 = c28061Ce.A06("presence_weight/");
        A05 = c28061Ce.A06("note_recency_weight/");
        A02 = c28061Ce.A06("note_click_weight/");
        A06 = c28061Ce.A06("note_reply_weight/");
        A04 = c28061Ce.A06("note_impression_weight/");
        A03 = c28061Ce.A06("note_content_weight/");
        A01 = c28061Ce.A06("active_now_weight/");
        A0E = c28061Ce.A06("story_weight/");
        A0D = c28061Ce.A06("stories_recency_weight/");
        A08 = c28061Ce.A06("pog_interacted_weight/");
        A0C = c28061Ce.A06("self_prompt_weight/");
        A07 = c28061Ce.A06("other_prompt_weight/");
    }

    public static final FbSharedPreferences A00(C2SN c2sn) {
        return (FbSharedPreferences) c2sn.A00.A00.get();
    }

    @NeverInline
    public final double A01(String str) {
        return A00(this).AkL(A01.A06(str), 1.0d);
    }

    public final double A02(String str) {
        return A00(this).AkL(A02.A06(str), 0.0d);
    }

    public final double A03(String str) {
        return A00(this).AkL(A03.A06(str), 0.0d);
    }

    public final double A04(String str) {
        return A00(this).AkL(A04.A06(str), 0.0d);
    }

    public final double A05(String str) {
        return A00(this).AkL(A05.A06(str), 0.416d);
    }

    public final double A06(String str) {
        return A00(this).AkL(A06.A06(str), -500.0d);
    }

    public final double A07(String str) {
        return A00(this).AkL(A08.A06(str), -500.0d);
    }

    public final double A08(String str) {
        return A00(this).AkL(A09.A06(str), 0.416d);
    }

    public final double A09(String str) {
        return A00(this).AkL(A0D.A06(str), 0.0d);
    }

    public final double A0A(String str) {
        return A00(this).AkL(A0E.A06(str), 0.0d);
    }
}
