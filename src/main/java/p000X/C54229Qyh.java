package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Qyh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54229Qyh implements InterfaceC161707hY {

    /* renamed from: $t */
    public final int f3156$t;

    public C54229Qyh(int i) {
        this.f3156$t = i;
    }

    @Override // p000X.InterfaceC161707hY
    public final void BUk(Object obj) {
        switch (this.f3156$t) {
            case 0:
                C132586Ll c132586Ll = C132586Ll.$redex_init_class;
                ((InterfaceC56027RuY) obj).CPK();
                break;
            case 1:
                C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
                ((InterfaceC56027RuY) obj).CYl();
                break;
            case 2:
                C132586Ll c132586Ll3 = C132586Ll.$redex_init_class;
                C160177f3 c160177f3 = new C160177f3("Player release timed out.");
                c160177f3.timeoutOperation = 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((InterfaceC56027RuY) obj).CKv(Ot0.A02(c160177f3, 1003));
                break;
            case 3:
                ((InterfaceC56027RuY) obj).CUp();
                break;
        }
    }

    public C54229Qyh(int i, int i2, int i3) {
        this.f3156$t = 1;
    }

    public C54229Qyh(boolean z, int i) {
        this.f3156$t = 3;
    }

    public C54229Qyh() {
        this.f3156$t = 0;
    }
}
