package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import java.util.List;

/* renamed from: X.52Z */
/* loaded from: classes4.dex */
public final class C52Z implements MailboxCallback {
    public final /* synthetic */ C52Y A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ PrivacyContext A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ Boolean A04;
    public final /* synthetic */ Boolean A05;
    public final /* synthetic */ Boolean A06;
    public final /* synthetic */ Boolean A07;
    public final /* synthetic */ Boolean A08;
    public final /* synthetic */ Boolean A09;
    public final /* synthetic */ Boolean A0A;
    public final /* synthetic */ Boolean A0B;
    public final /* synthetic */ Boolean A0C;
    public final /* synthetic */ Boolean A0D;
    public final /* synthetic */ Boolean A0E;
    public final /* synthetic */ Boolean A0F;
    public final /* synthetic */ Number A0G;
    public final /* synthetic */ List A0H;

    public C52Z(C52Y c52y, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, Number number, List list) {
        this.A00 = c52y;
        this.A01 = mailboxFutureImpl;
        this.A02 = privacyContext;
        this.A07 = bool;
        this.A0G = number;
        this.A0C = bool2;
        this.A06 = bool3;
        this.A0A = bool4;
        this.A03 = bool5;
        this.A0F = bool6;
        this.A0E = bool7;
        this.A0H = list;
        this.A0D = bool8;
        this.A04 = bool9;
        this.A05 = bool10;
        this.A09 = bool11;
        this.A0B = bool12;
        this.A08 = bool13;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A01;
        MailboxNullable mailboxNullable = new MailboxNullable(null);
        PrivacyContext privacyContext = this.A02;
        C79R c79r = new C79R(this, 0);
        L7B l7b = C52Y.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullable, 0, 1, null, privacyContext, "MCAMailboxBroadcastFlow", "BcfRecentThreads", c79r);
    }
}
