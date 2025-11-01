package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* renamed from: X.KGl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42667KGl implements InterfaceC09600Lq {
    public final FbUserSession A00;
    public final /* synthetic */ K7Q A01;

    public C42667KGl(FbUserSession fbUserSession, K7Q k7q) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = k7q;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new IntentFilter(AbstractC93724aA.A00(63)));
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        K7Q k7q = this.A01;
        K7Q.A00(k7q);
        ((C52R) C273418w.A0D(k7q.A03)).A0G(new RE8(k7q, 2));
    }
}
