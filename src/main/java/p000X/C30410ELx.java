package p000X;

import android.content.res.Resources;
import android.text.style.ForegroundColorSpan;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.ELx */
/* loaded from: classes7.dex */
public final class C30410ELx {
    public final C273418w A03 = C273518x.A00(16759);
    public final C273418w A01 = C273518x.A00(66287);
    public final C273418w A02 = C273518x.A00(67699);
    public final C113355Tl A04 = (C113355Tl) AbstractC272018e.A05(100163);
    public final C273418w A00 = C273318u.A00(69497);

    public static final void A00(Resources resources, C0DK c0dk, InterfaceC187048r6 interfaceC187048r6, Message message, C30410ELx c30410ELx, String str) {
        int i;
        c30410ELx.A03.get();
        if (C2A7.A0J(message)) {
            i = 2132027099;
        } else if (C2A7.A0f(message) || C2A7.A0e(message)) {
            i = 2132025856;
        } else if (C2A7.A0h(message) || C2A7.A0g(message)) {
            i = 2132025859;
        } else {
            i = 2132027075;
            if (C2A7.A0Z(message)) {
                i = 2132025673;
            }
        }
        MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(migColorSchemeB0P != null ? migColorSchemeB0P.B7S() : -16089857);
        c0dk.A03(AbstractC165617oR.A0t(resources, str, "%2$s", 2132027070));
        c0dk.A06(foregroundColorSpan, "%2$s", resources.getString(i), 18);
    }

    public final boolean A01(Message message, Capabilities capabilities, Integer num) {
        C2A9 c2a9A04;
        C2A9 c2a9;
        GenericAdminMessageInfo genericAdminMessageInfo;
        GenericAdminMessageInfo genericAdminMessageInfo2;
        if (!C2A7.A0p(message) && (c2a9A04 = message.A04()) != C2A9.A0J && c2a9A04 != C2A9.A0K && c2a9A04 != C2A9.A0L && !C2A7.A0q(message) && ((c2a9A04 != (c2a9 = C2A9.A04) || (genericAdminMessageInfo2 = message.A0D) == null || !"CONFIRM_FRIEND_REQUEST".equals(genericAdminMessageInfo2.A09)) && !C2A7.A0k(message))) {
            this.A03.get();
            if (!C2A7.A0J(message) && !C2A7.A0Z(message) && !C2A7.A0h(message) && !C2A7.A0g(message) && !C2A7.A0f(message) && !C2A7.A0e(message)) {
                if (c2a9A04 != c2a9 || (genericAdminMessageInfo = message.A0D) == null) {
                    return false;
                }
                return "CHANGE_THREAD_ICON".equals(genericAdminMessageInfo.A09) ? AnonymousClass001.A1U(C272118f.A01(65719)) : C113355Tl.A00(message, AbstractC93744aC.A1X(num, C0RG.A00)) && capabilities.A00(9) && AnonymousClass001.A1U(C272118f.A01(65719));
            }
        }
        return true;
    }
}
