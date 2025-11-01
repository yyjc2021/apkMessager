package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GpR */
/* loaded from: classes7.dex */
public final class C35284GpR implements HPK {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C35284GpR(C41681s6 c41681s6, String str, FbUserSession fbUserSession, String str2, ThreadSummary threadSummary) {
        this.A01 = c41681s6;
        this.A04 = str;
        this.A00 = fbUserSession;
        this.A03 = str2;
        this.A02 = threadSummary;
    }

    @Override // p000X.HPK
    public void Bq1() {
        C32061EyL.A06(this.A01, this.A04, this.A00, this.A03, this.A02);
    }

    @Override // p000X.HPK
    public void CdK() {
        C32061EyL.A07(this.A01, this.A04, this.A03, this.A00, this.A02);
    }
}
