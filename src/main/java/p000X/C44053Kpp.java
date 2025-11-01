package p000X;

import android.content.Context;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kpp */
/* loaded from: classes8.dex */
public final class C44053Kpp extends C0RQ implements C08Q {

    /* renamed from: $t */
    public final int f2620$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44053Kpp(int i, Object obj, Object obj2, Object obj3) {
        super(4);
        this.f2620$t = i;
        this.A02 = obj;
        this.A00 = obj2;
        this.A01 = obj3;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f2620$t) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                boolean zA0Q = C24750yX.A0Q(0, str, str2);
                C24750yX.A0G(obj3, 2);
                JWR jwr = (JWR) this.A02;
                HYA hya = (HYA) this.A00;
                C24750yX.A0G(hya, 0);
                C37876HzS c37876HzSA00 = jwr.A00();
                C273418w.A0C(c37876HzSA00.A00).markerPoint(231933580, 0, "editor_native_launch_data_fetch_end");
                C273418w.A0C(c37876HzSA00.A00).markerEnd(231933580, 0, (short) 2);
                String str3 = jwr.A01;
                if (!str2.equals(str3)) {
                    jwr.A00 = str3 == null ? "cold" : "cache_key_changed";
                    String str4 = jwr.A02;
                    if (str4 != null) {
                        C08540Fu c08540FuA0E = C05A.A0E();
                        C24750yX.A0G(c08540FuA0E, zA0Q ? 1 : 0);
                        Map mapA0y = AbstractC93754aD.A0y(AbstractC22351AkC.A00(68), c08540FuA0E, C18N.A17("launch_data_serialized", str4));
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        Boolean boolValueOf = Boolean.valueOf(zA0Q);
                        linkedHashMapA10.putAll(mapA0y);
                        BitSet bitSetA1D = AbstractC93734aB.A1D(0);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (bitSetA1D.nextClearBit(0) < 0) {
                            throw AnonymousClass001.A0P("Missing required params");
                        }
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, K3H.A00);
                        }
                        new C48944Ndo(boolValueOf, "com.bloks.www.screen_query.AEVTwoScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 86400L, zA0Q);
                        HYH.A00(hya).A04(C0RG.A0C, "com.bloks.www.screen_query.AEVTwoScreenQuery", c08540FuA0E);
                    }
                    jwr.A01 = null;
                }
                jwr.A01 = str2;
                jwr.A02 = str;
                AbstractC22352AkD.A1R(this.A01);
                break;
            case 1:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                String str7 = (String) obj3;
                String str8 = (String) obj4;
                C24750yX.A0I(str5, str6);
                C2L6 c2l6 = new C2L6(C38941mF.A00);
                if (str8 != null) {
                    c2l6.A0r("presentationReason", str8);
                }
                MessagingNotification messagingNotification = (MessagingNotification) this.A01;
                C4MI c4miA02 = messagingNotification.A02();
                if (c4miA02 != null) {
                    c2l6.A0s("play_sound", c4miA02.A02);
                    c2l6.A0s("vibrate", c4miA02.A06);
                }
                if (messagingNotification instanceof NewMessageNotification) {
                    NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                    c2l6.A0s(C18M.A00(244), C24750yX.areEqual(newMessageNotification.A0L, ServerMessageAlertFlags.A05));
                    c2l6.A0s("notification_preview", ((C78773lK) C273418w.A0D(((C82823sl) this.A02).A0C)).A07(newMessageNotification.A0I, newMessageNotification.A01));
                }
                C82913sv.A02(((C82823sl) this.A02).A0I, c2l6, C0RG.A0I, null, str5, str6, null, null, str7);
                break;
            default:
                C4b5 c4b5 = (C4b5) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                boolean zA1U = AnonymousClass001.A1U(obj3);
                C23907BQk c23907BQk = (C23907BQk) obj4;
                AbstractC93754aD.A1L(c4b5, c23907BQk);
                IP5 ip5 = (IP5) this.A02;
                C479229a c479229a = (C479229a) this.A01;
                List list = ip5.A03;
                E95 e95 = ip5.A02;
                Context contextA00 = AbstractC480329m.A00(c479229a);
                c4b5.A00();
                e95.Bv3(contextA00, c23907BQk, list, zA1U);
                ip5.A00.A00(0, 61, zA1U ? AbstractC22351AkC.A00(723) : AbstractC10760Rg.A0V(AbstractC22351AkC.A00(722), iA01));
                break;
        }
        return C0Es.A00;
    }
}
