package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5K extends D96 implements HNP {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C34631eO A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public Map A07;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.E6l] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.BVw] */
    @Override // p000X.HNP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJO(C23976BVw c23976BVw) {
        EnumC25977CLx enumC25977CLxA01;
        String strA0t;
        InterfaceC78183kB interfaceC78183kBA00;
        String strA0t2;
        BI3 bi3A0w;
        C23849BOc c23849BOc;
        C23848BOb c23848BObA0w;
        C0WC c0wc = super.A04;
        BSb bSbA00 = BTS.A00(c0wc);
        List<??> list = BTS.A00(c0wc).A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (?? A02 : list) {
            if (A02 instanceof C23976BVw) {
                C23976BVw c23976BVw2 = (C23976BVw) A02;
                if (C24750yX.areEqual(c23976BVw2.A02, c23976BVw.A02)) {
                    Map map = this.A07;
                    Long lA0c = null;
                    C23847BOa c23847BOaA0w = (map == null || (c23849BOc = (C23849BOc) map.get(c23976BVw2.A02.f3830id)) == null || (c23848BObA0w = c23849BOc.A0w()) == null) ? null : c23848BObA0w.A0w();
                    CWn cWn = (CWn) C273418w.A0D(super.A03);
                    UserKey userKey = c23976BVw2.A02;
                    Integer num = C0RG.A0C;
                    boolean zA1W = AbstractC22360AkL.A1W(super.A02.A00);
                    if (c23847BOaA0w == null || (bi3A0w = c23847BOaA0w.A0w()) == null) {
                        enumC25977CLxA01 = null;
                        if (c23847BOaA0w == null) {
                            strA0t = null;
                        }
                        interfaceC78183kBA00 = cWn.A00(enumC25977CLxA01, userKey, num, lA0c, strA0t, zA1W);
                        if (interfaceC78183kBA00 == null) {
                            interfaceC78183kBA00 = c23976BVw2.A03;
                        }
                        UserKey userKey2 = c23976BVw2.A02;
                        CharSequence charSequence = c23976BVw2.A05;
                        CharSequence charSequence2 = c23976BVw2.A04;
                        String str = c23976BVw2.A07;
                        BQ3 bq3 = c23976BVw2.A01;
                        EnumC81763qp enumC81763qp = c23976BVw2.A00;
                        Double d = c23976BVw2.A06;
                        C24750yX.A0G(userKey2, 0);
                        AbstractC22360AkL.A1N(charSequence, interfaceC78183kBA00);
                        A02 = D96.A02(userKey2, interfaceC78183kBA00, charSequence, charSequence2, str);
                        A02.A01 = bq3;
                        A02.A00 = enumC81763qp;
                        A02.A06 = d;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        enumC25977CLxA01 = D96.A01(bi3A0w);
                    }
                    strA0t = c23847BOaA0w.A0t(715085077);
                    BI3 bi3A0w2 = c23847BOaA0w.A0w();
                    if (bi3A0w2 != null && (strA0t2 = bi3A0w2.A0t(-223172897)) != null) {
                        lA0c = C18O.A0c(strA0t2);
                    }
                    interfaceC78183kBA00 = cWn.A00(enumC25977CLxA01, userKey, num, lA0c, strA0t, zA1W);
                    if (interfaceC78183kBA00 == null) {
                    }
                    UserKey userKey22 = c23976BVw2.A02;
                    CharSequence charSequence3 = c23976BVw2.A05;
                    CharSequence charSequence22 = c23976BVw2.A04;
                    String str2 = c23976BVw2.A07;
                    BQ3 bq32 = c23976BVw2.A01;
                    EnumC81763qp enumC81763qp2 = c23976BVw2.A00;
                    Double d2 = c23976BVw2.A06;
                    C24750yX.A0G(userKey22, 0);
                    AbstractC22360AkL.A1N(charSequence3, interfaceC78183kBA00);
                    A02 = D96.A02(userKey22, interfaceC78183kBA00, charSequence3, charSequence22, str2);
                    A02.A01 = bq32;
                    A02.A00 = enumC81763qp2;
                    A02.A06 = d2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            arrayListA1R.add(A02);
        }
        A03(BSb.A00(bSbA00, null, arrayListA1R, 2046, false, false));
    }
}
