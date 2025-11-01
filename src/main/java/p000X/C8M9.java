package p000X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.8M9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8M9 {
    public long A00;
    public long A01;
    public long A02;
    public C8MA A03;
    public ImmutableMap A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public Set A0C;
    public byte[] A0D;

    public C8M9(C8MC c8mc) {
        this.A0C = new HashSet();
        this.A04 = c8mc.A04;
        this.A05 = c8mc.A05;
        this.A07 = c8mc.A07;
        this.A03 = c8mc.A03;
        this.A08 = c8mc.A08;
        this.A09 = c8mc.A09;
        this.A00 = c8mc.A00;
        this.A01 = c8mc.A01;
        this.A02 = c8mc.A02;
        this.A0D = c8mc.A0D;
        this.A06 = c8mc.A06;
        this.A0A = c8mc.A0A;
        this.A0B = c8mc.A0B;
        this.A0C = new HashSet(c8mc.A0C);
    }

    @NeverInline
    public void A00(Integer num) {
        this.A05 = num;
        if (this.A0C.contains("coworkerStatus")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A0C);
        this.A0C = hashSet;
        hashSet.add("coworkerStatus");
    }

    public void A01(Integer num) {
        this.A06 = num;
        if (this.A0C.contains("participantSource")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A0C);
        this.A0C = hashSet;
        hashSet.add("participantSource");
    }

    public C8M9() {
        this.A0C = new HashSet();
        this.A04 = RegularImmutableMap.A03;
    }
}
