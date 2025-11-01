package p000X;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.CsE */
/* loaded from: classes6.dex */
public final class C27299CsE {
    public Context A00;
    public C4H2 A01;
    public C1YE A02;
    public Integer A03;
    public Object A04;

    public static boolean A00(C27299CsE c27299CsE) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c27299CsE.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27299CsE.A02;
            c1ye.A02("messaging.reactions.customreactions.trayactionbutton.OverreactTrayActionButton");
            try {
                try {
                    C4H2 c4h2 = c27299CsE.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.reactions.plugins.customreactions.CustomReactionsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = CQX.A00;
                        if (i2 != i || (bool = CQX.A01) == null) {
                            if (CQX.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.reactions.customreactions.CustomReactionsKillSwitch");
                                try {
                                    try {
                                        CQX.A01 = Boolean.valueOf(((C169507w4) C272118f.A01(68152)).A00());
                                        CQX.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = CQX.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    c27299CsE.A04 = (zBooleanValue && ((C169507w4) C272118f.A01(68152)).A00()) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e2) {
                    c27299CsE.A04 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27299CsE.A04 != C1Y5.A03;
    }
}
