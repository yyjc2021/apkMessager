package p000X;

import android.content.pm.PackageManager;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public final class NKE {
    public static final NKE A00 = new NKE();

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        if ((p000X.AbstractC93734aB.A01(r2, r5) - p000X.AbstractC93734aB.A01(r2, r4)) >= 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        return p000X.C46111Lqa.A00(p000X.EnumC46654MKg.OEM_FALLBACK_UNSUPPORTED_OEM_STORE_VERSION, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[Catch: NumberFormatException -> 0x0093, NameNotFoundException -> 0x0099, TryCatch #2 {NameNotFoundException -> 0x0099, NumberFormatException -> 0x0093, blocks: (B:4:0x0003, B:7:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x0025, B:14:0x0029, B:16:0x002f, B:18:0x0035, B:19:0x0039, B:21:0x0047, B:22:0x004b, B:24:0x0051, B:26:0x0057, B:27:0x005b, B:31:0x0072, B:33:0x007c, B:35:0x0088, B:37:0x008b, B:34:0x0085, B:28:0x006a, B:29:0x006d), top: B:45:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[Catch: NumberFormatException -> 0x0093, NameNotFoundException -> 0x0099, TryCatch #2 {NameNotFoundException -> 0x0099, NumberFormatException -> 0x0093, blocks: (B:4:0x0003, B:7:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x0025, B:14:0x0029, B:16:0x002f, B:18:0x0035, B:19:0x0039, B:21:0x0047, B:22:0x004b, B:24:0x0051, B:26:0x0057, B:27:0x005b, B:31:0x0072, B:33:0x007c, B:35:0x0088, B:37:0x008b, B:34:0x0085, B:28:0x006a, B:29:0x006d), top: B:45:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[Catch: NumberFormatException -> 0x0093, NameNotFoundException -> 0x0099, TryCatch #2 {NameNotFoundException -> 0x0099, NumberFormatException -> 0x0093, blocks: (B:4:0x0003, B:7:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x0025, B:14:0x0029, B:16:0x002f, B:18:0x0035, B:19:0x0039, B:21:0x0047, B:22:0x004b, B:24:0x0051, B:26:0x0057, B:27:0x005b, B:31:0x0072, B:33:0x007c, B:35:0x0088, B:37:0x008b, B:34:0x0085, B:28:0x006a, B:29:0x006d), top: B:45:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096 A[EDGE_INSN: B:54:0x0096->B:40:0x0096 BREAK  A[LOOP:2: B:30:0x0070->B:34:0x0085], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C46111Lqa A00(PackageManager packageManager, String str, String str2) {
        EnumC46654MKg enumC46654MKg;
        boolean z;
        List listA0t;
        List listA0x;
        List listA0t2;
        int iMin;
        int i;
        if (packageManager != null) {
            try {
                String str3 = packageManager.getPackageInfo(str, 0).versionName;
                if (str3 == null) {
                    str3 = "";
                }
                if (str3.length() != 0 && str2.length() != 0) {
                    List listA0x2 = AbstractC93744aC.A0x(str3, "\\.", 0);
                    if (listA0x2.isEmpty()) {
                        listA0t = C17700kr.A00;
                        String[] strArrA1b = C18N.A1b(listA0t, 0);
                        listA0x = AbstractC93744aC.A0x(str2, "\\.", 0);
                        if (listA0x.isEmpty()) {
                        }
                    } else {
                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x2);
                        while (listIteratorA0z.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z) != 0) {
                                listA0t = C18P.A0t(listA0x2, listIteratorA0z);
                                break;
                            }
                        }
                        listA0t = C17700kr.A00;
                        String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                        listA0x = AbstractC93744aC.A0x(str2, "\\.", 0);
                        if (listA0x.isEmpty()) {
                            ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x);
                            while (listIteratorA0z2.hasPrevious()) {
                                if (C18P.A09(listIteratorA0z2) != 0) {
                                    listA0t2 = C18P.A0t(listA0x, listIteratorA0z2);
                                    break;
                                }
                            }
                            listA0t2 = C17700kr.A00;
                            String[] strArrA1b3 = C18N.A1b(listA0t2, 0);
                            iMin = (int) Math.min(strArrA1b2.length, strArrA1b3.length);
                            i = 0;
                            while (true) {
                                if (i >= iMin) {
                                    break;
                                }
                                if (!C24750yX.areEqual(strArrA1b2[i], strArrA1b3[i])) {
                                    break;
                                }
                                i++;
                            }
                        } else {
                            listA0t2 = C17700kr.A00;
                            String[] strArrA1b32 = C18N.A1b(listA0t2, 0);
                            iMin = (int) Math.min(strArrA1b2.length, strArrA1b32.length);
                            i = 0;
                            while (true) {
                                if (i >= iMin) {
                                }
                                i++;
                            }
                        }
                    }
                }
                enumC46654MKg = null;
                z = false;
            } catch (PackageManager.NameNotFoundException unused) {
                enumC46654MKg = EnumC46654MKg.OEM_FALLBACK_OEM_STORE_NOT_FOUND;
                z = true;
                return C46111Lqa.A00(enumC46654MKg, z);
            } catch (NumberFormatException unused2) {
                enumC46654MKg = EnumC46654MKg.OEM_FALLBACK_UNSUPPORTED_OEM_STORE_VERSION;
                z = true;
                return C46111Lqa.A00(enumC46654MKg, z);
            }
        } else {
            enumC46654MKg = null;
            z = false;
        }
        return C46111Lqa.A00(enumC46654MKg, z);
    }
}
