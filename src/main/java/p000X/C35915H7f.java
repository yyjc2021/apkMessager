package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Function;
import java.util.HashMap;

/* renamed from: X.H7f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35915H7f implements Function {
    public static final C35915H7f A00 = new C35915H7f();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        HT4 ht4A0J;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (abstractC1519679d != null) {
            Object obj2 = abstractC1519679d.A03;
            HT4 ht4 = (HT4) obj2;
            if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C31488EnT.class, 1026442562, -1696618585)) != null && ht4A0J.A0L(1226297707, C31487EnS.class, -1403539910) != null) {
                C24750yX.A0F(obj2);
                TreeJNI treeJNIA0L = ECI.A0I(ht4, C31488EnT.class, 1026442562, -1696618585).A0L(1226297707, C31487EnS.class, -1403539910);
                C24750yX.A0F(treeJNIA0L);
                mapA0w.put("mcom_does_buyer_have_unpaid_payment_request_in_thread", Boolean.toString(treeJNIA0L.getBooleanValue(779865409)));
                mapA0w.put("mcom_is_seller_in_thread_onboarded", Boolean.toString(treeJNIA0L.getBooleanValue(-265953066)));
                mapA0w.put("mcom_can_seller_in_thread_give_seller_seeded_incentives", Boolean.toString(treeJNIA0L.getBooleanValue(-1097481769)));
            }
        }
        return mapA0w;
    }
}
