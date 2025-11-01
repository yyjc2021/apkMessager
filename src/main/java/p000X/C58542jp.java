package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.core.nullstate.PageInboxTabEmptyViewImplementation;
import com.facebook.messaging.neue.plugins.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.2jp */
/* loaded from: classes2.dex */
public final class C58542jp {
    public PageInboxTabEmptyViewImplementation A00;
    public MessengerInboxTabEmptyViewImplementation A01;
    public Object A02;
    public Object A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C4DF A06;
    public final MigColorScheme A08;
    public final C4H2 A09 = C1Y9.A02;
    public final C1YE A07 = C1YE.A01;

    public C58542jp(Context context, FbUserSession fbUserSession, C4DF c4df, MigColorScheme migColorScheme) {
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A08 = migColorScheme;
        this.A06 = c4df;
    }

    public static PageInboxTabEmptyViewImplementation A00(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C18Q.A0W(context, migColorScheme, fbUserSession);
        PageInboxTabEmptyViewImplementation pageInboxTabEmptyViewImplementation = new PageInboxTabEmptyViewImplementation();
        pageInboxTabEmptyViewImplementation.A00 = context;
        pageInboxTabEmptyViewImplementation.A01 = fbUserSession;
        pageInboxTabEmptyViewImplementation.A03 = migColorScheme;
        pageInboxTabEmptyViewImplementation.A02 = C273518x.A00(16545);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pageInboxTabEmptyViewImplementation;
    }

    public static boolean A01(C58542jp c58542jp) {
        boolean zBooleanValue;
        Object obj;
        if (c58542jp.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c58542jp.A07;
            c1ye.A02("messaging.nativepagereply.core.nullstate.PageInboxTabEmptyViewImplementation");
            try {
                try {
                    Boolean boolBZU = c58542jp.A09.BZU("com.facebook.messaging.nativepagereply.plugins.core.BusinessInboxCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue && C18P.A1O()) {
                        c58542jp.A00 = A00(c58542jp.A04, c58542jp.A05, c58542jp.A08);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c58542jp.A02 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c58542jp.A02 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c58542jp.A02 != C1Y5.A03;
    }

    public static boolean A02(C58542jp c58542jp) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c58542jp.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c58542jp.A07;
            c1ye.A02("messaging.neue.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation");
            try {
                try {
                    Boolean boolBZU = c58542jp.A09.BZU("com.facebook.messaging.neue.plugins.nullstate.NeueNullstateKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC58562jr.A00;
                        if (i2 != i || (bool = AbstractC58562jr.A01) == null) {
                            if (AbstractC58562jr.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.neue.nullstate.NeueNullstateKillSwitch");
                                try {
                                    try {
                                        AbstractC58562jr.A01 = true;
                                        AbstractC58562jr.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC58562jr.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c58542jp.A01 = new MessengerInboxTabEmptyViewImplementation(c58542jp.A05, c58542jp.A04);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c58542jp.A03 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c58542jp.A03 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c58542jp.A03 != C1Y5.A03;
    }
}
