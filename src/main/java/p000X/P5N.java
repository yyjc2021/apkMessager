package p000X;

/* loaded from: classes10.dex */
public final class P5N extends C50923Oh5 {
    public static final long serialVersionUID = 4846092804157434237L;
    public int invalidResponseCode;
    public boolean isSucceeded;
    public String loapStreamId;
    public int loapStreamType;
    public String videoId;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC93764aE.A17("videoId=", this.videoId, sbA0k);
        AbstractC93764aE.A1A(", isSucceeded=", sbA0k, this.isSucceeded);
        AbstractC93764aE.A18(", invalidResponseCode=", sbA0k, this.invalidResponseCode);
        String str = this.loapStreamId;
        if (str != null) {
            AbstractC93764aE.A17(", loapStreamId=", str, sbA0k);
            AbstractC93764aE.A18(", loapStreamType=", sbA0k, this.loapStreamType);
        }
        return sbA0k.toString();
    }
}
