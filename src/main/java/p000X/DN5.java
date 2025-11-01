package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.itemviewbinder.PeopleYouMayKnowItemViewBinderImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DN5 implements EAV {
    public final /* synthetic */ PeopleYouMayKnowItemViewBinderImplementation A00;
    public final /* synthetic */ InterfaceC877646s A01;

    public DN5(PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation, InterfaceC877646s interfaceC877646s) {
        this.A00 = peopleYouMayKnowItemViewBinderImplementation;
        this.A01 = interfaceC877646s;
    }

    @Override // p000X.EAV
    public void BtD(String str) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation = this.A00;
        AbstractC22360AkL.A19(peopleYouMayKnowItemViewBinderImplementation.A05);
        C27809D5j.A00(peopleYouMayKnowItemViewBinderImplementation.A02, peopleYouMayKnowItemViewBinderImplementation.A09, str, "PYMK_MESSENGER_INBOX", 3);
    }

    @Override // p000X.EAV
    public void CAS(String str) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation = this.A00;
        C37601jo c37601joA0W = AbstractC22357AkI.A0W(peopleYouMayKnowItemViewBinderImplementation.A07);
        FbUserSession fbUserSession = peopleYouMayKnowItemViewBinderImplementation.A02;
        if (C18N.A1X(C37601jo.A00(c37601joA0W), 36324011596403818L)) {
            peopleYouMayKnowItemViewBinderImplementation.A09.A02(EnumC131656Hr.A0a, fbUserSession, str);
            return;
        }
        AbstractC22360AkL.A19(peopleYouMayKnowItemViewBinderImplementation.A05);
        peopleYouMayKnowItemViewBinderImplementation.A0C.A04(((AbstractC877946x) this.A01).AxD(), null, null);
        peopleYouMayKnowItemViewBinderImplementation.A09.A04(fbUserSession, peopleYouMayKnowItemViewBinderImplementation.A0D, str);
        C27518Cwa c27518Cwa = peopleYouMayKnowItemViewBinderImplementation.A0A;
        c27518Cwa.A00.A04(Long.parseLong(str), c27518Cwa.A02, AbstractC22355AkG.A0s(c27518Cwa.A01));
    }

    @Override // p000X.EAV
    public void CAY(C22614AoY c22614AoY, MigColorScheme migColorScheme) {
        C24750yX.A0I(c22614AoY, migColorScheme);
        PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation = this.A00;
        AbstractC22360AkL.A19(peopleYouMayKnowItemViewBinderImplementation.A05);
        peopleYouMayKnowItemViewBinderImplementation.A09.A03(peopleYouMayKnowItemViewBinderImplementation.A02, c22614AoY, migColorScheme, "PYMK_MESSENGER_INBOX", new C29678DwX(24, peopleYouMayKnowItemViewBinderImplementation, c22614AoY));
    }

    @Override // p000X.EAV
    public void CPl(C22614AoY c22614AoY, String str) throws NumberFormatException {
        C24750yX.A0I(str, c22614AoY);
        PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation = this.A00;
        AbstractC22360AkL.A19(peopleYouMayKnowItemViewBinderImplementation.A05);
        C27809D5j c27809D5j = peopleYouMayKnowItemViewBinderImplementation.A09;
        FbUserSession fbUserSession = peopleYouMayKnowItemViewBinderImplementation.A02;
        C27809D5j.A01(fbUserSession, c27809D5j, str, "PYMK_MESSENGER_INBOX", 3);
        C27518Cwa c27518Cwa = peopleYouMayKnowItemViewBinderImplementation.A0A;
        C24750yX.A0G(fbUserSession, 0);
        long j = Long.parseLong(c22614AoY.A06);
        c27518Cwa.A00.A08(c27518Cwa.A02, AbstractC22355AkG.A0s(c27518Cwa.A01), j);
        InterfaceC877646s interfaceC877646s = this.A01;
        C24750yX.A0K(interfaceC877646s, "null cannot be cast to non-null type com.facebook.messaging.friending.model.InboxPeopleYouMayKnowListItem");
        int i = ((C29D) interfaceC877646s).A00;
        Context context = peopleYouMayKnowItemViewBinderImplementation.A00;
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
        if (i <= AbstractC22357AkI.A0W(peopleYouMayKnowItemViewBinderImplementation.A07).A01()) {
            FbUserSession fbUserSession2 = peopleYouMayKnowItemViewBinderImplementation.A02;
            if (AbstractC33223Flz.A00(fbUserSession2)) {
                C273418w.A0G(peopleYouMayKnowItemViewBinderImplementation.A06);
                if (C2Yz.A00(fbUserSession2)) {
                    new GBW(context, null, C39E.INBOX_TAB, fbUserSession2, migColorScheme, str).A00();
                }
            }
        }
    }
}
