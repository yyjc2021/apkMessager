package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6ty */
/* loaded from: classes4.dex */
public final class C147276ty implements InterfaceC162987ji {
    public final C273418w A01;
    public final C273418w A00 = C273518x.A00(65727);
    public final C273418w A02 = C273518x.A00(68564);

    public C147276ty(FbUserSession fbUserSession, Context context) {
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
    }

    @Override // p000X.InterfaceC162987ji
    public void AH1(ThreadKey threadKey, CharSequence charSequence) {
        C877146l c877146l = (C877146l) this.A01.A00.get();
        String strA01 = ((C112785Qg) this.A02.A00.get()).A01(threadKey);
        String string = charSequence != null ? charSequence.toString() : null;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146l.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("saveDraftMessage", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C190828ye(c1070751e, c877146l, strA01, string, iA00, 1));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        c1070751e.addResultCallback(new C187358rd(this, 33));
    }
}
