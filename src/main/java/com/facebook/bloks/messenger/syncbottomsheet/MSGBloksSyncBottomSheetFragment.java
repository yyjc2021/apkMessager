package com.facebook.bloks.messenger.syncbottomsheet;

import android.os.Bundle;
import com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C36687Hba;
import p000X.InterfaceC50443OSw;
import p000X.InterfaceC50499OVq;
import p000X.K3O;
import p000X.LDJ;

/* loaded from: classes8.dex */
public final class MSGBloksSyncBottomSheetFragment extends LegacyMigBottomSheetDialogFragment implements InterfaceC50499OVq {
    public final List A00 = AnonymousClass001.A0t();

    @Override // p000X.InterfaceC50499OVq
    public void C33() {
        K3O k3o = (K3O) AbstractC12100Xa.A0X(this.A00);
        if (k3o != null) {
            Integer num = k3o.A04;
            Integer num2 = C0RG.A01;
            if (num != num2) {
                k3o.A04 = num2;
                if (k3o.A02 != null) {
                    C36687Hba.A03.A06(k3o);
                }
            }
        }
    }

    @Override // p000X.InterfaceC50499OVq
    public void C3y(Integer num) {
        C24750yX.A0G(num, 0);
        K3O k3o = (K3O) AbstractC12100Xa.A0X(this.A00);
        if (k3o == null || k3o.A04 == C0RG.A01) {
            return;
        }
        k3o.A04 = C0RG.A0C;
    }

    @Override // com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(480086787);
        super.onCreate(bundle);
        new LDJ(bundle, this, this);
        C0DX.A08(1363552225, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1362815947);
        super.onDestroy();
        for (K3O k3o : this.A00) {
            Iterator it = k3o.A05.iterator();
            while (it.hasNext()) {
                ((InterfaceC50443OSw) it.next()).CRd(k3o);
            }
        }
        C0DX.A08(-898292958, iA02);
    }
}
