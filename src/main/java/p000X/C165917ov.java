package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7ov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165917ov implements InterfaceC22188AhH {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final InterfaceC90084Ig A02;

    @NeverInline
    public C165917ov(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(fbUserSession, threadKey, interfaceC90084Ig);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = interfaceC90084Ig;
    }

    @Override // p000X.InterfaceC22188AhH
    public String Az1(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, 2132020760);
    }

    @Override // p000X.InterfaceC22188AhH
    public boolean Bux(Context context, View view, InterfaceC164647mX interfaceC164647mX) {
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC164647mX);
        AbstractC272018e.A05(68696);
        C5W0 c5w0 = ((AbstractC187088rA) interfaceC164647mX).A05;
        String str = c5w0.A06;
        String str2 = c5w0.A07;
        String str3 = c5w0.A09;
        if (str == null || str2 == null || str3 == null) {
            return false;
        }
        C8VI c8vi = (C8VI) AbstractC272018e.A07(context, 65790);
        C1CP c1cp = new C1CP();
        c1cp.A04(str);
        c1cp.A0v = str2;
        c1cp.A1W = C7VT.A00(c5w0.A05) ? "page" : "user";
        c1cp.A1U = str3;
        User user = new User(c1cp);
        ThreadKey threadKey = this.A01;
        boolean zA17 = threadKey.A17();
        FbUserSession fbUserSession = this.A00;
        C0X0 c0x0BjJ = this.A02.BjJ();
        ThreadKey threadKey2 = null;
        String str4 = "";
        String str5 = "";
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        if (!zA17) {
            str5 = "thread_profile_picture";
            str4 = "user_tile";
            threadKey2 = threadKey;
        }
        c8vi.A03(context, c0x0BjJ, fbUserSession, threadKey, user, new ContextualProfileLoggingData(threadKey2, immutableMap, str5, str4, false));
        return zA0Q;
    }

    @Override // p000X.InterfaceC22188AhH
    public boolean D8Z(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        Integer num;
        C24750yX.A0G(interfaceC164647mX, 0);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        if (!abstractC187088rA.A0F) {
            C5W0 c5w0 = abstractC187088rA.A05;
            C24750yX.A0G(c5w0, 0);
            Capabilities capabilities2 = c5w0.A04;
            if (capabilities2 != null && capabilities2.A00(1) && !C6EI.A09(interfaceC164647mX)) {
                C272118f.A01(67653);
                if (!C34431dw.A00(this.A00) && !((C1YA) C272118f.A01(67656)).A00() && (num = c5w0.A05) != C0RG.A0B && num != C0RG.A0E) {
                    if (!((C34421dv) C272118f.A01(67655)).A01()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
