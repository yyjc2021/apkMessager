package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.9xW */
/* loaded from: classes5.dex */
public final class C209409xW {
    public boolean A00;
    public final C273418w A03 = C273518x.A00(66287);
    public final C273418w A05 = C273518x.A00(16469);
    public final C273418w A04 = C273518x.A00(16437);
    public final SparseArray A02 = new SparseArray();
    public final Context A01 = FbInjector.A00();

    public final LinkedHashSet A00(String str) {
        Map map;
        Collection collection;
        C0M4 c0m4 = this.A05.A00;
        String strA1B = AbstractC93734aB.A1B(AbstractC165637oT.A0y(c0m4), str);
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        int iCodePointAt = strA1B.codePointAt(0);
        SparseArray sparseArray = this.A02;
        Map map2 = (Map) sparseArray.get(iCodePointAt);
        if (map2 != null && (collection = (Collection) map2.get(strA1B)) != null) {
            linkedHashSetA1B.addAll(collection);
        }
        String strA1B2 = AbstractC93734aB.A1B(AbstractC165637oT.A0y(c0m4), str);
        LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
        if (strA1B2.length() != 0 && (map = (Map) sparseArray.get(strA1B2.codePointAt(0))) != null) {
            synchronized (map) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    Set set = (Set) entryA13.getValue();
                    C24750yX.A0G(strA0j, 0);
                    if (strA0j.startsWith(strA1B2)) {
                        if (set == null) {
                            break;
                        }
                        linkedHashSetA1B2.addAll(set);
                    }
                }
            }
        }
        LinkedHashSet linkedHashSetA1B3 = AbstractC165607oQ.A1B();
        linkedHashSetA1B3.addAll(linkedHashSetA1B);
        linkedHashSetA1B3.addAll(linkedHashSetA1B2);
        return linkedHashSetA1B3;
    }

    public final void A01(FbUserSession fbUserSession) {
        if (this.A00) {
            return;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((C1D3) C273418w.A0D(this.A05)).A01(), "locale");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194549Fu.class, null, "FetchMontageEmojiKeywordsQuery", null, "fbandroid", null, -674035709, 0, 3538782246L, 3538782246L, false, true));
        c84793wtA0F.A0C(2592000L);
        c84793wtA0F.A0B(2592000L);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA0F, 366696498039554L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
        C273418w.A0J(this.A04, new C90X(fbUserSession, this, 2), c85303yDA03);
        this.A00 = true;
    }
}
