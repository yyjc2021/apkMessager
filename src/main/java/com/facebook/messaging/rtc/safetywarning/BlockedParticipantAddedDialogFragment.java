package com.facebook.messaging.rtc.safetywarning;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.A0T;
import p000X.AEJ;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC26499CeY;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18N;
import p000X.C19p;
import p000X.C1C7;
import p000X.C209069wg;
import p000X.C209369xS;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C40531pn;
import p000X.C8JU;
import p000X.InterfaceC22112Afu;

/* loaded from: classes5.dex */
public final class BlockedParticipantAddedDialogFragment extends AbstractC48312Ay {
    public InterfaceC22112Afu A00;
    public final C273418w A02 = C273318u.A00(69156);
    public final C273418w A01 = C273318u.A02(this, 66203);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A02);
        FbUserSession fbUserSessionA05 = ((C19p) C272118f.A01(66011)).A05(this);
        C24750yX.A0G(fbUserSessionA05, 0);
        ImmutableList immutableListA0d = C18N.A0d(((C8JU) C1C7.A05(fbUserSessionA05, 66083)).A01().keySet());
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        Context contextRequireContext = requireContext();
        A0T a0t = (A0T) c0m4A0I.get();
        FbUserSession fbUserSessionA052 = ((C19p) C272118f.A01(66011)).A05(this);
        C24750yX.A0G(fbUserSessionA052, 0);
        String strA14 = AbstractC165627oS.A14(a0t.A00, A0T.A00(fbUserSessionA052), ((C40531pn) C1C7.A05(fbUserSessionA052, 65715)).A0V ? 2132031996 : 2132031995);
        A0T a0t2 = (A0T) c0m4A0I.get();
        FbUserSession fbUserSessionA053 = ((C19p) C272118f.A01(66011)).A05(this);
        C24750yX.A0G(fbUserSessionA053, 0);
        String strA142 = AbstractC165627oS.A14(a0t2.A00, A0T.A00(fbUserSessionA053), ThreadKey.A0Y(((C40531pn) C1C7.A05(fbUserSessionA053, 65715)).A05) ? 2132031992 : 2132031994);
        C209069wg c209069wg = new C209069wg();
        c209069wg.A01 = new AEJ(this, 7);
        c209069wg.A00(C18N.A0t(((A0T) c0m4A0I.get()).A00, 2132031993));
        C209369xS c209369xS = new C209369xS(c209069wg);
        C209069wg c209069wg2 = new C209069wg();
        c209069wg2.A01 = new AEJ(this, 8);
        c209069wg2.A00(C18N.A0t(((A0T) c0m4A0I.get()).A00, 2132031991));
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) c209369xS, (Object) new C209369xS(c209069wg2));
        C24750yX.A0C(immutableListM412of);
        return AbstractC26499CeY.A00(contextRequireContext, AbstractC165627oS.A0o(this.A01), immutableListM412of, strA14, strA142, immutableListA0d, true);
    }
}
