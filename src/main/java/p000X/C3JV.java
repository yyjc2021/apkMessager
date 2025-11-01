package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.Deprecated;

@Deprecated(message = "Visitation ID has been mostly deprecated for Attribution ID. If you are adding new\n      use cases of Visitation ID, please contact the Navigation Ranking and Data team to validate.")
/* renamed from: X.3JV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JV {
    public final int A00;
    public final String A01;
    public final String A02;
    public final String A03;

    @NeverInline
    public C3JV(String str, String str2, int i, String str3) {
        C18O.A1M(str2, 2, str3);
        this.A03 = str;
        this.A01 = str2;
        this.A00 = i;
        this.A02 = str3;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VisitationData{mSurfaceLinkId='");
        sbA0k.append(this.A03);
        sbA0k.append("', mSessionId='");
        sbA0k.append(this.A01);
        sbA0k.append("', mSubsessionId=");
        sbA0k.append(this.A00);
        sbA0k.append("', mSubsessionTimestamp=");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0f(sbA0k);
    }
}
