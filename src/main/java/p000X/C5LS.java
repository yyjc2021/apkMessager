package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5LS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5LS {
    public static final List A01 = AbstractC16250gj.A1H("caa.login.login_homepage", "caa.login.aymh_single_profile_screen_entry", "caa.login.aymh_multiple_profiles_screen_entry");
    public final C273418w A00 = C273518x.A00(131090);

    public final boolean A00(CallerContext callerContext) {
        ContextChain contextChain;
        C0M4 c0m4 = this.A00.A00;
        if (((C4MQ) c0m4.get()).Ac4(18309153525158204L) && callerContext != null && (contextChain = callerContext.A01) != null) {
            long jAxI = ((C4MQ) c0m4.get()).AxI(18590628501921221L);
            if (!((C4MQ) c0m4.get()).Ac4(2324152162738983229L) || C24750yX.areEqual(callerContext.A0G(), "BloksImageComponent")) {
                String strA03 = C24750yX.A03(contextChain);
                if (jAxI == 0 || jAxI != 1) {
                    return AbstractC18130li.A0V(strA03, "caa.login.aymh_multiple_profiles_screen_entry", false);
                }
                List list = A01;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return false;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC18130li.A0V(strA03, AnonymousClass001.A0h(it), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
