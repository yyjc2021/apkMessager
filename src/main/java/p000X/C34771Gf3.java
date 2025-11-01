package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gf3 */
/* loaded from: classes7.dex */
public final class C34771Gf3 implements HQV {
    public final C273418w A01 = C273318u.A00(147693);
    public final C273418w A02 = C273318u.A00(101311);
    public final C273418w A03 = C273518x.A00(101174);
    public final C273418w A00 = C273518x.A00(101317);

    @Override // p000X.HQV
    public Intent Au0(Context context, String str) {
        if (!(context instanceof ContextThemeWrapper) || ((ContextWrapper) context).getBaseContext() != null) {
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            if ("/checkpoint/block".equals(str)) {
                C273418w.A0G(this.A01);
                G07 g07 = (G07) C273418w.A0D(this.A02);
                String str2 = ((C34176GAx) C273418w.A0D(this.A00)).A01;
                C24750yX.A0G(fbUserSessionA08, 0);
                return GTB.A00(context, ECG.A06(((C32051Xu) C273418w.A0D(g07.A01)).A01().B0i().path("/checkpoint/block")), fbUserSessionA08, (GTB) C273418w.A0D(g07.A00), null, AbstractC33022Fia.A00(str2), false);
            }
        }
        return null;
    }

    @Override // p000X.HQV
    public Intent Au1(Context context, String str) {
        return ((C34772Gf4) C273418w.A0D(this.A03)).Au1(context, str);
    }

    @Override // p000X.HQV
    public Intent Au2(Context context, Intent intent, String str) {
        return Au1(context, str);
    }

    @Override // p000X.HQV
    public Intent Au8(Context context, String str) {
        return Au1(context, str);
    }
}
