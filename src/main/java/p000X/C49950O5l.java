package p000X;

import com.facebook.base.activity.FbFragmentActivity;

/* renamed from: X.O5l */
/* loaded from: classes9.dex */
public final class C49950O5l implements InterfaceC50493OVg {

    /* renamed from: $t */
    public final int f3013$t;
    public final Object A00;

    public C49950O5l(Object obj, int i) {
        this.f3013$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50493OVg
    public final void Csx(int i) {
        switch (this.f3013$t) {
            case 0:
                C48674NGj.A00((C48674NGj) this.A00).A01();
                break;
            case 1:
                ((C47924MqZ) this.A00).A01.set(false);
                break;
            case 2:
                ((FbFragmentActivity) this.A00).finish();
                break;
            default:
                ((InterfaceC50495OVi) this.A00).C0y(i);
                break;
        }
    }
}
