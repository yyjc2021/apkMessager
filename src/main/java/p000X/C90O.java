package p000X;

import com.facebook.messaging.msys.contacts.plugins.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.90O */
/* loaded from: classes5.dex */
public final class C90O implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f610$t;
    public final Object A00;

    @NeverInline
    public C90O(Object obj, int i) {
        this.f610$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        switch (this.f610$t) {
            case 0:
                if (user != null) {
                    C1732787c c1732787c = (C1732787c) this.A00;
                    if (user.A0D()) {
                        C8AU c8au = (C8AU) AbstractC29061Hl.A06(c1732787c.A01, 67360);
                        C113065Rv c113065Rv = (C113065Rv) C273418w.A0D(c1732787c.A02);
                        String str = user.A17;
                        C24750yX.A0C(str);
                        c113065Rv.A02(str);
                        Long lA0g = AbstractC18180ln.A0g(str);
                        if (lA0g != null) {
                            long jLongValue = lA0g.longValue();
                            Long l = c8au.A00;
                            if (l == null || jLongValue != l.longValue()) {
                                C8AU.A00(c8au);
                            }
                            if (!c8au.A01) {
                                AbstractC202289ih.A00(C273418w.A03(c8au.A02), "thread_opened", "not_applicable", "not_applicable", jLongValue);
                                c8au.A00 = lA0g;
                                c8au.A01 = true;
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation = (ThreadViewOtherUserLoaderImplementation) this.A00;
                if (threadViewOtherUserLoaderImplementation.A09.get()) {
                    if (user == null) {
                        ((C475527g) C273418w.A0D(threadViewOtherUserLoaderImplementation.A03)).A09(Long.valueOf(threadViewOtherUserLoaderImplementation.A06.A02), null);
                        break;
                    } else {
                        threadViewOtherUserLoaderImplementation.A07.A03(user, "otherUser");
                        break;
                    }
                }
                break;
            default:
                ((C03G) this.A00).element = user;
                break;
        }
    }
}
