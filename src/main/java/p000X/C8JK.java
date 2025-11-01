package p000X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.state.gen.State;
import com.google.common.base.Optional;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.8JK */
/* loaded from: classes5.dex */
public final class C8JK {
    public InterfaceC83863v3 A00;
    public String A01;
    public boolean A02;
    public final C1Ae A03;
    public final C273418w A04 = C273518x.A00(16618);
    public final AbstractC191298zS A06 = new C191408zd(this, 17);
    public final AbstractC89654Ge A05 = new C191448zo(this, 8);

    public C8JK(C1Ae c1Ae) {
        this.A03 = c1Ae;
    }

    public static final String A00(FbUserSession fbUserSession, C8JK c8jk) {
        String str;
        Object obj;
        InterfaceC76673fl interfaceC76673fl = c8jk.A03.A00.A00;
        C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 65713);
        int iA07 = ((C40611px) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66479)).A07();
        if (iA07 == 1 || iA07 == 2 || iA07 == 3) {
            str = "waiting_room";
        } else {
            int i = ((C40531pn) ((C49W) c273418wA01.A00.get())).A00;
            str = i != 0 ? i != 1 ? i != 2 ? i != 3 ? "in_call" : "call_connecting" : "call_ringing" : "call_init" : "call_idle";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(":");
        sb.append(((C40531pn) ((C49W) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 65713))).A0Q ? "room" : C8R2.A0L(C8QN.A01(((C40561pr) AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 68177).A00.get()).A01())) ? "group" : "p2p");
        if (((C40531pn) ((C49W) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 65713))).A0Q) {
            sb.append(":");
            sb.append(AbstractC176978Qb.A00(((C40611px) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66479)).A07()));
            sb.append(":");
            C8BY c8by = (C8BY) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66419);
            Pair pair = ((C8BY) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66419)).A0N;
            sb.append((AnonymousClass001.A1U(pair.first) || (obj = pair.second) == null || System.currentTimeMillis() - AnonymousClass001.A07(obj) >= 500) ? c8by.A0v() ? "fullscreen" : "none" : "pip");
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, C8JK c8jk) {
        String strAYw;
        String strA02;
        String str;
        if (!c8jk.A02 || C24750yX.areEqual(A00(fbUserSession, c8jk), c8jk.A01)) {
            return;
        }
        C1SJ c1sj = (C1SJ) c8jk.A04.A00.get();
        InterfaceC83863v3 interfaceC83863v3 = c8jk.A00;
        State stateA00 = C8QV.A00(((C40561pr) AbstractC29061Hl.A05(c8jk.A03.A00.A00, fbUserSession, 68177)).A01());
        Map mapA01 = null;
        if (stateA00.isActive && (str = stateA00.localCallId) != null) {
            mapA01 = C03S.A01(new C03R("local_call_id", str));
        }
        if (((C1SY) c1sj.A0N.get()).A05) {
            return;
        }
        HashMap map = new HashMap();
        C55642eD c55642eD = new C55642eD();
        if (interfaceC83863v3 != null) {
            strAYw = interfaceC83863v3.AYw();
            strA02 = C1SJ.A02(C1SJ.A01(c55642eD, interfaceC83863v3));
        } else {
            Optional optionalA01 = ((C2TX) c1sj.A0G.get()).A01();
            if (!optionalA01.isPresent()) {
                strAYw = null;
                if (mapA01 != null) {
                    map.putAll(mapA01);
                }
                c1sj.A0B(null, c55642eD, null, interfaceC83863v3, fbUserSession, strAYw, strAYw, null, map, false);
            }
            strAYw = ((C56022ep) optionalA01.get()).A02;
            strA02 = ((C56022ep) optionalA01.get()).A01;
            Integer num = ((C56022ep) optionalA01.get()).A00;
            map.put(AnonymousClass000.A00(227), strA02);
            map.put(C18M.A00(397), num);
        }
        if (strA02 != null) {
            map.put("source_module_class", strA02);
        }
        if (mapA01 != null) {
        }
        c1sj.A0B(null, c55642eD, null, interfaceC83863v3, fbUserSession, strAYw, strAYw, null, map, false);
    }

    public static final void A02(FbUserSession fbUserSession, C8JK c8jk) {
        if (c8jk.A00 == null || !c8jk.A02) {
            return;
        }
        InterfaceC76673fl interfaceC76673fl = c8jk.A03.A00.A00;
        ((C49W) C1C7.A03(interfaceC76673fl, fbUserSession, 65713)).A7U(c8jk.A06);
        ((C40611px) C1C7.A03(interfaceC76673fl, fbUserSession, 66479)).A0C(c8jk.A05);
    }
}
