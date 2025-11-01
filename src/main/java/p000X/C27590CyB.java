package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: X.CyB */
/* loaded from: classes6.dex */
public final class C27590CyB {
    public final SharedPreferences A00;
    public final C273418w A01;
    public final Context A02;

    public C27590CyB() {
        String strA00;
        String str;
        Context contextA0D = C18N.A0D();
        this.A02 = contextA0D;
        String packageName = ((C26827CkC) C271918d.A00(82470).get()).A00.getPackageName();
        C24750yX.A0C(packageName);
        for (Integer num : C0RG.A00(4)) {
            switch (num.intValue()) {
                case 1:
                    strA00 = "com.facebook.orca.debug";
                    break;
                case 2:
                    strA00 = "com.facebook.katana";
                    break;
                case 3:
                    strA00 = AnonymousClass000.A00(28);
                    break;
                default:
                    strA00 = "com.facebook.orca";
                    break;
            }
            if (strA00.equals(packageName)) {
                int iIntValue = num.intValue();
                if (iIntValue == 0 || iIntValue == 1) {
                    str = "autobackupprefs";
                } else {
                    if (iIntValue != 3 && iIntValue != 2) {
                        throw C18N.A16();
                    }
                    str = "fbautobackupprefs";
                }
                SharedPreferences sharedPreferences = contextA0D.getSharedPreferences(str, 0);
                C24750yX.A0C(sharedPreferences);
                this.A00 = sharedPreferences;
                this.A01 = AbstractC93734aB.A0d();
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final String A00(String str) {
        String str2;
        boolean z;
        String strA0w = null;
        C24750yX.A0G(str, 0);
        synchronized (this) {
            str2 = null;
            String string = this.A00.getString(AbstractC10760Rg.A0b("encrypted_backups_recovery_code", str, '_'), null);
            if (string != null) {
                List listA0M = AbstractC18130li.A0M(string, new char[]{':'}, 0);
                if (listA0M.size() == 3) {
                    strA0w = C18N.A0w(listA0M, 1);
                    Long.parseLong(C18N.A0w(listA0M, 2));
                    z = true;
                    C24750yX.A0G(strA0w, 1);
                } else {
                    z = false;
                }
                if (z) {
                    str2 = strA0w;
                }
            }
        }
        return str2;
    }

    public final void A01(String str) {
        C24750yX.A0G(str, 0);
        synchronized (this) {
            this.A00.edit().remove(AbstractC10760Rg.A0b("encrypted_backups_recovery_code", str, '_')).apply();
        }
    }
}
