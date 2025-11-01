package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CGy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25856CGy extends AnonymousClass794 {
    public Context A00;
    public FbUserSession A01;
    public C4JT A02;
    public ThreadKey A03;
    public InterfaceC880948m A04;

    @Override // p000X.AnonymousClass794
    public void A0A() {
        Integer num = C0RG.A00;
        this.A04 = AbstractC22353AkE.A16(AbstractC43031uk.A02(num), new C22589Ao8(this, null, 25), AbstractC43031uk.A06(num));
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        InterfaceC880948m interfaceC880948m = this.A04;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A04 = null;
    }
}
