package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KJT implements C4LW {

    /* renamed from: $t */
    public final int f2446$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final boolean A06;

    public KJT(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i, boolean z) {
        this.f2446$t = i;
        this.A04 = obj4;
        this.A02 = obj3;
        this.A00 = obj;
        this.A03 = obj2;
        this.A05 = str;
        this.A06 = z;
        this.A01 = obj5;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f2446$t == 0) {
            C18960nH.A0Q("ShareLocationRequestHandler", th, "\u1f527 [stopLiveLocationForRecipient] Error finding active session");
            GSH.A02(FN3.A0T, (AbstractC62992t9) this.A02);
        } else {
            if (this.A06) {
                return;
            }
            C41996JtR.A03((Context) this.A00, (C41996JtR) this.A04);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Exception {
        AnonymousClass473 anonymousClass473;
        InterfaceC44515Kxx interfaceC44515Kxx;
        int i;
        if (this.f2446$t != 0) {
            C41996JtR c41996JtR = (C41996JtR) this.A04;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            C41996JtR.A00((Context) this.A00, (Uri) this.A03, fbUserSession, (L9Q) obj, c41996JtR, this.A05, (Function1) this.A01, this.A06, false);
            return;
        }
        LiveLocationSession liveLocationSession = (LiveLocationSession) obj;
        if (liveLocationSession == null) {
            ((ThreadKey) this.A04).A0z();
            GSH.A02(FN3.A0O, (AbstractC62992t9) this.A02);
            return;
        }
        if (this.A06) {
            anonymousClass473 = (AnonymousClass473) this.A01;
            interfaceC44515Kxx = (InterfaceC44515Kxx) C1C7.A04(anonymousClass473, 100930);
            i = 100924;
        } else {
            anonymousClass473 = (AnonymousClass473) this.A01;
            interfaceC44515Kxx = (InterfaceC44515Kxx) C1C7.A04(anonymousClass473, 82897);
            i = 82899;
        }
        new C42340K3t(interfaceC44515Kxx, (InterfaceC44552KyY) this.A03, (InterfaceC44516Kxy) C1C7.A04(anonymousClass473, i), liveLocationSession).A00(new C42329K3i(this, liveLocationSession, 5));
    }
}
