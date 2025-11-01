package p000X;

import android.view.GestureDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.renderer.audio.AudioMessageBubbleView;
import com.facebook.xapp.messaging.threadview.renderer.audio.ClipProgressLayout;
import java.util.concurrent.ExecutorService;

/* renamed from: X.9W1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9W1 extends HTS {
    public float A00;
    public GestureDetector A01;
    public C6BA A02;
    public InterfaceC21908AcS A03;
    public AudioMessageBubbleView A04;
    public AudioMessageBubbleView A05;
    public AML A06;
    public ClipProgressLayout A07;
    public C148256vi A08;
    public Runnable A09;
    public Runnable A0A;
    public Runnable A0B;
    public ExecutorService A0C;
    public boolean A0D;

    public static final C148256vi A00(FbUserSession fbUserSession, C9W1 c9w1) {
        C148256vi c148256vi = c9w1.A08;
        if (c148256vi == null) {
            AbstractC272018e.A05(69017);
            c148256vi = new C148256vi(fbUserSession, c9w1.getContext());
        }
        C6BA c6ba = c9w1.A02;
        InterfaceC21908AcS interfaceC21908AcS = c9w1.A03;
        if (interfaceC21908AcS != null && c6ba != null) {
            c148256vi.A06(fbUserSession, c9w1.A06);
            c148256vi.A04(fbUserSession, c6ba, (C6BT) ((C131016Ek) interfaceC21908AcS).A00, true);
        }
        c9w1.A08 = c148256vi;
        return c148256vi;
    }

    public static final void A01(C9W1 c9w1, Integer num, Runnable runnable) {
        if (AbstractC165637oT.A1V()) {
            c9w1.A03(num);
        } else {
            c9w1.A0C.execute(runnable);
        }
    }

    public final void A02(long j, float f) {
        this.A05.A0G(j);
        this.A04.A0G(j);
        if (f == 100.0f) {
            f = 0.0f;
        }
        this.A07.setProgress(f / 100.0f);
        this.A00 = f;
    }

    public final void A03(Integer num) {
        C24750yX.A0G(num, 0);
        this.A0D = C18O.A1W(num, C0RG.A00);
        this.A05.A0H(num);
        this.A04.A0H(num);
    }
}
