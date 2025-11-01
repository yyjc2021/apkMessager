package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes5.dex */
public final class A4b {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C208609vh A08;
    public C137926d9 A09;
    public Runnable A0A;
    public Runnable A0B;
    public Runnable A0C;
    public List A0D;
    public boolean A0E;
    public boolean A0F;

    public static final Handler A00(A4b a4b) {
        return AbstractC93754aD.A0I(a4b.A07);
    }

    public static void A01(A4b a4b) {
        A00(a4b).removeCallbacks(a4b.A0C);
        A00(a4b).removeCallbacks(a4b.A0B);
    }

    public static final void A02(A4b a4b) {
        a4b.A0F = false;
        ((C139016fC) C273418w.A0D(a4b.A05)).A08(a4b.A04);
        A01(a4b);
        a4b.A08.A00(0.0d);
    }
}
