package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class D5W {
    public final float A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final boolean A04;
    public final boolean A05;

    public /* synthetic */ D5W(DefaultConstructorMarker defaultConstructorMarker, float f, int i, int i2, long j, long j2, boolean z, boolean z2) {
        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C34781ei.A02(c34781eiA0U);
        int iA08 = C18N.A08(C1CO.A05(fbUserSessionA02), 72621686464512830L);
        this.A04 = true;
        this.A03 = 200L;
        this.A00 = 0.5f;
        this.A05 = true;
        this.A02 = 100L;
        this.A01 = iA08;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5W) {
                D5W d5w = (D5W) obj;
                if (Float.compare(0.5f, 0.5f) != 0 || this.A01 != d5w.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(C18N.A01((AbstractC93734aB.A06(true) + 200) * 31, 0.5f), true) + 100) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiHomeAutoplayConfig(isAutoplayEnabled=");
        sbA0k.append(true);
        sbA0k.append(", measurementIntervalMs=");
        sbA0k.append(200L);
        sbA0k.append(", minimumVisibilityRatio=");
        sbA0k.append(0.5f);
        sbA0k.append(", muteVideos=");
        sbA0k.append(true);
        sbA0k.append(", autoplayStartDelayMs=");
        sbA0k.append(100L);
        sbA0k.append(", maxAutoplayCount=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public D5W() {
        long j = 0;
        float f = 0.0f;
        this(null, f, 0, 63, j, j, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
    }
}
