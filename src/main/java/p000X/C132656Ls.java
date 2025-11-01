package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.6Ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132656Ls {
    public static final C132656Ls A01 = new C132656Ls(ImmutableList.m410of());
    public final ImmutableList A00;

    public C132656Ls(List list) {
        this.A00 = ImmutableList.copyOf((Collection) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A00(int i) {
        int i2 = 0;
        while (true) {
            ImmutableList immutableList = this.A00;
            if (i2 >= immutableList.size()) {
                return false;
            }
            C6P0 c6p0 = (C6P0) immutableList.get(i2);
            boolean[] zArr = c6p0.A02;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (c6p0.A01.A02 == i) {
                    return true;
                }
            }
            i2++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((C132656Ls) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
