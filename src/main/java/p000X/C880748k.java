package p000X;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;

/* renamed from: X.48k */
/* loaded from: classes3.dex */
public final class C880748k extends AbstractC64242vb implements HOt, C4H3 {
    public final C0M4 A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public volatile boolean A03;
    public volatile boolean A04;

    /* JADX WARN: Illegal instructions before constructor call */
    public C880748k(FbUserSession fbUserSession) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        InterfaceC75613dL interfaceC75613dL = (InterfaceC75613dL) C272118f.A01(65820);
        C99104k4 c99104k4 = (C99104k4) C272118f.A01(81957);
        ImmutableList immutableListM411of = ImmutableList.m411of(C272118f.A01(32942));
        AbstractC272018e.A05(98314);
        super(contextA00, interfaceC75613dL, c99104k4, immutableListM411of, "threads_db2");
        this.A00 = new C271818c(32950);
        this.A02 = new C271818c(101382);
        this.A01 = fbUserSession;
        ((C29561Jx) C272118f.A01(67657)).A00(this);
    }

    @Override // p000X.C62982t8
    public void A04(SQLiteException sQLiteException) {
        super.A04(sQLiteException);
        if (this.A03) {
            return;
        }
        this.A03 = true;
        this.A00.get();
    }

    @Override // p000X.AbstractC64242vb, p000X.C62982t8, p000X.C4F0
    public void AFI() {
        super.ANY();
        if (this.A04) {
            return;
        }
        this.A04 = true;
        this.A00.get();
        AbstractC059703u.A00(new Exception("supplier-clearAllData"));
    }

    @Override // p000X.C4H3
    public void AG0() {
        this.A02.get();
        AFI();
    }

    @Override // p000X.AbstractC64242vb, p000X.C62982t8, p000X.C4F0
    /* renamed from: AVx */
    public synchronized SQLiteDatabase get() {
        return super.get();
    }
}
