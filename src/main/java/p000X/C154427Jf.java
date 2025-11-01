package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.7Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154427Jf extends C0JW implements InterfaceC161617hP {
    public Integer A00 = null;

    public C154427Jf() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C154427Jf) && C24750yX.areEqual(this.A00, ((C154427Jf) obj).A00));
    }

    public int hashCode() {
        Integer num = this.A00;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }
}
