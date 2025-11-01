package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import java.util.Arrays;

/* loaded from: classes8.dex */
public abstract class HTY extends TreeJNI {
    public static final Object A01 = AnonymousClass001.A0S();
    public final Object[] A00;

    public HTY(int i, int[] iArr) {
        super(i, iArr);
        int[] iArr2 = this.mSetFields;
        this.A00 = iArr2 != null ? new Object[iArr2.length + 2] : null;
    }

    public final int A0D(int i) {
        if (this.A00 != null) {
            if (i == -2073950043) {
                return r1.length - 1;
            }
            if (i == 2924562) {
                return r1.length - 2;
            }
        }
        int[] iArr = this.mSetFields;
        if (iArr == null) {
            return -1;
        }
        return Arrays.binarySearch(iArr, i);
    }

    @Override // com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public String getTypeName() {
        int iA0D;
        Object[] objArr = this.A00;
        if (objArr != null && (iA0D = A0D(-2073950043)) >= 0) {
            Object typeName = objArr[iA0D];
            if (typeName == null) {
                typeName = super.getTypeName();
                objArr[iA0D] = typeName;
            }
            if (typeName == A01) {
                return null;
            }
            return (String) typeName;
        }
        return super.getTypeName();
    }
}
