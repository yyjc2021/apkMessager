package p000X;

/* renamed from: X.O0y, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49846O0y implements InterfaceC44354KvH {

    /* renamed from: $t */
    public final int f2972$t;
    public final Object A00;
    public final Object A01;

    public C49846O0y(Object obj, Object obj2, int i) {
        this.f2972$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC44354KvH
    public void C38(C58462jc c58462jc) {
        int i = this.f2972$t;
        OU9 ou9 = (OU9) this.A01;
        if (3 - i == 0 && ou9 == null) {
            return;
        }
        ou9.C38(c58462jc);
    }
}
