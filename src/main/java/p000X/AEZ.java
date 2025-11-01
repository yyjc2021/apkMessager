package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.SingletonImmutableSet;

/* loaded from: classes5.dex */
public final class AEZ implements S2B {

    /* renamed from: $t */
    public final int f784$t;
    public final int A00;
    public final Object A01;

    public AEZ(int i, int i2, Object obj) {
        this.f784$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C8BY c8byA0v;
        ImmutableList immutableListA0y;
        Integer num;
        String str;
        if (this.f784$t == 0) {
            ((C31972Ewc) this.A01).A01.A01(this.A00);
            return;
        }
        C206999rr c206999rr = ((C31983Ewn) this.A01).A06;
        if (c206999rr != null) {
            int i = this.A00;
            C30465EOp c30465EOp = c206999rr.A00;
            C205989pt c205989pt = c30465EOp.A04;
            if (c205989pt != null) {
                String str2 = ((AD2) c206999rr.A01).A07;
                C24750yX.A0C(str2);
                FbUserSession fbUserSession = c30465EOp.A01;
                C24750yX.A0G(fbUserSession, 2);
                if (i == 1) {
                    AbstractC165627oS.A0v(((C176308Kz) c205989pt.A00.A06).A03).A0l(str2);
                    return;
                }
                if (i == 2) {
                    AbstractC197339Rg abstractC197339Rg = c205989pt.A00.A06;
                    UserKey userKeyA0a = C18N.A0a(str2);
                    C176308Kz c176308Kz = (C176308Kz) abstractC197339Rg;
                    if (C8r3.A0S(c176308Kz)) {
                        ((C201179gc) C273418w.A0D(c176308Kz.A09)).A00(((InterfaceC22317Aje) C8r3.A0N(c176308Kz)).getContext(), fbUserSession, userKeyA0a);
                        return;
                    }
                    return;
                }
                if (i == 3) {
                    c8byA0v = AbstractC165627oS.A0v(((C176308Kz) c205989pt.A00.A06).A03);
                    immutableListA0y = AbstractC93734aB.A0y(str2);
                    num = C0RG.A01;
                } else {
                    if (i != 4) {
                        if (i == 5) {
                            C176308Kz c176308Kz2 = (C176308Kz) c205989pt.A00.A06;
                            FbUserSession fbUserSession2 = c176308Kz2.A01;
                            Context context = c176308Kz2.A00;
                            C8MN c8mn = (C8MN) AbstractC29061Hl.A04(context, fbUserSession2, 66074);
                            InterfaceC22335Ajw interfaceC22335AjwDCe = ((InterfaceC22124Ag8) ((C8oM) C273318u.A05(context, 66519)).A01.getValue()).DCe();
                            long jBKY = interfaceC22335AjwDCe.BKY();
                            interfaceC22335AjwDCe.AHB("remote_mute_requested");
                            CallModel callModelA00 = AbstractC186988qx.A00(c176308Kz2.A0B.A00);
                            if (callModelA00 == null || (str = callModelA00.sharedCallId) == null) {
                                str = "";
                            }
                            interfaceC22335AjwDCe.Bia("call_id", str);
                            c8mn.A05(new SingletonImmutableSet(str2), Long.valueOf(jBKY));
                            if (!((C40611px) AbstractC29061Hl.A04(context, fbUserSession2, 66479)).A0I()) {
                                ((C191188zH) ((InterfaceC22288Aj8) AbstractC29061Hl.A04(context, fbUserSession2, 65971))).BfQ("MODERATOR_CONTROLS_MUTE", ImmutableMap.m424of((Object) "moderator_controls_surface", (Object) "ROSTER"));
                                return;
                            }
                            C8JM c8jm = (C8JM) AbstractC29061Hl.A04(context, fbUserSession2, 68187);
                            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Event: %s. Surface: %s. TargetUserId: %s", "mute_tap", "roster_sheet_drawer", str2);
                            C24750yX.A0C(strLocaleSafe);
                            C8JM.A0A(c8jm, "roster_sheet_drawer", "mute", str2, strLocaleSafe);
                            return;
                        }
                        if (i != 7) {
                            C78343kV.A03.A08("RosterSheetView", "Unexpected accessory type.", new Object[0]);
                            return;
                        }
                        C176308Kz c176308Kz3 = (C176308Kz) c205989pt.A00.A06;
                        FbUserSession fbUserSession3 = c176308Kz3.A01;
                        Context context2 = c176308Kz3.A00;
                        C200419eK c200419eK = (C200419eK) AbstractC29061Hl.A04(context2, fbUserSession3, 66975);
                        if (!C8r3.A0L(c176308Kz3).A0I()) {
                            AbstractC165627oS.A0v(c176308Kz3.A03).A0a(AbstractC93734aB.A0y(str2));
                            return;
                        }
                        ((C8JM) AbstractC29061Hl.A04(context2, fbUserSession3, 68187)).A0C(str2, "roster_sheet_drawer");
                        C18N.A1N(str2, c200419eK.A03, 0);
                        C51192Og c51192Og = c200419eK.A00;
                        C4XH c4xh = (C4XH) c51192Og.get(str2);
                        if (c4xh != null) {
                            c4xh.cancel(true);
                            c51192Og.remove(str2);
                            C205979ps c205979ps = c200419eK.A02;
                            if (c205979ps != null) {
                                C176308Kz.A03(c205979ps.A00);
                            }
                            AbstractC165617oR.A0M(c200419eK.A01).A04(EnumC175668Hv.A0M);
                            return;
                        }
                        return;
                    }
                    c8byA0v = AbstractC165627oS.A0v(((C176308Kz) c205989pt.A00.A06).A03);
                    immutableListA0y = AbstractC93734aB.A0y(str2);
                    num = C0RG.A00;
                }
                c8byA0v.A0k(num, "roster_sheet_drawer", immutableListA0y);
            }
        }
    }
}
