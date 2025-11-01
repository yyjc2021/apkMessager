package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5lK */
/* loaded from: classes4.dex */
public final class C120065lK {
    public final PrivacyContext A00;
    public final boolean A01;
    public final FbUserSession A02;
    public final C36341hb A03 = (C36341hb) AbstractC272018e.A05(67996);

    public C120065lK() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C271918d c271918d = new C271918d(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A02 = fbUserSessionA06;
        C24750yX.A0G(fbUserSessionA06, 0);
        this.A01 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525539028016L);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "1065372051377103");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A00 = privacyContextNewPrivacyContextNative;
    }

    public static final C51R A00(long j) {
        return j == 1 ? C51R.A5F : j == 0 ? C51R.A5I : j == 4 ? C51R.A5J : j == 5 ? C51R.A5H : C51R.A5E;
    }

    public static final void A01(C120065lK c120065lK, long j, long j2, long j3) {
        AbstractC22555Ana.A02(c120065lK.A00, Long.valueOf(j3), null, j2, j);
    }

    public static final void A02(C120065lK c120065lK, MemoryViewModel memoryViewModel, Long l, long j, boolean z) {
        long j2;
        String str;
        Integer num;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        if (!z || c120065lK.A01) {
            PrivacyContext privacyContext = c120065lK.A00;
            Long lA0b = null;
            String str2 = memoryViewModel != null ? memoryViewModel.A0D : null;
            if (z) {
                str2 = null;
            }
            String strA0n = (memoryViewModel == null || (threadKey2 = memoryViewModel.A07) == null) ? null : AbstractC93744aC.A0n(threadKey2);
            if (z) {
                strA0n = null;
            }
            Long lA0g = AbstractC18180ln.A0g(String.valueOf((memoryViewModel == null || (threadKey = memoryViewModel.A07) == null) ? null : threadKey.A06));
            if (z) {
                lA0g = null;
            }
            if (memoryViewModel != null) {
                j2 = memoryViewModel.A04;
                str = memoryViewModel.A0H;
            } else {
                j2 = 6;
                str = null;
            }
            if (z) {
                str = null;
            }
            Long lValueOf = memoryViewModel != null ? Long.valueOf(memoryViewModel.A05) : null;
            if (z) {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(memoryViewModel != null ? memoryViewModel.A0A : null);
            if (z) {
                strValueOf = null;
            }
            if (memoryViewModel != null && (num = memoryViewModel.A08) != null) {
                lA0b = C18O.A0b(num);
            }
            if (z) {
                lA0b = null;
            }
            AbstractC22555Ana.A00(privacyContext, lA0g, null, lValueOf, lA0b, l, C18O.A0Z(), str2, strA0n, str, strValueOf, j2, j);
        }
    }

    public static final void A03(C120065lK c120065lK, Long l, Long l2, long j) {
        AbstractC22555Ana.A00(c120065lK.A00, null, null, l, null, l2, C18O.A0Z(), null, null, null, null, 10L, j);
    }

    @NeverInline
    public final void A04(String str, boolean z) {
        String str2 = str;
        C24750yX.A0G(str, 0);
        if (!z || this.A01) {
            PrivacyContext privacyContext = this.A00;
            if (z) {
                str2 = null;
            }
            AbstractC22555Ana.A02(privacyContext, null, str2, 3L, 25L);
        }
    }
}
