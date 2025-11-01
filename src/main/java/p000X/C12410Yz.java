package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Yz */
/* loaded from: classes.dex */
public final class C12410Yz extends AbstractC12480a8 {
    public C12410Yz() {
        this.A00 = C0RG.A0C;
        this.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC12480a8
    public Boolean A02(Context context) {
        return Boolean.valueOf(AbstractC061404v.A03().A04(context, null, null));
    }
}
