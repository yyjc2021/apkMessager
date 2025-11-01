package p000X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: X.1es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34881es {
    public final Context A00;
    public final Map A01;

    public C34881es(Context context, Map map) {
        this.A00 = context;
        this.A01 = map;
    }

    public final LinkedHashSet A00(String str, String str2) {
        ArrayList<C03R> arrayListA1R;
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        EnumC34861eq[] enumC34861eqArr = (EnumC34861eq[]) this.A01.get(C3E9.A00(str2));
        if (enumC34861eqArr != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (EnumC34861eq enumC34861eq : enumC34861eqArr) {
                String str3 = enumC34861eq.appId;
                String packageName = this.A00.getPackageName();
                C24750yX.A0C(packageName);
                boolean z = false;
                if (!C24750yX.areEqual(str3, packageName)) {
                    EnumC34861eq enumC34861eq2 = EnumC34861eq.A02;
                    if ((!packageName.equals(enumC34861eq2.appId) || !C24750yX.areEqual(str3, EnumC34861eq.A03.appId)) && (!packageName.equals(EnumC34861eq.A03.appId) || !C24750yX.areEqual(str3, enumC34861eq2.appId))) {
                        z = true;
                    }
                }
                if (z) {
                    arrayListA0t.add(enumC34861eq);
                }
            }
            arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                String str4 = ((EnumC34861eq) it.next()).appId;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("content://");
                sbA0k.append(str4);
                sbA0k.append(".ShareKey/");
                sbA0k.append(str2);
                sbA0k.append('/');
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(AnonymousClass001.A0e(str, sbA0k));
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    throw AnonymousClass001.A0O();
                }
                arrayListA1R.add(C18N.A17(str4, uriA04));
            }
        } else {
            arrayListA1R = null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (arrayListA1R != null) {
            for (C03R c03r : arrayListA1R) {
                String str5 = (String) c03r.first;
                String str6 = null;
                try {
                    Cursor cursorA01 = C09J.A01(this.A00.getContentResolver(), (Uri) c03r.second, null, null, null, null, -1354073294);
                    String string = (cursorA01 == null || cursorA01.moveToFirst() != zA0Q) ? null : cursorA01.getString(0);
                    if (cursorA01 != null) {
                        cursorA01.close();
                    }
                    str6 = string;
                } catch (SecurityException unused2) {
                }
                if (str6 != null) {
                    linkedHashSet.add(new BT1(str6, str5, 9));
                }
            }
        }
        return linkedHashSet;
    }
}
