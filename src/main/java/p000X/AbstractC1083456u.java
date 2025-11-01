package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Process;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.56u */
/* loaded from: classes4.dex */
public abstract class AbstractC1083456u {
    /* JADX WARN: Code restructure failed: missing block: B:147:0x008c, code lost:
    
        p000X.C24750yX.A0G(r11, 2);
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0090, code lost:
    
        if (r6 == null) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0092, code lost:
    
        android.accounts.AccountManager.get(r31);
        r5 = p000X.C57H.A00(r6, r31, "sso_data", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x009c, code lost:
    
        if (r5 == null) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x00a2, code lost:
    
        if (r5.length() == 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x00a4, code lost:
    
        r3 = new org.json.JSONObject(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x00b0, code lost:
    
        if (r3.has("user_id") != false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x00b2, code lost:
    
        r4 = A03(p000X.C0RG.A00, r12.A01(r6, r31), r11, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x00be, code lost:
    
        r7 = r3.getString("auth_token");
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x00c5, code lost:
    
        if (r7 == null) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x00cb, code lost:
    
        if (r7.length() == 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x00cd, code lost:
    
        r11 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x00d3, code lost:
    
        if (r3.has("user_id") == false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x00d5, code lost:
    
        r10 = r3.getString("user_id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x00e0, code lost:
    
        if (r3.has("user_name") == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x00e2, code lost:
    
        r7 = r3.getString("user_name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x00ed, code lost:
    
        if (r3.has("profile_photo_url") == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x00ef, code lost:
    
        r4 = r3.getString("profile_photo_url");
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x00f7, code lost:
    
        if (r3.has("auth_token") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x00f9, code lost:
    
        r11 = r3.getString("auth_token");
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x00fd, code lost:
    
        r6 = r6.type;
        r5 = p000X.EnumC1081956b.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0107, code lost:
    
        if (p000X.C24750yX.areEqual(r6, r5.accountManagerType) != false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0109, code lost:
    
        r5 = p000X.EnumC1081956b.A0B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0111, code lost:
    
        if (p000X.C24750yX.areEqual(r6, r5.accountManagerType) != false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x011b, code lost:
    
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x011d, code lost:
    
        r7 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x011f, code lost:
    
        r10 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0128, code lost:
    
        r4 = new p000X.C57L(r10, r11, "FACEBOOK", p000X.C05A.A07(new p000X.C03R("name", r7), new p000X.C03R("profile_pic_url", r4), new p000X.C03R("resolver_type", "account_manager")), r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0154, code lost:
    
        if (r4 == null) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0156, code lost:
    
        r19.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:?, code lost:
    
        throw new java.lang.IllegalStateException("AppSource not supported.");
     */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01a4 A[Catch: Exception -> 0x0229, TryCatch #0 {Exception -> 0x0229, blocks: (B:132:0x0056, B:134:0x005c, B:136:0x006b, B:141:0x007b, B:143:0x0080, B:145:0x0088, B:147:0x008c, B:149:0x0092, B:151:0x009e, B:153:0x00a4, B:155:0x00b2, B:156:0x00be, B:158:0x00c7, B:160:0x00cd, B:162:0x00d5, B:163:0x00d9, B:165:0x00e2, B:166:0x00e6, B:168:0x00ef, B:169:0x00f3, B:171:0x00f9, B:172:0x00fd, B:174:0x0109, B:176:0x0113, B:181:0x0127, B:182:0x0128, B:184:0x0156, B:180:0x0121, B:142:0x007e, B:185:0x015d, B:187:0x0171, B:189:0x0191, B:200:0x01db, B:192:0x01a4, B:194:0x01b2, B:196:0x01c0, B:198:0x01d2, B:199:0x01d6, B:201:0x01de, B:202:0x01ed, B:204:0x01f3, B:206:0x01fd, B:207:0x0202, B:208:0x021d, B:209:0x0223), top: B:233:0x0056 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A00(Context context, String str, String str2, C1082256e c1082256e, L9J l9j) throws JSONException {
        C57L c57lA00;
        Account account;
        EnumC1081956b enumC1081956b;
        String string = str2;
        ArrayList arrayList = new ArrayList();
        EnumC1082056c enumC1082056c = c1082256e.A03;
        C56Y c56yA03 = AbstractC1081856a.A03(c1082256e.A02);
        if (c56yA03 != null) {
            EnumC1081956b enumC1081956bA02 = AbstractC1081856a.A02(c56yA03);
            String strA00 = LGM.A00(AbstractC1081856a.A00(enumC1081956bA02));
            String strName = enumC1082056c.name();
            l9j.A07(strA00, strName, l9j.A03("resolver_name", "account_manager", "caller_name", str, "caller_package_name", context.getPackageName(), "waterfall_id", string));
            try {
                EnumC1082056c enumC1082056c2 = EnumC1082056c.A02;
                if (enumC1082056c == enumC1082056c2) {
                    C57H c57h = new C57H();
                    Account[] accountArrA02 = c57h.A02(context, c56yA03.accountManagerType);
                    int length = accountArrA02.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            account = null;
                            break;
                        }
                        account = accountArrA02[i];
                        String str3 = account.type;
                        int iOrdinal = c56yA03.ordinal();
                        if (iOrdinal == 0 || iOrdinal == 1) {
                            enumC1081956b = EnumC1081956b.A03;
                        } else {
                            if (iOrdinal != 10) {
                                throw AnonymousClass001.A0P("SsoSource not supported.");
                            }
                            enumC1081956b = EnumC1081956b.A0B;
                        }
                        if (C24750yX.areEqual(str3, enumC1081956b.accountManagerType)) {
                            break;
                        }
                        i++;
                    }
                } else {
                    C57H c57h2 = new C57H();
                    ArrayList arrayList2 = new ArrayList();
                    for (Account account2 : c57h2.A02(context, c56yA03.accountManagerType)) {
                        context.checkPermission("android.permission.GET_ACCOUNTS", Process.myPid(), Process.myUid());
                        AccountManager accountManager = AccountManager.get(context);
                        C24750yX.A0C(accountManager);
                        String userData = accountManager.getUserData(account2, "persisted_ts");
                        if (userData != null) {
                            if (System.currentTimeMillis() - Long.parseLong(userData) <= 7344000000L) {
                                C47P c47p = new C47P();
                                String strA002 = C57H.A00(account2, context, "account_switcher_data", c57h2);
                                if (strA002 != null) {
                                    if (new JSONObject(strA002).has("user_id")) {
                                        c57lA00 = AbstractC47461MiV.A00(strA002);
                                    } else {
                                        c57lA00 = A03(C0RG.A00, (C57E) c47p.A0S(strA002, C57E.class), enumC1081956bA02, EnumC1082056c.A05);
                                        if (c57lA00 != null) {
                                        }
                                    }
                                    arrayList2.add(c57lA00);
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        C57L c57l = (C57L) it.next();
                        Map map = c57l.A04;
                        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
                        linkedHashMap.put("resolver_type", "account_manager");
                        arrayList3.add(new C57L(c57l.A03, c57l.A02, c57l.A01, linkedHashMap, c57l.A05, c57l.A06));
                    }
                    arrayList.addAll(arrayList3);
                }
            } catch (Exception unused) {
                l9j.A06(C0RG.A05, strA00, strName, l9j.A03("resolver_name", "account_manager", "caller_name", str, "caller_package_name", context.getPackageName(), "waterfall_id", string));
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C57L c57l2 = (C57L) it2.next();
            if (string == null) {
                string = AbstractC066106z.A00().toString();
            }
            HashMap map2 = new HashMap();
            map2.put("waterfall_id", string);
            map2.put("storage_type", "ACCOUNT_MANAGER");
            c57l2.A00 = map2;
        }
        if (arrayList.isEmpty()) {
            l9j.A05(C0RG.A0N, LGM.A00(AbstractC1081856a.A00(AbstractC1081856a.A02(c56yA03))), enumC1082056c.name(), l9j.A03("resolver_name", "account_manager", "caller_name", str, "caller_package_name", context.getPackageName(), "waterfall_id", string));
            return arrayList;
        }
        Iterator it3 = arrayList.iterator();
        String str4 = "FALSE";
        String str5 = "FALSE";
        while (it3.hasNext()) {
            C57L c57l3 = (C57L) it3.next();
            if (c57l3.A02.isEmpty()) {
                str4 = "TRUE";
            }
            if (c57l3.A03.isEmpty()) {
                str5 = "TRUE";
            }
        }
        l9j.A08(LGM.A00(AbstractC1081856a.A00(AbstractC1081856a.A02(c56yA03))), enumC1082056c.name(), l9j.A03("resolver_name", "account_manager", "caller_name", str, "caller_package_name", context.getPackageName(), "waterfall_id", string, "is_token_empty", str4, "is_uid_empty", str5));
        return arrayList;
    }

    public static ArrayList A01(Context context, String str, String str2, C1082256e c1082256e, C56t c56t) {
        List listA05;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        EnumC1082056c enumC1082056c = c1082256e.A03;
        C56Y c56yA03 = AbstractC1081856a.A03(c1082256e.A02);
        if (c56yA03 != null) {
            if (enumC1082056c == EnumC1082056c.A05) {
                Object[] objArr = {c56yA03};
                listA05 = str2 != null ? c56t.A06(context, str2, str, C1JG.A00(objArr)) : c56t.A06(context, C18O.A0e(), str, C1JG.A00(objArr));
            } else if (enumC1082056c == EnumC1082056c.A02) {
                listA05 = str2 != null ? c56t.A0B(context, str2, str, c56yA03) : c56t.A0B(context, C18O.A0e(), str, c56yA03);
            } else {
                Object[] objArr2 = {c56yA03};
                listA05 = str2 != null ? c56t.A05(context, str2, str, C1JG.A00(objArr2)) : c56t.A05(context, C18O.A0e(), str, C1JG.A00(objArr2));
            }
            arrayListA0t.addAll(listA05);
        }
        return arrayListA0t;
    }

    public static ArrayList A02(Context context, String str, String str2, C1082256e c1082256e, C56t c56t) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        EnumC1082056c enumC1082056c = c1082256e.A03;
        EnumC1081956b enumC1081956b = c1082256e.A02;
        C56Y c56yA03 = AbstractC1081856a.A03(enumC1081956b);
        if (c56yA03 != null) {
            arrayListA0t.addAll(enumC1082056c == EnumC1082056c.A05 ? str2 != null ? c56t.A0A(context, str2, str, enumC1081956b, c56yA03) : c56t.A0A(context, C18O.A0e(), str, enumC1081956b, c56yA03) : enumC1082056c == EnumC1082056c.A02 ? str2 != null ? c56t.A07(context, str2, str, enumC1081956b, c56yA03) : c56t.A07(context, C18O.A0e(), str, enumC1081956b, c56yA03) : enumC1082056c == EnumC1082056c.A04 ? str2 != null ? c56t.A09(context, str2, str, enumC1081956b, c56yA03) : c56t.A09(context, C18O.A0e(), str, enumC1081956b, c56yA03) : str2 != null ? c56t.A08(context, str2, str, enumC1081956b, c56yA03) : c56t.A08(context, C18O.A0e(), str, enumC1081956b, c56yA03));
        }
        return arrayListA0t;
    }

    public static final C57L A03(Integer num, C57E c57e, EnumC1081956b enumC1081956b, EnumC1082056c enumC1082056c) {
        C24750yX.A0G(enumC1081956b, 1);
        C24750yX.A0G(num, 3);
        if (c57e == null) {
            return null;
        }
        C57I c57i = c57e.A01;
        String str = c57i.A02;
        String str2 = c57e.A00;
        String str3 = c57i.A00;
        if (str3 == null) {
            str3 = "";
        }
        C03R c03r = new C03R("user_name", str3);
        String str4 = c57i.A01;
        return new C57L(str, str2, "FACEBOOK", C05A.A03(c03r, new C03R("profile_pic_url", str4 != null ? str4 : ""), new C03R("resolver_type", "account_manager")), enumC1081956b, enumC1082056c);
    }
}
