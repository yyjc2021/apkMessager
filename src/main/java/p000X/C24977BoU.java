package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BoU */
/* loaded from: classes6.dex */
public final class C24977BoU extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("InstantAvatarProfileImagesComponent");
    public int A00;
    public FbUserSession A01;
    public Integer A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29570Dun.A00);
        C2JI.A00(c479229a, C22472AmC.A09(c479229a, this, new C27194CqP(c2jgA00, this), 49), AbstractC22352AkD.A1a());
        if (AbstractC22353AkE.A1a(c2jgA00.A00())) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator itA10 = AbstractC22353AkE.A10(c2jgA00.A00());
        while (itA10.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA10);
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
            AbstractC22354AkF.A1E(c53eA0L, strA0h);
            c53eA0L.A2T(A04);
            float f = this.A00;
            c53eA0L.A0a(f);
            c53eA0L.A0p(f);
            c53eA0L.A0w(-11.0f);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            ((HTF) c53gA0E).A0A = new BPB(true);
            AbstractC165617oR.A18(c53eA0L, c53gA0E);
            AbstractC22356AkH.A1B(c53eA0L, c2h4A0V);
        }
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
