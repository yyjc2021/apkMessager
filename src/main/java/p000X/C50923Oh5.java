package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oh5 */
/* loaded from: classes10.dex */
public class C50923Oh5 implements Serializable {
    public static final long serialVersionUID = -4973707892907824099L;
    public final EnumC132206Jy mEventType;

    public C50923Oh5(EnumC132206Jy enumC132206Jy) {
        this.mEventType = enumC132206Jy;
    }

    public static P5N A00(String str, String str2, int i, int i2, boolean z) {
        P5N p5n = new P5N(EnumC132206Jy.A0K);
        p5n.videoId = str;
        p5n.isSucceeded = z;
        p5n.invalidResponseCode = i;
        p5n.loapStreamId = str2;
        p5n.loapStreamType = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return p5n;
    }
}
