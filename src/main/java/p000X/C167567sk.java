package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.7sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167567sk implements InterfaceC22284Aj4 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final C0K4 A03;

    @NeverInline
    public C167567sk(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(threadKey, fbUserSession);
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A03 = C187108rC.A06(C0RG.A0C, this, 42);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66588);
    }

    @Override // p000X.InterfaceC22284Aj4
    public Map AVW(boolean z, boolean z2, boolean z3) {
        if (!z && !z2 && !z3) {
            return null;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        if (z) {
            mapA0w.put("reset", ConstantsKt.CAMERA_ID_BACK);
        }
        if (z2) {
            mapA0w.put("is_changed", ConstantsKt.CAMERA_ID_BACK);
        }
        if (!z3) {
            return mapA0w;
        }
        mapA0w.put(AbstractC22351AkC.A00(520), ConstantsKt.CAMERA_ID_BACK);
        return mapA0w;
    }

    @Override // p000X.InterfaceC22284Aj4
    public Map AVX(InterfaceC164647mX interfaceC164647mX) {
        if (interfaceC164647mX == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("message_type", AbstractC169707wP.A00(interfaceC164647mX) ? "memories" : C6EU.A00(interfaceC164647mX).A00);
        map.put("message_id", ((AbstractC187088rA) interfaceC164647mX).A08);
        HashMap mapA02 = C2J8.A02.A02(this.A02, interfaceC164647mX);
        if (mapA02 == null) {
            return map;
        }
        map.putAll(mapA02);
        return map;
    }

    @Override // p000X.InterfaceC22284Aj4
    public Map AVY(String str, String str2, boolean z) {
        if (!z) {
            return null;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("is_overreact", ConstantsKt.CAMERA_ID_BACK);
        return mapA0w;
    }

    @Override // p000X.InterfaceC22284Aj4
    public void Bg7(String str, String str2, String str3, String str4, Map map) {
        Boolean boolValueOf;
        String strA00;
        if (str3 != null) {
            List listAjH = ((InterfaceC22346Ak7) this.A01.A00.get()).AjH();
            boolean z = true;
            if (!(listAjH instanceof Collection) || !listAjH.isEmpty()) {
                Iterator it = listAjH.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (C24750yX.areEqual(((Reaction) it.next()).A01, str3)) {
                        z = false;
                        break;
                    }
                }
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "message_action");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("action", str2);
            c62112rgA00.A7f("entry_point", str);
            c62112rgA00.A7f("message_type", "NULL");
            ThreadKey threadKey = this.A02;
            if (threadKey.A12()) {
                strA00 = "armadillo_one_to_one";
            } else if (threadKey.A11()) {
                strA00 = "armadillo_group";
            } else {
                boolean zA1T = threadKey.A1T();
                strA00 = (zA1T && threadKey.A1L()) ? "group" : (zA1T && ThreadKey.A0q(threadKey)) ? C18M.A00(521) : threadKey.A13() ? "ai_bot" : threadKey.A14() ? "ai_group_activity" : XplatRemoteAsset.UNKNOWN;
            }
            c62112rgA00.A7f("thread_type", strA00);
            c62112rgA00.A7f("mid", ConstantsKt.CAMERA_ID_BACK);
            c62112rgA00.A7f("reaction", str3);
            c62112rgA00.A7f("reaction_prior", str4);
            c62112rgA00.A5N("has_custom_reaction", ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343402636650417L) ? boolValueOf : null);
            c62112rgA00.A6X("threadid", 1L);
            c62112rgA00.A7f("recipient_id", ConstantsKt.CAMERA_ID_BACK);
            c62112rgA00.A6X("groupsize", 0L);
            c62112rgA00.A6Z("extra", map);
            c62112rgA00.Beo();
        }
    }

    @Override // p000X.InterfaceC22284Aj4
    public void Bg8(String str, String str2, String str3, String str4, Map map, Map map2) {
        if (C24750yX.areEqual(map2 != null ? map2.get("message_type") : null, "memories")) {
            ((C120065lK) AbstractC272018e.A05(69108)).A04(AbstractC10760Rg.A0Z(map2 != null ? AnonymousClass001.A0c("message_id", map2) : null, ""), this.A02.A15());
        }
        if (((Boolean) this.A03.getValue()).booleanValue()) {
            Bg7(str, str2, str3, str4, map);
        }
    }
}
