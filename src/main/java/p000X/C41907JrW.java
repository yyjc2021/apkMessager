package p000X;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.JrW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41907JrW {
    public final C41902JrN A00;
    public final C41750Jmv A01;
    public final List A02;
    public final boolean A03;
    public final boolean A04;

    public C41907JrW(C41902JrN c41902JrN, C41750Jmv c41750Jmv, List list) {
        this.A00 = c41902JrN;
        this.A02 = list;
        this.A01 = c41750Jmv;
        this.A04 = c41750Jmv.A02;
        this.A03 = AnonymousClass001.A1P(list.size(), c41750Jmv.A01.size());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41907JrW) {
                C41907JrW c41907JrW = (C41907JrW) obj;
                if (!C24750yX.areEqual(this.A00, c41907JrW.A00) || !C24750yX.areEqual(this.A02, c41907JrW.A02) || !C24750yX.areEqual(this.A01, c41907JrW.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, C18N.A06(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MEmuOnboardingData(allPosesData=");
        sbA0k.append(this.A00);
        sbA0k.append(", userUploadedImages=");
        sbA0k.append(this.A02);
        sbA0k.append(", profileResponse=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public /* synthetic */ C41907JrW(C41902JrN c41902JrN, C41750Jmv c41750Jmv, List list, DefaultConstructorMarker defaultConstructorMarker, int i) {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 2);
        C41902JrN c41902JrN2 = new C41902JrN();
        c41902JrN2.A00 = null;
        c41902JrN2.A01 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        U5H u5h = U5H.A01;
        this(c41902JrN2, new C41750Jmv(u5h, u5h, false), c17700kr);
    }

    public C41907JrW() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
    }
}
