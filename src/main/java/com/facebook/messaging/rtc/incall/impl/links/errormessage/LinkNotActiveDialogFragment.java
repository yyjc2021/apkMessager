package com.facebook.messaging.rtc.incall.impl.links.errormessage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01925;
import java.util.BitSet;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22362AkN;
import p000X.AbstractC48312Ay;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24023BXw;
import p000X.C24750yX;
import p000X.C25419BwJ;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C33291be;
import p000X.C41681s6;
import p000X.Cn5;
import p000X.DialogC39082Ift;
import p000X.ECE;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import p000X.K61;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class LinkNotActiveDialogFragment extends AbstractC48312Ay implements InterfaceC21975AdY {
    public DialogInterface.OnDismissListener A00;
    public DialogC39082Ift A01;
    public FbUserSession A02;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C273418w A04 = C273318u.A00(81922);
    public final Cn5 A05 = new Cn5(this);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        super.A0y(bundle);
        this.A02 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0O();
        }
        CharSequence charSequence = bundle2.getCharSequence(ECE.A00(486));
        CharSequence charSequence2 = bundle2.getCharSequence(ECE.A00(485));
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(requireContext(), 0);
        this.A01 = dialogC39082Ift;
        dialogC39082Ift.A09(K61.A00);
        dialogC39082Ift.A0B(true);
        dialogC39082Ift.setCancelable(false);
        C25419BwJ c25419BwJ = new C25419BwJ();
        C24023BXw c24023BXw = new C24023BXw(c25419BwJ, c41681s6A0I, 0, 0);
        c24023BXw.A03 = new String[]{"fbUserSession", "imageDrawable", "listener", "message", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24023BXw.A02 = bitSetA1D;
        c24023BXw.A01 = c25419BwJ;
        c24023BXw.A00 = c41681s6A0I;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        c25419BwJ.A02 = fbUserSession;
        bitSetA1D.set(0);
        C0M4 c0m4 = this.A03.A00;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        C25419BwJ c25419BwJ2 = c24023BXw.A01;
        c25419BwJ2.A04 = migColorSchemeA0i;
        c25419BwJ2.A06 = charSequence;
        BitSet bitSet = c24023BXw.A02;
        bitSet.set(4);
        c25419BwJ2.A05 = charSequence2;
        bitSet.set(3);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A04);
        MigColorScheme migColorSchemeA0i2 = AbstractC22354AkF.A0i(c0m4);
        C24750yX.A0G(migColorSchemeA0i2, 0);
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01892.meetup_interstitial_image_light);
        c24023BXw.A01.A00 = AbstractC22362AkN.A03(c33291beA0Z, migColorSchemeA0i2, C01892.meetup_interstitial_image_dark);
        c24023BXw.A02.set(1);
        c0m4A0I.get();
        MigColorScheme migColorSchemeA0i3 = AbstractC22354AkF.A0i(c0m4);
        C24750yX.A0G(migColorSchemeA0i3, 0);
        C33291be c33291beA0Z2 = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z2, C01925.meetup_interstitial_image_placeholder_light);
        int iA03 = AbstractC22362AkN.A03(c33291beA0Z2, migColorSchemeA0i3, C01925.meetup_interstitial_image_placeholder_dark);
        C25419BwJ c25419BwJ3 = c24023BXw.A01;
        c25419BwJ3.A01 = iA03;
        c25419BwJ3.A03 = this.A05;
        BitSet bitSet2 = c24023BXw.A02;
        bitSet2.set(2);
        AbstractC88894Cm.A04(bitSet2, c24023BXw.A03);
        c24023BXw.A0D();
        dialogC39082Ift.setContentView(LithoView.A03(c24023BXw.A01, c41681s6A0I));
        return dialogC39082Ift;
    }

    @Override // p000X.InterfaceC21975AdY
    public void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1052902036);
        super.onCreate(bundle);
        C0DX.A08(288062611, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2129882845);
        super.onDestroyView();
        C0DX.A08(272731318, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        DialogC39082Ift dialogC39082Ift = this.A01;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.A04();
        }
        DialogInterface.OnDismissListener onDismissListener = this.A00;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this.A01);
        }
        super.onDismiss(dialogInterface);
    }
}
