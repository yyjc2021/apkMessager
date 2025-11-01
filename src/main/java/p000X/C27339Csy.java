package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Csy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27339Csy {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C5WG A04;
    public final ExecutorService A05;
    public final C0K4 A06;

    public C27339Csy(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = fbUserSession;
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 65700);
        this.A05 = (ExecutorService) C272118f.A01(16437);
        this.A02 = C273518x.A00(32785);
        this.A01 = C273318u.A01(context, 100885);
        this.A04 = (C5WG) C272118f.A01(83085);
        this.A06 = C22387Akn.A00(C0RG.A0C, this, 29);
    }
}
