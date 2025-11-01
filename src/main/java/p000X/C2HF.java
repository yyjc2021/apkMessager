package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.2HF, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2HF {
    public static int A00(Parcel parcel) {
        int i = parcel.readInt();
        int iA01 = A01(parcel, i);
        char c = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c != '\u4f45') {
            throw new C3bK(parcel, "Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))));
        }
        int i2 = iA01 + iDataPosition;
        if (i2 < iDataPosition || i2 > parcel.dataSize()) {
            throw new C3bK(parcel, AbstractC10760Rg.A0C(iDataPosition, i2, "Size read is invalid start=", " end="));
        }
        return i2;
    }

    public static int A01(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    @NeverInline
    public static Bundle A02(Parcel parcel, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iA01);
        return bundle;
    }

    public static IBinder A03(Parcel parcel, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iA01);
        return strongBinder;
    }

    @NeverInline
    public static Parcelable A04(Parcel parcel, Parcelable.Creator creator, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iA01);
        return parcelable;
    }

    public static String A05(Parcel parcel, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iA01);
        return string;
    }

    public static ArrayList A06(Parcel parcel, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iA01);
        return arrayListCreateStringArrayList;
    }

    public static ArrayList A07(Parcel parcel, Parcelable.Creator creator, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iA01);
        return arrayListCreateTypedArrayList;
    }

    public static void A08(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new C3bK(parcel, AbstractC10760Rg.A0V("Overread allowed size end=", i));
        }
    }

    @NeverInline
    public static void A09(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + A01(parcel, i));
    }

    public static void A0A(Parcel parcel, int i) {
        A0D(parcel, i, 4);
    }

    public static void A0B(Parcel parcel, int i) {
        A0D(parcel, i, 8);
    }

    public static void A0C(Parcel parcel, int i, int i2) {
        if (i == i2) {
            return;
        }
        String hexString = Integer.toHexString(i);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(98));
        sbA0k.append(i2);
        sbA0k.append(" got ");
        sbA0k.append(i);
        sbA0k.append(" (0x");
        sbA0k.append(hexString);
        throw new C3bK(parcel, AnonymousClass001.A0e(")", sbA0k));
    }

    public static void A0D(Parcel parcel, int i, int i2) {
        int iA01 = A01(parcel, i);
        if (iA01 == i2) {
            return;
        }
        String hexString = Integer.toHexString(iA01);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(98));
        sbA0k.append(i2);
        sbA0k.append(" got ");
        sbA0k.append(iA01);
        sbA0k.append(" (0x");
        sbA0k.append(hexString);
        throw new C3bK(parcel, AnonymousClass001.A0e(")", sbA0k));
    }

    @NeverInline
    public static boolean A0E(Parcel parcel, int i) {
        A0D(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static byte[] A0F(Parcel parcel, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iA01);
        return bArrCreateByteArray;
    }

    public static Object[] A0G(Parcel parcel, Parcelable.Creator creator, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iA01);
        return objArrCreateTypedArray;
    }

    public static String[] A0H(Parcel parcel, int i) {
        int iA01 = A01(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA01 == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iA01);
        return strArrCreateStringArray;
    }
}
