package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8Al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174008Al implements InterfaceC30531Og {
    public final Context A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final EnumC28021Bz A03;

    public C174008Al(Context context, ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        C18P.A1I(context, threadKey);
        this.A00 = context;
        this.A02 = threadKey;
        this.A03 = enumC28021Bz;
        this.A01 = C273318u.A00(66216);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            throw C18P.A0c(str);
        }
        ((C5Rw) C273318u.A05(this.A00, 99300)).A02(this.A02).A03(new C8s4(this, 5));
    }
}
