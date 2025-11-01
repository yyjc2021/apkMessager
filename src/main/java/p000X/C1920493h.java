package p000X;

import android.content.Context;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.groupescalation.GroupEscalationImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;
import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.user.model.UserKey;
import java.util.List;

/* renamed from: X.93h */
/* loaded from: classes5.dex */
public final class C1920493h extends C4I1 {

    /* renamed from: $t */
    public final int f635$t;
    public final Object A00;

    public C1920493h(Object obj, int i) {
        this.f635$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4I1
    public void A00() {
        if (4 - this.f635$t == 0) {
            GroupEscalationImplementation groupEscalationImplementation = (GroupEscalationImplementation) this.A00;
            AbstractC165637oT.A0n().A04(AbstractC165627oS.A0l(groupEscalationImplementation.A02).A01, "SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_NOTIFICATION_SHOWN", "CALL_UI");
            C8KB c8kb = ((AbstractC199529br) groupEscalationImplementation).A00;
            if (c8kb != null) {
                C9Z8 c9z8 = C9Z8.A0W;
                Context context = groupEscalationImplementation.A00;
                String strA0t = C18N.A0t(context, 2132032215);
                String string = context.getString(2132032214);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A16;
                c8kb.A03(new C194939Hi(null, A8B.A00(groupEscalationImplementation, 58), enumC34131dQ, EnumC45771zl.SIZE_32, null, null, c9z8, strA0t, string, C17700kr.A00, 0, 0, 7000L, false));
            }
        }
    }

    @Override // p000X.C4I1
    public void A01() {
        if (6 - this.f635$t == 0) {
            RsysBridge rsysBridge = (RsysBridge) this.A00;
            rsysBridge.A0M.invoke(rsysBridge.A02());
        }
    }

    @Override // p000X.C4I1
    public void A02() {
        if (6 - this.f635$t == 0) {
            ((RsysBridge) this.A00).A03();
        }
    }

    @Override // p000X.C4I1
    public void A04() {
        if (2 - this.f635$t == 0) {
            C35281GpO.A02((C35281GpO) this.A00);
        }
    }

    @Override // p000X.C4I1
    public void A06() {
        if (this.f635$t == 0) {
            C176298Ky.A00((C176298Ky) this.A00);
        }
    }

    @Override // p000X.C4I1
    public void A07() {
        UserKey userKey;
        switch (this.f635$t) {
            case 0:
                C176298Ky.A00((C176298Ky) this.A00);
                break;
            case 1:
                C176268Kv.A00((C176268Kv) this.A00);
                break;
            case 3:
                C8KZ c8kz = (C8KZ) this.A00;
                if (c8kz.A00 == 3) {
                    C8MC c8mcAkI = AbstractC165617oR.A0V(c8kz.A05).AkI();
                    if (c8mcAkI != null && (userKey = c8kz.A0J) != null && C24750yX.areEqual(c8mcAkI.A03.A03, userKey.f3830id)) {
                        C8KZ.A04(c8kz, "dominant speaker rendered in the grid");
                        break;
                    } else {
                        C8KZ.A01(c8kz);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000X.C4I1
    public void A09(C8p8 c8p8) {
        C8MC c8mc;
        Runnable asn;
        if (5 - this.f635$t == 0) {
            UserStateUpdateImplementation userStateUpdateImplementation = (UserStateUpdateImplementation) this.A00;
            List<C8MC> list = c8p8.A03;
            if (!list.isEmpty() && AbstractC165637oT.A0m(userStateUpdateImplementation.A08).A0N) {
                int i = C8R2.A0N(C8QN.A01(AbstractC165637oT.A0k(userStateUpdateImplementation.A06))).length <= 2 ? 0 : 1;
                for (C8MC c8mc2 : list) {
                    ((EGE) userStateUpdateImplementation.A0D.getValue()).A03(new RunnableC21623ATv(userStateUpdateImplementation, c8mc2, i), C24750yX.A07(c8mc2));
                    i++;
                }
            }
            List list2 = c8p8.A02;
            if (list2.isEmpty()) {
                List list3 = c8p8.A01;
                if (list3.isEmpty()) {
                    List list4 = c8p8.A04;
                    if (list4.isEmpty()) {
                        return;
                    }
                    c8mc = (C8MC) list4.get(0);
                    asn = new ASN(userStateUpdateImplementation, c8mc);
                } else {
                    c8mc = (C8MC) list3.get(0);
                    asn = new ASM(userStateUpdateImplementation, c8mc);
                }
            } else {
                if (C8R2.A0N(C8QN.A01(AbstractC165637oT.A0k(userStateUpdateImplementation.A06))).length <= 2 && !AbstractC165637oT.A0m(userStateUpdateImplementation.A08).A0Q) {
                    return;
                }
                c8mc = (C8MC) list2.get(0);
                asn = new ASL(userStateUpdateImplementation, c8mc);
            }
            ((EGE) userStateUpdateImplementation.A0D.getValue()).A03(asn, C24750yX.A07(c8mc));
        }
    }
}
