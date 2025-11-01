package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.combinedexpression.plugins.buttons.composertabbedextensions.CombinedExpressionTabbedExtensionSetConfig;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.41X */
/* loaded from: classes3.dex */
public final class C41X {
    public CombinedExpressionTabbedExtensionSetConfig A00;
    public Object A01;
    public Object A02;
    public final Context A04;
    public final FbUserSession A05;
    public final C4H2 A06 = C1Y9.A02;
    public final C1YE A03 = C1YE.A01;

    public C41X(FbUserSession fbUserSession, Context context) {
        this.A05 = fbUserSession;
        this.A04 = context;
    }

    public static boolean A00(C41X c41x) {
        boolean zA00;
        Boolean bool;
        if (c41x.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c41x.A03;
            c1ye.A02("messaging.composer.combinedexpression.buttons.composertabbedextensions.CombinedExpressionTabbedExtensionSetConfig");
            try {
                try {
                    Boolean boolBZU = c41x.A06.BZU("com.facebook.messaging.composer.combinedexpression.plugins.buttons.ComposerCombinedexpressionButtonsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC865341a.A00 != i || (bool = AbstractC865341a.A01) == null) ? AbstractC865341a.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c41x.A00 = new CombinedExpressionTabbedExtensionSetConfig(c41x.A05, c41x.A04);
                        c41x.A01 = C1Y5.A02;
                    } else {
                        c41x.A01 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c41x.A01 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c41x.A01 != C1Y5.A03;
    }

    public static boolean A01(C41X c41x) {
        boolean zA00;
        Boolean bool;
        if (c41x.A02 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c41x.A03;
            c1ye.A02("messaging.nativepagereply.businesstools.composertabbedextensions.BusinessToolsTabbedExtensionSetConfig");
            try {
                try {
                    Boolean boolBZU = c41x.A06.BZU("com.facebook.messaging.nativepagereply.plugins.businesstools.BusinessToolsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180118dV.A00 != i || (bool = AbstractC180118dV.A01) == null) ? AbstractC180118dV.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c41x.A02 = C1Y5.A02;
                    } else {
                        c41x.A02 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c41x.A02 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c41x.A02 != C1Y5.A03;
    }
}
