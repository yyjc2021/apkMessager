package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.SingletonImmutableSet;

/* loaded from: classes5.dex */
public final class ADQ implements InterfaceC44558Kye {
    public final /* synthetic */ C98H A00;

    public ADQ(C98H c98h) {
        this.A00 = c98h;
    }

    @Override // p000X.InterfaceC44558Kye
    public void C8T() {
        C176128Kb c176128Kb = this.A00.A00;
        UserKey userKey = c176128Kb.A0f.A06;
        if (userKey == null) {
            throw AnonymousClass001.A0O();
        }
        C52792Wy c52792Wy = new C52792Wy(((C8HQ) C176128Kb.A02(c176128Kb)).A0E);
        C18N.A1O(userKey, true, c52792Wy);
        C176128Kb.A02(c176128Kb).D2a(c52792Wy);
    }

    @Override // p000X.InterfaceC44558Kye
    public void CGc() {
        C176128Kb c176128Kb = this.A00.A00;
        UserKey userKey = c176128Kb.A0f.A06;
        if (userKey != null) {
            InterfaceC22335Ajw interfaceC22335AjwDCe = ((InterfaceC22124Ag8) ((C8oM) C273318u.A05(c176128Kb.A06, 66519)).A01.getValue()).DCe();
            long jBKY = interfaceC22335AjwDCe.BKY();
            interfaceC22335AjwDCe.AHB("remote_mute_requested");
            interfaceC22335AjwDCe.Bia("call_id", ((C40531pn) C176128Kb.A04(c176128Kb)).A0j);
            ((C8MN) C273418w.A0D(c176128Kb.A0L)).A05(new SingletonImmutableSet(userKey.f3830id), Long.valueOf(jBKY));
            if (!((C40531pn) C176128Kb.A04(c176128Kb)).A0Q) {
                ((C191188zH) AbstractC165627oS.A0m(c176128Kb.A0T)).BfQ("MODERATOR_CONTROLS_MUTE", ImmutableMap.m424of((Object) "moderator_controls_surface", (Object) "GRID"));
                return;
            }
            C8JM c8jm = (C8JM) C273418w.A0D(c176128Kb.A0X);
            String str = userKey.f3830id;
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Event: %s. Surface: %s. TargetUserId: %s", "mute_tap", "grid_actions", str);
            C24750yX.A0C(strLocaleSafe);
            C8JM.A0A(c8jm, "grid_actions", "mute", str, strLocaleSafe);
        }
    }

    @Override // p000X.InterfaceC44558Kye
    public void CP5() {
        C176128Kb c176128Kb = this.A00.A00;
        UserKey userKey = c176128Kb.A0f.A06;
        if (userKey == null || !C8r3.A0S(c176128Kb)) {
            return;
        }
        ((C201179gc) C273418w.A0D(c176128Kb.A0O)).A00(((InterfaceC22321Aji) C8r3.A0N(c176128Kb)).getContext(), c176128Kb.A07, userKey);
    }

    @Override // p000X.InterfaceC44558Kye
    public void CUW() {
        C176128Kb c176128Kb = this.A00.A00;
        UserKey userKey = c176128Kb.A0f.A06;
        if (userKey == null) {
            throw AnonymousClass001.A0O();
        }
        C52792Wy c52792Wy = new C52792Wy(((C8HQ) C176128Kb.A02(c176128Kb)).A0E);
        C18N.A1O(userKey, false, c52792Wy);
        C176128Kb.A02(c176128Kb).D2a(c52792Wy);
    }
}
