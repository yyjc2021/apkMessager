package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class N1k {
    public final InterfaceC12540aG A00;
    public final Function1 A01;

    @NeverInline
    public N1k(InterfaceC12540aG interfaceC12540aG) {
        C24750yX.A0G(interfaceC12540aG, 1);
        OMO omo = OMO.A00;
        this.A00 = interfaceC12540aG;
        this.A01 = omo;
    }

    public void A00(String str, String str2, String str3, Set set, boolean z) {
        A01("CLASH_MANAGEMENT", null, AbstractC165637oT.A0z("pass", String.valueOf(z), C18N.A17("trigger_id", str2), C18N.A17("clash_api", str3)), set, AbstractC22360AkL.A0A(str));
    }

    public void A01(String str, String str2, Map map, Set set, long j) {
        C0Ma c0Ma = (C0Ma) this.A01.invoke(this.A00);
        MK7 mk7ValueOf = MK7.valueOf(str);
        if (C0JZ.A00(c0Ma)) {
            c0Ma.A0B(C18M.A00(588), Long.valueOf(j));
            c0Ma.A08(mk7ValueOf, "event");
            if (set == null) {
                set = C18170lm.A00;
            }
            c0Ma.A00.A7a("promotion_ids", set);
            c0Ma.A0C("sessionid", str2);
            c0Ma.A00.A6Z(C18M.A00(348), map);
            c0Ma.Beo();
        }
    }
}
