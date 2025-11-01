package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0f */
/* loaded from: classes6.dex */
public final class C27696D0f {
    public static DAN A00(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC36308HNj interfaceC36308HNj, String str) {
        C24750yX.A0G(fbUserSession, 1);
        DAN dan = new DAN();
        dan.A00 = fbUserSession;
        dan.A01 = AbstractC22354AkF.A0U(context);
        dan.A03 = C273318u.A01(context, 82246);
        dan.A04 = C273318u.A01(context, 68005);
        dan.A02 = C273318u.A01(context, 82951);
        C26932Clv c26932ClvA00 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "PrivacyCheckupsSection", str);
        dan.A0G = c26932ClvA00;
        C26932Clv c26932ClvA002 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "SafetySection", str);
        dan.A0I = c26932ClvA002;
        C26932Clv c26932ClvA003 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "SecuritySection", str);
        dan.A0J = c26932ClvA003;
        C26932Clv c26932ClvA004 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "ContactSection", str);
        dan.A0A = c26932ClvA004;
        C26932Clv c26932ClvA005 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "VisibilitySection", str);
        dan.A0L = c26932ClvA005;
        C26932Clv c26932ClvA006 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "EndToEndChats", str);
        dan.A0B = c26932ClvA006;
        dan.A0C = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "EndToEndChatsV2", str);
        C26932Clv c26932ClvA007 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "MessageContent", str);
        dan.A0E = c26932ClvA007;
        C26932Clv c26932ClvA008 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "PermissionSection", str);
        dan.A0F = c26932ClvA008;
        C26932Clv c26932ClvA009 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "AdvancedSection", str);
        dan.A05 = c26932ClvA009;
        dan.A0M = new DQJ(dan);
        dan.A0Q = C18N.A10();
        dan.A0O = str;
        C26932Clv c26932ClvA0010 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "ChatSettings", str);
        dan.A09 = c26932ClvA0010;
        C26932Clv c26932ClvA0011 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "AppLock", str);
        dan.A06 = c26932ClvA0011;
        C26932Clv c26932ClvA0012 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "Story", str);
        dan.A0K = c26932ClvA0012;
        C26932Clv c26932ClvA0013 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "BlockedAccounts", str);
        dan.A08 = c26932ClvA0013;
        C26932Clv c26932ClvA0014 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "RestrictedAccounts", str);
        dan.A0H = c26932ClvA0014;
        C26932Clv c26932ClvA0015 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, C18M.A00(270), str);
        dan.A07 = c26932ClvA0015;
        C26932Clv c26932ClvA0016 = C26932Clv.A00(context, lifecycleOwner, fbUserSession, interfaceC36308HNj, "HideContact", str);
        dan.A0D = c26932ClvA0016;
        dan.A0P = AbstractC16250gj.A1H(c26932ClvA0010, c26932ClvA0013, c26932ClvA0014, c26932ClvA0011, c26932ClvA0012, c26932ClvA0015, c26932ClvA0016, c26932ClvA002, c26932ClvA00, c26932ClvA003, c26932ClvA004, c26932ClvA005, c26932ClvA006, c26932ClvA007, c26932ClvA008, c26932ClvA009);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dan;
    }
}
