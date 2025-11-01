package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.extensions.common.ExtensionParams;
import java.lang.ref.WeakReference;

/* renamed from: X.7cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158757cV implements InterfaceC36288HMo {
    public int A00;
    public C0X0 A01;
    public FbUserSession A02;
    public ExtensionParams A03;
    public C149806yJ A04;
    public C135486Wt A05;
    public WeakReference A06;
    public WeakReference A07;

    public static final void A00(C158757cV c158757cV, String str, String str2) {
        C137236bs c137236bs = (C137236bs) c158757cV.A06.get();
        if (c137236bs != null) {
            AnonymousClass813 anonymousClass813 = new AnonymousClass813();
            anonymousClass813.A03("xma");
            anonymousClass813.A04(str2);
            new C29698Dwr(AwakeTimeSinceBootClock.INSTANCE.nowNanos(), 6).invoke(anonymousClass813);
            AbstractC93764aE.A0z(c137236bs, anonymousClass813, str);
        }
    }

    @Override // p000X.InterfaceC36288HMo
    public void onSuccess() {
        Context context = (Context) this.A07.get();
        ExtensionParams extensionParams = this.A03;
        if (!extensionParams.A0C && context != null && AbstractC31971Xk.A00(context)) {
            Intent intentA00 = this.A05.A00(context, extensionParams.A07);
            intentA00.putExtra("extra_extension_params", extensionParams);
            AbstractC10200Or.A09(context, intentA00);
            return;
        }
        C0X0 c0x0 = this.A01;
        if (c0x0.A0B) {
            return;
        }
        C29T c29t = C136426aV.A0a;
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(new JNP(this));
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("params", extensionParams);
        C136426aV c136426aV = new C136426aV();
        c136426aV.setArguments(bundleA0G);
        c136426aV.A0K = weakReferenceA1C;
        c136426aV.A0C = new C35113Gkn(this.A04);
        C0A7 c0a7 = new C0A7(c0x0);
        c0a7.A0S(c136426aV, "extension_container_fragment", this.A00);
        c0a7.A07();
    }
}
