package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

/* renamed from: X.Gwq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35641Gwq implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C5Q4 A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ ArrayList A03;
    public final /* synthetic */ boolean A04;

    public C35641Gwq(C5Q4 c5q4, SettableFuture settableFuture, ArrayList arrayList, int i, boolean z) {
        this.A04 = z;
        this.A01 = c5q4;
        this.A03 = arrayList;
        this.A00 = i;
        this.A02 = settableFuture;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws ExecutionException, InterruptedException {
        FYL fyl = (FYL) obj;
        if (fyl != null) {
            Number number = fyl.A00;
            Number number2 = fyl.A01;
            if (number != null && ((number2 != null || !this.A04) && fyl.A02)) {
                int i = this.A00;
                AbstractC34434GRt.A01(i, "thread_fbid", number.longValue());
                C273418w.A0C(AbstractC34434GRt.A00).markerEnd(5507423, i, (short) 2);
                boolean z = this.A04;
                C5Q4 c5q4 = this.A01;
                if (!z) {
                    C5Q4.A05(c5q4, this.A02, number);
                    return;
                } else {
                    C24750yX.A0F(number2);
                    C5Q4.A00(ThreadKey.A01(number2.longValue()), c5q4, new C187738sR(new C29959E3a(this.A02, 34), c5q4, 16), true, false, true);
                    return;
                }
            }
        }
        C273418w.A06(this.A01.A02).DBJ("MsysSDKCreateEncryptedGroupThread", AbstractC10760Rg.A0k("Failed to create encrypted thread. - user fbids ", this.A03.toString(), AbstractC93724aA.A00(fyl == null ? 537 : fyl.A00 == null ? 539 : 538)), 1);
        C273418w.A0C(AbstractC34434GRt.A00).markerEnd(5507423, this.A00, (short) 3);
        this.A02.set(null);
    }
}
