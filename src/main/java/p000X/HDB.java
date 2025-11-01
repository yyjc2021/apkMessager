package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HDB implements Runnable {
    public static final String __redex_internal_original_name = "ThreadTitleView$init$listener$1$1";
    public final /* synthetic */ FFS A00;
    public final /* synthetic */ C56K A01;

    public HDB(FFS ffs, C56K c56k) {
        this.A00 = ffs;
        this.A01 = c56k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FFS ffs = this.A00;
        FbUserSession fbUserSession = ffs.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C56K c56k = this.A01;
        if (ffs.A08 != c56k) {
            C35261ff c35261ff = ffs.A01;
            C24750yX.A0F(c35261ff);
            c35261ff.A01(AbstractC165597oP.A00(459));
            ffs.A08 = c56k;
            if (ffs.A00 != null) {
                FFS.A01(fbUserSession, ffs);
            }
        }
    }
}
