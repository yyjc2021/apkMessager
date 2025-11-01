package org.microg.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.common.dextricks.Constants;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.microg.safeparcel.SafeParcelable;
import p000X.AbstractC22359AkK;
import p000X.AnonymousClass001;
import p000X.LB4;
import p000X.LB9;

/* loaded from: classes9.dex */
public abstract class AutoSafeParcelable implements SafeParcelable {
    public static int A00(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(65535);
        return parcel.dataPosition();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01f5 A[Catch: Exception -> 0x0232, TryCatch #0 {Exception -> 0x0232, blocks: (B:123:0x002c, B:125:0x0034, B:127:0x0040, B:128:0x0056, B:129:0x0059, B:130:0x005e, B:132:0x0066, B:201:0x020c, B:203:0x0221, B:133:0x006f, B:135:0x0077, B:136:0x0080, B:138:0x0088, B:139:0x0096, B:141:0x009e, B:142:0x00ac, B:144:0x00b4, B:151:0x00e7, B:145:0x00bf, B:147:0x00c7, B:148:0x00d5, B:150:0x00dd, B:152:0x00ec, B:154:0x00f4, B:155:0x00fd, B:197:0x01f5, B:156:0x0109, B:158:0x0111, B:159:0x011a, B:161:0x0122, B:162:0x012b, B:164:0x0134, B:166:0x013f, B:168:0x0143, B:170:0x0164, B:169:0x0147, B:171:0x0167, B:173:0x016f, B:174:0x0178, B:176:0x017e, B:178:0x0186, B:180:0x018c, B:182:0x0195, B:183:0x019d, B:185:0x01a3, B:187:0x01ab, B:188:0x01af, B:189:0x01cd, B:191:0x01d5, B:192:0x01dd, B:194:0x01e5, B:195:0x01ed, B:198:0x01fd, B:200:0x0205, B:204:0x0226, B:206:0x0231, B:205:0x022c), top: B:213:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0221 A[Catch: Exception -> 0x0232, TryCatch #0 {Exception -> 0x0232, blocks: (B:123:0x002c, B:125:0x0034, B:127:0x0040, B:128:0x0056, B:129:0x0059, B:130:0x005e, B:132:0x0066, B:201:0x020c, B:203:0x0221, B:133:0x006f, B:135:0x0077, B:136:0x0080, B:138:0x0088, B:139:0x0096, B:141:0x009e, B:142:0x00ac, B:144:0x00b4, B:151:0x00e7, B:145:0x00bf, B:147:0x00c7, B:148:0x00d5, B:150:0x00dd, B:152:0x00ec, B:154:0x00f4, B:155:0x00fd, B:197:0x01f5, B:156:0x0109, B:158:0x0111, B:159:0x011a, B:161:0x0122, B:162:0x012b, B:164:0x0134, B:166:0x013f, B:168:0x0143, B:170:0x0164, B:169:0x0147, B:171:0x0167, B:173:0x016f, B:174:0x0178, B:176:0x017e, B:178:0x0186, B:180:0x018c, B:182:0x0195, B:183:0x019d, B:185:0x01a3, B:187:0x01ab, B:188:0x01af, B:189:0x01cd, B:191:0x01d5, B:192:0x01dd, B:194:0x01e5, B:195:0x01ed, B:198:0x01fd, B:200:0x0205, B:204:0x0226, B:206:0x0231, B:205:0x022c), top: B:213:0x002c }] */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeToParcel(Parcel parcel, int i) throws SecurityException {
        IllegalStateException illegalStateException;
        int iA00;
        IBinder iBinderAsBinder;
        int iIntValue;
        parcel.writeInt(-45243);
        parcel.writeInt(65535);
        int iDataPosition = parcel.dataPosition();
        for (Class<?> superclass = getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (field.isAnnotationPresent(SafeParcelable.Field.class)) {
                    try {
                        SafeParcelable.Field field2 = (SafeParcelable.Field) field.getAnnotation(SafeParcelable.Field.class);
                        if (field2 != null) {
                            int iValue = field2.value();
                            SafeParcelable.Field field3 = (SafeParcelable.Field) field.getAnnotation(SafeParcelable.Field.class);
                            if (field3 != null) {
                                boolean zMayNull = field3.mayNull();
                                boolean zIsAccessible = field.isAccessible();
                                field.setAccessible(true);
                                switch (LB4.A00(field).intValue()) {
                                    case 0:
                                        Parcelable parcelable = (Parcelable) field.get(this);
                                        if (parcelable != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcelable.writeToParcel(parcel, i);
                                            int iDataPosition2 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition2 - iA00);
                                            parcel.setDataPosition(iDataPosition2);
                                            break;
                                        }
                                        if (zMayNull) {
                                            parcel.writeInt(iValue);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        iBinderAsBinder = (IBinder) field.get(this);
                                        if (iBinderAsBinder != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeStrongBinder(iBinderAsBinder);
                                            int iDataPosition22 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition22 - iA00);
                                            parcel.setDataPosition(iDataPosition22);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 2:
                                        List<String> list = (List) field.get(this);
                                        if (list != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeStringList(list);
                                            int iDataPosition222 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition222 - iA00);
                                            parcel.setDataPosition(iDataPosition222);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 3:
                                        Class clsA00 = LB9.A00(field);
                                        if (clsA00 == null || !Parcelable.class.isAssignableFrom(clsA00) || LB9.A02(field)) {
                                            List list2 = (List) field.get(this);
                                            if (list2 != null) {
                                                iA00 = A00(parcel, iValue);
                                                parcel.writeList(list2);
                                                int iDataPosition2222 = parcel.dataPosition();
                                                parcel.setDataPosition(iA00 - 4);
                                                parcel.writeInt(iDataPosition2222 - iA00);
                                                parcel.setDataPosition(iDataPosition2222);
                                                break;
                                            }
                                            if (zMayNull) {
                                            }
                                        } else {
                                            List list3 = (List) field.get(this);
                                            if (list3 != null) {
                                                iA00 = A00(parcel, iValue);
                                                Iterator itA12 = AbstractC22359AkK.A12(parcel, list3);
                                                while (itA12.hasNext()) {
                                                    Parcelable parcelable2 = (Parcelable) itA12.next();
                                                    if (parcelable2 == null) {
                                                        parcel.writeInt(0);
                                                    } else {
                                                        int iDataPosition3 = parcel.dataPosition();
                                                        parcel.writeInt(1);
                                                        int iDataPosition4 = parcel.dataPosition();
                                                        parcelable2.writeToParcel(parcel, i);
                                                        int iDataPosition5 = parcel.dataPosition();
                                                        parcel.setDataPosition(iDataPosition3);
                                                        parcel.writeInt(iDataPosition5 - iDataPosition4);
                                                        parcel.setDataPosition(iDataPosition5);
                                                    }
                                                }
                                                int iDataPosition22222 = parcel.dataPosition();
                                                parcel.setDataPosition(iA00 - 4);
                                                parcel.writeInt(iDataPosition22222 - iA00);
                                                parcel.setDataPosition(iDataPosition22222);
                                            }
                                            if (zMayNull) {
                                            }
                                        }
                                        break;
                                    case 4:
                                        Bundle bundle = (Bundle) field.get(this);
                                        if (bundle != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeBundle(bundle);
                                            int iDataPosition222222 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition222222 - iA00);
                                            parcel.setDataPosition(iDataPosition222222);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 5:
                                        Parcelable[] parcelableArr = (Parcelable[]) field.get(this);
                                        if (parcelableArr != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeInt(parcelableArr.length);
                                            for (Parcelable parcelable3 : parcelableArr) {
                                                if (parcelable3 == null) {
                                                    parcel.writeInt(0);
                                                } else {
                                                    int iDataPosition6 = parcel.dataPosition();
                                                    parcel.writeInt(1);
                                                    int iDataPosition7 = parcel.dataPosition();
                                                    parcelable3.writeToParcel(parcel, i);
                                                    int iDataPosition8 = parcel.dataPosition();
                                                    parcel.setDataPosition(iDataPosition6);
                                                    parcel.writeInt(iDataPosition8 - iDataPosition7);
                                                    parcel.setDataPosition(iDataPosition8);
                                                }
                                            }
                                            int iDataPosition2222222 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition2222222 - iA00);
                                            parcel.setDataPosition(iDataPosition2222222);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 6:
                                        String[] strArr = (String[]) field.get(this);
                                        if (strArr != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeStringArray(strArr);
                                            int iDataPosition22222222 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition22222222 - iA00);
                                            parcel.setDataPosition(iDataPosition22222222);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 7:
                                        byte[] bArr = (byte[]) field.get(this);
                                        if (bArr != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeByteArray(bArr);
                                            int iDataPosition222222222 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition222222222 - iA00);
                                            parcel.setDataPosition(iDataPosition222222222);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 8:
                                        iBinderAsBinder = ((IInterface) field.get(this)).asBinder();
                                        if (iBinderAsBinder != null) {
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 9:
                                        int[] iArr = (int[]) field.get(this);
                                        if (iArr != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeIntArray(iArr);
                                            int iDataPosition2222222222 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition2222222222 - iA00);
                                            parcel.setDataPosition(iDataPosition2222222222);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 10:
                                        Integer num = (Integer) field.get(this);
                                        if (num != null) {
                                            parcel.writeInt(iValue | Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                                            iIntValue = num.intValue();
                                            parcel.writeInt(iIntValue);
                                            break;
                                        }
                                        break;
                                    case 11:
                                        Long l = (Long) field.get(this);
                                        if (l != null) {
                                            parcel.writeInt(iValue | Constants.LOAD_RESULT_WITH_VDEX_ODEX);
                                            parcel.writeLong(l.longValue());
                                            break;
                                        }
                                        break;
                                    case 12:
                                        Boolean bool = (Boolean) field.get(this);
                                        if (bool != null) {
                                            parcel.writeInt(iValue | Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                                            iIntValue = bool.booleanValue();
                                            parcel.writeInt(iIntValue);
                                            break;
                                        }
                                        break;
                                    case 13:
                                        Float f = (Float) field.get(this);
                                        if (f != null) {
                                            parcel.writeInt(iValue | Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                                            parcel.writeFloat(f.floatValue());
                                            break;
                                        }
                                        break;
                                    case 14:
                                        Double d = (Double) field.get(this);
                                        if (d != null) {
                                            parcel.writeInt(iValue | Constants.LOAD_RESULT_WITH_VDEX_ODEX);
                                            parcel.writeDouble(d.doubleValue());
                                            break;
                                        }
                                        break;
                                    case 15:
                                        String str = (String) field.get(this);
                                        if (str != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeString(str);
                                            int iDataPosition22222222222 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition22222222222 - iA00);
                                            parcel.setDataPosition(iDataPosition22222222222);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                    case 16:
                                        Map map = (Map) field.get(this);
                                        if (map != null) {
                                            iA00 = A00(parcel, iValue);
                                            parcel.writeMap(map);
                                            int iDataPosition222222222222 = parcel.dataPosition();
                                            parcel.setDataPosition(iA00 - 4);
                                            parcel.writeInt(iDataPosition222222222222 - iA00);
                                            parcel.setDataPosition(iDataPosition222222222222);
                                            break;
                                        }
                                        if (zMayNull) {
                                        }
                                        break;
                                }
                                field.setAccessible(zIsAccessible);
                            } else {
                                illegalStateException = new IllegalStateException();
                            }
                        } else {
                            illegalStateException = new IllegalStateException();
                        }
                        throw illegalStateException;
                    } catch (Exception e) {
                        Log.w("SafeParcel", AnonymousClass001.A0Z(e, "Error writing field: ", AnonymousClass001.A0k()));
                    }
                }
            }
        }
        int iDataPosition9 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition - 4);
        parcel.writeInt(iDataPosition9 - iDataPosition);
        parcel.setDataPosition(iDataPosition9);
    }
}
