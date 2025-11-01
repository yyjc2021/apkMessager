package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141846kI {
    public final boolean A00(Context context, ThreadKey threadKey) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        AbstractC272018e.A05(82836);
        boolean zA00 = C5TS.A00(fbUserSessionA06);
        C24750yX.A0G(fbUserSessionA06, 0);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321039479227459L);
        C2M9 c2m9 = threadKey.A06;
        C24750yX.A0B(c2m9);
        return ((c2m9 == C2M9.A0M && zA00) || (c2m9 == C2M9.A02 && zAc4)) && C18N.A1X(C1CO.A08(), 36321039479161922L);
    }

    public final boolean A01(C2M9 c2m9) {
        FbUserSession fbUserSessionA02 = C1BN.A02();
        AbstractC272018e.A05(82836);
        return ((c2m9 == C2M9.A0M && C5TS.A00(fbUserSessionA02)) || (c2m9 == C2M9.A02 && C18N.A1X(C1CO.A0B(fbUserSessionA02, 0), 36321039479227459L))) && C18N.A1X(C1CO.A08(), 36321039479096385L);
    }
}
