package p000X;

import com.facebook.memorytimeline.MemoryTimeline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.5Zu */
/* loaded from: classes4.dex */
public final class C114515Zu implements InterfaceC24090wu, InterfaceC24050wp {
    public long A00;
    public C10470Pv A01;
    public C10480Pw A02;
    public Map A03;
    public final InterfaceC12540aG A04;
    public final C0Js A05;
    public final MemoryTimeline A06;
    public final C114505Zt A07;
    public final Set A08;
    public static final C0G0 A0A = C0G0.A0z;
    public static final C0G0 A0B = C0G0.A16;
    public static final C0G0 A0C = C0G0.A10;
    public static final C0G0 A09 = C0G0.A0v;

    public C114515Zu(InterfaceC12540aG interfaceC12540aG, C0Js c0Js, MemoryTimeline memoryTimeline, C114505Zt c114505Zt, Set set) {
        C24750yX.A0G(interfaceC12540aG, 1);
        C24750yX.A0G(memoryTimeline, 3);
        C24750yX.A0G(c0Js, 4);
        this.A00 = 0L;
        HashSet hashSet = new HashSet();
        this.A08 = hashSet;
        this.A06 = memoryTimeline;
        this.A07 = c114505Zt;
        this.A05 = c0Js;
        hashSet.addAll(set);
        this.A03 = new HashMap();
        this.A04 = interfaceC12540aG;
    }

    public static C0QU A00(C114515Zu c114515Zu, String str) {
        if ("".equals(str)) {
            str = "NO_NAME";
        }
        synchronized (c114515Zu.A03) {
            if (c114515Zu.A03.containsKey(str)) {
                return (C0QU) c114515Zu.A03.get(str);
            }
            C0QU c0qu = new C0QU(str);
            c114515Zu.A03.put(str, c0qu);
            return c0qu;
        }
    }

    public static void A01(C0QU c0qu, C10480Pw c10480Pw, C10480Pw c10480Pw2) {
        long j = c10480Pw2.A04 - c10480Pw.A04;
        C04O c04o = c10480Pw2.A05;
        C04O c04o2 = C04O.RED;
        if (c04o == c04o2) {
            c0qu.A01 += j;
        }
        C04O c04o3 = C04O.YELLOW;
        if (c04o == c04o3) {
            c0qu.A02 += j;
        }
        C04O c04o4 = C04O.GREEN;
        if (c04o == c04o4) {
            c0qu.A00 += j;
        }
        C04O c04o5 = c10480Pw2.A06;
        if (c04o5 == c04o2) {
            c0qu.A04 += j;
        } else if (c04o5 == c04o3) {
            c0qu.A05 += j;
        } else if (c04o5 == c04o4) {
            c0qu.A03 += j;
        }
        C04O c04o6 = c10480Pw2.A07;
        if (c04o6 == c04o2) {
            c0qu.A07 += j;
        } else if (c04o6 == c04o3) {
            c0qu.A08 += j;
        } else if (c04o6 == c04o4) {
            c0qu.A06 += j;
        }
    }

    public void A02() {
        synchronized (this.A03) {
            this.A02 = null;
            this.A00 = 0L;
            this.A03 = new HashMap();
        }
    }

    @Override // p000X.InterfaceC24090wu
    public void A6J(C0JY c0jy) {
        Set set = this.A08;
        synchronized (set) {
            set.add(c0jy);
        }
    }
}
