package com.facebook.messaging.marketplace.banner.messagingcommerce;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36434HSp;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C186188pa;
import p000X.C18P;
import p000X.C1C4;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C2N6;
import p000X.C31812Etn;
import p000X.C32051EyB;
import p000X.C33801Fvw;
import p000X.C41681s6;
import p000X.C93774aF;
import p000X.C93814aK;
import p000X.ECF;
import p000X.ECJ;
import p000X.ML0;
import p000X.ML2;
import p000X.NLB;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class MarkAsShippedShipmentDetailsFragment extends SlidingSheetFullScreenDialogFragment {
    public FbUserSession A00;
    public C93814aK A01;
    public C0M4 A02;
    public final C0M4 A04 = ECF.A0V(this, 66203);
    public final C0M4 A03 = C271818c.A00(115349);
    public final C0M4 A05 = C271918d.A00(65538);

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1706212732);
        super.onCreate(bundle);
        this.A00 = ECJ.A09(this);
        this.A02 = C271918d.A00(49152);
        C0DX.A08(-2022832030, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1474946152);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        String strA00 = AbstractC93724aA.A00(236);
        AnonymousClass066.A04(bundle2.containsKey(strA00));
        ArrayList parcelableArrayList = bundle2.getParcelableArrayList(strA00);
        AnonymousClass066.A00(parcelableArrayList);
        String strA002 = AbstractC93724aA.A00(238);
        AnonymousClass066.A04(bundle2.containsKey(strA002));
        String strA003 = AbstractC93724aA.A00(233);
        AnonymousClass066.A04(bundle2.containsKey(strA003));
        AnonymousClass066.A04(bundle2.containsKey(strA002));
        String strA004 = AbstractC93724aA.A00(239);
        AnonymousClass066.A04(bundle2.containsKey(strA004));
        String strA005 = AbstractC93724aA.A00(240);
        AnonymousClass066.A04(bundle2.containsKey(strA005));
        String string = bundle2.getString(strA002);
        AnonymousClass066.A00(string);
        String string2 = bundle2.getString(strA004);
        AnonymousClass066.A00(string2);
        String string3 = bundle2.getString(AbstractC93724aA.A00(234));
        AnonymousClass066.A00(string3);
        String string4 = bundle2.getString(AbstractC93724aA.A00(237));
        AnonymousClass066.A00(string4);
        int i = bundle2.getInt(AbstractC93724aA.A00(235));
        boolean z = bundle2.getBoolean(strA005);
        String string5 = bundle2.getString(strA003);
        C2N6.A07(string2, "sessionId");
        C2N6.A07(string, AbstractC22351AkC.A00(165));
        C2N6.A07(string4, AbstractC36434HSp.A00(114));
        McomThreadIds mcomThreadIds = new McomThreadIds(string5, string4, "", i, string, null, string2);
        NLB nlb = (NLB) this.A03.get();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        nlb.A02(fbUserSession, ML0.INIT, ML2.MARK_AS_SHIPPED, mcomThreadIds, null, "mas_open_shipment_details_input_screen");
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(getContext());
        Context context = getContext();
        C32051EyB c32051EyB = new C32051EyB();
        C31812Etn c31812Etn = new C31812Etn(c32051EyB, c41681s6A0L, 0, 0);
        c31812Etn.A03 = new String[]{"buyerFirstName", "carriers", "fbUserSession", "navigationHandler", "shouldUpdateThreadLabel", "threadIds"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c31812Etn.A02 = bitSetA1D;
        c31812Etn.A01 = c32051EyB;
        c31812Etn.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession2 = this.A00;
        AnonymousClass066.A00(fbUserSession2);
        c31812Etn.A01.A00 = fbUserSession2;
        c31812Etn.A02.set(2);
        c31812Etn.A01.A04 = C1C4.A02(ImmutableList.builder(), parcelableArrayList);
        c31812Etn.A02.set(1);
        C0M4 c0m4 = this.A04;
        MigColorScheme migColorSchemeA0v = ECF.A0v(c0m4);
        C32051EyB c32051EyB2 = c31812Etn.A01;
        c32051EyB2.A02 = migColorSchemeA0v;
        c32051EyB2.A01 = new C33801Fvw(this);
        BitSet bitSet = c31812Etn.A02;
        bitSet.set(3);
        c32051EyB2.A03 = mcomThreadIds;
        bitSet.set(5);
        c32051EyB2.A06 = string3;
        bitSet.set(0);
        c32051EyB2.A05 = Boolean.valueOf(z);
        bitSet.set(4);
        AbstractC88894Cm.A05(bitSet, c31812Etn.A03, 6);
        c31812Etn.A0D();
        LithoView lithoViewA01 = LithoView.A01(context, c31812Etn.A01);
        C18P.A11(lithoViewA01, ECF.A0v(c0m4));
        Dialog dialog = this.mDialog;
        if (dialog != null && dialog.getWindow() != null) {
            C0M4 c0m42 = this.A02;
            AnonymousClass066.A00(c0m42);
            ((C93774aF) c0m42.get()).A02(this.mDialog.getWindow(), ECF.A0v(c0m4));
        }
        C93814aK c93814aKA00 = ((C186188pa) this.A05.get()).A00(getContext());
        this.A01 = c93814aKA00;
        c93814aKA00.A02();
        C0DX.A08(-1782307342, iA02);
        return lithoViewA01;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(813236);
        super.onDestroy();
        this.A01.A05(-1);
        C0DX.A08(-1083659657, iA02);
    }
}
