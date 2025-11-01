package p000X;

import java.util.HashMap;

/* renamed from: X.PtG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52780PtG {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public final HashMap A00() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("battery", 40);
        mapA0w.put("quality", this.A03);
        mapA0w.put("source_type", this.A02);
        mapA0w.put("target_id", Long.valueOf(this.A00));
        mapA0w.put("source_attribution", this.A01);
        mapA0w.put("enable_video_dimension_upscale", Boolean.valueOf(this.A04));
        return mapA0w;
    }
}
