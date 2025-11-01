package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.hscrollitemviewbinder.PeopleYouMayKnowHscrollViewBinderImplementation;

/* loaded from: classes6.dex */
public final class DNK implements E9U {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ InterfaceC881248q A04;
    public final /* synthetic */ C120855mo A05;
    public final /* synthetic */ C22614AoY A06;
    public final /* synthetic */ C24834BmB A07;
    public final /* synthetic */ String A08;

    public DNK(View view, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C120855mo c120855mo, C22614AoY c22614AoY, C24834BmB c24834BmB, String str, int i, int i2) {
        this.A07 = c24834BmB;
        this.A03 = fbUserSession;
        this.A08 = str;
        this.A02 = view;
        this.A06 = c22614AoY;
        this.A05 = c120855mo;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = interfaceC881248q;
    }

    @Override // p000X.E9U
    public void AE7(C22614AoY c22614AoY) throws NumberFormatException {
        C24834BmB c24834BmB = this.A07;
        C27809D5j c27809D5j = c24834BmB.A02;
        C27809D5j.A00(this.A03, c27809D5j, c22614AoY.A06, this.A08, c24834BmB.A00);
        AbstractC26409Cd0.A00(this.A02, null, c22614AoY, c24834BmB.A08);
        C26894ClJ c26894ClJ = c24834BmB.A03;
        if (c26894ClJ != null) {
            AbstractC22360AkL.A19(c26894ClJ.A00.A05);
        }
    }

    @Override // p000X.E9U
    public void Cv2(C22614AoY c22614AoY, C22614AoY c22614AoY2) throws NumberFormatException {
        C24834BmB c24834BmB = this.A07;
        C27809D5j c27809D5j = c24834BmB.A02;
        C27809D5j.A01(this.A03, c27809D5j, c22614AoY.A06, this.A08, c24834BmB.A00);
        AbstractC26409Cd0.A00(this.A02, null, c22614AoY, c24834BmB.A08);
        C26894ClJ c26894ClJ = c24834BmB.A03;
        if (c26894ClJ != null) {
            C22614AoY c22614AoY3 = this.A06;
            PeopleYouMayKnowHscrollViewBinderImplementation peopleYouMayKnowHscrollViewBinderImplementation = c26894ClJ.A00;
            AbstractC22360AkL.A19(peopleYouMayKnowHscrollViewBinderImplementation.A05);
            C27518Cwa c27518Cwa = peopleYouMayKnowHscrollViewBinderImplementation.A08;
            C24750yX.A0G(peopleYouMayKnowHscrollViewBinderImplementation.A02, 0);
            long j = Long.parseLong(c22614AoY3.A06);
            c27518Cwa.A00.A08(c27518Cwa.A02, AbstractC22355AkG.A0s(c27518Cwa.A01), j);
        }
        if (C18N.A1X(C37601jo.A00((C37601jo) C272118f.A01(66943)), 36322985101774482L)) {
            AnonymousClass001.A09().postDelayed(new RunnableC28855Dhs(this.A04, this.A05, this.A00, this.A01), 500L);
        }
    }
}
