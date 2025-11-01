package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.facebook.common.time.RealtimeSinceBootClock;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.E5y */
/* loaded from: classes6.dex */
public abstract class AbstractC30035E5y extends AbstractC37439Hqf {
    public static final String __redex_internal_original_name = "AccessLibraryDebugFragment";
    public AnonymousClass473 A00;
    public List A01;
    public List A02;
    public List A03;
    public List A04;
    public List A05;
    public EnumC1081956b A06;
    public final C0Js A07;

    public AbstractC30035E5y() {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        this.A07 = realtimeSinceBootClock;
    }

    @NeverInline
    public static int A02(AbstractC37439Hqf abstractC37439Hqf, int i) {
        if (i > 0) {
            return i;
        }
        int i2 = abstractC37439Hqf.A00 + 1;
        abstractC37439Hqf.A00 = i2;
        return i2;
    }

    public static final Set A03() {
        return AbstractC23750vr.A07(EnumC1082056c.A02, EnumC1082056c.A05, EnumC1082056c.A04);
    }

    public static final C41795Jni A04(String str, List list) throws JSONException {
        Integer num;
        String str2;
        boolean zA1W = AbstractC93744aC.A1W(str);
        C41795Jni c41795Jni = new C41795Jni(str, AnonymousClass001.A0t(), C18N.A10(), null, null, zA1W ? 1 : 0);
        if (list.isEmpty()) {
            c41795Jni.A00("NULL", "empty access library");
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C58F c58f = (C58F) it.next();
                int i = 0;
                C41795Jni c41795Jni2 = new C41795Jni("", AnonymousClass001.A0t(), C18N.A10(), null, null, zA1W ? 1 : 0);
                AbstractC1518778s abstractC1518778s = c58f.A00;
                c41795Jni2.A00("sso_provider_source", abstractC1518778s.A04.name());
                c41795Jni2.A00("sso_provider_uri", C24750yX.A03(abstractC1518778s.A00));
                C57E c57e = c58f.A01;
                c41795Jni2.A00("uid", c57e.A01.A02);
                c41795Jni2.A00("access token", c57e.A00);
                C57K c57k = c57e.A02;
                C24750yX.A0G(c57k, zA1W ? 1 : 0);
                JSONObject jSONObject = new JSONObject();
                Integer[] numArrA00 = C0RG.A00(3);
                int length = numArrA00.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        num = numArrA00[i2];
                        if (!C24750yX.areEqual(C57J.A01(num), c57k.ssoEligibility)) {
                            i2++;
                        }
                    } else {
                        num = null;
                    }
                }
                String str3 = "null, no data";
                if (num != null) {
                    switch (num.intValue()) {
                        case 1:
                            str2 = "FXAccountItemEligibilityIneligible";
                            break;
                        case 2:
                            str2 = "FXAccountItemEligibilityNoData";
                            break;
                        default:
                            str2 = "FXAccountItemEligibilityEligible";
                            break;
                    }
                } else {
                    str2 = "null, no data";
                }
                jSONObject.put("ssoEligibility", str2);
                Integer[] numArrA002 = C0RG.A00(3);
                int length2 = numArrA002.length;
                while (true) {
                    if (i < length2) {
                        Integer num2 = numArrA002[i];
                        if (C24750yX.areEqual(C57J.A01(num2), c57k.ntaEligibility)) {
                            switch (num2.intValue()) {
                                case 1:
                                    str3 = "FXAccountItemEligibilityIneligible";
                                    break;
                                case 2:
                                    str3 = "FXAccountItemEligibilityNoData";
                                    break;
                                default:
                                    str3 = "FXAccountItemEligibilityEligible";
                                    break;
                            }
                        } else {
                            i++;
                        }
                    }
                }
                jSONObject.put("ntaEligibility", str3);
                c41795Jni2.A00("sso cache", C24750yX.A03(jSONObject));
                c41795Jni.A01(c41795Jni2);
            }
        }
        return c41795Jni;
    }

    @NeverInline
    public static C41795Jni A05(String str, JRA jra, int i) {
        return new C41795Jni(str, new ArrayList(), new LinkedHashMap(), null, jra, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x012a A[LOOP:4: B:131:0x0124->B:133:0x012a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C41795Jni A06(Set set, EnumC1081956b enumC1081956b, AbstractC30035E5y abstractC30035E5y, int i, boolean z) {
        String str;
        String str2;
        Iterator itA0z;
        int iA02 = A02(abstractC30035E5y, i);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(enumC1081956b);
        String strA0e = AnonymousClass001.A0e(" Accounts", sbA0k);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Fetch ");
        sbA0k2.append(enumC1081956b);
        C41795Jni c41795JniA05 = A05(strA0e, new JRA(AnonymousClass001.A0e(" Auth Data", sbA0k2), new C29117DnQ(abstractC30035E5y, enumC1081956b, set, iA02, 1, z)), iA02);
        if (i > 0) {
            c41795JniA05.A00("latest_fetch_time", String.valueOf(abstractC30035E5y.A07.now()));
            List list = abstractC30035E5y.A01;
            if (!z) {
                str = "accountItems";
                if (list != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj : list) {
                        if (((C57L) obj).A06 == EnumC1082056c.A02) {
                            arrayListA0t.add(obj);
                        }
                    }
                    C03R c03rA17 = C18N.A17(arrayListA0t, "ACTIVE_ACCOUNT");
                    List list2 = abstractC30035E5y.A01;
                    if (list2 != null) {
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        for (Object obj2 : list2) {
                            if (((C57L) obj2).A06 == EnumC1082056c.A05) {
                                arrayListA0t2.add(obj2);
                            }
                        }
                        C03R c03rA172 = C18N.A17(arrayListA0t2, "SAVED_ACCOUNTS");
                        List list3 = abstractC30035E5y.A01;
                        if (list3 != null) {
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            for (Object obj3 : list3) {
                                if (((C57L) obj3).A06 == EnumC1082056c.A03) {
                                    arrayListA0t3.add(obj3);
                                }
                            }
                            C03R c03rA173 = C18N.A17(arrayListA0t3, "ALL_ACCOUNTS \n (Active + Inactive logged in accounts)");
                            List list4 = abstractC30035E5y.A01;
                            if (list4 != null) {
                                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                for (Object obj4 : list4) {
                                    if (((C57L) obj4).A06 == EnumC1082056c.A04) {
                                        arrayListA0t4.add(obj4);
                                    }
                                }
                                List list5 = abstractC30035E5y.A01;
                                if (list5 != null) {
                                    if (list5.isEmpty()) {
                                        str2 = "INACTIVE_LOGGED_IN_ACCOUNTS";
                                        itA0z = AbstractC22356AkH.A0z(new C03R[]{c03rA17, c03rA172, c03rA173, C18N.A17(arrayListA0t4, str2)});
                                        while (itA0z.hasNext()) {
                                            C03R c03rA12 = AbstractC22353AkE.A12(itA0z);
                                            A07((String) c03rA12.second, C57D.A00((List) c03rA12.first), c41795JniA05);
                                        }
                                    } else {
                                        List list6 = abstractC30035E5y.A01;
                                        if (list6 != null) {
                                            if (((C57L) list6.get(0)).A05 == EnumC1081956b.A09) {
                                                str2 = "INACTIVE_LOGGED_IN_ACCOUNTS \n (Not Supported, Please query ALL_ACCOUNTS instead)";
                                            }
                                            itA0z = AbstractC22356AkH.A0z(new C03R[]{c03rA17, c03rA172, c03rA173, C18N.A17(arrayListA0t4, str2)});
                                            while (itA0z.hasNext()) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            if (list == null) {
                str = "accountItems";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            A07("ACTIVE_ACCOUNT", C57D.A00(list), c41795JniA05);
        }
        return c41795JniA05;
    }

    @NeverInline
    public static void A07(String str, List list, C41795Jni c41795Jni) {
        c41795Jni.A01(A04(str, list));
    }

    @Override // p000X.AbstractC37439Hqf
    public String A0B() {
        return "XEPF Access Library Debug Tool";
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C24750yX.A0G(view, 0);
        Context context = getContext();
        EnumC1081956b enumC1081956bA01 = AbstractC1081856a.A01(context != null ? context.getPackageName() : null);
        C24750yX.A0G(enumC1081956bA01, 0);
        this.A06 = enumC1081956bA01;
        C30034E5x c30034E5x = (C30034E5x) this;
        C41795Jni c41795Jni = new C41795Jni("Legacy API", AnonymousClass001.A0t(), C18N.A10(), null, null, 0);
        int iA02 = A02(c30034E5x, 0);
        List listA1H = AbstractC16250gj.A1H(c41795Jni, A05("FB Accounts", new JRA("Fetch FB Auth Data", new C22457Alx(iA02, 10, c30034E5x)), iA02));
        int iA022 = A02(c30034E5x, 0);
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(C24750yX.A07(A05("IG Accounts", new JRA("Fetch IG Auth Data", new C22457Alx(iA022, 11, c30034E5x)), iA022)), listA1H);
        int iA023 = A02(c30034E5x, 0);
        C41795Jni c41795JniA05 = A05("Twilight Accounts", new JRA("Fetch Twilight Auth Data", new C22457Alx(iA023, 15, c30034E5x)), iA023);
        int iA024 = A02(c30034E5x, 0);
        C41795Jni c41795JniA052 = A05("Mwa Accounts", new JRA("Fetch Mwa Auth Data", new C22457Alx(iA024, 13, c30034E5x)), iA024);
        int iA025 = A02(c30034E5x, 0);
        C41795Jni c41795JniA053 = A05("Messenger Accounts", new JRA("Fetch Messenger Auth Data", new C22457Alx(iA025, 12, c30034E5x)), iA025);
        C41795Jni c41795JniA0F = c30034E5x.A0F(0);
        C41795Jni c41795JniA0G = c30034E5x.A0G(0);
        int iA026 = A02(c30034E5x, 0);
        A0D(AbstractC12100Xa.A0e(AbstractC16250gj.A1H(new C41795Jni("Unified API (in progress)", AnonymousClass001.A0t(), C18N.A10(), null, null, 0), A06(A03(), EnumC1081956b.A07, c30034E5x, 0, false), A06(A03(), EnumC1081956b.A03, c30034E5x, 0, false), A06(A03(), EnumC1081956b.A0A, c30034E5x, 0, false), A06(A03(), EnumC1081956b.A0G, c30034E5x, 0, true), A06(A03(), EnumC1081956b.A0E, c30034E5x, 0, true), A06(A03(), EnumC1081956b.A0B, c30034E5x, 0, true), A06(A03(), EnumC1081956b.A02, c30034E5x, 0, false)), AbstractC12100Xa.A0e(AbstractC16250gj.A1H(c41795JniA05, c41795JniA052, c41795JniA053, c41795JniA0F, c41795JniA0G, A05("Threads Accounts", new JRA("Fetch Threads Auth Data", new C22457Alx(iA026, 9, c30034E5x)), iA026)), arrayListA0e)));
    }
}
