package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.Gjh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35050Gjh implements EA8 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C35229Gno A02;
    public final /* synthetic */ InterfaceC883249o A03;

    public C35050Gjh(Context context, FbUserSession fbUserSession, C35229Gno c35229Gno, InterfaceC883249o interfaceC883249o) {
        this.A02 = c35229Gno;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = interfaceC883249o;
    }

    private final void A00(ThreadViewParams threadViewParams) {
        C140996id c140996id = (C140996id) AbstractC272018e.A05(82949);
        FbUserSession fbUserSession = this.A01;
        if (!C140996id.A02(fbUserSession)) {
            this.A03.Cg8(threadViewParams);
            return;
        }
        c140996id.A03(this.A00, fbUserSession, threadViewParams.A08, HJR.A00, new C29677DwW(3, threadViewParams, this.A03));
    }

    @Override // p000X.EA8
    public void CIL(ThreadKey threadKey, NavigationTrigger navigationTrigger, Boolean bool, String str, String str2) {
        C24750yX.A0G(str, 2);
        A00(C35229Gno.A00(threadKey, navigationTrigger, bool, str, str2, true));
    }

    @Override // p000X.EA8
    public void CIR(ThreadKey threadKey, NavigationTrigger navigationTrigger) {
        C24750yX.A0G(threadKey, 0);
        A00(C35229Gno.A00(threadKey, navigationTrigger, null, null, null, false));
    }

    @Override // p000X.EA8
    public void CIS(ThreadKey threadKey, NavigationTrigger navigationTrigger, Boolean bool, String str) {
        C24750yX.A0G(str, 2);
        A00(C35229Gno.A00(threadKey, navigationTrigger, bool, str, null, false));
    }
}
