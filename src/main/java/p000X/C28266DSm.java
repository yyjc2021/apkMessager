package p000X;

import com.facebook.msys.mca.MailboxCallback;
import java.util.Map;
import java.util.Set;

/* renamed from: X.DSm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28266DSm implements InterfaceC76223ei {
    public final /* synthetic */ CBO A00;
    public final /* synthetic */ MailboxCallback A01;
    public final /* synthetic */ String A02;

    public C28266DSm(CBO cbo, MailboxCallback mailboxCallback, String str) {
        this.A00 = cbo;
        this.A02 = str;
        this.A01 = mailboxCallback;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) throws NumberFormatException {
        if (set.contains("get_messenger_shopping_cart_status")) {
            this.A00.A00(this.A01, Long.parseLong(this.A02));
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
