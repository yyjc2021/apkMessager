package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.8ql */
/* loaded from: classes5.dex */
public final class C186878ql implements InterfaceC21880Abz {
    public static volatile Integer A0A;
    public final double A00;
    public final int A01;
    public final int A02;
    public final Integer A03;
    public final Set A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public C186878ql(C208159uR c208159uR) {
        this.A05 = c208159uR.A05;
        this.A06 = c208159uR.A06;
        this.A07 = c208159uR.A07;
        this.A08 = c208159uR.A08;
        this.A01 = c208159uR.A01;
        this.A02 = c208159uR.A02;
        this.A09 = c208159uR.A09;
        this.A00 = c208159uR.A00;
        this.A03 = c208159uR.A03;
        this.A04 = Collections.unmodifiableSet(c208159uR.A04);
    }

    public static void A00(C208159uR c208159uR, C8r3 c8r3) {
        c8r3.A0a(new C186878ql(c208159uR));
    }

    public Integer A01() {
        if (this.A04.contains("surfaceViewScaleType")) {
            return this.A03;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 1);
                    A0A = num;
                }
            }
        }
        return A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C186878ql) {
                C186878ql c186878ql = (C186878ql) obj;
                if (this.A05 != c186878ql.A05 || this.A06 != c186878ql.A06 || this.A07 != c186878ql.A07 || this.A08 != c186878ql.A08 || this.A01 != c186878ql.A01 || this.A02 != c186878ql.A02 || this.A09 != c186878ql.A09 || this.A00 != c186878ql.A00 || A01() != c186878ql.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = C2N6.A00(this.A00, C2N6.A02((((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A05), this.A06), this.A07), this.A08) * 31) + this.A01) * 31) + this.A02, this.A09));
        return (iA00 * 31) + AbstractC165647oU.A09(A01());
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RemoteVideoParticipantViewState{isGridMode=");
        sbA0k.append(this.A05);
        sbA0k.append(", isPictureInPictureMode=");
        sbA0k.append(this.A06);
        sbA0k.append(", isPictureInPictureModeChanged=");
        sbA0k.append(this.A07);
        sbA0k.append(", isVideoPaused=");
        sbA0k.append(this.A08);
        sbA0k.append(", pictureInPictureHeight=");
        sbA0k.append(this.A01);
        sbA0k.append(", pictureInPictureWidth=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldRenderRemoteVideo=");
        sbA0k.append(this.A09);
        sbA0k.append(", surfaceViewScaleThreshold=");
        sbA0k.append(this.A00);
        sbA0k.append(", surfaceViewScaleType=");
        Integer numA01 = A01();
        if (numA01 != null) {
            switch (numA01.intValue()) {
                case 1:
                    str = "SCALE_ASPECT_FILL";
                    break;
                case 2:
                    str = "SCALE_ASPECT_BALANCED";
                    break;
                default:
                    str = "SCALE_ASPECT_FIT";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        return AbstractC165647oU.A0b(str, sbA0k);
    }
}
