package p000X;

import java.util.HashMap;

/* renamed from: X.QaG */
/* loaded from: classes10.dex */
public final class C53749QaG {
    public static final QQN A04 = new QQN();
    public final C53734QZx A00;
    public final PeU A01;
    public final boolean A02;
    public final boolean A03;

    public C53749QaG(C53734QZx c53734QZx, PeU peU, boolean z, boolean z2) {
        this.A01 = peU;
        this.A00 = c53734QZx;
        this.A03 = z;
        this.A02 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53749QaG) {
                C53749QaG c53749QaG = (C53749QaG) obj;
                if (this.A03 != c53749QaG.A03 || this.A02 != c53749QaG.A02 || this.A01 != c53749QaG.A01 || this.A00 != c53749QaG.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A01, this.A00, Boolean.valueOf(this.A03), Boolean.valueOf(this.A02));
    }

    public String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("mUploadMode", this.A01);
        mapA0w.put("mVideoTranscodeParams", this.A00);
        mapA0w.put("mIsStreamingEnabled", Boolean.valueOf(this.A03));
        mapA0w.put("mShouldEnableVideoSegmentationMode", Boolean.valueOf(this.A02));
        return mapA0w.toString();
    }
}
