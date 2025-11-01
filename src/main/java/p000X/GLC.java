package p000X;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GLC {
    public final HNZ A05;
    public final String A0B;
    public final ImmutableList.Builder A0A = ImmutableList.builder();
    public final ImmutableList.Builder A06 = ImmutableList.builder();
    public final ImmutableList.Builder A08 = ImmutableList.builder();
    public final ImmutableList.Builder A09 = ImmutableList.builder();
    public final ImmutableList.Builder A07 = ImmutableList.builder();
    public boolean A03 = true;
    public boolean A02 = false;
    public boolean A04 = true;
    public long A00 = TimeUnit.MINUTES.toMillis(1);
    public long A01 = 2000;

    public GLC(HNZ hnz, String str) {
        this.A0B = str;
        this.A05 = hnz;
    }

    public static GLC A00(HNZ hnz, Iterable iterable, String str) {
        GLC glc = new GLC(hnz, str);
        glc.A0A.addAll(iterable);
        return glc;
    }

    public void A01(HQD hqd) {
        this.A0A.add((Object) hqd);
    }

    public void A02(Iterable iterable) {
        this.A06.addAll(iterable);
    }
}
