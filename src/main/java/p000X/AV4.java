package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AV4 implements Runnable {
    public static final String __redex_internal_original_name = "AccountLinkTaskManager$linkAccount$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C193839Db A01;
    public final /* synthetic */ G35 A02;
    public final /* synthetic */ C200479eX A03;
    public final /* synthetic */ String A04;

    public AV4(FbUserSession fbUserSession, C193839Db c193839Db, G35 g35, C200479eX c200479eX, String str) {
        this.A03 = c200479eX;
        this.A04 = str;
        this.A00 = fbUserSession;
        this.A01 = c193839Db;
        this.A02 = g35;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C200479eX c200479eX = this.A03;
        ((C5LB) C273418w.A0D(c200479eX.A04)).A08(new C30616EWi(c200479eX, this.A02, 1), this.A04, new HGI(0, this.A00, this.A01, c200479eX));
    }
}
