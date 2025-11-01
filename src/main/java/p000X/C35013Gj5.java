package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;

/* renamed from: X.Gj5 */
/* loaded from: classes7.dex */
public final class C35013Gj5 implements InterfaceC36336HOl {
    public C0M4 A00;
    public C1Ae A01;

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A0C;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        String str;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        AbstractC93764aE.A0j(1, fbUserSession, callToAction, callToActionContextParams);
        C0X0 c0x0 = callToActionContextParams.A01;
        if (c0x0 == null || callToActionContextParams.A06 == null) {
            return false;
        }
        if (C0A8.A01(c0x0) && (str = callToAction.A0G) != null && (threadSummary = callToActionContextParams.A07) != null && (threadKey = threadSummary.A0i) != null) {
            EnumC113335Tj enumC113335Tj = threadKey.A02 == Long.parseLong(str) ? EnumC113335Tj.A06 : EnumC113335Tj.A05;
            HRJ hrj = (HRJ) this.A00.get();
            EnumC113315Th enumC113315Th = EnumC113315Th.A0M;
            C135276Vx c135276Vx = (C135276Vx) hrj;
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            String strA0g = C18O.A0g(threadKeyA0b);
            UserKey userKeyA0R = ThreadKey.A0R(threadKeyA0b);
            GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
            gd9A0b.A08 = enumC113315Th;
            gd9A0b.A00 = enumC113335Tj;
            gd9A0b.A0B = strA0g;
            C2N6.A07(strA0g, "objectId");
            gd9A0b.A05 = threadSummary;
            gd9A0b.A04 = threadKeyA0b;
            gd9A0b.A07 = userKeyA0R;
            gd9A0b.A0I = C18O.A1W(enumC113335Tj, EnumC113335Tj.A05);
            FRXParams fRXParams = new FRXParams(gd9A0b);
            c135276Vx.A05.A06(fbUserSession, enumC113335Tj, threadKeyA0b, enumC113315Th, userKeyA0R != null ? userKeyA0R.f3830id : null);
            c135276Vx.A06.A03(c0x0, fbUserSession, fRXParams);
        }
        return true;
    }
}
