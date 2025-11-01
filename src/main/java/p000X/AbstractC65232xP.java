package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2xP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC65232xP {
    public long A00;
    public final UserFlowLogger A01;

    public AbstractC65232xP(UserFlowLogger userFlowLogger) {
        C24750yX.A0G(userFlowLogger, 1);
        this.A01 = userFlowLogger;
    }

    @NeverInline
    public static final void A00(AbstractC65232xP abstractC65232xP, Function0 function0) {
        if (abstractC65232xP.A00 != 0) {
            function0.invoke();
        }
    }

    public final void A01(String str) {
        A00(this, new C22410AlA(str, this, 37));
    }

    @NeverInline
    public final void A02(String str, String str2) {
        C24750yX.A0G(str2, 1);
        A00(this, new C22939AuB(this, str, str2, 7));
    }

    public final void A03(String str, String str2) {
        A00(this, new C22939AuB(this, str, str2, 9));
    }
}
