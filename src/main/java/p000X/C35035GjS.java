package p000X;

/* renamed from: X.GjS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35035GjS implements E7N {

    /* renamed from: $t */
    public final int f1844$t;
    public final Object A00;

    public C35035GjS(C30604EVu c30604EVu, int i) {
        this.f1844$t = i;
        this.A00 = c30604EVu;
    }

    @Override // p000X.E7N
    public final void C61() {
        String str;
        boolean z;
        int i = this.f1844$t;
        C30604EVu c30604EVu = (C30604EVu) this.A00;
        switch (i) {
            case 0:
                str = c30604EVu.mTag;
                z = false;
                break;
            case 1:
            case 2:
            default:
                str = c30604EVu.mTag;
                z = true;
                break;
            case 3:
                if (C30604EVu.A0M(c30604EVu)) {
                    return;
                }
                c30604EVu.mFragmentManager.A0v();
                return;
        }
        C30604EVu.A0H(c30604EVu, str, z);
    }
}
