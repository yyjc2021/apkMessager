package p000X;

/* loaded from: classes10.dex */
public final class P5S extends C50923Oh5 {
    public static final long serialVersionUID = -1995751016961335956L;
    public final String mActionId;
    public final int mAverageBitrate;
    public final String mCodec;
    public final String mContainerMimeType;
    public final String mEncodingTag;
    public final float mFrameRate;
    public final int mHeight;
    public final int mPeakBitrate;
    public final C139376fn mRequest;
    public final int mWidth;

    public P5S(C139376fn c139376fn, String str, String str2, String str3, String str4, float f, int i, int i2, int i3, int i4) {
        super(EnumC132206Jy.A0Y);
        this.mRequest = c139376fn;
        this.mActionId = str;
        this.mCodec = str2;
        this.mContainerMimeType = str3;
        this.mHeight = i;
        this.mWidth = i2;
        this.mFrameRate = f;
        this.mAverageBitrate = i3;
        this.mPeakBitrate = i4;
        this.mEncodingTag = str4;
    }
}
