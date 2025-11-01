package p000X;

import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gxc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35653Gxc implements MailboxCallback {

    /* renamed from: $t */
    public final int f1986$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    public C35653Gxc(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i, int i2) {
        this.f1986$t = i2;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A03 = obj4;
        this.A04 = obj;
        this.A05 = str;
        this.A06 = str2;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public final void onCompletion(Object obj) throws NumberFormatException {
        if (this.f1986$t != 0) {
            Mailbox mailbox = (Mailbox) obj;
            MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, false, 0, 1, MailboxFeature.listenForTaskCompletion(SJ0.A00, (MailboxFutureImpl) this.A04, mailbox), null, AbstractC22351AkC.A00(42), "UpdateDiscoverableChatDirectInvite", new C56229Ryd(this, 68));
            return;
        }
        GT7 gt7 = (GT7) this.A01;
        ContactShareModel contactShareModel = (ContactShareModel) this.A02;
        ImmutableList immutableList = (ImmutableList) this.A03;
        NavigationTrigger navigationTrigger = (NavigationTrigger) this.A04;
        String str = this.A05;
        String str2 = this.A06;
        int i = this.A00;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        Object obj2 = mailboxNullable.value;
        if (obj2 != null) {
            boolean zA1W = C18O.A1W(AbstractC33487FqQ.A00(((ECS) obj2).mResultSet.getString(0, 19)), EnumC25990CMk.YES);
            if ((AbstractC26579Cg4.A00(AbstractC22357AkI.A10((ECS) mailboxNullable.value, 0)) == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED) || zA1W) {
                C272118f.A01(67762);
                if (C18N.A1X(AbstractC93734aB.A0o(gt7.A02, 0), 72340890083268740L)) {
                    String strA0f = C18O.A0f(gt7.A00, contactShareModel.A02, zA1W ? 2132029177 : 2132030071);
                    String str3 = contactShareModel.A06;
                    C2N6.A07(str3, "sharedContactId");
                    String str4 = contactShareModel.A01;
                    String str5 = contactShareModel.A04;
                    String str6 = contactShareModel.A05;
                    boolean z = contactShareModel.A08;
                    String str7 = contactShareModel.A00;
                    String str8 = contactShareModel.A03;
                    contactShareModel = new ContactShareModel();
                    contactShareModel.A00 = str7;
                    contactShareModel.A01 = str4;
                    contactShareModel.A02 = strA0f;
                    contactShareModel.A07 = true;
                    contactShareModel.A08 = z;
                    contactShareModel.A03 = str8;
                    contactShareModel.A04 = str5;
                    contactShareModel.A05 = str6;
                    C2N6.A07(str3, "sharedContactId");
                    contactShareModel.A06 = str3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            GT7.A05(navigationTrigger, contactShareModel, gt7, immutableList, str, str2, AbstractC22357AkI.A0n((ECS) mailboxNullable.value, 0), i);
        }
    }
}
