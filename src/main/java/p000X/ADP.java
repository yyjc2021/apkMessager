package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import java.util.Set;

/* loaded from: classes5.dex */
public final class ADP implements InterfaceC22112Afu {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C1929098e A01;

    public ADP(FbUserSession fbUserSession, C1929098e c1929098e) {
        this.A01 = c1929098e;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC22112Afu
    public void CGv() {
        C1929098e c1929098e = this.A01;
        FbUserSession fbUserSession = this.A00;
        ((C191188zH) ((InterfaceC22288Aj8) AbstractC165617oR.A0m(c1929098e.A01, fbUserSession, 65971))).BfP("SAFETY_WARNING_ELIGIBLE_PARTIICPANT_ADDED_DIALOG_DISMISS");
        C1929098e.A00(fbUserSession, c1929098e);
    }

    @Override // p000X.InterfaceC22112Afu
    public void CLI() {
        C1929098e c1929098e = this.A01;
        FbUserSession fbUserSession = this.A00;
        InterfaceC76673fl interfaceC76673fl = c1929098e.A01.A00.A00;
        ((C191188zH) ((InterfaceC22288Aj8) C1C7.A03(interfaceC76673fl, fbUserSession, 65971))).BfP("SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_DIALOG_MANAGE_SETTINGS");
        if (c1929098e.A00 != null) {
            Set setKeySet = ((C8JU) C1C7.A03(interfaceC76673fl, fbUserSession, 66083)).A01().keySet();
            C24750yX.A0C(setKeySet);
            UserKey userKey = ((UserKey[]) setKeySet.toArray(new UserKey[0]))[0];
            C24750yX.A0K(userKey, AbstractC22351AkC.A00(660));
            AbstractC165617oR.A0L(c1929098e.A04).A00(AbstractC165607oQ.A07(interfaceC76673fl), fbUserSession, userKey).A01(new C21190ABu(fbUserSession, c1929098e, 1));
        }
    }
}
