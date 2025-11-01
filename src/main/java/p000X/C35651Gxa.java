package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Gxa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35651Gxa implements MailboxCallback {
    public final /* synthetic */ C31768EsK A00;
    public final /* synthetic */ C30237EEj A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Function0 A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public C35651Gxa(C31768EsK c31768EsK, C30237EEj c30237EEj, String str, Function0 function0, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A03 = function0;
        this.A01 = c30237EEj;
        this.A02 = str;
        this.A04 = z;
        this.A00 = c31768EsK;
        this.A05 = z2;
        this.A06 = z3;
        this.A07 = z4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Object obj2;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        this.A03.invoke();
        if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
            return;
        }
        C30237EEj c30237EEj = this.A01;
        String str = this.A02;
        boolean z = this.A04;
        C31768EsK c31768EsK = this.A00;
        boolean z2 = this.A05;
        boolean z3 = this.A06;
        boolean z4 = this.A07;
        C273418w.A0G(c30237EEj.A0D);
        C30237EEj.A06(c31768EsK, c30237EEj, GSq.A01(obj2), str, z2, z3, z4, z, c30237EEj.A0T);
    }
}
