package p000X;

import com.facebook.nativetemplates.p080fb.action.acpsecuritykeysignin.FBACPSecurityKeySignInActivity;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.O3c */
/* loaded from: classes9.dex */
public final class C49900O3c implements OVU {

    /* renamed from: $t */
    public final int f2982$t;
    public final Object A00;

    public C49900O3c(Object obj, int i) {
        this.f2982$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OVU
    public void onFailure(Exception exc) {
        switch (this.f2982$t) {
            case 0:
                C48029MsN c48029MsN = (C48029MsN) this.A00;
                C48029MsN.A00(c48029MsN, c48029MsN.A00, "error", null);
                break;
            case 1:
                C24750yX.A0G(exc, 0);
                FBACPSecurityKeySignInActivity.A1B((FBACPSecurityKeySignInActivity) this.A00, null, exc.getLocalizedMessage());
                break;
            case 4:
                Set set = ((MVR) this.A00).A05;
                if (set != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    break;
                }
                break;
        }
    }
}
