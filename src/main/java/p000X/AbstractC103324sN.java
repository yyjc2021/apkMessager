package p000X;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.4sN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC103324sN {
    public static final int A00(EnumC101844pI enumC101844pI) {
        C24750yX.A0G(enumC101844pI, 0);
        switch (enumC101844pI) {
            case ENQUEUED:
                return 0;
            case RUNNING:
                return 1;
            case SUCCEEDED:
                return 2;
            case FAILED:
                return 3;
            case BLOCKED:
                return 4;
            case CANCELLED:
                return 5;
            default:
                throw C18N.A16();
        }
    }

    public static final int A01(Integer num) {
        int i = 0;
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        int i2 = 1;
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                i2 = 3;
                i = 2;
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        i2 = 5;
                        i = 4;
                        if (iIntValue != 4) {
                            if (Build.VERSION.SDK_INT < 30 || num != C0RG.A0j) {
                                throw C18O.A0S("Could not convert ", C5KN.A00(num), " to int");
                            }
                        }
                    }
                }
            }
            return i2;
        }
        return i;
    }

    public static final EnumC101844pI A02(int i) {
        if (i == 0) {
            return EnumC101844pI.ENQUEUED;
        }
        if (i == 1) {
            return EnumC101844pI.RUNNING;
        }
        if (i == 2) {
            return EnumC101844pI.SUCCEEDED;
        }
        if (i == 3) {
            return EnumC101844pI.FAILED;
        }
        if (i == 4) {
            return EnumC101844pI.BLOCKED;
        }
        if (i == 5) {
            return EnumC101844pI.CANCELLED;
        }
        throw AbstractC10760Rg.A05("Could not convert ", " to State", i);
    }

    public static final C101794pD A03(byte[] bArr) throws IOException {
        C24750yX.A0G(bArr, 0);
        if (bArr.length == 0) {
            return new C101794pD(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i = objectInputStream.readInt();
                int[] iArr = new int[i];
                for (int i2 = 0; i2 < i; i2++) {
                    iArr[i2] = objectInputStream.readInt();
                }
                int i3 = objectInputStream.readInt();
                int[] iArr2 = new int[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    iArr2[i4] = objectInputStream.readInt();
                }
                C101794pD c101794pD = new C101794pD(Ma5.A00(iArr2, iArr));
                objectInputStream.close();
                byteArrayInputStream.close();
                return c101794pD;
            } finally {
            }
        } finally {
        }
    }

    public static final Integer A04(int i) {
        if (i == 0) {
            return C0RG.A00;
        }
        if (i == 1) {
            return C0RG.A01;
        }
        throw AbstractC10760Rg.A05("Could not convert ", " to BackoffPolicy", i);
    }

    public static final Integer A05(int i) {
        if (i == 0) {
            return C0RG.A00;
        }
        if (i == 1) {
            return C0RG.A01;
        }
        if (i == 2) {
            return C0RG.A0C;
        }
        if (i == 3) {
            return C0RG.A0N;
        }
        if (i == 4) {
            return C0RG.A0Y;
        }
        if (Build.VERSION.SDK_INT < 30 || i != 5) {
            throw AbstractC10760Rg.A05("Could not convert ", " to NetworkType", i);
        }
        return C0RG.A0j;
    }

    public static final Integer A06(int i) {
        if (i == 0) {
            return C0RG.A00;
        }
        if (i == 1) {
            return C0RG.A01;
        }
        throw AbstractC10760Rg.A05("Could not convert ", " to OutOfQuotaPolicy", i);
    }

    public static final LinkedHashSet A07(byte[] bArr) throws IOException {
        C24750yX.A0G(bArr, 0);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i = objectInputStream.readInt();
                    for (int i2 = 0; i2 < i; i2++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z = objectInputStream.readBoolean();
                        C24750yX.A0C(uri);
                        linkedHashSet.add(new C7ZX(z, uri));
                    }
                    objectInputStream.close();
                } finally {
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            byteArrayInputStream.close();
            return linkedHashSet;
        } finally {
        }
    }

    public static final byte[] A08(C101794pD c101794pD) throws IOException {
        C24750yX.A0G(c101794pD, 0);
        NetworkRequest networkRequest = (NetworkRequest) c101794pD.A00;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] iArrA01 = AbstractC48680NHf.A01(networkRequest);
                int[] iArrA00 = AbstractC48680NHf.A00(networkRequest);
                objectOutputStream.writeInt(iArrA01.length);
                for (int i : iArrA01) {
                    objectOutputStream.writeInt(i);
                }
                objectOutputStream.writeInt(iArrA00.length);
                for (int i2 : iArrA00) {
                    objectOutputStream.writeInt(i2);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C24750yX.A0C(byteArray);
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final byte[] A09(Set set) {
        C24750yX.A0G(set, 0);
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C7ZX c7zx = (C7ZX) it.next();
                    objectOutputStream.writeUTF(c7zx.A00.toString());
                    objectOutputStream.writeBoolean(c7zx.A01);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C24750yX.A0C(byteArray);
                return byteArray;
            } finally {
            }
        } finally {
        }
    }
}
