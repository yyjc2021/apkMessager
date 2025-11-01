package p000X;

import com.facebook.msys.mca.MailboxFeature;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPR extends AbstractC878046y {
    public static final C33963Fyw A00(Object obj) {
        AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
        C33963Fyw c33963Fyw = new C33963Fyw();
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(anonymousClass473A0V, 16585);
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        c33963Fyw.A00 = new C25731CAv((C4GJ) c29931LmA0L.get());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c33963Fyw;
    }
}
