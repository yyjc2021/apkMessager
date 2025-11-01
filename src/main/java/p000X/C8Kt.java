package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Kt, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Kt extends C8r3 {
    public Context A00;
    public FbUserSession A01;
    public AbstractC200819fu A02;
    public AbstractC190198xY A03;
    public InterfaceC44306KuR A04;
    public C4JB A05;
    public InterfaceC22110Afs A06;
    public C4H8 A07;

    public static final void A00(C8Kt c8Kt) {
        C207919tr c207919tr;
        FbUserSession fbUserSession = c8Kt.A01;
        Context context = c8Kt.A00;
        String strA00 = ((C8M8) AbstractC29061Hl.A04(context, fbUserSession, 68192)).A00();
        InterfaceC22287Aj7 interfaceC22287Aj7 = (InterfaceC22287Aj7) AbstractC29061Hl.A04(context, fbUserSession, 66477);
        C40601pw c40601pw = (C40601pw) AbstractC29061Hl.A04(context, fbUserSession, 68132);
        if (C8r3.A0T(c8Kt)) {
            ADW adw = (ADW) C8r3.A0O(c8Kt);
            c207919tr = new C207919tr();
            C2N6.A06(adw);
            c207919tr.A02 = adw.A02;
            c207919tr.A03 = adw.A03;
            c207919tr.A04 = adw.A05;
            c207919tr.A00 = adw.A00;
            c207919tr.A01 = adw.A01;
        } else {
            c207919tr = new C207919tr();
        }
        c207919tr.A02 = c40601pw.A05();
        c207919tr.A04 = AnonymousClass001.A1P(((C8HQ) interfaceC22287Aj7).A02, 4);
        c207919tr.A01 = strA00;
        C2N6.A07(strA00, "selfId");
        c207919tr.A00 = C18N.A0d(((C41994JtP) AbstractC29061Hl.A04(c8Kt.A00, c8Kt.A01, 115085)).A0A);
        boolean z = true;
        if (C8r3.A0S(c8Kt) && ((View) ((InterfaceC22309AjW) C8r3.A0N(c8Kt))).getResources().getConfiguration().orientation != 1) {
            z = false;
        }
        c207919tr.A03 = z;
        FbUserSession fbUserSession2 = c8Kt.A01;
        Context context2 = c8Kt.A00;
        boolean z2 = ((C189808wr) AbstractC29061Hl.A04(context2, fbUserSession2, 68180)).A01 && !((C40601pw) AbstractC29061Hl.A04(context2, fbUserSession2, 68132)).A05() && C8r3.A0S(c8Kt) && ((View) ((InterfaceC22309AjW) C8r3.A0N(c8Kt))).getResources().getConfiguration().orientation != 1;
        ADW adw2 = new ADW();
        adw2.A02 = c207919tr.A02;
        adw2.A03 = c207919tr.A03;
        adw2.A04 = z2;
        adw2.A05 = c207919tr.A04;
        ImmutableList immutableList = c207919tr.A00;
        C2N6.A07(immutableList, "remoteParticipantIds");
        adw2.A00 = immutableList;
        String str = c207919tr.A01;
        C2N6.A07(str, "selfId");
        adw2.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8Kt.A0a(adw2);
    }
}
