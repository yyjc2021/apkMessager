package p000X;

import android.content.Intent;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.Set;

/* renamed from: X.TgN */
/* loaded from: classes11.dex */
public final class C58990TgN implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f3371$t;
    public final Object A00;

    public C58990TgN(Object obj, int i) {
        this.f3371$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) throws NumberFormatException {
        switch (this.f3371$t) {
            case 0:
                C24750yX.A0G(set, 0);
                if (AbstractC12100Xa.A0y(set, C56569SIa.A08).isEmpty()) {
                    return;
                }
                C56569SIa c56569SIa = (C56569SIa) this.A00;
                TL5 tl5 = c56569SIa.A07;
                C02M.A05("MessageListDataSource.LoadMessageList [SP_CHANGED]", 1397476505);
                try {
                    C56569SIa.A00(c56569SIa, tl5.A02, tl5.A01, null, AnonymousClass001.A1P(tl5.A00.A01, 3), true);
                    C02M.A00(1510303765);
                    return;
                } catch (Throwable th) {
                    C02M.A00(-184786397);
                    throw th;
                }
            case 1:
                if (set.contains("highMessagesPerSecondStatus")) {
                    ((C58453TGs) this.A00).A02(true);
                    return;
                }
                return;
            default:
                if (set.contains("savedReplyList")) {
                    C34422GQo c34422GQo = (C34422GQo) this.A00;
                    c34422GQo.A04 = null;
                    C1OF c1of = (C1OF) c34422GQo.A01.get();
                    FbUserSession fbUserSession = c34422GQo.A00;
                    Intent intent = new Intent();
                    intent.setAction(AbstractC36434HSp.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
                    intent.putExtra(C18M.A00(7), C1CL.A02(fbUserSession));
                    C1OF.A02(intent, c1of);
                    return;
                }
                return;
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
