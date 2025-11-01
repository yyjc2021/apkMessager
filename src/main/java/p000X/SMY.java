package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SMY extends SMZ {
    public final int bytesTransferred;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SMY(String str, String str2, String str3, int i) {
        super(EnumC132206Jy.A09);
        EnumC56734STr enumC56734STr = EnumC56734STr.LIVE_STREAM_SEGMENT_DOWNLOAD;
        this.debugType = enumC56734STr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.videoId = str;
        this.url = str2;
        this.streamType = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.bytesTransferred = i;
    }
}
