package p000X;

import android.os.Build;
import java.util.Map;

/* renamed from: X.MYn */
/* loaded from: classes9.dex */
public final class C46968MYn {
    public Integer A00;
    public Integer A01;

    /* JADX WARN: Code restructure failed: missing block: B:134:0x00a8, code lost:
    
        if (r2 != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0016, code lost:
    
        if (r5 != null) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MI3 A00(Map map) {
        MI3 mi3;
        int i;
        String strA00;
        Integer num = this.A00;
        Integer num2 = C0RG.A00;
        if (num == num2 || num == C0RG.A01) {
            MI3 mi32 = (MI3) map.get("android.permission.ACCESS_COARSE_LOCATION");
            Object obj = map.get("android.permission.ACCESS_FINE_LOCATION");
            if (this.A00 != C0RG.A01 || Build.VERSION.SDK_INT < 29 || (mi3 = (MI3) map.get(AbstractC93724aA.A00(123))) == MI3.A04) {
                Integer num3 = this.A01;
                if (num3 == num2) {
                    MI3 mi33 = MI3.A04;
                    if (mi32 == mi33 && obj == mi33) {
                        return mi33;
                    }
                    if (obj != MI3.A03 || mi32 != mi33) {
                        mi3 = MI3.A06;
                        if (obj != mi3) {
                            if (mi32 == mi3) {
                                return mi3;
                            }
                        }
                        return mi3;
                    }
                    return MI3.A03;
                }
                if (num3 != C0RG.A1O) {
                    if (mi32 != null) {
                        return mi32;
                    }
                    return MI3.A03;
                }
                MI3 mi34 = MI3.A04;
                if (mi32 == mi34 && obj == mi34) {
                    return mi34;
                }
                if (obj == MI3.A03 && mi32 == mi34) {
                    return MI3.A05;
                }
                mi3 = MI3.A06;
                if (obj != mi3) {
                }
                return mi3;
            }
        } else {
            if (num == C0RG.A0N) {
                strA00 = "android.permission.CAMERA";
            } else {
                Integer num4 = C0RG.A1G;
                if (num == num4) {
                    i = 6;
                } else {
                    if (num == C0RG.A0Y) {
                        Object obj2 = map.get("android.permission.READ_CONTACTS");
                        MI3 mi35 = MI3.A06;
                        if (obj2 == mi35 || map.get("android.permission.WRITE_CONTACTS") == mi35) {
                            return mi35;
                        }
                        Object obj3 = map.get("android.permission.READ_CONTACTS");
                        mi3 = MI3.A04;
                        boolean zA1W = C18O.A1W(obj3, mi3);
                        boolean z = map.get("android.permission.WRITE_CONTACTS") == mi3;
                        if (this.A01 == num4) {
                            if (zA1W) {
                            }
                        } else if (zA1W) {
                            return mi3;
                        }
                        return MI3.A03;
                    }
                    if (num != C0RG.A0j) {
                        return MI3.A07;
                    }
                    i = 17;
                }
                strA00 = AnonymousClass000.A00(i);
            }
            mi3 = (MI3) map.get(strA00);
        }
    }

    public final String[] A01() {
        String[] strArr;
        char c;
        String strA00;
        int i;
        String strA002;
        char c2;
        int i2;
        String[] strArr2;
        String[] strArr3;
        switch (this.A00.intValue()) {
            case 0:
                int iIntValue = this.A01.intValue();
                strA002 = "android.permission.ACCESS_COARSE_LOCATION";
                c2 = 0;
                i2 = 1;
                if (iIntValue == 0 || iIntValue != 1) {
                    strArr2 = new String[2];
                    strArr2[0] = "android.permission.ACCESS_FINE_LOCATION";
                    strArr2[i2] = strA002;
                    return strArr2;
                }
                strArr3 = new String[i2];
                strArr3[c2] = strA002;
                return strArr3;
            case 1:
                int iIntValue2 = this.A01.intValue();
                strA002 = AbstractC93724aA.A00(123);
                i2 = 2;
                c2 = 1;
                if (iIntValue2 != 0 && iIntValue2 == 1) {
                    if (Build.VERSION.SDK_INT < 29) {
                        return new String[]{"android.permission.ACCESS_COARSE_LOCATION"};
                    }
                    strArr3 = new String[2];
                    strArr3[0] = "android.permission.ACCESS_COARSE_LOCATION";
                    strArr3[c2] = strA002;
                    return strArr3;
                }
                if (Build.VERSION.SDK_INT < 29) {
                    return new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
                }
                strArr2 = new String[3];
                strArr2[0] = "android.permission.ACCESS_FINE_LOCATION";
                strArr2[1] = "android.permission.ACCESS_COARSE_LOCATION";
                strArr2[i2] = strA002;
                return strArr2;
            case 2:
            case 6:
            case 7:
            default:
                return new String[0];
            case 3:
                strArr = new String[1];
                c = 0;
                strA00 = "android.permission.CAMERA";
                strArr[c] = strA00;
                return strArr;
            case 4:
                strA002 = "android.permission.READ_CONTACTS";
                c2 = 0;
                i2 = 1;
                if (this.A01 == C0RG.A1G) {
                    return new String[]{"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS"};
                }
                strArr3 = new String[i2];
                strArr3[c2] = strA002;
                return strArr3;
            case 5:
                strArr = new String[1];
                c = 0;
                i = 17;
                strA00 = AnonymousClass000.A00(i);
                strArr[c] = strA00;
                return strArr;
            case 8:
                strArr = new String[1];
                c = 0;
                i = 6;
                strA00 = AnonymousClass000.A00(i);
                strArr[c] = strA00;
                return strArr;
        }
    }
}
