package p000X;

import android.content.Context;
import android.content.IntentFilter;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class KWH implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedVideoAudioSettings$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ K7Q A02;

    public KWH(Context context, FbUserSession fbUserSession, K7Q k7q) {
        this.A02 = k7q;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K7Q k7q = this.A02;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        C24750yX.A0F(context);
        C105014wG c105014wG = k7q.A00;
        k7q.A0D = c105014wG.A05() ? EnumC105004wF.A03 : EnumC105004wF.A02;
        k7q.A08.set(c105014wG.A04());
        k7q.A09.set(c105014wG.A02.A07);
        AtomicBoolean atomicBoolean = k7q.A07;
        atomicBoolean.set(c105014wG.A06());
        K7Q.A02(k7q, true);
        boolean zA06 = c105014wG.A06();
        EnumC105054wK enumC105054wK = EnumC105054wK.A24;
        atomicBoolean.set(zA06);
        k7q.A05.set(false);
        k7q.A06.set(K7Q.A02(k7q, false));
        K7Q.A01(k7q, enumC105054wK);
        C03Z.A00(new C0OQ(new C42667KGl(fbUserSession, k7q)), context, new IntentFilter(AbstractC93724aA.A00(63)));
    }
}
