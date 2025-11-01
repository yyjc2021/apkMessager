package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import com.facebook.tam.mca.MailboxTamJNI;

/* renamed from: X.S0j */
/* loaded from: classes11.dex */
public final class C56315S0j implements MailboxCallback {

    /* renamed from: $t */
    public final int f3295$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C56315S0j(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f3295$t = i2;
        this.A01 = obj3;
        this.A00 = i;
        this.A03 = obj2;
        this.A02 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f3295$t) {
            case 0:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 52);
                L7B l7b = C37771kB.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxOrca", "OrcaGroupThreadLookup", c56229RydA00);
                break;
            case 1:
                MailboxOrcaSlimJNI.dispatchVIOO(7, this.A00, obj, ((AbstractC89134Dp) this.A03).A00);
                ((MailboxObservableImpl) this.A02).setResult(null);
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                ((MailboxObservableImpl) this.A03).setResult(MailboxTamJNI.dispatchOOO(6, obj, this.A02));
                break;
        }
    }
}
