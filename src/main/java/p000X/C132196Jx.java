package p000X;

/* renamed from: X.6Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132196Jx extends C50923Oh5 {
    public static final long serialVersionUID = 2903217126891397735L;
    public final EnumC115515by currentLatencyLevel;
    public final String decisionReasons;
    public final int targetBuffer;
    public final EnumC115515by targetLatencyLevel;
    public final long timeMs;
    public final String videoId;

    public C132196Jx(EnumC115515by enumC115515by, EnumC115515by enumC115515by2, String str, String str2, int i, long j) {
        super(EnumC132206Jy.A0I);
        this.timeMs = j;
        this.videoId = str;
        this.currentLatencyLevel = enumC115515by2;
        this.targetLatencyLevel = enumC115515by;
        this.decisionReasons = str2;
        this.targetBuffer = i;
    }
}
