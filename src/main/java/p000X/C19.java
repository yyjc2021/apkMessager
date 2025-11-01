package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class C19 extends AbstractC23113AxP {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    public void A01(boolean z) {
        ImmutableList.Builder builder;
        C28099DLt c28099DLt = (C28099DLt) getValue();
        if (c28099DLt == null || !C24750yX.areEqual(c28099DLt.A01, "LOADING")) {
            FbUserSession fbUserSession = this.A01;
            ((C27555CxQ) C273418w.A0D(this.A02)).A04 = new C27493Cw3(c28099DLt, this);
            C27555CxQ c27555CxQ = (C27555CxQ) C273418w.A0D(this.A02);
            if (z) {
                Object obj = super.A01;
                C24750yX.A0B(obj);
                c27555CxQ.A01(fbUserSession, (ThreadKey) obj);
                return;
            }
            boolean z2 = c27555CxQ.A09;
            C27555CxQ c27555CxQ2 = (C27555CxQ) C273418w.A0D(this.A02);
            Object obj2 = super.A01;
            C24750yX.A0B(obj2);
            ThreadKey threadKey = (ThreadKey) obj2;
            if (!z2) {
                C24750yX.A0I(fbUserSession, threadKey);
                if (c27555CxQ2.A04 != null && (builder = c27555CxQ2.A07) != null && !builder.build().isEmpty()) {
                    C27493Cw3 c27493Cw3 = c27555CxQ2.A04;
                    if (c27493Cw3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c27493Cw3.A00(C1C4.A01(c27555CxQ2.A07));
                    return;
                }
                c27555CxQ2.A08 = "";
            }
            c27555CxQ2.A01(fbUserSession, threadKey);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        A01(false);
    }
}
