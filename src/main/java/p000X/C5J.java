package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5J extends D96 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final DNG A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5J(FbUserSession fbUserSession, Context context) {
        super(fbUserSession, new BTJ(CLL.A05, (CharSequence) C18N.A0t(context, 2132030323), false), true);
        int iA04 = AbstractC93754aD.A04(context, fbUserSession, 1);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 82499);
        this.A03 = C273518x.A00(66949);
        this.A04 = new DNG(this, iA04);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.E6l] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.BVt, java.lang.Object] */
    public void A05(BVt bVt, Integer num) {
        C24750yX.A0G(num, 1);
        C0WC c0wc = super.A04;
        BSb bSbA00 = BTS.A00(c0wc);
        List<??> list = BTS.A00(c0wc).A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (?? bVt2 : list) {
            if (bVt2 instanceof BVt) {
                BVt bVt3 = (BVt) bVt2;
                if (C24750yX.areEqual(bVt3.A03, bVt.A03)) {
                    String str = bVt3.A01;
                    String str2 = bVt3.A03;
                    String str3 = bVt3.A02;
                    InterfaceC60216UDy interfaceC60216UDy = bVt3.A04;
                    C24750yX.A0G(str, 0);
                    C18O.A1M(str2, 1, interfaceC60216UDy);
                    bVt2 = new BVt();
                    bVt2.A01 = str;
                    bVt2.A03 = str2;
                    bVt2.A02 = str3;
                    bVt2.A00 = num;
                    bVt2.A04 = interfaceC60216UDy;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            arrayListA1R.add(bVt2);
        }
        A03(BSb.A00(bSbA00, null, arrayListA1R, 2046, false, false));
    }
}
