package p000X;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class SRT extends AbstractC58556TRv {
    public double A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("hitType", this.A01);
        mapA0w.put("clientId", this.A02);
        mapA0w.put("userId", this.A03);
        mapA0w.put("androidAdId", this.A04);
        mapA0w.put("AdTargetingEnabled", Boolean.valueOf(this.A06));
        mapA0w.put("sessionControl", this.A05);
        mapA0w.put("nonInteraction", Boolean.valueOf(this.A07));
        return AbstractC58556TRv.A01("sampleRate", Double.valueOf(this.A00), mapA0w);
    }
}
