package p000X;

import android.content.Context;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jcz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41150Jcz {
    public static final C41781JnR A00(Context context, EnumC36980HgU enumC36980HgU, EnumC39955Ixc enumC39955Ixc, Function0 function0, boolean z) {
        C24750yX.A0G(enumC39955Ixc, 0);
        C49952O5p c49952O5p = new C49952O5p(1.0f, false);
        EnumC36980HgU enumC36980HgU2 = EnumC36980HgU.A03;
        Integer num = C0RG.A0N;
        CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
        fixedAlpha.A00 = 0.5f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36325227071822030L);
        C1BN.A0A();
        return new C41781JnR(enumC36980HgU2, enumC36980HgU, C18N.A1X(C1CO.A08(), 36325227071822030L) ? AbstractC40517JHk.A00(context, EnumC40033Iyx.A1i) : null, null, fixedAlpha, c49952O5p, enumC39955Ixc, num, function0, 48, true, zA1X, z);
    }

    public static final C42023Ju0 A01(EnumC39955Ixc enumC39955Ixc, String str, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, str, enumC39955Ixc);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
        long jA03 = AbstractC165617oR.A03();
        C29Y c29y = C29X.A02;
        long jA0E = AbstractC165627oS.A0E();
        return new C42023Ju0(null, null, AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, jA0E), 0, AbstractC165627oS.A0G()), enumC39955Ixc, null, C39672It0.A00, null, null, enumC40028Iys, str, null, null, C17700kr.A00, jA03, false, false, false, false, z, false, false, false, zA0Q, false);
    }
}
