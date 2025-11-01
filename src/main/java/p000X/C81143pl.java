package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;

/* renamed from: X.3pl */
/* loaded from: classes3.dex */
public final class C81143pl implements EAC {
    public InterfaceC880948m A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A04;
    public final C81133pk A06;
    public final C273418w A05 = C273318u.A00(68005);
    public final C273418w A03 = C273518x.A00(131160);
    public final AtomicReference A07 = new AtomicReference(null);
    public final InterfaceC17500kW A08 = AbstractC81153pm.A00(new C4MB(this, 13), new C4MC(this, 2));

    public C81143pl(Context context, FbUserSession fbUserSession, C81133pk c81133pk) {
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A06 = c81133pk;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 82744);
    }

    private final void A00(Long l, boolean z) throws NumberFormatException {
        C5qI c5qI;
        String str;
        JsonElement jsonElement;
        Integer numA03;
        Executor executor = (Executor) C272118f.A01(16436);
        AtomicReference atomicReference = this.A07;
        C5qI c5qI2 = (C5qI) atomicReference.get();
        if (c5qI2 == null || (c5qI = (C5qI) atomicReference.get()) == null || (str = c5qI.A02) == null || (jsonElement = (JsonElement) AbstractC51127Okb.A06((JsonElement) C5I4.A03.A00(str, JsonElementSerializer.A00)).get("security_alert_type")) == null || (numA03 = AbstractC51127Okb.A03(AbstractC51127Okb.A07(jsonElement))) == null) {
            return;
        }
        int iIntValue = numA03.intValue();
        C118445hi c118445hi = (C118445hi) C273418w.A0D(this.A04);
        long j = Long.parseLong(c5qI2.A0A);
        long jA00 = C273418w.A00(this.A03);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c118445hi.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C59045ThK(c118445hi, mailboxFutureImpl, l, iIntValue, j, jA00, z), false);
        mailboxFutureImpl.addResultCallback(executor, new MailboxCallback() { // from class: X.4Wq
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
            }
        });
    }

    @Override // p000X.EAC
    public void BiI(Context context, FbUserSession fbUserSession, C5qI c5qI) throws NumberFormatException {
        A00(null, true);
    }

    @Override // p000X.EAC
    public void BiJ(Context context, FbUserSession fbUserSession, C5qI c5qI) throws NumberFormatException {
        A00(Long.valueOf(C273418w.A00(this.A03)), false);
    }

    @Override // p000X.EAC
    public void BiK(Context context, FbUserSession fbUserSession, List list) throws NumberFormatException {
        A00(null, false);
    }
}
