package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.CrM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27248CrM {
    public final C273418w A00;
    public final CB5 A01;
    public final FbUserSession A02;

    @NeverInline
    public C27248CrM(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 16585);
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        this.A01 = new CB5(AbstractC22356AkH.A0Z(c273418wA02));
        this.A00 = AbstractC22354AkF.A0A();
    }
}
