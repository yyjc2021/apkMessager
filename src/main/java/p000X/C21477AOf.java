package p000X;

import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;

/* renamed from: X.AOf */
/* loaded from: classes5.dex */
public final class C21477AOf implements InterfaceC44492KxZ {
    public final /* synthetic */ C84F A00;
    public final /* synthetic */ C113955Wf A01;
    public final /* synthetic */ boolean A02;

    public C21477AOf(C84F c84f, C113955Wf c113955Wf, boolean z) {
        this.A00 = c84f;
        this.A01 = c113955Wf;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        C84F c84f = this.A00;
        ((C45401z8) C273418w.A0D(c84f.A02)).A0H(true);
        BotResponseMetadata botResponseMetadata = (BotResponseMetadata) this.A01.B09(C1299469t.A00);
        if (botResponseMetadata == null || (str = botResponseMetadata.A0G) == null) {
            return;
        }
        if (C18N.A1X(C1CO.A08(), this.A02 ? 36324071726273706L : 36324071725946022L)) {
            c84f.A03.ARf(A2a.A00(c84f.A00, str));
        }
    }
}
