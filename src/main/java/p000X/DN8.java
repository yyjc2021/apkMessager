package p000X;

import com.facebook.messaging.friending.story.MontagePYMKSeeMoreBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DN8 implements EAV {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C27809D5j A01;
    public final /* synthetic */ MontagePYMKSeeMoreBottomSheetFragment A02;
    public final /* synthetic */ String A03;

    public DN8(C273418w c273418w, C27809D5j c27809D5j, MontagePYMKSeeMoreBottomSheetFragment montagePYMKSeeMoreBottomSheetFragment, String str) {
        this.A01 = c27809D5j;
        this.A02 = montagePYMKSeeMoreBottomSheetFragment;
        this.A03 = str;
        this.A00 = c273418w;
    }

    @Override // p000X.EAV
    public void BtD(String str) {
        C24750yX.A0G(str, 0);
        C273418w c273418w = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        ((C477828k) C273418w.A0D(c273418w)).A05(this.A02.requireContext(), str, "PYMK_MESSENGER_STORY", null, null);
    }

    @Override // p000X.EAV
    public void CAS(String str) {
    }

    @Override // p000X.EAV
    public void CAY(C22614AoY c22614AoY, MigColorScheme migColorScheme) {
        C24750yX.A0I(c22614AoY, migColorScheme);
        C27809D5j c27809D5j = this.A01;
        MontagePYMKSeeMoreBottomSheetFragment montagePYMKSeeMoreBottomSheetFragment = this.A02;
        CHG chg = MigBottomSheetDialogFragment.A00;
        c27809D5j.A03(montagePYMKSeeMoreBottomSheetFragment.fbUserSession, c22614AoY, migColorScheme, "PYMK_MESSENGER_STORY", new C29678DwX(28, montagePYMKSeeMoreBottomSheetFragment, c22614AoY));
    }

    @Override // p000X.EAV
    public void CPl(C22614AoY c22614AoY, String str) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        C273418w c273418w = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C477828k c477828k = (C477828k) C273418w.A0D(c273418w);
        MontagePYMKSeeMoreBottomSheetFragment montagePYMKSeeMoreBottomSheetFragment = this.A02;
        montagePYMKSeeMoreBottomSheetFragment.requireContext();
        c477828k.A08("PYMK_MESSENGER_STORY", this.A03, null, null, C24750yX.A07(str), null, null);
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(montagePYMKSeeMoreBottomSheetFragment.A04);
        long j = Long.parseLong(str);
        C21D c21d = montagePYMKSeeMoreBottomSheetFragment.A01;
        if (c21d == null) {
            C24750yX.A0O("inboxPymkRepository");
            throw C0RU.createAndThrow();
        }
        c22833AsRA0R.A08("pymk_messenger", AbstractC22355AkG.A0s(c21d), j);
    }
}
