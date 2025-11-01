package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JYs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40938JYs {
    public int A01 = 50;
    public int A00 = 100;

    public C40938JYs() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40938JYs) {
                C40938JYs c40938JYs = (C40938JYs) obj;
                if (this.A01 != c40938JYs.A01 || this.A00 != c40938JYs.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AbstractC56782gY.A00();
        return (((((((iA00 * 31) + iA00) * 31) + this.A01) * 31) + this.A00) * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        boolean zA1b = AbstractC36440HSv.A1b("StreamingTextConfig(useTextStreamingV2=", sbA0k);
        sbA0k.append(", enableImprovedScrollLogic=");
        sbA0k.append(zA1b);
        sbA0k.append(", streamingAnimationDelayPerToken=");
        sbA0k.append(this.A01);
        sbA0k.append(", streamingAnimationDelayPerChunk=");
        sbA0k.append(this.A00);
        sbA0k.append(", usesChunkAdjustedStreamingSpeed=");
        return AbstractC36440HSv.A0i(sbA0k, zA1b);
    }
}
