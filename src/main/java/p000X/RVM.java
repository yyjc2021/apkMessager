package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.List;

/* loaded from: classes10.dex */
public final class RVM implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logPlaybackSpeedChanged$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C51073Oja A02;
    public final /* synthetic */ AbstractC51089Ojq A03;
    public final /* synthetic */ C6JP A04;

    public RVM(C51073Oja c51073Oja, AbstractC51089Ojq abstractC51089Ojq, C6JP c6jp, float f, int i) {
        this.A02 = c51073Oja;
        this.A00 = f;
        this.A01 = i;
        this.A03 = abstractC51089Ojq;
        this.A04 = c6jp;
    }

    @Override // java.lang.Runnable
    public void run() throws NumberFormatException {
        C51073Oja c51073Oja = this.A02;
        C115545c3 c115545c3 = c51073Oja.A0c;
        if (c115545c3.A0v) {
            C51063OjQ c51063OjQ = c51073Oja.A0d;
            float f = this.A00;
            int i = this.A01;
            AbstractC51089Ojq abstractC51089Ojq = this.A03;
            C6JP c6jp = this.A04;
            C118835ih c118835ih = c51063OjQ.A08;
            if (c118835ih != null) {
                List listA0I = c118835ih.A0I();
                if (listA0I == null) {
                    listA0I = C17700kr.A00;
                }
                FbUserSession fbUserSession = c51073Oja.A0V;
                VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
                C6I3 c6i3 = c51073Oja.A0D;
                String str = videoPlayerParams.A0u;
                long j = i;
                String strA01 = AbstractC132046Ji.A01(c51073Oja.A0p);
                int i2 = c51073Oja.A0m;
                PlayerOrigin playerOrigin = c51073Oja.A0F;
                String str2 = c51073Oja.A0E.value;
                boolean z = c51073Oja.A0P;
                if (abstractC51089Ojq != null) {
                    abstractC51089Ojq.A03();
                    abstractC51089Ojq.A02();
                }
                boolean z2 = c51073Oja.A0R;
                boolean z3 = c51073Oja.A0O;
                C6PD c6pd = c51073Oja.A0I;
                C6PD c6pd2 = c51073Oja.A0H;
                int i3 = c6jp.A07;
                int i4 = c6jp.A06;
                int iBG5 = c51063OjQ.BG5();
                C118835ih c118835ih2 = c51063OjQ.A08;
                if (c118835ih2 != null) {
                    c115545c3.A0d(fbUserSession, c6i3, playerOrigin, videoPlayerParams, c6pd, c6pd2, str, "heroplayer2", strA01, str2, c118835ih2.A0W() ? AbstractC50864Ofz.A0d(c118835ih2).A0q : null, listA0I, f, i2, i3, i4, iBG5, j, z, z2, z3);
                    return;
                }
            }
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
    }
}
