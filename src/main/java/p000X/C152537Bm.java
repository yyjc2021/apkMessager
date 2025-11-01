package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.7Bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C152537Bm {
    public final ImmutableList A00;

    public C152537Bm(List list) {
        this.A00 = C18N.A0d(list);
    }

    public static final String[] A00(List list) {
        String[] strArr = new String[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            strArr[i] = ((InterfaceC22328Ajp) list.get(i)).Az3().A1f;
        }
        return strArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return Arrays.equals(A00(this.A00), A00(((C152537Bm) obj).A00));
    }

    public int hashCode() {
        return Arrays.hashCode(A00(this.A00));
    }
}
