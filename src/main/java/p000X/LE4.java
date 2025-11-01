package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class LE4 implements InterfaceC44388Kvr {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ EnumC39955Ixc A01;

    public LE4(Context context, EnumC39955Ixc enumC39955Ixc) {
        this.A00 = context;
        this.A01 = enumC39955Ixc;
    }

    @Override // p000X.InterfaceC44388Kvr
    public final boolean BWL() {
        Context context = this.A00;
        int iOrdinal = this.A01.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return JGK.A00(context);
        }
        throw C18N.A16();
    }
}
