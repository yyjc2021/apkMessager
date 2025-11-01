package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jsa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41965Jsa {
    public static final Set A0I = AnonymousClass001.A0x();
    public static final Set A0J = ImmutableSet.A03("append_new_results", "reorder");
    public Handler A00;
    public C1D3 A01;
    public C0M4 A02;
    public JO6 A03;
    public C84883x4 A04;
    public C118825ig A05;
    public Runnable A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public HashMap A0B;
    public List A0C;
    public List A0D;
    public List A0E;
    public Map A0F;
    public Set A0G;
    public boolean A0H;

    public static SettableFuture A00(FbUserSession fbUserSession, C41965Jsa c41965Jsa, String str, String str2) {
        c41965Jsa.A0G.add(str2);
        C64352vo c64352voA00 = C64352vo.A00(91);
        C06T c06tA0H = ECI.A0H(GraphQlCallInput.A02, c41965Jsa.A04.A00(), "nt_context");
        if (str == null) {
            str = new String("");
        }
        C06T.A00(c06tA0H, str, "query");
        C06T.A00(c06tA0H, str2, "search_query");
        C06T.A00(c06tA0H, AbstractC22353AkE.A0q(c41965Jsa.A0H), "should_trim_search_query");
        GraphQlQueryParamSet.A00(c06tA0H, c64352voA00.A00, "searchParams");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
        c84793wtA0e.A0F(false);
        AbstractC93734aB.A1N(c84793wtA0e, 700740894025229L);
        return c1obA02.A06(c84793wtA0e);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List A01(C41965Jsa c41965Jsa, Map map) {
        String strA0h;
        Iterator it;
        String str = c41965Jsa.A08;
        if (Platform.stringIsNullOrEmpty(str)) {
            return Collections.emptyList();
        }
        C1D3 c1d3 = c41965Jsa.A01;
        String lowerCase = str.toLowerCase(c1d3.A04());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = c41965Jsa.A0E;
        Set set = A0I;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                strA0h = "substring";
                break;
            }
            strA0h = AnonymousClass001.A0h(it2);
            if (set.contains(strA0h)) {
                break;
            }
        }
        if (!strA0h.equals("substring")) {
            if (strA0h.equals("GDPR_VARIABLE_MATCH")) {
                Iterator itA0u = C18O.A0u(map);
                while (itA0u.hasNext()) {
                    KQ9 kq9 = (KQ9) itA0u.next();
                    String str2 = kq9.A02;
                    switch (str2.hashCode()) {
                        case 1606997361:
                            if (!str2.equals("EXACT_STRING")) {
                                it = kq9.A03.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC36440HSv.A1W(c41965Jsa.A01, lowerCase, AnonymousClass001.A0h(it))) {
                                        arrayListA0t.add(kq9);
                                    }
                                }
                                break;
                            } else {
                                Iterator it3 = kq9.A03.iterator();
                                while (it3.hasNext()) {
                                    if (AnonymousClass001.A0h(it3).toLowerCase(c41965Jsa.A01.A04()).equals(lowerCase)) {
                                        arrayListA0t.add(kq9);
                                        break;
                                    }
                                }
                                break;
                            }
                        case 1933739535:
                            if (!str2.equals("ALWAYS")) {
                                it = kq9.A03.iterator();
                                while (it.hasNext()) {
                                }
                                break;
                            }
                            arrayListA0t.add(kq9);
                            break;
                        default:
                            it = kq9.A03.iterator();
                            while (it.hasNext()) {
                            }
                            break;
                    }
                }
            }
        } else {
            Iterator itA0u2 = C18O.A0u(map);
            while (itA0u2.hasNext()) {
                KQ9 kq92 = (KQ9) itA0u2.next();
                Iterator it4 = kq92.A03.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    if (AbstractC36440HSv.A1W(c1d3, lowerCase, AnonymousClass001.A0h(it4))) {
                        arrayListA0t.add(kq92);
                        break;
                    }
                }
            }
        }
        Collections.sort(arrayListA0t);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it5 = arrayListA0t.iterator();
        while (it5.hasNext()) {
            KQ9 kq93 = (KQ9) it5.next();
            C118825ig c118825ig = c41965Jsa.A05;
            arrayListA0t2.add(AbstractC42032JuC.A00(c118825ig, "NTTypeaheadSource").A09(c118825ig, "NTTypeaheadSource.getMatchingResults", kq93.A00));
        }
        return arrayListA0t2;
    }

    public static Map A02(GraphQLResult graphQLResult, C41965Jsa c41965Jsa) throws JSONException {
        Object obj;
        HT4 ht4A0J;
        JWX jwx;
        InterfaceC44589Kz9 c42613KEi;
        int iAeo;
        L02 l02A15;
        if (graphQLResult == null || (obj = ((AbstractC1519679d) graphQLResult).A03) == null || (ht4A0J = C18N.A0J((HT4) obj, C58462jc.class, 853174849, -209699201)) == null) {
            return Collections.emptyMap();
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG c4ggA0T = AbstractC36440HSv.A0T(ht4A0J, C58462jc.class, -1591573360, -1150437712);
        while (c4ggA0T.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0T);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ImmutableList immutableListA0Z = ht4A0V.A0Z(-850454366);
            C4GG it = immutableListA0Z.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(AnonymousClass001.A0h(it).toLowerCase(c41965Jsa.A01.A04()));
            }
            HashMap map = c41965Jsa.A0B;
            String strA0t = ht4A0V.A0t(-538310583);
            Number number = (Number) map.get(strA0t);
            if (number != null) {
                iAeo = number.intValue();
            } else {
                I8R i8r = (I8R) ht4A0V.A0L(1839654540, I8R.class, -962909262);
                C118825ig c118825ig = c41965Jsa.A05;
                C41623Jke c41623Jke = new C41623Jke();
                c41623Jke.A03 = strA0t;
                L02 l02A01 = C41935Js1.A01(c41623Jke, i8r, c118825ig);
                C118825ig c118825ig2 = c41965Jsa.A05;
                List listA00 = C40992JaM.A00(c118825ig2);
                KK2 kk2A02 = AbstractC42032JuC.A02(c118825ig2);
                List listSingletonList = Collections.singletonList(l02A01);
                L02 l02A012 = AbstractC42032JuC.A03(c118825ig2).A01();
                kk2A02.ABS("Typeahead");
                String id = l02A012.getId();
                int iAeo2 = l02A012.Aeo();
                if (id != null) {
                    JWX jwx2 = kk2A02.A04;
                    c42613KEi = new C42613KEi(c118825ig2, C0RG.A00, id, listSingletonList);
                    jwx = jwx2;
                } else {
                    if (iAeo2 == 0) {
                        throw AnonymousClass001.A0q("Only implemented in LtRModelMutator.");
                    }
                    JWX jwx3 = kk2A02.A04;
                    Integer num = C0RG.A00;
                    KEg kEg = new KEg();
                    C42033JuD.A08(true);
                    kEg.A02 = num;
                    kEg.A00 = iAeo2;
                    kEg.A01 = c118825ig2;
                    kEg.A03 = listSingletonList;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c42613KEi = kEg;
                    jwx = jwx3;
                }
                jwx.A00(c42613KEi);
                kk2A02.ARZ();
                List listA002 = C40992JaM.A00(c118825ig2);
                iAeo = (listA002 == null || listA002.size() <= listA00.size() || (l02A15 = AbstractC36435HSq.A15(listA002, listA00.size())) == null) ? -1 : l02A15.Aeo();
                AnonymousClass001.A1E(strA0t, map, iAeo);
            }
            if (iAeo >= 0) {
                String strA0t2 = ht4A0V.A0t(-538310583);
                int intValue = ht4A0V.getIntValue(106006350);
                String strA0t3 = ht4A0V.A0t(1865269620);
                KQ9 kq9 = new KQ9();
                kq9.A00 = iAeo;
                kq9.A03 = immutableListA0Z;
                kq9.A01 = intValue;
                if (strA0t3 == null) {
                    strA0t3 = "";
                }
                kq9.A02 = strA0t3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mapA0w.put(strA0t2, kq9);
            }
        }
        return mapA0w;
    }

    public void A03(String str) {
        C42033JuD.A05();
        if (this.A0H && str != null) {
            String strTrim = str.trim();
            str = (strTrim.isEmpty() || !str.endsWith(" ")) ? strTrim : AbstractC10760Rg.A0Z(strTrim, " ");
        }
        this.A08 = str;
        Handler handler = this.A00;
        Runnable runnable = this.A06;
        handler.removeCallbacks(runnable);
        if (AbstractC29281Ij.A0A(str)) {
            this.A0C = Collections.emptyList();
            JO6.A00(this.A03, this.A09, Collections.emptyList(), true, false);
            return;
        }
        List listA01 = A01(this, this.A0F);
        boolean zContains = this.A0G.contains(str);
        C42033JuD.A05();
        this.A0C = listA01;
        if (zContains) {
            JO6.A00(this.A03, this.A09, listA01, false, false);
        } else {
            JO6.A00(this.A03, this.A09, listA01, false, true);
            handler.postDelayed(runnable, 300L);
        }
    }
}
