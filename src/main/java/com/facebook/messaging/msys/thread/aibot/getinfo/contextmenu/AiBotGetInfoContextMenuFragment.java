package com.facebook.messaging.msys.thread.aibot.getinfo.contextmenu;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.aibot.getinfo.model.AiBotGetInfoModel;
import com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC53952Qjk;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BS0;
import p000X.BT1;
import p000X.C0DX;
import p000X.C0LR;
import p000X.C0RU;
import p000X.C113225St;
import p000X.C18N;
import p000X.C18P;
import p000X.C22398Aky;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C45761zk;
import p000X.C9ZB;
import p000X.EnumC26019CNt;
import p000X.EnumC34131dQ;
import p000X.EnumC40070Izk;
import p000X.PhD;
import p000X.PhH;
import p000X.Pio;

/* loaded from: classes4.dex */
public final class AiBotGetInfoContextMenuFragment extends AbstractContextMenuFragment implements C0LR {
    public FbUserSession A00;
    public boolean A01;
    public final int A03 = 12;
    public final boolean A04 = true;
    public final C273418w A02 = C273318u.A02(this, 82658);

    @NeverInline
    public static final ThreadKey A06(AiBotGetInfoContextMenuFragment aiBotGetInfoContextMenuFragment) {
        Parcelable parcelable = aiBotGetInfoContextMenuFragment.requireArguments().getParcelable("AiBotGetInfoContextMenuFragment.arg_thread_key");
        if (parcelable != null) {
            return (ThreadKey) parcelable;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public int A1R() {
        return this.A03;
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public BT1 A1S() {
        return new BT1("", C18N.A0t(requireContext(), 2132018737), 22);
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public Integer A1T() {
        ArrayList parcelableArrayList = requireArguments().getParcelableArrayList("AiBotGetInfoContextMenuFragment.arg_get_info_models");
        if (parcelableArrayList == null) {
            throw AnonymousClass001.A0O();
        }
        AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) AbstractC12100Xa.A0V(parcelableArrayList);
        PhD phD = aiBotGetInfoModel != null ? aiBotGetInfoModel.A01 : null;
        PhD phD2 = PhD.RESTAURANT;
        int i = C01882._name_removed__res_0x7f19003a;
        if (phD == phD2) {
            i = C01882._name_removed__res_0x7f19003b;
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0031  */
    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List A1U() {
        EnumC34131dQ enumC34131dQ;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        ArrayList parcelableArrayList = requireArguments().getParcelableArrayList("AiBotGetInfoContextMenuFragment.arg_get_info_models");
        if (parcelableArrayList == null) {
            throw AnonymousClass001.A0O();
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(parcelableArrayList);
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) it.next();
            String str = aiBotGetInfoModel.A03;
            PhH phH = aiBotGetInfoModel.A00;
            if (phH != null) {
                switch (phH.ordinal()) {
                    case 1:
                    case 2:
                        enumC34131dQ = EnumC34131dQ.A4U;
                        break;
                    case 3:
                        enumC34131dQ = EnumC34131dQ.A73;
                        break;
                    case 4:
                        enumC34131dQ = EnumC34131dQ.A3X;
                        break;
                    case 5:
                        enumC34131dQ = EnumC34131dQ.A5l;
                        break;
                    case 6:
                        enumC34131dQ = EnumC34131dQ.A7k;
                        break;
                    case 7:
                        enumC34131dQ = EnumC34131dQ.A06;
                        break;
                    case 8:
                        enumC34131dQ = EnumC34131dQ.A7R;
                        break;
                    default:
                        enumC34131dQ = EnumC34131dQ.A3u;
                        break;
                }
            }
            arrayListA1R.add(new BS0((C9ZB) null, (Integer) null, (Integer) null, Integer.valueOf(c45761zkA0O.A04(enumC34131dQ)), str, (String) null, new C22398Aky(8, aiBotGetInfoModel, this), 46));
        }
        return arrayListA1R;
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public boolean A1W() {
        return this.A04;
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment
    public boolean A1X() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1008388613);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(1634115554, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        if (this.A01) {
            return;
        }
        ArrayList parcelableArrayList = requireArguments().getParcelableArrayList("AiBotGetInfoContextMenuFragment.arg_get_info_models");
        if (parcelableArrayList == null) {
            throw AnonymousClass001.A0O();
        }
        AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) AbstractC12100Xa.A0V(parcelableArrayList);
        if (aiBotGetInfoModel != null) {
            C113225St c113225St = (C113225St) C272118f.A01(68529);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            ThreadKey threadKeyA06 = A06(this);
            Pio pioA02 = AbstractC53952Qjk.A02(aiBotGetInfoModel.A01);
            C24750yX.A0G(threadKeyA06, 1);
            C113225St.A00(null, pioA02, null, EnumC40070Izk.A0A, EnumC26019CNt.CONTEXT_MENU, null, threadKeyA06, c113225St, null);
        }
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ArrayList parcelableArrayList = requireArguments().getParcelableArrayList("AiBotGetInfoContextMenuFragment.arg_get_info_models");
        if (parcelableArrayList == null) {
            throw AnonymousClass001.A0O();
        }
        AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) AbstractC12100Xa.A0V(parcelableArrayList);
        if (aiBotGetInfoModel != null) {
            C113225St c113225St = (C113225St) C272118f.A01(68529);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            ThreadKey threadKeyA06 = A06(this);
            String str = aiBotGetInfoModel.A05;
            String str2 = aiBotGetInfoModel.A04;
            c113225St.A04(AbstractC53952Qjk.A02(aiBotGetInfoModel.A01), EnumC26019CNt.CONTEXT_MENU, threadKeyA06, str, str2);
        }
    }
}
