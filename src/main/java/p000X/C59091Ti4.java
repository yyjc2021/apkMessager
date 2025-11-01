package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.Ti4, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59091Ti4 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C119675ka A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Boolean A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ List A0A;

    public C59091Ti4(C119675ka c119675ka, MailboxFutureImpl mailboxFutureImpl, Boolean bool, Number number, String str, String str2, String str3, String str4, List list, int i, long j) {
        this.A02 = c119675ka;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A09 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A0A = list;
        this.A05 = number;
        this.A04 = bool;
        this.A08 = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, false, 0, 1, "MCAMailboxMemories", "ShareMemory", C56229Ryd.A00(this, 21));
    }
}
