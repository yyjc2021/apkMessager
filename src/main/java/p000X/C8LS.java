package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.stella.calling.StellaCallingService;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8LS */
/* loaded from: classes5.dex */
public final class C8LS implements InterfaceC22126AgA, CallerContextable {
    public static final String __redex_internal_original_name = "StellaCallListener";
    public final C0M4 A00;
    public final C273418w A01 = C273518x.A00(16422);
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public C8LS() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = C273318u.A00(100746);
        this.A02 = C273318u.A01(contextA00, 99300);
        this.A04 = C273318u.A00(66728);
        this.A03 = C273318u.A01(contextA00, 67062);
    }

    @Override // p000X.InterfaceC22126AgA
    public void Bsa(Context context, String str, String str2, String str3) {
        C24750yX.A0G(str, 1);
        if ("stella_call".equals(str2)) {
            AbstractC93754aD.A13(context);
            GSJ.A01(str3).A07(str);
        }
    }

    @Override // p000X.InterfaceC22126AgA
    public void Bsf(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, String str3, int i, int i2, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 1);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155866779752403L)) {
            if ("stella_call".equals(str2) && str3 != null && str3.length() != 0 && z2) {
                if (i2 != 0) {
                    if (i2 == 1 || i2 == 2) {
                        GSJ.A01(str3).A03();
                    }
                } else if (C18N.A1X(C1CO.A08(), 36312857566386135L) || !StellaCallingService.A07) {
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName("com.facebook.orca", "com.facebook.messaging.stella.calling.StellaCallingService"));
                    intent.putExtra("stop_foreground_notification", true);
                    C18O.A0M().A0E(context, intent);
                }
            }
            if (((AnonymousClass466) this.A03.get()).A01()) {
                this.A04.get();
                Pair pairA00 = C9z0.A00(fbUserSession);
                if (threadKey == null) {
                    if (str != null) {
                        ((C30383EKq) this.A00.get()).A01(context, AbstractC33384Fod.A00((ImmutableList) pairA00.first, (ImmutableList) pairA00.second, str, null, i2, false, z, z2), fbUserSession, "MANAGE_CALLING");
                        return;
                    }
                    return;
                }
                C113085Ry c113085RyA02 = ((C5Rw) this.A02.get()).A02(threadKey);
                c113085RyA02.A02 = false;
                c113085RyA02.A01 = CallerContext.A06(C8LS.class);
                C4E6 c4e6A03 = C4E6.A03(c113085RyA02.A00());
                C24750yX.A0C(c4e6A03);
                C273418w.A0J(this.A01, new AOT(context, pairA00, fbUserSession, threadKey, this, i2, z, z2), c4e6A03);
            }
        }
    }
}
