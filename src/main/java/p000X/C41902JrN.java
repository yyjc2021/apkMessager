package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JrN */
/* loaded from: classes8.dex */
public final class C41902JrN {
    public C41749Jmu A00;
    public List A01;

    public C41902JrN() {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 2);
        this.A00 = null;
        this.A01 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C41902JrN A00(C41749Jmu c41749Jmu, List list) {
        C24750yX.A0G(list, 1);
        C41902JrN c41902JrN = new C41902JrN();
        c41902JrN.A00 = c41749Jmu;
        c41902JrN.A01 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41902JrN;
    }

    public static C41907JrW A01(C41907JrW c41907JrW, C41749Jmu c41749Jmu, List list) {
        return new C41907JrW(A00(c41749Jmu, list), c41907JrW.A01, c41907JrW.A02);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41902JrN) {
                C41902JrN c41902JrN = (C41902JrN) obj;
                if (!C24750yX.areEqual(this.A00, c41902JrN.A00) || !C24750yX.areEqual(this.A01, c41902JrN.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A00(this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AllPosesData(centerPoseData=");
        sbA0k.append(this.A00);
        sbA0k.append(", userUploadedImagePoseDataList=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
