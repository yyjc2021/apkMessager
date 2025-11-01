package p000X;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NjM implements CallerContextable {
    public static final String __redex_internal_original_name = "FxBloksAuthUtils";
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    @NeverInline
    public static final ArrayList A00(NjM njM) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C57E c57eA00 = ((C48311Mz4) C273418w.A0D(njM.A04)).A00(C56Y.A02);
        if (c57eA00 != null) {
            arrayListA0t.add(A04("Facebook", "active_account", "Facebook", c57eA00));
        }
        return arrayListA0t;
    }

    @NeverInline
    public static final ArrayList A01(NjM njM) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C57E c57eA00 = ((C48311Mz4) C273418w.A0D(njM.A04)).A00(C56Y.A0A);
        if (c57eA00 != null) {
            arrayListA0t.add(A04("Facebook", "active_account", "Messenger", c57eA00));
        }
        return arrayListA0t;
    }

    public static final ArrayList A02(NjM njM, String str) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Object obj = AbstractC47460MiU.A00(njM.A00, str, "content_provider", C18N.A13(EnumC1081956b.A0G), C18N.A13(EnumC1082056c.A02)).get();
        C24750yX.A0C(obj);
        Iterator itA10 = AbstractC22353AkE.A10(obj);
        while (itA10.hasNext()) {
            arrayListA0t.add(A04("FRL", "active_account", "Oculus", ((C58F) itA10.next()).A01));
        }
        return arrayListA0t;
    }

    private final ArrayList A03(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Integer num;
        ArrayList arrayListA0t;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        C1082556j c1082556j = new C1082556j();
        c1082556j.A02 = ((HTL) C273418w.A0D(this.A05)).A1Z();
        L9J l9j = (L9J) C273418w.A0D(this.A02);
        C24750yX.A0G(l9j, 0);
        c1082556j.A03 = l9j;
        C56t c56t = new C56t(c1082556j);
        Context context = this.A00;
        C56Y c56y = C56Y.A07;
        ArrayList arrayListA0v = AnonymousClass001.A0v(C24750yX.A07(c56y));
        String strA0e = C18O.A0e();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            for (AbstractC1518778s abstractC1518778s : c56t.A05.A00((C56Y) it.next())) {
                String string = Integer.toString(c56t.A01.incrementAndGet());
                EnumC1082056c enumC1082056c = EnumC1082056c.A03;
                Integer num2 = C0RG.A00;
                String strA01 = C56t.A01(context, enumC1082056c, num2, string, strA0e, abstractC1518778s, c56t);
                if (strA01 != null) {
                    L9J l9j2 = c56t.A04;
                    C56Y c56y2 = abstractC1518778s.A04;
                    String strA00 = LGM.A00(AbstractC1081856a.A00(AbstractC1081856a.A02(c56y2)));
                    String strA002 = AbstractC93724aA.A00(1555);
                    String strA003 = LGN.A00(num2);
                    String strA004 = AbstractC93724aA.A00(12);
                    String strA005 = AbstractC93724aA.A00(1507);
                    Uri uri = abstractC1518778s.A00;
                    l9j2.A07(strA00, "ALL_ACCOUNTS", l9j2.A03(strA002, strA003, strA004, str, strA005, uri.toString(), "provider_version", strA01, "caller_package_name", context.getPackageName(), "instance_key", string, "waterfall_id", strA0e));
                    try {
                        ContentProviderClient contentProviderClientA00 = C56t.A00(context, enumC1082056c, num2, strA01, str, string, strA0e, abstractC1518778s, c56t);
                        if (contentProviderClientA00 != null) {
                            try {
                                c56t.A03.CVf();
                                C24750yX.A0G(strA0e, 3);
                                C24750yX.A0G(string, 4);
                                if (c56y2 == c56y || c56y2 == C56Y.A09) {
                                    Cursor cursorA00 = C1082756l.A00(contentProviderClientA00, EnumC1082056c.A05, strA0e, string, abstractC1518778s);
                                    if (cursorA00 != null) {
                                        arrayListA0t = AnonymousClass001.A0t();
                                        OYY oyy = (OYY) AbstractC47553MkJ.A00.get(c56y2);
                                        if (oyy == null) {
                                            throw new OK8(AnonymousClass001.A0Z(c56y2, AbstractC93724aA.A00(242), AnonymousClass001.A0k()));
                                        }
                                        while (cursorA00.moveToNext()) {
                                            try {
                                                try {
                                                    C57E c57eDFg = c56y2 == C56Y.A09 ? oyy.DFg(cursorA00) : oyy.DFe(cursorA00);
                                                    if (c57eDFg != null) {
                                                        arrayListA0t.add(new C58F(C1082756l.A01(num2, strA0e), abstractC1518778s, c57eDFg));
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    cursorA00.close();
                                                    throw th;
                                                }
                                            } catch (Exception e) {
                                                throw new OK8(e.getMessage());
                                            }
                                        }
                                        cursorA00.close();
                                    } else {
                                        arrayListA0t = AnonymousClass001.A0t();
                                    }
                                    C56t.A04(num2, string, strA01, str, strA0e, arrayListA0t, abstractC1518778s, enumC1082056c, c56t);
                                    arrayListA0t3.addAll(arrayListA0t);
                                } else {
                                    Cursor cursorA002 = C1082756l.A00(contentProviderClientA00, EnumC1082056c.A05, strA0e, string, abstractC1518778s);
                                    arrayListA0t = AnonymousClass001.A0t();
                                    if (cursorA002 != null && cursorA002.moveToNext()) {
                                        try {
                                            try {
                                                String string2 = cursorA002.getString(1);
                                                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                                if (string2 != null) {
                                                    JSONArray jSONArray = new JSONArray(string2);
                                                    int length = jSONArray.length();
                                                    for (int i = 0; i < length; i++) {
                                                        C18N.A1L(jSONArray.get(i), arrayListA0t4);
                                                    }
                                                }
                                                Iterator it2 = arrayListA0t4.iterator();
                                                while (it2.hasNext()) {
                                                    JSONObject jSONObjectA18 = C18N.A18(AnonymousClass001.A0h(it2));
                                                    arrayListA0t.add(new C58F(C1082756l.A01(num2, strA0e), abstractC1518778s, new C57E(AbstractC44810L6p.A0r("access_token", jSONObjectA18), new C57I(AbstractC44810L6p.A0r("uid", jSONObjectA18.getJSONObject("profile")), null, null))));
                                                }
                                                cursorA002.close();
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cursorA002.close();
                                                throw th;
                                            }
                                        } catch (Exception e2) {
                                            throw new JSONException(e2.getMessage());
                                        }
                                    }
                                    C56t.A04(num2, string, strA01, str, strA0e, arrayListA0t, abstractC1518778s, enumC1082056c, c56t);
                                    arrayListA0t3.addAll(arrayListA0t);
                                }
                            } catch (Throwable th3) {
                                try {
                                    contentProviderClientA00.release();
                                } catch (Throwable th4) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                }
                                throw th3;
                            }
                        }
                        if (contentProviderClientA00 != null) {
                            contentProviderClientA00.release();
                        }
                    } catch (OK8 e3) {
                        e = e3;
                        num = C0RG.A1O;
                        l9j2.A06(num, strA00, "ALL_ACCOUNTS", l9j2.A03(strA002, strA003, "failure_reason", e.getMessage(), strA004, str, strA005, uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", strA0e));
                    } catch (RemoteException e4) {
                        e = e4;
                        num = C0RG.A1G;
                        l9j2.A06(num, strA00, "ALL_ACCOUNTS", l9j2.A03(strA002, strA003, "failure_reason", e.getMessage(), strA004, str, strA005, uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", strA0e));
                    } catch (JSONException e5) {
                        e = e5;
                        num = C0RG.A0C;
                        l9j2.A06(num, strA00, "ALL_ACCOUNTS", l9j2.A03(strA002, strA003, "failure_reason", e.getMessage(), strA004, str, strA005, uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", strA0e));
                    } catch (Exception e6) {
                        e = e6;
                        num = C0RG.A05;
                        l9j2.A06(num, strA00, "ALL_ACCOUNTS", l9j2.A03(strA002, strA003, "failure_reason", e.getMessage(), strA004, str, strA005, uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", strA0e));
                    }
                }
            }
        }
        Iterator it3 = arrayListA0t3.iterator();
        while (it3.hasNext()) {
            arrayListA0t2.add(A04("Instagram", "inactive_logged_in_accounts", "Instagram", ((C58F) it3.next()).A01));
        }
        return arrayListA0t2;
    }

    public static final HashMap A04(String str, String str2, String str3, C57E c57e) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("user_id", c57e.A01.A02);
        mapA0w.put("auth_token", c57e.A00);
        mapA0w.put("account_type", str);
        mapA0w.put("account_source", str2);
        mapA0w.put("app_source", str3);
        return mapA0w;
    }

    private final List A05(FbUserSession fbUserSession, String str) {
        if (!C18N.A1X(C1CO.A0A(fbUserSession), 36321245638509980L)) {
            return C17700kr.A00;
        }
        try {
            List list = (List) AbstractC47460MiU.A00(this.A00, str, "content_provider", C18N.A13(EnumC1081956b.A09), C18N.A13(EnumC1082056c.A05)).get(C18N.A0B(C1CO.A08(), 36602720615274897L), TimeUnit.SECONDS);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(A04("Instagram", "saved_accounts", "Instagram", ((C58F) it.next()).A01));
            }
            return arrayListA0t;
        } catch (Exception e) {
            C18960nH.A0H(__redex_internal_original_name, "Fetch IG Saved Accounts Failed", e);
            return C17700kr.A00;
        }
    }

    public final String A06() {
        String strA04 = ((C30841Pv) C273418w.A0D(this.A03)).A04(C1QL.A1A);
        return strA04 == null ? AbstractC44813L6s.A0d(this.A06) : strA04;
    }

    public final List A07(String str) {
        C1BN.A0A();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            Iterator itA10 = AbstractC22353AkE.A10(AbstractC47460MiU.A00(this.A00, str, "content_provider", C18N.A13(EnumC1081956b.A09), C18N.A13(EnumC1082056c.A02)).get(C18N.A0B(C1CO.A08(), 36602720615471506L), TimeUnit.SECONDS));
            while (itA10.hasNext()) {
                arrayListA0t.add(A04("Instagram", "active_account", "Instagram", ((C58F) itA10.next()).A01));
            }
            return arrayListA0t;
        } catch (Exception e) {
            C18960nH.A0H(__redex_internal_original_name, "Fetch IG Active Accounts Failed", e);
            return C17700kr.A00;
        }
    }

    public final List A08(String str, String str2) {
        FbUserSession fbUserSessionA02 = C1BN.A02();
        int iHashCode = str.hashCode();
        if (iHashCode != -1449787689) {
            if (iHashCode != -1086436876) {
                if (iHashCode == 320267934 && str.equals("saved_accounts")) {
                    return A05(fbUserSessionA02, str2);
                }
            } else if (str.equals("active_account")) {
                return A07(str2);
            }
        } else if (str.equals("inactive_logged_in_accounts")) {
            return A03(str2);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.addAll(A07(str2));
        arrayListA0t.addAll(A03(str2));
        arrayListA0t.addAll(A05(fbUserSessionA02, str2));
        return arrayListA0t;
    }
}
