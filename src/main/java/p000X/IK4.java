package p000X;

import android.content.res.Resources;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IK4 extends C1H4 {
    public ImmutableList A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        int i = AbstractC22358AkJ.A0J(c41681s6A0N).widthPixels;
        C29Y c29y = C29X.A02;
        C29X c29xA0G = AbstractC22362AkN.A0G(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, 0)), 24.0d, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        ImmutableList immutableList = this.A00;
        if (!immutableList.isEmpty()) {
            C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
            float fA01 = AbstractC36435HSq.A01(i);
            C41681s6 c41681s6 = c2h4A0V.A00;
            AbstractC165627oS.A1I((C1GB) immutableList.get(0), c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V, AbstractC36438HSt.A0i(c29xA01, 1, ((int) (fA01 - AbstractC81593qX.A04(AbstractC22358AkJ.A0E(c41681s6), 60.0f))) | 9221401712017801216L));
        }
        if (immutableList.size() > 1) {
            C29X c29xA0L = AbstractC22361AkM.A0L(null, 1);
            float fA012 = AbstractC36435HSq.A01(i);
            C41681s6 c41681s62 = c2h4A0V.A00;
            Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s62);
            AbstractC165627oS.A1I((C1GB) immutableList.get(1), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61682qx.A00(AbstractC36438HSt.A0i(c29xA0L, 1, ((int) (fA012 - AbstractC81593qX.A04(resourcesA0E, 102.0f))) | 9221401712017801216L), C0RG.A0N, 1, AbstractC81593qX.A04(resourcesA0E, 112.0f) | 9221401712017801216L));
        }
        if (immutableList.size() > 2) {
            C41681s6 c41681s63 = c2h4A0V.A00;
            AbstractC165627oS.A1I((C1GB) immutableList.get(2), c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V, C61682qx.A00(AbstractC36438HSt.A0i(AbstractC22361AkM.A0L(null, 1), 1, ((int) AbstractC36435HSq.A01(i)) | 9221401712017801216L), C0RG.A0N, 1, AbstractC81593qX.A04(AbstractC22358AkJ.A0E(c41681s63), 96.0f) | 9221401712017801216L));
        }
        if (immutableList.size() > 3) {
            C29X c29xA0L2 = AbstractC22361AkM.A0L(null, 1);
            float fA013 = AbstractC36435HSq.A01(i);
            C41681s6 c41681s64 = c2h4A0V.A00;
            Resources resourcesA0E2 = AbstractC22358AkJ.A0E(c41681s64);
            AbstractC165627oS.A1I((C1GB) immutableList.get(3), c41681s64, AbstractC165627oS.A0V(c41681s64), c2h4A0V, C61682qx.A00(AbstractC36438HSt.A0i(c29xA0L2, 1, ((int) (fA013 - AbstractC81593qX.A04(resourcesA0E2, 148.0f))) | 9221401712017801216L), C0RG.A0N, 1, AbstractC81593qX.A04(resourcesA0E2, 32.0f) | 9221401712017801216L));
        }
        if (immutableList.size() > 4) {
            C29X c29xA0L3 = AbstractC22361AkM.A0L(null, 1);
            float fA014 = AbstractC36435HSq.A01(i);
            C41681s6 c41681s65 = c2h4A0V.A00;
            Resources resourcesA0E3 = AbstractC22358AkJ.A0E(c41681s65);
            AbstractC165627oS.A1I((C1GB) immutableList.get(4), c41681s65, AbstractC165627oS.A0V(c41681s65), c2h4A0V, C61682qx.A00(AbstractC36438HSt.A0i(c29xA0L3, 1, ((int) (fA014 + AbstractC81593qX.A04(resourcesA0E3, 48.0f))) | 9221401712017801216L), C0RG.A0N, 1, AbstractC81593qX.A03(resourcesA0E3) | 9221401712017801216L));
        }
        AbstractC22355AkG.A1K(c2h4A0V.A00, c2h4A0V, AbstractC165637oT.A0J(null, 220.0d, 0));
        return C2H5.A0Y(c41681s6A0N, c2h4A0V, c29xA0G);
    }
}
