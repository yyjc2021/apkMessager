package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5G1 */
/* loaded from: classes4.dex */
public final class C5G1 extends AbstractC259413e {
    public final Context A00;
    public final C0M4 A01;
    public final C0M4 A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5G1() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C072009u c072009u = C072009u.A00;
        if (contextA00 == null) {
            C11M.A01(contextA00);
            throw C0RU.createAndThrow();
        }
        super(contextA00, new C072109v(contextA00, null, c072009u, null), C07900Ct.A00, C0RG.A01, "MqttLite", new HashMap());
        this.A01 = new C271818c(66323);
        this.A02 = new C271818c(32872);
        super.A02 = true;
        this.A00 = contextA00;
    }

    @Override // p000X.AbstractC259413e
    public void A05(Intent intent, C11L c11l, String str, String str2) {
        this.A02.get();
    }

    @Override // p000X.AbstractC259413e
    public void A06(C11E c11e, String str, String str2) {
        A02(str2).A02(str);
        C1BN.A0B();
        C82873sr c82873sr = (C82873sr) this.A02.get();
        String string = c11e.toString();
        ((C35261ff) c82873sr.A01.get()).A00(StringFormatUtil.formatStrLocaleSafe("%s-%s", "notif_discard", string));
        C2R7 c2r7 = new C2R7("notif_discard");
        c2r7.A0E("push_id", str);
        c2r7.A0E("reason", string);
        c82873sr.A03(c2r7);
    }

    @Override // p000X.AbstractC259413e
    public void A07(String str, String str2) {
    }

    @Override // p000X.AbstractC259413e
    public boolean A08(C259613g c259613g) {
        A04(TimeUnit.SECONDS, 30);
        FbUserSession fbUserSessionA01 = C1BN.A01();
        Intent intent = c259613g.A02;
        if (intent == null) {
            return true;
        }
        ((C5G2) this.A01.get()).A00(this.A00, intent, fbUserSessionA01);
        return true;
    }

    @Override // p000X.AbstractC259413e
    public boolean A09(String str, String str2) {
        A02(str2).A02(str);
        return true;
    }
}
