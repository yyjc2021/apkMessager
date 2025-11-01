package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Ticker;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1WT */
/* loaded from: classes2.dex */
public final class C1WT {
    public final C1WZ A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C273418w c273418wA00 = C273518x.A00(16422);
        if (contextA00 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        C273418w c273418wA002 = C27791Ba.A00(contextA00, 65619);
        C273418w c273418wA003 = C273518x.A00(65824);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Executor executor = (Executor) c273418wA00.A00.get();
        C1WU c1wu = new Ticker() { // from class: X.1WU
            @Override // com.google.common.base.Ticker
            public long read() {
                return TimeUnit.MILLISECONDS.toNanos(RealtimeSinceBootClock.A00.now());
            }
        };
        C1WW c1ww = new C1WW(contextA00, this);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36313287065017307L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36313287065344989L);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C1WX c1wx = new C1WX(timeUnit.toMillis(mobileConfigUnsafeContext.AxI(36594762041985474L)), mobileConfigUnsafeContext.AxI(36594762042182083L), mobileConfigUnsafeContext.AxI(36594762042247620L), zAc4, zAc42);
        String strBGD = mobileConfigUnsafeContext.BGD(36876237018628836L);
        C24750yX.A0C(strBGD);
        final C1WZ c1wz = new C1WZ(c1wx, c1ww, c1wu, strBGD, executor, timeUnit.toNanos(mobileConfigUnsafeContext.AxI(36594762041788865L)), mobileConfigUnsafeContext.Ac4(36313287065148380L), mobileConfigUnsafeContext.Ac4(36313287065410526L));
        if (mobileConfigUnsafeContext.Ac4(36313287065607135L)) {
            C49Y c49y = (C49Y) C273418w.A0D(c273418wA002);
            final FbNetworkManager fbNetworkManager = (FbNetworkManager) C273418w.A0D(c273418wA003);
            C1Dq.A01(new C1Dq((C4DX) c49y), new InterfaceC09450Kv(c1wz) { // from class: X.3Tk
                public String A00;
                public boolean A01;
                public final C1WZ A02;

                {
                    this.A02 = c1wz;
                    this.A01 = this.A03.A0R();
                    this.A00 = this.A03.A0H();
                }

                @Override // p000X.InterfaceC09450Kv
                public void CO9(Context context, Intent intent, C0NL c0nl) {
                    int iA00 = C0D8.A00(-1523292091);
                    FbNetworkManager fbNetworkManager2 = this.A03;
                    boolean zA0R = fbNetworkManager2.A0R();
                    String strA0H = fbNetworkManager2.A0H();
                    boolean z = this.A01;
                    String str = this.A00;
                    if (z != zA0R || !str.equals(strA0H)) {
                        this.A01 = zA0R;
                        this.A00 = strA0H;
                        if (zA0R) {
                            C1WZ c1wz2 = this.A02;
                            c1wz2.A02.BUX();
                            C1WZ.A00(c1wz2, c1wz2.A04);
                        }
                    }
                    C0D8.A01(655485481, iA00);
                }
            }, "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
        }
        return c1wz;
    }
}
