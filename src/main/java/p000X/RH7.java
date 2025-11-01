package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RH7 implements InterfaceC55766Rp1 {
    public final Context A00;
    public final InterfaceC55766Rp1 A01;

    public RH7(Context context) {
        RH6 rh6 = new RH6();
        this.A00 = context.getApplicationContext();
        this.A01 = rh6;
    }

    @Override // p000X.InterfaceC55766Rp1
    public /* bridge */ /* synthetic */ InterfaceC56105Rw5 AJy() {
        Context context = this.A00;
        InterfaceC56105Rw5 interfaceC56105Rw5AJy = this.A01.AJy();
        RHA rha = new RHA();
        rha.A00 = context.getApplicationContext();
        AbstractC116205dI.A01(interfaceC56105Rw5AJy);
        rha.A02 = interfaceC56105Rw5AJy;
        rha.A09 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rha;
    }
}
