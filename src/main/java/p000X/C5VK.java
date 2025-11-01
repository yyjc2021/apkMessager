package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.5VK */
/* loaded from: classes4.dex */
public final class C5VK implements C44B {
    public final C0Js A02 = (C0Js) C272118f.A01(65750);
    public final C1P1 A01 = new C1P1(20);
    public final C1P1 A00 = new C1P1(20);

    public final void A00(int i, boolean z) {
        C1P1 c1p1 = this.A01;
        C7L4 c7l4 = new C7L4(this.A02.now());
        c7l4.A00 = i;
        c7l4.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1p1.A04(c7l4);
    }

    public final void A01(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (str.startsWith("com.facebook.orca.chatheads.")) {
            str = str.substring("com.facebook.orca.chatheads.".length());
            C24750yX.A0C(str);
        }
        this.A00.A04(new C5VL(this.A02.now(), str, str2));
    }

    @Override // p000X.C44B
    public Map Ail() {
        String strA03;
        String strA032;
        C1P1 c1p1 = this.A01;
        if (c1p1.A05()) {
            strA03 = "none";
        } else {
            long jNow = this.A02.now();
            StringBuilder sbA0l = AnonymousClass001.A0l(c1p1.A00() * 100);
            for (C7L4 c7l4 : AbstractC29301Ir.A05(c1p1.A03())) {
                sbA0l.append('{');
                sbA0l.append((jNow - ((AbstractC152347Ar) c7l4).A00) / 1000.0d);
                sbA0l.append(" s ago: ");
                int i = c7l4.A00;
                sbA0l.append(i != 5 ? i != 10 ? i != 15 ? i != 20 ? i != 25 ? i != 40 ? i != 60 ? i != 80 ? String.valueOf(i) : "TRIM_MEMORY_COMPLETE" : "TRIM_MEMORY_MODERATE" : "TRIM_MEMORY_BACKGROUND" : "ON_LOW_MEMORY_CALLBACK" : "TRIM_MEMORY_UI_HIDDEN" : "TRIM_MEMORY_RUNNING_CRITICAL" : "TRIM_MEMORY_RUNNING_LOW" : "TRIM_MEMORY_RUNNING_MODERATE");
                sbA0l.append(", hwResDestroyed=");
                sbA0l.append(c7l4.A01);
                sbA0l.append("}, ");
            }
            sbA0l.delete(sbA0l.length() - 2, sbA0l.length());
            strA03 = C24750yX.A03(sbA0l);
        }
        C1P1 c1p12 = this.A00;
        if (c1p12.A05()) {
            strA032 = "none";
        } else {
            long jNow2 = this.A02.now();
            StringBuilder sbA0l2 = AnonymousClass001.A0l(c1p12.A00() * 100);
            for (C5VL c5vl : AbstractC29301Ir.A05(c1p12.A03())) {
                sbA0l2.append('{');
                sbA0l2.append((jNow2 - ((AbstractC152347Ar) c5vl).A00) / 1000.0d);
                sbA0l2.append("s ago: ");
                sbA0l2.append(c5vl.A00);
                String str = c5vl.A01;
                if (str != null) {
                    sbA0l2.append("/");
                    sbA0l2.append(str);
                }
                sbA0l2.append("}, ");
            }
            sbA0l2.delete(sbA0l2.length() - 2, sbA0l2.length());
            strA032 = C24750yX.A03(sbA0l2);
        }
        ImmutableMap immutableMapM425of = ImmutableMap.m425of((Object) "chat_head_memory_trims", (Object) strA03, (Object) "chat_head_command_history", (Object) strA032);
        C24750yX.A0C(immutableMapM425of);
        return immutableMapM425of;
    }
}
