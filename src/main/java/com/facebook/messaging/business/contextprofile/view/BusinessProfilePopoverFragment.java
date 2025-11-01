package com.facebook.messaging.business.contextprofile.view;

import android.os.Bundle;
import com.facebook.orca.R;
import com.facebook.widget.popover.SimplePopoverFragment;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC40276J7v;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C30603EVs;
import p000X.C32404FFz;
import p000X.C34076G3n;
import p000X.C34527Gaz;

/* loaded from: classes7.dex */
public class BusinessProfilePopoverFragment extends SimplePopoverFragment {
    public C30603EVs A00;
    public AbstractC40276J7v A01;

    @Override // com.facebook.widget.popover.SimplePopoverFragment
    public AbstractC40276J7v A1R() {
        AbstractC40276J7v abstractC40276J7v = this.A01;
        if (abstractC40276J7v != null) {
            return abstractC40276J7v;
        }
        C32404FFz c32404FFz = new C32404FFz(this);
        this.A01 = c32404FFz;
        return c32404FFz;
    }

    @Override // com.facebook.widget.popover.SimplePopoverFragment, p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        C34076G3n c34076G3n = this.A00.A03;
        if (c34076G3n != null) {
            c34076G3n.A00.onDismiss();
        }
        return super.Bqr();
    }

    @Override // com.facebook.widget.popover.SimplePopoverFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1625358330);
        super.onCreate(bundle);
        C30603EVs c30603EVs = this.A00;
        if (c30603EVs == null) {
            c30603EVs = (C30603EVs) getChildFragmentManager().A0a(C30603EVs.__redex_internal_original_name);
            this.A00 = c30603EVs;
        }
        c30603EVs.A00 = new C34527Gaz(this, 3);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0T(this.A00, C30603EVs.__redex_internal_original_name, R.id._name_removed__res_0x7f0b058b);
        c0a7A0L.A06();
        C0DX.A08(-1136869391, iA02);
    }
}
