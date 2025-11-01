package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class TE1 {
    public int A00;
    public C0X0 A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public FbUserSession A04;
    public C4H2 A05;
    public C41681s6 A06;
    public C120855mo A07;
    public C22485AmP A08;
    public BRW A09;
    public C22711AqC A0A;
    public C22487AmR A0B;
    public EAE A0C;
    public C1YE A0D;
    public C23916BQt A0E;
    public MigColorScheme A0F;
    public InterfaceC36356HPh A0G;
    public ImmutableList A0H;
    public Object A0I;

    public static boolean A00(TE1 te1) {
        int i;
        int i2;
        if (te1.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = te1.A0D;
            c1ye.A02(AbstractC22351AkC.A00(604));
            try {
                try {
                    C4H2 c4h2 = te1.A05;
                    if ((c4h2 == null || c4h2.BZU("com.facebook.messaging.highlightstab.components.plugins.feedsection.HighlightstabComponentsFeedsectionKillSwitch") == null) && (((i2 = AbstractC57072SdP.A00) != (i = C1Y5.A00) || AbstractC57072SdP.A01 == null) && (AbstractC57072SdP.A01 == null || i2 != i))) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A03("messaging.highlightstab.components.feedsection.HighlightstabComponentsFeedsectionKillSwitch");
                        try {
                            try {
                                AbstractC57072SdP.A01 = true;
                                AbstractC57072SdP.A00 = i;
                                c1ye.A01();
                            } catch (Throwable th) {
                                c1ye.A01();
                                throw th;
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    te1.A0I = C1Y5.A03;
                } catch (Exception e2) {
                    te1.A0I = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return te1.A0I != C1Y5.A03;
    }
}
