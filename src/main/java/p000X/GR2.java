package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.DeadObjectException;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GR2 {
    public static final C31733ErY A00() {
        C31733ErY c31733ErY = new C31733ErY();
        c31733ErY.A02 = null;
        c31733ErY.A01 = null;
        c31733ErY.A00 = null;
        c31733ErY.A04 = false;
        c31733ErY.A05 = false;
        c31733ErY.A03 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31733ErY;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e0 A[Catch: DeadObjectException | IllegalArgumentException | SecurityException -> 0x00ee, DeadObjectException | IllegalArgumentException | SecurityException -> 0x00ee, DeadObjectException | IllegalArgumentException | SecurityException -> 0x00ee, all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:22:0x0066, B:24:0x006c, B:26:0x0072, B:29:0x007c, B:32:0x0083, B:36:0x0091, B:40:0x00a3, B:42:0x00ab, B:43:0x00b3, B:45:0x00bc, B:49:0x00c6, B:52:0x00ce, B:39:0x009b, B:35:0x008d, B:53:0x00e0), top: B:84:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C31733ErY A01(Context context, String str, String str2, boolean z) {
        String str3;
        Uri uri;
        long j;
        C31733ErY c31733ErYA00;
        Cursor cursorA01;
        String string;
        switch (str2.hashCode()) {
            case -1599727917:
                str3 = "MESSENGER_ANDROID_NATIVE";
                if (str2.equals("MESSENGER_ANDROID_NATIVE")) {
                    uri = AbstractC105644xk.A03;
                    j = 256002347743983L;
                    Cursor cursor = null;
                    cursor = null;
                    cursor = null;
                    try {
                        cursorA01 = C09J.A01(context.getContentResolver(), uri, AbstractC10760Rg.A0t("UserId = ", str, " AND AppId = ", j), null, null, null, 1043716365);
                        if (cursorA01 == null) {
                            try {
                                try {
                                    if (!cursorA01.moveToFirst() || cursorA01.isAfterLast()) {
                                        c31733ErYA00 = A00();
                                        if (cursorA01 != null) {
                                        }
                                    } else {
                                        int columnIndex = cursorA01.getColumnIndex("MuteStatus");
                                        if (columnIndex < 0 || (string = cursorA01.getString(columnIndex)) == null) {
                                            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                        }
                                        int columnIndex2 = cursorA01.getColumnIndex("AppVersion");
                                        String string2 = columnIndex2 < 0 ? null : cursorA01.getString(columnIndex2);
                                        int columnIndex3 = cursorA01.getColumnIndex("DatabaseVersion");
                                        Integer numValueOf = columnIndex3 < 0 ? null : Integer.valueOf(cursorA01.getInt(columnIndex3));
                                        int columnIndex4 = cursorA01.getColumnIndex("IsAppActive");
                                        Integer numValueOf2 = columnIndex4 >= 0 ? Integer.valueOf(cursorA01.getInt(columnIndex4)) : null;
                                        boolean z2 = !string.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                                        if (numValueOf != null) {
                                            boolean z3 = numValueOf.intValue() >= 2;
                                            if (numValueOf2 != null) {
                                                boolean z4 = numValueOf2.intValue() == 1;
                                                c31733ErYA00 = new C31733ErY();
                                                c31733ErYA00.A02 = str;
                                                c31733ErYA00.A01 = string2;
                                                c31733ErYA00.A00 = numValueOf;
                                                c31733ErYA00.A04 = z2;
                                                c31733ErYA00.A05 = z3;
                                                c31733ErYA00.A03 = z4;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                        }
                                    }
                                    cursorA01.close();
                                } catch (DeadObjectException | IllegalArgumentException | SecurityException e) {
                                    e = e;
                                    cursor = cursorA01;
                                    try {
                                        C18960nH.A0Q("MessagePushDedupUtil", e, "Error in getting userinfo for mute status");
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        c31733ErYA00 = A00();
                                        if (!z) {
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if (cursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorA01;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        }
                    } catch (DeadObjectException e2) {
                        e = e2;
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                    } catch (SecurityException e4) {
                        e = e4;
                    }
                    if (!z) {
                        return c31733ErYA00;
                    }
                    Map map = AbstractC33528Fr7.A00;
                    Map map2 = (Map) map.get(str);
                    if (map2 != null) {
                        map2.put(str3, c31733ErYA00);
                        return c31733ErYA00;
                    }
                    Map mapSynchronizedMap = Collections.synchronizedMap(AnonymousClass001.A0w());
                    C24750yX.A0C(mapSynchronizedMap);
                    mapSynchronizedMap.put(str3, c31733ErYA00);
                    map.put(str, mapSynchronizedMap);
                    return c31733ErYA00;
                }
                return A00();
            case -888336056:
                str3 = "FACEBOOK_ANDROID_NATIVE_RELEASE";
                if (str2.equals("FACEBOOK_ANDROID_NATIVE_RELEASE")) {
                    uri = AbstractC105644xk.A02;
                    j = 350685531728L;
                    Cursor cursor2 = null;
                    cursor2 = null;
                    cursor2 = null;
                    cursorA01 = C09J.A01(context.getContentResolver(), uri, AbstractC10760Rg.A0t("UserId = ", str, " AND AppId = ", j), null, null, null, 1043716365);
                    if (cursorA01 == null) {
                    }
                    if (!z) {
                    }
                }
                return A00();
            case 270864764:
                str3 = "FBLITE_ANDROID_NATIVE";
                if (str2.equals("FBLITE_ANDROID_NATIVE")) {
                    uri = AbstractC105644xk.A00;
                    j = 275254692598279L;
                    Cursor cursor22 = null;
                    cursor22 = null;
                    cursor22 = null;
                    cursorA01 = C09J.A01(context.getContentResolver(), uri, AbstractC10760Rg.A0t("UserId = ", str, " AND AppId = ", j), null, null, null, 1043716365);
                    if (cursorA01 == null) {
                    }
                    if (!z) {
                    }
                }
                return A00();
            case 1823006676:
                str3 = "FACEBOOK_ANDROID_NATIVE_DEBUG";
                if (str2.equals("FACEBOOK_ANDROID_NATIVE_DEBUG")) {
                    uri = AbstractC105644xk.A01;
                    j = 350685531728L;
                    Cursor cursor222 = null;
                    cursor222 = null;
                    cursor222 = null;
                    cursorA01 = C09J.A01(context.getContentResolver(), uri, AbstractC10760Rg.A0t("UserId = ", str, " AND AppId = ", j), null, null, null, 1043716365);
                    if (cursorA01 == null) {
                    }
                    if (!z) {
                    }
                }
                return A00();
            default:
                return A00();
        }
    }

    public static final C56Y A02(String str) {
        switch (str.hashCode()) {
            case -1599727917:
                if (str.equals("MESSENGER_ANDROID_NATIVE")) {
                    return C56Y.A0A;
                }
                return null;
            case -888336056:
                if (str.equals("FACEBOOK_ANDROID_NATIVE_RELEASE")) {
                    return C56Y.A02;
                }
                return null;
            case 270864764:
                if (str.equals("FBLITE_ANDROID_NATIVE")) {
                    return C56Y.A05;
                }
                return null;
            case 1823006676:
                if (str.equals("FACEBOOK_ANDROID_NATIVE_DEBUG")) {
                    return C56Y.A03;
                }
                return null;
            default:
                return null;
        }
    }

    public static final boolean A03(Context context, String str) throws PackageManager.NameNotFoundException {
        C24750yX.A0G(str, 1);
        C56Y c56yA02 = A02(str);
        if (c56yA02 != null) {
            String str2 = c56yA02.packageName;
            C24750yX.A0G(str2, 2);
            try {
                context.getPackageManager().getPackageInfo(str2, 128);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }
}
