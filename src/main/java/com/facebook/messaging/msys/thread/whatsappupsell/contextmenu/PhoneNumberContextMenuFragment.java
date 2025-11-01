package com.facebook.messaging.msys.thread.whatsappupsell.contextmenu;

import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AbstractC93734aB;
import p000X.BS0;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C187108rC;
import p000X.C18N;
import p000X.C1CO;
import p000X.C21050A0b;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C45761zk;
import p000X.C9ZB;
import p000X.EnumC34131dQ;

/* loaded from: classes5.dex */
public final class PhoneNumberContextMenuFragment extends AbstractContextMenuFragment {
    public static final Uri A09;
    public final C273418w A01 = C273318u.A00(69170);
    public final C0K4 A03 = C187108rC.A06(C0RG.A0C, this, 5);
    public final C273418w A00 = C273518x.A00(69194);
    public final C0K4 A07 = C187108rC.A07(this, 13);
    public final C0K4 A08 = C187108rC.A07(this, 14);
    public final C0K4 A04 = C187108rC.A07(this, 6);
    public final C0K4 A06 = C187108rC.A07(this, 8);
    public final C273418w A02 = AbstractC165607oQ.A0M();
    public final C0K4 A05 = C187108rC.A07(this, 7);

    static {
        Uri uriBuild = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").build();
        C24750yX.A0C(uriBuild);
        A09 = uriBuild;
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public int A1R() {
        return 0;
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public Integer A1T() {
        return Integer.valueOf(C01882._name_removed__res_0x7f190071);
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public List A1U() {
        BS0 bs0;
        C21050A0b c21050A0b = (C21050A0b) C273418w.A0D(this.A01);
        ThreadKey threadKey = (ThreadKey) this.A08.getValue();
        C24750yX.A0G(threadKey, 0);
        C21050A0b.A00(threadKey, c21050A0b, "phone_number_context_menu_impression");
        String string = requireContext().getString(2132021928);
        C0M4 c0m4 = this.A02.A00;
        BS0 bs02 = new BS0((C9ZB) null, (Integer) null, (Integer) null, Integer.valueOf(((C45761zk) c0m4.get()).A04(EnumC34131dQ.A2H)), string, (String) null, new C187108rC(this, 9), 46);
        C0K4 c0k4 = this.A05;
        c0k4.getValue();
        BS0 bs03 = null;
        if (C18N.A1X(C1CO.A03(), 72343780593903806L)) {
            bs0 = new BS0((C9ZB) null, (Integer) null, (Integer) null, Integer.valueOf(((C45761zk) c0m4.get()).A04(EnumC34131dQ.A0c)), requireContext().getString(2132030425), (String) null, new C187108rC(this, 10), 46);
        } else {
            bs0 = null;
        }
        c0k4.getValue();
        if (C18N.A1X(C1CO.A03(), 72343780593838269L)) {
            bs03 = new BS0((C9ZB) null, (Integer) null, (Integer) null, Integer.valueOf(((C45761zk) c0m4.get()).A04(EnumC34131dQ.A0c)), requireContext().getString(2132030424), (String) null, new C187108rC(this, 11), 46);
        }
        return AbstractC93734aB.A1E(new BS0[]{bs02, bs0, bs03, new BS0((C9ZB) null, (Integer) null, (Integer) null, Integer.valueOf(((C45761zk) c0m4.get()).A04(EnumC34131dQ.A5X)), requireContext().getString(2132030422), (String) null, new C187108rC(this, 12), 46)});
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public boolean A1W() {
        return true;
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public boolean A1X() {
        return false;
    }
}
