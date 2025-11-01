package p000X;

import com.facebook.contacts.graphql.Contact;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8ND */
/* loaded from: classes5.dex */
public final class C8ND {
    public final InterfaceC50553OYf A00;

    public C8ND() {
        C5v8 c5v8 = (C5v8) C272118f.A01(67672);
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(600L, TimeUnit.SECONDS);
        c31701Wa.A03(c5v8.A00(60, 100));
        this.A00 = c31701Wa.A02();
    }

    @NeverInline
    public void A00(Contact contact) {
        C4GG it = C8N3.A00(contact).iterator();
        while (it.hasNext()) {
            this.A00.Cju(it.next(), contact);
        }
    }

    @NeverInline
    public void A01(Iterable iterable) {
        ConcurrentMapC31751Wg concurrentMapC31751Wg = ((C63272te) this.A00).localCache;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            concurrentMapC31751Wg.remove(it.next());
        }
    }
}
