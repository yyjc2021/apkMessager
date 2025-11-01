package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2Yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C53062Yh {
    public final C53072Yi A00;
    public final C53082Yj A01;
    public final ImmutableList A02;
    public final String A03;

    public C53062Yh(ImmutableList immutableList, String str) {
        C24750yX.A0G(immutableList, 2);
        this.A02 = immutableList;
        str = Platform.stringIsNullOrEmpty(str) ? null : str;
        this.A03 = str;
        this.A00 = str == null ? null : new C53072Yi(str);
        this.A01 = new C53082Yj(immutableList);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C53062Yh c53062Yh = (C53062Yh) obj;
                if (!C24750yX.areEqual(this.A03, c53062Yh.A03) || !C24750yX.areEqual(this.A02, c53062Yh.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A00(this.A03, this.A02);
    }

    public String toString() {
        String str = this.A03;
        return str == null ? StrictModeDI.empty : str;
    }
}
