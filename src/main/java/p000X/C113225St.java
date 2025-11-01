package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.5St */
/* loaded from: classes4.dex */
public final class C113225St {
    public final C1GO A02 = (C1GO) C272118f.A01(65725);
    public final Map A01 = new LinkedHashMap();
    public final Map A00 = new LinkedHashMap();

    public static final void A00(EnumC52252Pix enumC52252Pix, Pio pio, EnumC26017CNr enumC26017CNr, EnumC40070Izk enumC40070Izk, EnumC26019CNt enumC26019CNt, CO1 co1, ThreadKey threadKey, C113225St c113225St, String str) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "messenger_ai_task_client_event"), 96);
        EnumC140696i7 enumC140696i7A00 = C140686i6.A00(threadKey);
        if (enumC140696i7A00 == null || !C0JZ.A00(c56332fO)) {
            return;
        }
        c56332fO.A08(enumC40070Izk, "event");
        c56332fO.A08(C4SO.A01, "task_name");
        c56332fO.A0B("thread_fbid", Long.valueOf(threadKey.A0x()));
        c56332fO.A08(enumC140696i7A00, "thread_type");
        c56332fO.A08(enumC26017CNr, AbstractC22351AkC.A00(24));
        c56332fO.A08(enumC26019CNt, "surface_type");
        c56332fO.A08(co1, AbstractC22351AkC.A00(193));
        c56332fO.A0D("feedback_reasons", str != null ? C24750yX.A07(str) : null);
        c56332fO.A08(pio, "entity_type");
        c56332fO.A0B("creation_session_id", Long.valueOf(c113225St.A02(threadKey)));
        c56332fO.A0B("session_id", C18N.A0l(C18P.A06(c113225St.A02.A01)));
        c56332fO.A08(enumC52252Pix, "action_label");
        c56332fO.Beo();
    }

    public static final void A01(EnumC40070Izk enumC40070Izk) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "messenger_ai_task_client_event"), 96);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A08(enumC40070Izk, "event");
            c56332fO.A08(C4SO.A01, "task_name");
            c56332fO.A0B("thread_fbid", C18O.A0Z());
            c56332fO.A08(EnumC140696i7.A0D, "thread_type");
            c56332fO.Beo();
        }
    }

    public final long A02(ThreadKey threadKey) {
        Map map = this.A01;
        if (!map.containsKey(threadKey)) {
            AnonymousClass001.A1B(threadKey, AbstractC066106z.A00().hashCode(), map);
        }
        Number numberA0m = C18N.A0m(threadKey, map);
        if (numberA0m != null) {
            return numberA0m.longValue();
        }
        return 0L;
    }

    public final void A03(EnumC52252Pix enumC52252Pix, Pio pio, EnumC26019CNt enumC26019CNt, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        A00(enumC52252Pix, pio, null, EnumC40070Izk.A06, enumC26019CNt, null, threadKey, this, null);
    }

    public final void A04(Pio pio, EnumC26019CNt enumC26019CNt, ThreadKey threadKey, String str, String str2) {
        C18P.A1I(threadKey, str);
        String strA0b = AbstractC10760Rg.A0b(str, str2, ':');
        Map map = this.A00;
        Object linkedHashSet = map.get(threadKey);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            map.put(threadKey, linkedHashSet);
        }
        Set set = (Set) linkedHashSet;
        if (!set.contains(strA0b) || enumC26019CNt == EnumC26019CNt.CONTEXT_MENU) {
            A00(null, pio, null, EnumC40070Izk.A0B, enumC26019CNt, null, threadKey, this, null);
            set.add(strA0b);
        }
    }
}
