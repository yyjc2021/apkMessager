package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public final class U15 extends C0RQ implements Function0 {
    public final /* synthetic */ String $anchorOtid;
    public final /* synthetic */ InterfaceC30074E7l $callback;
    public final /* synthetic */ int $count;
    public final /* synthetic */ boolean $shouldLoadNewer;
    public final /* synthetic */ boolean $shouldLoadOlder;
    public final /* synthetic */ C58396TCx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U15(C58396TCx c58396TCx, InterfaceC30074E7l interfaceC30074E7l, String str, int i, boolean z, boolean z2) {
        super(0);
        this.this$0 = c58396TCx;
        this.$anchorOtid = str;
        this.$shouldLoadOlder = z;
        this.$shouldLoadNewer = z2;
        this.$count = i;
        this.$callback = interfaceC30074E7l;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C56581SIv c56581SIv = (C56581SIv) C273418w.A0D(this.this$0.A02);
        List listA07 = C24750yX.A07(this.this$0.A03);
        List listA072 = C24750yX.A07(this.$anchorOtid);
        boolean z = this.$shouldLoadOlder;
        boolean z2 = this.$shouldLoadNewer;
        int i = this.$count;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c56581SIv);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImpl, interfaceExecutorC879147rA0I, new C59049ThO(c56581SIv, mailboxFutureImpl, listA07, listA072, i, z, z2));
        mailboxFutureImpl.addResultCallback(new C22463Am3(this.$callback, this.this$0, 53));
        return C0Es.A00;
    }
}
