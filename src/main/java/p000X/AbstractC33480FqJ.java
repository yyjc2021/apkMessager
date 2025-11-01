package p000X;

import android.content.Context;
import android.os.Binder;
import org.json.JSONException;

/* renamed from: X.FqJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33480FqJ {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C32724Fa9 A00(Context context, String str) throws JSONException {
        Integer num;
        String str2;
        C18O.A1K(str, 0, context);
        Integer numA00 = C0RG.A0a;
        String string = null;
        try {
            string = C18N.A18(str).getString("action");
            numA00 = AbstractC30387EKu.A00(string);
        } catch (JSONException unused) {
        }
        C24750yX.A0G(numA00, 2);
        C32724Fa9 c32724Fa9 = new C32724Fa9();
        c32724Fa9.A03 = false;
        c32724Fa9.A00 = numA00;
        c32724Fa9.A01 = string;
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            switch (nameForUid.hashCode()) {
                case -1547699361:
                    if (nameForUid.equals("com.whatsapp")) {
                        num = C0RG.A0j;
                        nameForUid = EKv.A00(num);
                        break;
                    }
                    C18960nH.A0F("BinderServiceHelper", AbstractC10760Rg.A0Z("Unmapped package name: ", nameForUid));
                    break;
                case -662003450:
                    if (nameForUid.equals("com.instagram.android")) {
                        num = C0RG.A01;
                        nameForUid = EKv.A00(num);
                        break;
                    }
                    C18960nH.A0F("BinderServiceHelper", AbstractC10760Rg.A0Z("Unmapped package name: ", nameForUid));
                    break;
                case 419128298:
                    str2 = "com.facebook.wakizashi";
                    if (nameForUid.equals(str2)) {
                        num = C0RG.A00;
                        nameForUid = EKv.A00(num);
                        break;
                    }
                    C18960nH.A0F("BinderServiceHelper", AbstractC10760Rg.A0Z("Unmapped package name: ", nameForUid));
                    break;
                case 714499313:
                    str2 = "com.facebook.katana";
                    if (nameForUid.equals(str2)) {
                    }
                    C18960nH.A0F("BinderServiceHelper", AbstractC10760Rg.A0Z("Unmapped package name: ", nameForUid));
                    break;
                case 908140028:
                    if (nameForUid.equals("com.facebook.orca")) {
                        num = C0RG.A0C;
                        nameForUid = EKv.A00(num);
                        break;
                    }
                    C18960nH.A0F("BinderServiceHelper", AbstractC10760Rg.A0Z("Unmapped package name: ", nameForUid));
                    break;
                case 960643064:
                    if (nameForUid.equals("com.facebook.stella")) {
                        num = C0RG.A0N;
                        nameForUid = EKv.A00(num);
                        break;
                    }
                    C18960nH.A0F("BinderServiceHelper", AbstractC10760Rg.A0Z("Unmapped package name: ", nameForUid));
                    break;
                case 1328373580:
                    if (nameForUid.equals(AnonymousClass000.A00(19))) {
                        num = C0RG.A0Y;
                        nameForUid = EKv.A00(num);
                        break;
                    }
                    C18960nH.A0F("BinderServiceHelper", AbstractC10760Rg.A0Z("Unmapped package name: ", nameForUid));
                    break;
                default:
                    C18960nH.A0F("BinderServiceHelper", AbstractC10760Rg.A0Z("Unmapped package name: ", nameForUid));
                    break;
            }
        }
        c32724Fa9.A02 = nameForUid;
        return c32724Fa9;
    }
}
