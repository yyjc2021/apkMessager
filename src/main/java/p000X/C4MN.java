package p000X;

import android.content.Context;

/* renamed from: X.4MN */
/* loaded from: classes3.dex */
public final class C4MN implements InterfaceC90384Js {

    /* renamed from: $t */
    public final int f349$t;
    public final Object A00;

    public C4MN(Context context, int i) {
        this.f349$t = i;
        if (i != 0) {
            this.A00 = context;
        } else {
            this.A00 = context;
        }
    }

    @Override // p000X.InterfaceC90384Js
    public final Object get() {
        switch (this.f349$t) {
            case 2:
                return ((Context) this.A00).getFilesDir();
            case 3:
                return Boolean.valueOf(C18N.A1X((InterfaceC90164Io) this.A00, 36311560486325674L));
            case 4:
                C50642Kz c50642Kz = (C50642Kz) ((C0M4) this.A00).get();
                return Boolean.valueOf(c50642Kz.A00 == 1 ? false : c50642Kz.A01);
            default:
                return ((Context) this.A00).getCacheDir();
        }
    }

    public C4MN(Object obj, int i) {
        this.f349$t = i;
        this.A00 = obj;
    }
}
