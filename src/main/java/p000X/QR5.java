package p000X;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class QR5 {
    public C52850PuV A00;
    public C53778Qax A01;
    public Iterator A02;
    public PfR A03;
    public final C54044Qmv A04;
    public final boolean A05;

    public QR5(C54044Qmv c54044Qmv, boolean z) {
        this.A04 = c54044Qmv;
        this.A05 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        return 1.0f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float A00(TimeUnit timeUnit, long j) {
        C52850PuV c52850PuV;
        AbstractC54086QoK.A09(AnonymousClass001.A1S(this.A03), "No track is selected");
        while (true) {
            C52850PuV c52850PuV2 = this.A00;
            if (c52850PuV2 == null || j < c52850PuV2.A01.A02(timeUnit)) {
                break;
            }
            C52850PuV c52850PuV3 = this.A00;
            C24750yX.A0F(c52850PuV3);
            if (c52850PuV3.A01.A05(timeUnit, j, this.A05)) {
                C52850PuV c52850PuV4 = this.A00;
                C24750yX.A0F(c52850PuV4);
                return c52850PuV4.A00;
            }
            Iterator it = this.A02;
            if (it == null || !it.hasNext()) {
                c52850PuV = null;
            } else {
                Iterator it2 = this.A02;
                C24750yX.A0F(it2);
                c52850PuV = (C52850PuV) it2.next();
            }
            this.A00 = c52850PuV;
        }
    }

    public final void A01(PfR pfR, int i) {
        this.A03 = pfR;
        C53778Qax c53778QaxA07 = this.A04.A07(pfR, i);
        this.A01 = c53778QaxA07;
        if (c53778QaxA07 == null) {
            throw AnonymousClass001.A0L("Requested Track is not available");
        }
        Iterator itA1E = AbstractC50864Ofz.A1E(c53778QaxA07.A06);
        this.A02 = itA1E;
        C24750yX.A0F(itA1E);
        if (itA1E.hasNext()) {
            Iterator it = this.A02;
            C24750yX.A0F(it);
            this.A00 = (C52850PuV) it.next();
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TimelineSpeedProvider{mMediaComposition=");
        sbA0k.append(this.A04);
        sbA0k.append(", mTimelineSpeedIterator=");
        sbA0k.append(this.A02);
        sbA0k.append(", mCurrentTimelineSpeed=");
        sbA0k.append(this.A00);
        sbA0k.append(", mMediaTrackComposition=");
        sbA0k.append(this.A01);
        sbA0k.append(", mSelectedTrackType=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }
}
