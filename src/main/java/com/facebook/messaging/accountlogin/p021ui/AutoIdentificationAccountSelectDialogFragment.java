package com.facebook.messaging.accountlogin.p021ui;

import android.app.Dialog;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC1287864x;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44809L6o;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0C4;
import p000X.C0CP;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C1083656w;
import p000X.C25590Bz4;
import p000X.C271918d;
import p000X.C2SV;
import p000X.C2SW;
import p000X.C2SX;
import p000X.C2Sd;
import p000X.C36571hz;
import p000X.C41681s6;
import p000X.C41804Jnv;
import p000X.C44261x0;
import p000X.C48250Mxy;
import p000X.C48639NDr;
import p000X.C52082Sn;
import p000X.C5EU;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.ECH;
import p000X.ECJ;
import p000X.EnumC51172Oe;
import p000X.Gv4;

/* loaded from: classes8.dex */
public class AutoIdentificationAccountSelectDialogFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public C0M4 A01;
    public C48250Mxy A02;
    public String A03;
    public ArrayList A04;
    public LithoView A05;
    public final C52082Sn A08 = new C52082Sn();
    public final C0M4 A09 = C271918d.A00(67704);
    public final C0M4 A06 = C271918d.A00(132362);
    public final C0M4 A07 = C271918d.A00(115364);

    public static boolean A06(AutoIdentificationAccountSelectDialogFragment autoIdentificationAccountSelectDialogFragment) {
        ArrayList arrayList = autoIdentificationAccountSelectDialogFragment.A04;
        return (arrayList == null || arrayList.size() != 1 || C48639NDr.A01(((AccountCandidateModel) arrayList.get(0)).A00(), autoIdentificationAccountSelectDialogFragment.A03).endsWith("@gmail.com")) ? false : true;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String strA0l;
        boolean z;
        Uri uriA00;
        C41681s6 c41681s6A0j = AbstractC36437HSs.A0j(this);
        LithoView lithoViewA0E = ECH.A0E(this);
        this.A05 = lithoViewA0E;
        C2Sd c2SdA05 = C2SV.A05(c41681s6A0j);
        C2SW c2sw = new C2SW();
        C2SX c2sx = new C2SX();
        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
        c44261x0A00.A08 = true;
        c2sx.A00 = c44261x0A00.A00();
        AbstractC22358AkJ.A1L(c2sw, c2sx.A00(), c2SdA05);
        c2SdA05.A2X(this.A08);
        c2SdA05.A0K();
        c2SdA05.A0L();
        AbstractC22352AkD.A1I(c41681s6A0j);
        C25590Bz4 c25590Bz4 = new C25590Bz4();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        c25590Bz4.A00 = fbUserSession;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayList = this.A04;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AccountCandidateModel accountCandidateModel = (AccountCandidateModel) it.next();
                accountCandidateModel.A03();
                String strA01 = C48639NDr.A01(accountCandidateModel.A00(), this.A03);
                if (!strA01.equals("")) {
                    Gv4 gv4 = new Gv4(accountCandidateModel, this, strA01, 0);
                    if (accountCandidateModel.firstName != null) {
                        z = true;
                        try {
                            uriA00 = C0C4.A04(accountCandidateModel.profilePictureUri);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    } else {
                        z = false;
                        uriA00 = C0CP.A00(C01892.default_avatar_neutral);
                    }
                    if (uriA00 == null) {
                        uriA00 = C0CP.A00(C01892.default_avatar_neutral);
                    }
                    C1083656w c1083656w = new C1083656w();
                    C0M4 c0m4 = this.A01;
                    AnonymousClass066.A00(c0m4);
                    c1083656w.A08 = ((C36571hz) c0m4.get()).A0E(uriA00, EnumC51172Oe.A0T);
                    c1083656w.A08(z ? accountCandidateModel.name : strA01);
                    if (!z) {
                        strA01 = null;
                    }
                    c1083656w.A07(strA01);
                    c1083656w.A01();
                    c1083656w.A04 = gv4;
                    arrayListA0t.add(c1083656w.A00());
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
        if (immutableListCopyOf != null) {
            List listA0t = c25590Bz4.A01;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c25590Bz4.A01 = listA0t;
            }
            listA0t.add(immutableListCopyOf);
        }
        c2SdA05.A2W(c25590Bz4);
        lithoViewA0E.A10(c2SdA05.A2N());
        Resources resources = getContext().getResources();
        C41804Jnv c41804Jnv = new C41804Jnv(getContext());
        if (A06(this)) {
            ArrayList arrayList2 = this.A04;
            AnonymousClass066.A00(arrayList2);
            strA0l = AbstractC93744aC.A0l(resources, C48639NDr.A01(((AccountCandidateModel) arrayList2.get(0)).A00(), this.A03), 2132018866);
        } else {
            strA0l = "";
        }
        c41804Jnv.A0B(strA0l);
        c41804Jnv.A02(A06(this) ? 2132018861 : 2132018860);
        C0M4 c0m42 = this.A09;
        c41804Jnv.A08(DialogInterfaceOnClickListenerC42096JvP.A00(this, 5), ((C5EU) c0m42.get()).getTransformation(getContext().getString(A06(this) ? 2132018858 : 2132018859), null).toString());
        c41804Jnv.A06(DialogInterfaceOnClickListenerC42096JvP.A00(this, 4), A06(this) ? ((C5EU) c0m42.get()).getTransformation(getContext().getString(2132018859), null).toString() : "");
        c41804Jnv.A09(this.A05);
        return c41804Jnv.A00();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1206264909);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A00 = fbUserSessionA09;
        this.A01 = AbstractC93734aB.A0L(fbUserSessionA09, 16670);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A04 = bundle2.getParcelableArrayList("account_candidate_models");
            this.A03 = bundle2.getString(AbstractC44809L6o.A00(49));
        }
        C0DX.A08(831004743, iA02);
    }
}
