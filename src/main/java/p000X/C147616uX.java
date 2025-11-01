package p000X;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.6uX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147616uX implements InterfaceC146526si {
    public final C147596uV A00;

    public C147616uX(C147596uV c147596uV) {
        C24750yX.A0G(c147596uV, 1);
        this.A00 = c147596uV;
    }

    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C147596uV c147596uV = this.A00;
        ((C48Q) c147596uV).A01 = new C34691Gdj(settableFutureA0f, 2);
        Integer num = C0RG.A01;
        C155757Pa c155757Pa = new C155757Pa();
        c155757Pa.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c147596uV.DCN(c155757Pa);
        return settableFutureA0f;
    }
}
