package p000X;

import android.text.TextUtils;
import com.facebook.common.util.TriState;
import com.facebook.user.model.UserKey;
import java.io.IOException;

/* renamed from: X.GiJ */
/* loaded from: classes7.dex */
public final class C34966GiJ implements InterfaceC44433Kwb {
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public final C0M4 A00 = AbstractC93744aC.A0F();
    public final C0M4 A01 = C271818c.A00(16661);

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        A03 = C18N.A0S(c28051Cd, "messenger_location_sharing_nux");
        C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, "messenger_live_location");
        A04 = c28051CdA0S;
        A02 = C18N.A0S(c28051CdA0S, "outgoing_share");
    }

    @Override // p000X.InterfaceC44433Kwb
    public void B2o(InterfaceC36417HRx interfaceC36417HRx) {
        AbstractC38141kx abstractC38141kxA0G;
        C28051Cd c28051Cd = A03;
        C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, String.valueOf(((UserKey) AbstractC272018e.A05(66272)).A04()));
        C0M4 c0m4 = this.A00;
        TriState triStateAcA = C18N.A0Q(c0m4).AcA(c28051CdA0S);
        if (triStateAcA.isSet()) {
            interfaceC36417HRx.onSuccess(triStateAcA.asBoolean() ? FKK.ACCEPTED : FKK.NOT_SEEN);
            return;
        }
        try {
            String strBGI = C18N.A0Q(c0m4).BGI(C18N.A0S(A02, String.valueOf(((UserKey) AbstractC272018e.A05(66272)).A04())), "");
            boolean z = false;
            if (!TextUtils.isEmpty(strBGI) && (abstractC38141kxA0G = ECH.A0m(strBGI).A0G("has_seen_nux")) != null && abstractC38141kxA0G.A0R()) {
                z = true;
            }
            C18N.A1I(C18P.A0V(this.A00), C18N.A0S(c28051Cd, String.valueOf(((UserKey) ECF.A1B()).A04())), z);
            ((C35261ff) this.A01.get()).A00("messenger_location_sharing_nux_migration");
            interfaceC36417HRx.onSuccess(z ? FKK.ACCEPTED : FKK.NOT_SEEN);
        } catch (IOException e) {
            interfaceC36417HRx.onError(e);
        }
    }

    @Override // p000X.InterfaceC44433Kwb
    public void D1r(InterfaceC36416HRw interfaceC36416HRw) {
        C18N.A1I(C18P.A0V(this.A00), C18N.A0S(A03, String.valueOf(((UserKey) ECF.A1B()).A04())), true);
        interfaceC36416HRw.onSuccess();
    }
}
