package p000X;

import java.util.RandomAccess;

/* renamed from: X.0U2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0U2 extends AbstractC19080nT implements RandomAccess {

    /* renamed from: $t */
    public final int f2$t;
    public final Object A00;

    public C0U2(Object obj, int i) {
        this.f2$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        switch (this.f2$t) {
            case 0:
                return ((byte[]) this.A00).length;
            case 1:
                return ((int[]) this.A00).length;
            default:
                return ((float[]) this.A00).length;
        }
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        switch (this.f2$t) {
            case 0:
                if (obj instanceof Byte) {
                    byte bByteValue = ((Number) obj).byteValue();
                    byte[] bArr = (byte[]) this.A00;
                    C24750yX.A0G(bArr, 0);
                    int length = bArr.length;
                    int i = 0;
                    while (i < length) {
                        if (bByteValue == bArr[i]) {
                            return i >= 0;
                        }
                        i++;
                    }
                    return false;
                }
                return false;
            case 1:
                if (obj instanceof Integer) {
                    return AbstractC061004r.A0J((int[]) this.A00, AnonymousClass001.A01(obj));
                }
                return false;
            default:
                if (obj instanceof Float) {
                    float fFloatValue = ((Number) obj).floatValue();
                    for (float f : (float[]) this.A00) {
                        if (Float.floatToIntBits(f) == Float.floatToIntBits(fFloatValue)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
        }
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        switch (this.f2$t) {
            case 0:
                return Byte.valueOf(((byte[]) this.A00)[i]);
            case 1:
                return Integer.valueOf(((int[]) this.A00)[i]);
            default:
                return Float.valueOf(((float[]) this.A00)[i]);
        }
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        switch (this.f2$t) {
            case 0:
                if (obj instanceof Byte) {
                    byte bByteValue = ((Number) obj).byteValue();
                    byte[] bArr = (byte[]) this.A00;
                    int length = bArr.length;
                    for (int i = 0; i < length; i++) {
                        if (bByteValue == bArr[i]) {
                            return i;
                        }
                    }
                }
                return -1;
            case 1:
                if (obj instanceof Integer) {
                    int iA01 = AnonymousClass001.A01(obj);
                    int[] iArr = (int[]) this.A00;
                    int length2 = iArr.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (iA01 == iArr[i2]) {
                            return i2;
                        }
                    }
                }
                return -1;
            default:
                if (obj instanceof Float) {
                    float fFloatValue = ((Number) obj).floatValue();
                    float[] fArr = (float[]) this.A00;
                    int length3 = fArr.length;
                    for (int i3 = 0; i3 < length3; i3++) {
                        if (Float.floatToIntBits(fArr[i3]) == Float.floatToIntBits(fFloatValue)) {
                            return i3;
                        }
                    }
                }
                return -1;
        }
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean isEmpty() {
        switch (this.f2$t) {
            case 0:
                return ((byte[]) this.A00).length == 0;
            case 1:
                return ((int[]) this.A00).length == 0;
            default:
                return ((float[]) this.A00).length == 0;
        }
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        int i;
        int i2;
        switch (this.f2$t) {
            case 0:
                if (obj instanceof Byte) {
                    byte bByteValue = ((Number) obj).byteValue();
                    byte[] bArr = (byte[]) this.A00;
                    int length = bArr.length - 1;
                    if (length >= 0) {
                        do {
                            i = length - 1;
                            if (bByteValue == bArr[length]) {
                                return length;
                            }
                            length = i;
                        } while (i >= 0);
                    }
                }
                return -1;
            case 1:
                if (obj instanceof Integer) {
                    int iA01 = AnonymousClass001.A01(obj);
                    int[] iArr = (int[]) this.A00;
                    int length2 = iArr.length - 1;
                    if (length2 >= 0) {
                        do {
                            i2 = length2 - 1;
                            if (iA01 == iArr[length2]) {
                                return length2;
                            }
                            length2 = i2;
                        } while (i2 >= 0);
                    }
                }
                return -1;
            default:
                if (obj instanceof Float) {
                    float fFloatValue = ((Number) obj).floatValue();
                    float[] fArr = (float[]) this.A00;
                    int length3 = fArr.length - 1;
                    if (length3 < 0) {
                        return -1;
                    }
                    while (true) {
                        int i3 = length3 - 1;
                        if (Float.floatToIntBits(fArr[length3]) == Float.floatToIntBits(fFloatValue)) {
                            return length3;
                        }
                        if (i3 < 0) {
                            return -1;
                        }
                        length3 = i3;
                    }
                }
                return -1;
        }
    }
}
