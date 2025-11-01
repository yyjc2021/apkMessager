package p000X;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* renamed from: X.56t */
/* loaded from: classes4.dex */
public final class C56t {
    public final C061504w A00;
    public final AtomicInteger A01;
    public final C1082756l A02;
    public final InterfaceC163367kL A03;
    public final L9J A04;
    public final C1082656k A05;

    public C56t(C1082556j c1082556j) {
        C1082656k c1082656k = c1082556j.A04;
        C1082756l c1082756l = c1082556j.A01;
        InterfaceC163367kL interfaceC163367kL = c1082556j.A02;
        L9J l9j = c1082556j.A03;
        this.A01 = new AtomicInteger((int) (Math.random() * 2.147483647E9d));
        this.A05 = c1082656k;
        this.A02 = c1082756l;
        this.A03 = interfaceC163367kL;
        this.A04 = l9j;
        this.A00 = c1082556j.A00;
    }

    public static ContentProviderClient A00(Context context, Enum r20, Integer num, String str, String str2, String str3, String str4, AbstractC1518778s abstractC1518778s, C56t c56t) {
        try {
            Uri uri = abstractC1518778s.A00;
            C24750yX.A0G(uri, 1);
            return c56t.A00.A03(context, uri);
        } catch (SecurityException e) {
            if (!(r20 instanceof EnumC1082056c)) {
                return null;
            }
            L9J l9j = c56t.A04;
            l9j.A06(C0RG.A15, A02(abstractC1518778s), r20.name(), l9j.A03("resolver_name", LGN.A00(num), "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", abstractC1518778s.A00.toString(), "provider_version", str, "caller_package_name", context.getPackageName(), "instance_key", str3, "waterfall_id", str4));
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00a8: FILLED_NEW_ARRAY (r0 I:java.lang.String[]) = 
      (r8v0 ?? I:java.lang.String)
      (r9v0 ?? I:java.lang.String)
      (r10v0 ?? I:java.lang.String)
      (r11v0 ?? I:java.lang.String)
      (r12v0 ?? I:java.lang.String)
      (r13 I:java.lang.String)
      (r14 I:java.lang.String)
      (r15 I:java.lang.String)
     elemType: java.lang.String, block:B:65:0x0091 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00a8: FILLED_NEW_ARRAY (r0 I:java.lang.String[]) = 
      (r8v0 ?? I:java.lang.String)
      (r9v0 ?? I:java.lang.String)
      (r10v0 ?? I:java.lang.String)
      (r11v0 ?? I:java.lang.String)
      (r12v0 ?? I:java.lang.String)
      (r13v0 ?? I:java.lang.String)
      (r14v0 ?? I:java.lang.String)
      (r15 I:java.lang.String)
     elemType: java.lang.String, block:B:65:0x0091 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x008d: INSTANCE_OF (r0 I:boolean) = (r2 I:??[OBJECT, ARRAY]) X.56c, block:B:63:0x008d */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0093: INVOKE (r3 I:java.lang.String) = (r3 I:X.78s) STATIC call: X.56t.A02(X.78s):java.lang.String A[MD:(X.78s):java.lang.String (m)], block:B:65:0x0091 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0091: IGET (r4 I:X.L9J) = (r4 I:X.56t) X.56t.A04 X.L9J, block:B:65:0x0091 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.78s] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.56t] */
    public static String A01(Context context, Enum r17, Integer num, String str, String str2, AbstractC1518778s abstractC1518778s, C56t c56t) {
        ?? r2;
        ?? r4;
        ?? A02;
        ?? r13;
        ?? r15;
        String str3;
        try {
            PackageManager packageManager = context.getPackageManager();
            C06D.A02(packageManager);
            PackageInfo packageInfo = packageManager.getPackageInfo(abstractC1518778s.A02, 0);
            if (packageInfo == null || packageInfo.applicationInfo == null || TextUtils.isEmpty(packageInfo.versionName)) {
                if (!(r17 instanceof EnumC1082056c)) {
                    return null;
                }
                L9J l9j = c56t.A04;
                l9j.A05(C0RG.A09, A02(abstractC1518778s), r17.name(), l9j.A03("resolver_name", LGN.A00(num), "instance_key", str, "waterfall_id", str2));
                return null;
            }
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo.enabled) {
                return ((applicationInfo.flags & 2) == 0 || (str3 = packageInfo.versionName) == null) ? packageInfo.versionName : AbstractC10760Rg.A0Z(str3, "[debug]");
            }
            if (!(r17 instanceof EnumC1082056c)) {
                return null;
            }
            L9J l9j2 = c56t.A04;
            l9j2.A05(C0RG.A07, A02(abstractC1518778s), r17.name(), l9j2.A03("resolver_name", LGN.A00(num), "instance_key", str, "waterfall_id", str2));
            return null;
        } catch (Exception e) {
            if (!(r2 instanceof EnumC1082056c)) {
                return null;
            }
            L9J l9j3 = r4.A04;
            l9j3.A05(C0RG.A08, A02(A02), r2.name(), l9j3.A03("resolver_name", LGN.A00(num), "failure_reason", e.getMessage(), "instance_key", r13, "waterfall_id", r15));
            return null;
        }
    }

    public static String A02(AbstractC1518778s abstractC1518778s) {
        return LGM.A00(AbstractC1081856a.A00(AbstractC1081856a.A02(abstractC1518778s.A04)));
    }

    /* JADX WARN: Type inference failed for: r36v0, types: [X.56b, java.lang.String] */
    private void A03(Context context, String str, String str2, List list, AbstractC1518778s abstractC1518778s, EnumC1081956b enumC1081956b, EnumC1082056c enumC1082056c) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Integer num;
        String[] strArr;
        ArrayList arrayListA0t;
        String string = Integer.toString(this.A01.incrementAndGet());
        Integer num2 = C0RG.A01;
        String strA01 = A01(context, enumC1082056c, num2, string, str, abstractC1518778s, this);
        if (strA01 != null) {
            L9J l9j = this.A04;
            C56Y c56y = abstractC1518778s.A04;
            String strA00 = LGM.A00(AbstractC1081856a.A00(AbstractC1081856a.A02(c56y)));
            String strName = enumC1082056c.name();
            String strA002 = LGN.A00(num2);
            Uri uri = abstractC1518778s.A00;
            ?? string2 = uri.toString();
            l9j.A07(strA00, strName, l9j.A03("resolver_name", strA002, "caller_name", str2, "provider_url", string2, "provider_version", strA01, "caller_package_name", context.getPackageName(), "instance_key", string, "waterfall_id", str));
            try {
                ContentProviderClient contentProviderClientA00 = A00(context, enumC1082056c, num2, strA01, str2, string, str, abstractC1518778s, this);
                if (contentProviderClientA00 != null) {
                    try {
                        C24750yX.A0G(str, 5);
                        C24750yX.A0G(string, 6);
                        Cursor cursorA00 = C1082756l.A00(contentProviderClientA00, enumC1082056c, str, string, abstractC1518778s);
                        if (cursorA00 != null) {
                            arrayListA0t = AnonymousClass001.A0t();
                            OYY oyy = (OYY) AbstractC47553MkJ.A00.get(c56y);
                            try {
                                try {
                                    if (oyy == null) {
                                        throw new OK8(AnonymousClass001.A0Z(c56y, "Can't find corresponding transformer for SsoSource =", AnonymousClass001.A0k()));
                                    }
                                    while (cursorA00.moveToNext()) {
                                        C57L c57lDFi = c56y == C56Y.A07 ? oyy.DFi(cursorA00, enumC1082056c) : oyy.DFh(cursorA00, enumC1081956b, enumC1082056c);
                                        if (c57lDFi != null) {
                                            c57lDFi.A00 = C1082756l.A01(num2, str);
                                            arrayListA0t.add(c57lDFi);
                                        }
                                    }
                                } catch (Exception e) {
                                    throw new OK8(e.getMessage());
                                }
                            } finally {
                                cursorA00.close();
                            }
                        } else {
                            arrayListA0t = AnonymousClass001.A0t();
                        }
                        A04(num2, string, strA01, str2, str, arrayListA0t, abstractC1518778s, enumC1082056c, this);
                        list.addAll(arrayListA0t);
                        contentProviderClientA00.release();
                    } catch (Throwable th) {
                        try {
                            contentProviderClientA00.release();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                }
            } catch (OK8 e2) {
                e = e2;
                num = C0RG.A1O;
                strArr = new String[14];
                strArr[0] = "resolver_name";
                strArr[1] = strA002;
                strArr[2] = "failure_reason";
                strArr[3] = e.getMessage();
                strArr[4] = "caller_name";
                strArr[5] = str2;
                strArr[6] = "provider_url";
                strArr[7] = uri.toString();
                strArr[8] = "provider_version";
                strArr[9] = strA01;
                strArr[10] = "instance_key";
                strArr[11] = string;
                strArr[12] = "waterfall_id";
                strArr[13] = str;
                l9j.A06(num, strA00, strName, l9j.A03(strArr));
            } catch (RemoteException e3) {
                e = e3;
                strA00 = LGM.A00(AbstractC1081856a.A00(string2));
                num = C0RG.A1G;
                strArr = new String[14];
                strArr[0] = "resolver_name";
                strArr[1] = strA002;
                strArr[2] = "failure_reason";
                strArr[3] = e.getMessage();
                strArr[4] = "provider_url";
                strArr[5] = uri.toString();
                strArr[6] = "provider_version";
                strArr[7] = strA01;
                strArr[8] = "instance_key";
                strArr[9] = string;
                strArr[10] = "caller_name";
                strArr[11] = str2;
                strArr[12] = "waterfall_id";
                strArr[13] = str;
                l9j.A06(num, strA00, strName, l9j.A03(strArr));
            } catch (SecurityException e4) {
                e = e4;
                strA00 = LGM.A00(AbstractC1081856a.A00(string2));
                num = C0RG.A15;
                strArr = new String[14];
                strArr[0] = "resolver_name";
                strArr[1] = strA002;
                strArr[2] = "failure_reason";
                strArr[3] = e.getMessage();
                strArr[4] = "provider_url";
                strArr[5] = uri.toString();
                strArr[6] = "provider_version";
                strArr[7] = strA01;
                strArr[8] = "instance_key";
                strArr[9] = string;
                strArr[10] = "caller_name";
                strArr[11] = str2;
                strArr[12] = "waterfall_id";
                strArr[13] = str;
                l9j.A06(num, strA00, strName, l9j.A03(strArr));
            } catch (Exception e5) {
                e = e5;
                num = C0RG.A05;
                strArr = new String[14];
                strArr[0] = "resolver_name";
                strArr[1] = strA002;
                strArr[2] = "failure_reason";
                strArr[3] = e.getMessage();
                strArr[4] = "caller_name";
                strArr[5] = str2;
                strArr[6] = "provider_url";
                strArr[7] = uri.toString();
                strArr[8] = "provider_version";
                strArr[9] = strA01;
                strArr[10] = "instance_key";
                strArr[11] = string;
                strArr[12] = "waterfall_id";
                strArr[13] = str;
                l9j.A06(num, strA00, strName, l9j.A03(strArr));
            }
        }
    }

    public static void A04(Integer num, String str, String str2, String str3, String str4, List list, AbstractC1518778s abstractC1518778s, EnumC1082056c enumC1082056c, C56t c56t) {
        String str5;
        if (list.isEmpty()) {
            L9J l9j = c56t.A04;
            l9j.A05(C0RG.A0N, LGM.A00(AbstractC1081856a.A00(AbstractC1081856a.A02(abstractC1518778s.A04))), enumC1082056c.name(), l9j.A03("resolver_name", LGN.A00(num), "caller_name", str3, "provider_url", abstractC1518778s.A00.toString(), "provider_version", str2, "instance_key", str, "waterfall_id", str4));
            return;
        }
        String str6 = "FALSE";
        String str7 = "FALSE";
        for (Object obj : list) {
            if (obj instanceof C57L) {
                C57L c57l = (C57L) obj;
                if (c57l.A03.isEmpty()) {
                    str6 = "TRUE";
                }
                str5 = c57l.A02;
            } else if (obj instanceof C58F) {
                C57E c57e = ((C58F) obj).A01;
                if (c57e.A01.A02.isEmpty()) {
                    str6 = "TRUE";
                }
                str5 = c57e.A00;
            }
            if (str5.isEmpty()) {
                str7 = "TRUE";
            }
        }
        L9J l9j2 = c56t.A04;
        l9j2.A08(LGM.A00(AbstractC1081856a.A00(AbstractC1081856a.A02(abstractC1518778s.A04))), enumC1082056c.name(), l9j2.A03("resolver_name", LGN.A00(num), "caller_name", str3, "provider_url", abstractC1518778s.A00.toString(), "provider_version", str2, "instance_key", str, "waterfall_id", str4, "is_uid_empty", str6, "is_token_empty", str7));
    }

    public ArrayList A05(Context context, String str, String str2, List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Integer num;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (AbstractC1518778s abstractC1518778s : this.A05.A00((C56Y) it.next())) {
                String string = Integer.toString(this.A01.incrementAndGet());
                EnumC1082056c enumC1082056c = EnumC1082056c.A03;
                Integer num2 = C0RG.A00;
                String strA01 = A01(context, enumC1082056c, num2, string, str, abstractC1518778s, this);
                if (strA01 != null) {
                    L9J l9j = this.A04;
                    String strA02 = A02(abstractC1518778s);
                    String strA00 = LGN.A00(num2);
                    Uri uri = abstractC1518778s.A00;
                    l9j.A07(strA02, "ALL_ACCOUNTS", l9j.A03("resolver_name", strA00, "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "caller_package_name", context.getPackageName(), "instance_key", string, "waterfall_id", str));
                    try {
                        ContentProviderClient contentProviderClientA00 = A00(context, enumC1082056c, num2, strA01, str2, string, str, abstractC1518778s, this);
                        if (contentProviderClientA00 != null) {
                            try {
                                this.A03.CVf();
                                ArrayList arrayListA03 = this.A02.A03(contentProviderClientA00, str, string, abstractC1518778s, enumC1082056c);
                                A04(num2, string, strA01, str2, str, arrayListA03, abstractC1518778s, enumC1082056c, this);
                                arrayListA0t.addAll(arrayListA03);
                            } catch (Throwable th) {
                                try {
                                    contentProviderClientA00.release();
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                }
                                throw th;
                            }
                        }
                        if (contentProviderClientA00 != null) {
                            contentProviderClientA00.release();
                        }
                    } catch (OK8 e) {
                        e = e;
                        num = C0RG.A1O;
                        l9j.A06(num, strA02, "ALL_ACCOUNTS", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                    } catch (RemoteException e2) {
                        e = e2;
                        num = C0RG.A1G;
                        l9j.A06(num, strA02, "ALL_ACCOUNTS", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                    } catch (JSONException e3) {
                        e = e3;
                        num = C0RG.A0C;
                        l9j.A06(num, strA02, "ALL_ACCOUNTS", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                    } catch (Exception e4) {
                        e = e4;
                        num = C0RG.A05;
                        l9j.A06(num, strA02, "ALL_ACCOUNTS", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                    }
                }
            }
        }
        return arrayListA0t;
    }

    public ArrayList A06(Context context, String str, String str2, List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Integer num;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            C24750yX.A0G(obj, 0);
            List list2 = AbstractC1082856m.A04;
            ArrayList<AbstractC1518778s> arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                AbstractC1518778s.A00(obj, arrayListA0t2, it);
            }
            for (AbstractC1518778s abstractC1518778s : arrayListA0t2) {
                String string = Integer.toString(this.A01.incrementAndGet());
                EnumC1082056c enumC1082056c = EnumC1082056c.A05;
                Integer num2 = C0RG.A00;
                String strA01 = A01(context, enumC1082056c, num2, string, str, abstractC1518778s, this);
                if (strA01 != null) {
                    L9J l9j = this.A04;
                    String strA02 = A02(abstractC1518778s);
                    String strA00 = LGN.A00(num2);
                    Uri uri = abstractC1518778s.A00;
                    l9j.A07(strA02, "SAVED_ACCOUNTS", l9j.A03("resolver_name", strA00, "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "caller_package_name", context.getPackageName(), "instance_key", string, "waterfall_id", str));
                    try {
                        ContentProviderClient contentProviderClientA00 = A00(context, enumC1082056c, num2, strA01, str2, string, str, abstractC1518778s, this);
                        if (contentProviderClientA00 != null) {
                            try {
                                this.A03.CVf();
                                ArrayList arrayListA03 = this.A02.A03(contentProviderClientA00, str, string, abstractC1518778s, enumC1082056c);
                                A04(num2, string, strA01, str2, str, arrayListA03, abstractC1518778s, enumC1082056c, this);
                                arrayListA0t.addAll(arrayListA03);
                            } catch (Throwable th) {
                                try {
                                    contentProviderClientA00.release();
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                }
                                throw th;
                            }
                        }
                        if (contentProviderClientA00 != null) {
                            contentProviderClientA00.release();
                        }
                    } catch (RemoteException e) {
                        e = e;
                        num = C0RG.A1G;
                        l9j.A06(num, strA02, "SAVED_ACCOUNTS", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                    } catch (JSONException e2) {
                        e = e2;
                        num = C0RG.A0C;
                        l9j.A06(num, strA02, "SAVED_ACCOUNTS", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                    } catch (Exception e3) {
                        e = e3;
                        num = C0RG.A05;
                        l9j.A06(num, strA02, "SAVED_ACCOUNTS", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                    }
                }
            }
        }
        return arrayListA0t;
    }

    public List A07(Context context, String str, String str2, EnumC1081956b enumC1081956b, C56Y c56y) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = AbstractC47634Mld.A00;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1518778s.A00(c56y, arrayListA0t2, it);
        }
        Iterator it2 = arrayListA0t2.iterator();
        while (it2.hasNext()) {
            A03(context, str, str2, arrayListA0t, (AbstractC1518778s) it2.next(), enumC1081956b, EnumC1082056c.A02);
        }
        return Collections.unmodifiableList(arrayListA0t);
    }

    public List A08(Context context, String str, String str2, EnumC1081956b enumC1081956b, C56Y c56y) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = AbstractC47634Mld.A01;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1518778s.A00(c56y, arrayListA0t2, it);
        }
        Iterator it2 = arrayListA0t2.iterator();
        while (it2.hasNext()) {
            A03(context, str, str2, arrayListA0t, (AbstractC1518778s) it2.next(), enumC1081956b, EnumC1082056c.A03);
        }
        return Collections.unmodifiableList(arrayListA0t);
    }

    public List A09(Context context, String str, String str2, EnumC1081956b enumC1081956b, C56Y c56y) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = AbstractC47634Mld.A02;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1518778s.A00(c56y, arrayListA0t2, it);
        }
        Iterator it2 = arrayListA0t2.iterator();
        while (it2.hasNext()) {
            A03(context, str, str2, arrayListA0t, (AbstractC1518778s) it2.next(), enumC1081956b, EnumC1082056c.A04);
        }
        return Collections.unmodifiableList(arrayListA0t);
    }

    public List A0A(Context context, String str, String str2, EnumC1081956b enumC1081956b, C56Y c56y) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = AbstractC47634Mld.A03;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1518778s.A00(c56y, arrayListA0t2, it);
        }
        Iterator it2 = arrayListA0t2.iterator();
        while (it2.hasNext()) {
            A03(context, str, str2, arrayListA0t, (AbstractC1518778s) it2.next(), enumC1081956b, EnumC1082056c.A05);
        }
        return Collections.unmodifiableList(arrayListA0t);
    }

    public List A0B(Context context, String str, String str2, C56Y c56y) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Integer num;
        List listSingletonList = Collections.singletonList(c56y);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashSet hashSetA0y = C18N.A0y(listSingletonList);
        List list = AbstractC1082856m.A03;
        ArrayList<AbstractC1518778s> arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (hashSetA0y.contains(((AbstractC1518778s) obj).A04)) {
                arrayListA0t2.add(obj);
            }
        }
        for (AbstractC1518778s abstractC1518778s : arrayListA0t2) {
            String string = Integer.toString(this.A01.incrementAndGet());
            EnumC1082056c enumC1082056c = EnumC1082056c.A02;
            Integer num2 = C0RG.A00;
            String strA01 = A01(context, enumC1082056c, num2, string, str, abstractC1518778s, this);
            if (strA01 != null) {
                L9J l9j = this.A04;
                String strA02 = A02(abstractC1518778s);
                String strA00 = LGN.A00(num2);
                Uri uri = abstractC1518778s.A00;
                l9j.A07(strA02, "ACTIVE_ACCOUNT", l9j.A03("resolver_name", strA00, "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "caller_package_name", context.getPackageName(), "instance_key", string, "waterfall_id", str));
                try {
                    ContentProviderClient contentProviderClientA00 = A00(context, enumC1082056c, num2, strA01, str2, string, str, abstractC1518778s, this);
                    if (contentProviderClientA00 != null) {
                        try {
                            this.A03.CVf();
                            ArrayList arrayListA02 = this.A02.A02(contentProviderClientA00, str, string, abstractC1518778s, enumC1082056c);
                            A04(num2, string, strA01, str2, str, arrayListA02, abstractC1518778s, enumC1082056c, this);
                            arrayListA0t.addAll(arrayListA02);
                            contentProviderClientA00.release();
                        } catch (Throwable th) {
                            try {
                                contentProviderClientA00.release();
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            }
                            throw th;
                        }
                    } else {
                        continue;
                    }
                } catch (OK8 e) {
                    e = e;
                    num = C0RG.A1O;
                    l9j.A06(num, strA02, "ACTIVE_ACCOUNT", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                } catch (RemoteException e2) {
                    e = e2;
                    num = C0RG.A1G;
                    l9j.A06(num, strA02, "ACTIVE_ACCOUNT", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                } catch (Exception e3) {
                    e = e3;
                    num = C0RG.A05;
                    l9j.A06(num, strA02, "ACTIVE_ACCOUNT", l9j.A03("resolver_name", strA00, "failure_reason", e.getMessage(), "caller_name", str2, "provider_url", uri.toString(), "provider_version", strA01, "instance_key", string, "waterfall_id", str));
                }
            }
        }
        return Collections.unmodifiableList(arrayListA0t);
    }
}
