package p000X;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class RJt implements Serializable {
    public static final RJt A00 = new RJt(new int[0]);
    public final int[] array;
    public final int end;

    public RJt(int[] array) {
        int length = array.length;
        this.array = array;
        this.end = length;
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object instanceof RJt) {
                RJt rJt = (RJt) object;
                if (this.end == rJt.end) {
                    int i = 0;
                    while (true) {
                        int i2 = this.end;
                        if (i >= i2) {
                            break;
                        }
                        Preconditions.checkElementIndex(i, i2);
                        int i3 = this.array[i];
                        Preconditions.checkElementIndex(i, rJt.end);
                        if (i3 != rJt.array[i]) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.end; i2++) {
            i = (i * 31) + this.array[i2];
        }
        return i;
    }

    public Object readResolve() {
        return this.end == 0 ? A00 : this;
    }

    public String toString() {
        int i = this.end;
        int i2 = 0;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(i * 5);
        sbA0l.append('[');
        int[] iArr = this.array;
        while (true) {
            sbA0l.append(iArr[i2]);
            i2++;
            if (i2 >= i) {
                return C18P.A0p(sbA0l);
            }
            AnonymousClass001.A1G(sbA0l);
        }
    }

    public Object writeReplace() {
        int i = this.end;
        int[] iArr = this.array;
        return i < iArr.length ? new RJt(Arrays.copyOfRange(iArr, 0, i)) : this;
    }
}
