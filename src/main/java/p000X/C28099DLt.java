package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.DLt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28099DLt implements InterfaceC163647kn {
    public final ImmutableList A00;
    public final String A01;
    public final boolean A02;

    public C28099DLt(ImmutableList immutableList, String str, boolean z) {
        this.A00 = immutableList;
        this.A02 = z;
        this.A01 = str;
        C5Rl.A00(this);
    }

    @Override // p000X.InterfaceC163647kn
    public String Ans() {
        return "";
    }

    @Override // p000X.InterfaceC163647kn
    public String BFa() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C28099DLt) {
                C28099DLt c28099DLt = (C28099DLt) obj;
                if (C24750yX.areEqual(this.A00, c28099DLt.A00)) {
                    "".equals("");
                    if (this.A02 != c28099DLt.A02 || !C24750yX.areEqual(this.A01, c28099DLt.A01)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02(C18N.A07("", C2N6.A03(this.A00) * 31), this.A02));
    }
}
