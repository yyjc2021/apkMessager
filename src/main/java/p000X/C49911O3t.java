package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.O3t, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49911O3t implements InterfaceC163317kF {
    public InterfaceC163317kF A00;

    @Override // p000X.InterfaceC163317kF
    public final /* bridge */ /* synthetic */ Object DNX() {
        Context context = ((C49910O3s) this.A00).A00.A00;
        if (context == null) {
            throw AnonymousClass001.A0R(C18M.A00(18));
        }
        C47868Mpd c47868Mpd = new C47868Mpd();
        c47868Mpd.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c47868Mpd;
    }
}
