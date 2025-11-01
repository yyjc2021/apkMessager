package p000X;

import androidx.media3.common.Timeline;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.6Lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132546Lh {
    public C132726Lz A00;
    public C132726Lz A01;
    public C132726Lz A02;
    public ImmutableList A03 = ImmutableList.m410of();
    public ImmutableMap A04 = RegularImmutableMap.A03;
    public final C6LS A05;

    public C132546Lh(C6LS c6ls) {
        this.A05 = c6ls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C132726Lz A00(InterfaceC165017nC interfaceC165017nC, C6LS c6ls, C132726Lz c132726Lz, ImmutableList immutableList) {
        int i;
        Timeline timelineAi2 = interfaceC165017nC.Ai2();
        int iAhm = interfaceC165017nC.Ahm();
        boolean zA0D = timelineAi2.A0D();
        Object objA0C = zA0D ? null : timelineAi2.A0C(iAhm);
        if (interfaceC165017nC.Ba6() || zA0D) {
            i = -1;
        } else {
            timelineAi2.A0E(c6ls, iAhm, false);
            interfaceC165017nC.Aho();
            i = -1;
        }
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            C132726Lz c132726Lz2 = (C132726Lz) immutableList.get(i2);
            boolean zBa6 = interfaceC165017nC.Ba6();
            int iAhX = interfaceC165017nC.AhX();
            int iAhY = interfaceC165017nC.AhY();
            if (c132726Lz2.A04.equals(objA0C)) {
                int i3 = c132726Lz2.A00;
                if (zBa6) {
                    if (i3 == iAhX && c132726Lz2.A01 == iAhY) {
                        return c132726Lz2;
                    }
                } else if (i3 == i && c132726Lz2.A02 == i) {
                    return c132726Lz2;
                }
            }
        }
        if (immutableList.isEmpty() && c132726Lz != null) {
            boolean zBa62 = interfaceC165017nC.Ba6();
            int iAhX2 = interfaceC165017nC.AhX();
            int iAhY2 = interfaceC165017nC.AhY();
            if (c132726Lz.A04.equals(objA0C)) {
                int i4 = c132726Lz.A00;
                if (!zBa62 ? !(i4 != i || c132726Lz.A02 != i) : !(i4 != iAhX2 || c132726Lz.A01 != iAhY2)) {
                    return c132726Lz;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(Timeline timeline, C132546Lh c132546Lh) {
        boolean zContains;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        if (c132546Lh.A03.isEmpty()) {
            c132546Lh.A02(timeline, c132546Lh.A01, builder);
            if (!AbstractC57752iI.A00(c132546Lh.A02, c132546Lh.A01)) {
                c132546Lh.A02(timeline, c132546Lh.A02, builder);
            }
            if (!AbstractC57752iI.A00(c132546Lh.A00, c132546Lh.A01)) {
                zContains = AbstractC57752iI.A00(c132546Lh.A00, c132546Lh.A02);
            }
            c132546Lh.A04 = builder.buildOrThrow();
        }
        for (int i = 0; i < c132546Lh.A03.size(); i++) {
            c132546Lh.A02(timeline, (C132726Lz) c132546Lh.A03.get(i), builder);
        }
        zContains = c132546Lh.A03.contains(c132546Lh.A00);
        if (!zContains) {
            c132546Lh.A02(timeline, c132546Lh.A00, builder);
        }
        c132546Lh.A04 = builder.buildOrThrow();
    }

    private void A02(Timeline timeline, C132726Lz c132726Lz, ImmutableMap.Builder builder) {
        if (c132726Lz != null) {
            int iA06 = timeline.A06(c132726Lz.A04);
            Object obj = timeline;
            if (iA06 == -1) {
                Object obj2 = this.A04.get(c132726Lz);
                obj = obj2;
                if (obj2 == null) {
                    return;
                }
            }
            builder.put(c132726Lz, obj);
        }
    }
}
