package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class CH0 extends AnonymousClass794 {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public C28455Db3 A03;
    public CxA A04;
    public MailboxThreadSourceKey A05;
    public AtomicBoolean A06;
    public AtomicBoolean A07;
    public InterfaceC880948m A08;
    public InterfaceC880948m A09;

    @Override // p000X.AnonymousClass794
    public void A0A() {
        if (this.A06.getAndSet(true)) {
            return;
        }
        Integer num = C0RG.A00;
        C43081up c43081upA06 = AbstractC43031uk.A06(num);
        this.A08 = AbstractC22353AkE.A16(AbstractC43031uk.A02(num), new C22380Akg(new C28453Day(this, c43081upA06), this, (InterfaceC09350Kg) null, 31), c43081upA06);
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        InterfaceC880948m interfaceC880948m = this.A08;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A08 = null;
        this.A06.set(false);
        InterfaceC880948m interfaceC880948m2 = this.A09;
        if (interfaceC880948m2 != null) {
            interfaceC880948m2.ADv(null);
        }
        this.A09 = null;
        this.A07.set(false);
    }
}
