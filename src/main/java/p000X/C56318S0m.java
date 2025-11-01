package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.S0m, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56318S0m implements MailboxCallback {

    /* renamed from: $t */
    public final int f3298$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    public C56318S0m(Object obj, int i, Object obj2, int i2, int i3) {
        this.f3298$t = i3;
        this.A02 = obj2;
        this.A03 = obj;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        int i;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        if (this.f3298$t != 0) {
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            i = 0;
            objA0R = false;
            c56229RydA00 = C56229Ryd.A00(this, 79);
            str = "MCAMailboxQP";
            str2 = "RemoveQpTriggerEvent";
            i2 = 1;
            L7B l7b = C479629e.A00;
        } else {
            AbstractC1070851f.A06(this.A01);
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            objA0R = AbstractC165617oR.A0R();
            c56229RydA00 = C56229Ryd.A00(this, 47);
            str = "MCAMailboxOrca";
            str2 = "ThreadRangesInfoV2";
            i = 0;
            L7B l7b2 = C37771kB.A00;
            i2 = 0;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c56229RydA00);
    }
}
