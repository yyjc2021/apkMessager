package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.TvW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59685TvW implements Runnable {
    public static final String __redex_internal_original_name = "DatabaseConnectionStore$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C58565TSt A01;
    public final /* synthetic */ SAj A02;

    public RunnableC59685TvW(FbUserSession fbUserSession, C58565TSt c58565TSt, SAj sAj) {
        this.A01 = c58565TSt;
        this.A02 = sAj;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() throws CloneNotSupportedException {
        C58565TSt c58565TSt = this.A01;
        C58891TeW c58891TeW = c58565TSt.A06;
        SAj sAj = this.A02;
        c58891TeW.CXB(sAj);
        C58565TSt.A02(this.A00, c58565TSt, sAj);
    }
}
