package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.O3v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49913O3v implements InterfaceC163317kF {
    public InterfaceC163317kF A00;
    public InterfaceC163317kF A01;
    public InterfaceC163317kF A02;

    @Override // p000X.InterfaceC163317kF
    public final /* bridge */ /* synthetic */ Object DNX() {
        Object objDNX = this.A00.DNX();
        MTB mtb = (MTB) this.A01.DNX();
        Context context = ((C49910O3s) this.A02).A00.A00;
        if (context == null) {
            throw AnonymousClass001.A0R(C18M.A00(18));
        }
        C49908O3q c49908O3q = new C49908O3q();
        c49908O3q.A01 = AnonymousClass001.A09();
        c49908O3q.A03 = (C48126MuE) objDNX;
        c49908O3q.A02 = mtb;
        c49908O3q.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49908O3q;
    }
}
