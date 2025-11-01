package p000X;

import android.content.Context;
import com.facebook.common.util.TriState;
import com.facebook.interstitial.api.GraphQLInterstitialsResult;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Npw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49523Npw implements C4ZB {
    public final Context A00;
    public final C0M4 A03;
    public final C0M4 A02 = C271918d.A00(131667);
    public final C0M4 A01 = AbstractC93744aC.A0H();
    public final C0M4 A04 = C271818c.A00(132373);

    public C49523Npw() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        this.A03 = AbstractC22352AkD.A0J(contextA00, 131668);
    }

    @Override // p000X.C4ZB
    public Iterable B3O() {
        AbstractC44812L6r.A1F(this.A00);
        C84793wt c84793wtA01 = ((MZ4) this.A03.get()).A01(ImmutableList.m411of((Object) "8148"), false);
        return ImmutableList.m411of((Object) new C43S(TriState.UNSET, AbstractC44810L6p.A0F(this.A02), c84793wtA01, null, "m4a_ndx_eligibility_check"));
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        ImmutableList immutableListA00 = AbstractC48451N5q.A00(AbstractC93754aD.A0N(this.A00), (C58462jc) map.get("m4a_ndx_eligibility_check"), C18P.A0D(this.A01));
        if (immutableListA00 != null) {
            Iterator<E> it = immutableListA00.iterator();
            while (it.hasNext()) {
                GraphQLInterstitialsResult graphQLInterstitialsResult = (GraphQLInterstitialsResult) it.next();
                if (!graphQLInterstitialsResult.isValid) {
                    return;
                }
                C119095j9 c119095j9A00 = graphQLInterstitialsResult.A00();
                C48637NDp c48637NDp = (C48637NDp) this.A04.get();
                if (c119095j9A00 != null) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    HT4 ht4A0J = C18N.A0J(c119095j9A00, C58462jc.class, -1052106183, -1282291815);
                    if (ht4A0J != null) {
                        HT4 ht4 = (HT4) ht4A0J.A0K(1920849689, C45597Lge.class, -274374564);
                        ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4, 443904703);
                        for (int i = 0; i < immutableListA0R.size(); i++) {
                            builder.add(immutableListA0R.get(i));
                        }
                        c48637NDp.A00 = builder.build();
                        c48637NDp.A02 = ht4.A0t(-22145738);
                        c48637NDp.A05.get();
                        N61.A00("ndx_eligibility", "server_eligibility_fetched", c48637NDp.A02);
                    }
                }
            }
        }
    }
}
