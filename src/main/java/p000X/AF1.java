package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadbusiness.mca.MailboxThreadBusinessJNI;

/* loaded from: classes5.dex */
public final class AF1 implements MailboxCallback {

    /* renamed from: $t */
    public final int f795$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public AF1(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f795$t = i;
        this.A03 = obj2;
        this.A01 = obj;
        this.A00 = j;
        this.A02 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f795$t) {
            case 0:
                C47984MrZ c47984MrZ = (C47984MrZ) obj;
                C24750yX.A0G(c47984MrZ, 0);
                String str = c47984MrZ.A01;
                boolean z = true;
                boolean zA1Y = C18O.A1Y(c47984MrZ.A00, true);
                if (str != null && str.length() != 0) {
                    z = false;
                }
                if (!zA1Y) {
                    String str2 = z ? null : "fail_update_xma_data_class";
                    C1721481w c1721481w = (C1721481w) this.A03;
                    long j = this.A00;
                    C1721481w.A03((C37781kC) this.A02, 2, j);
                    C1721481w.A01((C56308S0a) this.A01, c1721481w, str2, j, false);
                    break;
                } else {
                    C1721481w.A01((C56308S0a) this.A01, (C1721481w) this.A03, null, this.A00, true);
                    break;
                }
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, null, (PrivacyContext) this.A03, "MCAMailboxThreadAttachments", "IssueAttachmentsRangeQuery", new C187168rJ(this, 15));
                break;
            default:
                NativeHolder nativeHolder = (NativeHolder) MailboxThreadBusinessJNI.dispatchOJOO(0, this.A00, obj, new C187208rO(this, 37));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A03;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
        }
    }
}
