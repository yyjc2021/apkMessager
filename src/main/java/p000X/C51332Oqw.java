package p000X;

import android.database.ContentObserver;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Oqw */
/* loaded from: classes10.dex */
public final class C51332Oqw extends ContentObserver {

    /* renamed from: $t */
    public final int f3096$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51332Oqw(Object obj, int i) {
        super(null);
        this.f3096$t = i;
        this.A00 = obj;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        if (this.f3096$t == 0) {
            R4I.A07((R4I) this.A00);
            return;
        }
        FbUserSession fbUserSession = C19p.A07;
        QJX qjx = (QJX) this.A00;
        AbstractC93754aD.A1E(qjx.A03);
        QJX.A00(qjx);
    }
}
