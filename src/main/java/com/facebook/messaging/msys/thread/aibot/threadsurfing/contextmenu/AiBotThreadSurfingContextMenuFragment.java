package com.facebook.messaging.msys.thread.aibot.threadsurfing.contextmenu;

import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C1DO;
import p000X.C22382Aki;
import p000X.C26949CmD;
import p000X.C273418w;
import p000X.C4A5;

/* loaded from: classes6.dex */
public final class AiBotThreadSurfingContextMenuFragment extends AbstractContextMenuFragment {
    public C26949CmD A00;
    public final int A02;
    public final C0K4 A05;
    public final C273418w A03 = AbstractC22354AkF.A0Q();
    public final int A01 = 12;
    public final boolean A06 = true;
    public final Integer A04 = Integer.valueOf(C01882._name_removed__res_0x7f19003b);

    public AiBotThreadSurfingContextMenuFragment() {
        C0K4 c0k4A07 = C22382Aki.A07(C0RG.A0C, this, 8);
        this.A05 = c0k4A07;
        C4A5 c4a5A0j = AbstractC22353AkE.A0j(c0k4A07);
        C1DO c1do = C1DO.A0A;
        boolean zA1V = C18N.A1V(c1do, c4a5A0j, 72341358232607582L);
        C4A5 c4a5A0j2 = AbstractC22353AkE.A0j(this.A05);
        this.A02 = (int) (zA1V ? C18N.A0A(c1do, c4a5A0j2, 72622833209050285L) : C18N.A0B(c4a5A0j2, 72622833209050285L));
    }
}
