package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.msys.mca.MailboxFeature;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lp7 */
/* loaded from: classes9.dex */
public abstract class AbstractC46058Lp7 extends AbstractC878046y {
    public static final N3J A00(Object obj) {
        AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
        N3J n3j = new N3J();
        n3j.A05 = AbstractC29061Hl.A02(anonymousClass473A0V, 16585);
        n3j.A04 = AbstractC22354AkF.A0A();
        n3j.A02 = (C22G) C272118f.A01(67682);
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        n3j.A03 = new C46256Lv8(AbstractC22356AkH.A0Z(n3j.A05));
        n3j.A01 = new MutableLiveData();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n3j;
    }
}
