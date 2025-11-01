package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Gxd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35654Gxd implements MailboxCallback {

    /* renamed from: $t */
    public final int f1987$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public C35654Gxd(C31768EsK c31768EsK, C30237EEj c30237EEj, String str, int i, int i2, boolean z, boolean z2, boolean z3) {
        this.f1987$t = i2;
        this.A02 = c30237EEj;
        this.A00 = i;
        this.A03 = str;
        this.A01 = c31768EsK;
        this.A05 = z;
        this.A06 = z2;
        this.A04 = z3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Object obj2;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C30237EEj c30237EEj = (C30237EEj) this.A02;
        C30237EEj.A01(c30237EEj).A01(this.A00);
        if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
            return;
        }
        C30237EEj.A06((C31768EsK) this.A01, c30237EEj, GSq.A01(obj2), this.A03, false, this.A05, this.A06, this.A04, false);
    }
}
