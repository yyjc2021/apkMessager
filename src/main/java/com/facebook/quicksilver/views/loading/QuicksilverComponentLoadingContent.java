package com.facebook.quicksilver.views.loading;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.views.loading.progress.ProgressTextView;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.BYX;
import p000X.C0C4;
import p000X.C0M4;
import p000X.C25329Bur;
import p000X.C27050Co1;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C27804D5e;
import p000X.C41681s6;
import p000X.C47838Mp9;
import p000X.C48215Mw4;
import p000X.C48290Myh;
import p000X.InterfaceC50540OXo;
import p000X.NH0;
import p000X.NPR;
import p000X.OZ1;
import p000X.ViewOnClickListenerC27913DEm;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public class QuicksilverComponentLoadingContent extends RelativeLayout implements OZ1 {
    public NH0 A00;
    public InterfaceC50540OXo A01;
    public C27804D5e A02;
    public String A03;
    public int A04;
    public C0M4 A05;
    public C0M4 A06;
    public LithoView A07;
    public boolean A08;
    public boolean A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final View.OnClickListener A0C;
    public final View.OnClickListener A0D;
    public final C41681s6 A0E;
    public final C27050Co1 A0F;

    public QuicksilverComponentLoadingContent(Context context) {
        this(context, (AttributeSet) null);
    }

    private void A00() {
        this.A06 = C271918d.A00(83224);
        Context context = getContext();
        C27801Bb c27801Bb = new C27801Bb(context, 132801);
        this.A05 = new C27801Bb(context, 132804);
        this.A00 = ((C47838Mp9) c27801Bb.get()).A00;
        View.inflate(context, C01932._name_removed__res_0x7f1e025d, this);
        this.A07 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1523);
        C27804D5e c27804D5e = new C27804D5e(this);
        this.A02 = c27804D5e;
        c27804D5e.A00.setVisibility(8);
        reset();
    }

    private void A01(FbUserSession fbUserSession) {
        C25329Bur c25329Bur;
        C48215Mw4 c48215Mw4 = this.A00.A09;
        if (c48215Mw4 != null) {
            if (A02()) {
                this.A03 = c48215Mw4.A0d;
                C0M4 c0m4 = this.A06;
                Preconditions.checkNotNull(c0m4);
                c0m4.get();
                C41681s6 c41681s6 = this.A0E;
                String str = c48215Mw4.A0l;
                String str2 = Platform.stringIsNullOrEmpty(this.A03) ? "" : c48215Mw4.A0c;
                boolean z = this.A08;
                String str3 = c48215Mw4.A0j;
                String string = getContext().getString(c48215Mw4.A07);
                View.OnClickListener onClickListener = this.A0D;
                C27050Co1 c27050Co1 = this.A0F;
                View.OnClickListener onClickListener2 = this.A0C;
                C25329Bur c25329Bur2 = new C25329Bur();
                BYX byx = new BYX(c25329Bur2, c41681s6, 0, 0);
                String[] strArr = {"botSubscriptionTos", "checkboxCallback", "developerPolicyListener", "developerPrivacyText", "fbUserSession", "isChecked", "playButtonListener", "playButtonText", "privacyText"};
                byx.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(9);
                byx.A02 = bitSetA1D;
                byx.A01 = c25329Bur2;
                byx.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25329Bur2.A02 = fbUserSession;
                bitSetA1D.set(4);
                c25329Bur2.A07 = str;
                bitSetA1D.set(8);
                if (str2 == null) {
                    str2 = "";
                }
                c25329Bur2.A05 = str2;
                bitSetA1D.set(3);
                c25329Bur2.A08 = z;
                bitSetA1D.set(5);
                c25329Bur2.A04 = str3;
                bitSetA1D.set(0);
                c25329Bur2.A06 = string;
                bitSetA1D.set(7);
                c25329Bur2.A01 = onClickListener;
                bitSetA1D.set(6);
                c25329Bur2.A03 = c27050Co1;
                bitSetA1D.set(1);
                c25329Bur2.A00 = onClickListener2;
                AbstractC93744aC.A1G(byx, bitSetA1D, strArr, 2, 9);
                c25329Bur = byx.A01;
            } else {
                this.A02.A02(this.A04);
                if (this.A04 == 100) {
                    this.A02.A01();
                }
                c25329Bur = null;
            }
            LithoView lithoView = this.A07;
            if (c25329Bur == null) {
                lithoView.setVisibility(8);
                this.A02.A00.setVisibility(0);
            } else {
                lithoView.A10(c25329Bur);
                this.A07.setVisibility(0);
                this.A02.A00.setVisibility(8);
            }
        }
    }

    private boolean A02() {
        C0M4 c0m4 = this.A05;
        Preconditions.checkNotNull(c0m4);
        return ((C48290Myh) c0m4.get()).A01() && !this.A09;
    }

    @Override // p000X.OZ1
    public View BNo() {
        return this;
    }

    @Override // p000X.OZ1
    public void BSW(boolean z) {
        this.A09 = true;
        A01(AbstractC93754aD.A0N(this.A0E.A0C));
    }

    @Override // p000X.OZ1
    public void By5() {
    }

    @Override // p000X.OZ1
    public void C7J() {
        Resources resources;
        TextView textView;
        int i;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this.A0E.A0C);
        C48215Mw4 c48215Mw4 = this.A00.A09;
        if (c48215Mw4 != null) {
            this.A02.A00();
            String str = c48215Mw4.A0i;
            if (!Platform.stringIsNullOrEmpty(str)) {
                this.A02.A03(C0C4.A04(str));
            }
            C27804D5e c27804D5e = this.A02;
            c27804D5e.A03.setText(c48215Mw4.A0m);
            this.A02.A05.A04 = 100;
            this.A0A.get();
            boolean zA05 = NPR.A05();
            ProgressTextView progressTextView = this.A02.A06;
            Context context = getContext();
            if (zA05) {
                progressTextView.setTextColor(context.getColor(C01872._name_removed__res_0x7f180239));
                ProgressTextView progressTextView2 = this.A02.A06;
                resources = getResources();
                progressTextView2.setTextSize(0, resources.getDimension(C01882._name_removed__res_0x7f1900d4));
                textView = this.A02.A03;
                i = C01872._name_removed__res_0x7f18023c;
            } else {
                progressTextView.setTextColor(context.getColor(C01872._name_removed__res_0x7f180234));
                ProgressTextView progressTextView3 = this.A02.A06;
                resources = getResources();
                progressTextView3.setTextSize(0, resources.getDimension(C01882._name_removed__res_0x7f1900d4));
                textView = this.A02.A03;
                i = C01872._name_removed__res_0x7f18023b;
            }
            textView.setTextColor(context.getColor(i));
            this.A02.A03.setTextSize(0, resources.getDimension(C01882._name_removed__res_0x7f1900d5));
        }
        A01(fbUserSessionA0N);
    }

    @Override // p000X.OZ1
    public void C7N() {
        this.A04 = 100;
        if (A02()) {
            return;
        }
        A01(AbstractC93754aD.A0N(this.A0E.A0C));
    }

    @Override // p000X.OZ1
    public void Cwt(InterfaceC50540OXo interfaceC50540OXo) {
        this.A01 = interfaceC50540OXo;
    }

    @Override // p000X.OZ1
    public void CzW(boolean z) {
        this.A08 = z;
        A01(AbstractC93754aD.A0N(this.A0E.A0C));
    }

    @Override // p000X.OZ1
    public void D0x(int i) {
        if (i > this.A04) {
            this.A04 = Math.min(Math.max(i, 0), 100);
            if (A02()) {
                return;
            }
            A01(AbstractC93754aD.A0N(this.A0E.A0C));
        }
    }

    @Override // p000X.OZ1
    public void D18(int i) {
    }

    @Override // p000X.OZ1
    public void D3e(boolean z, boolean z2) {
    }

    @Override // p000X.OZ1
    public void reset() {
        this.A04 = 0;
        this.A09 = false;
        this.A08 = true;
    }

    public QuicksilverComponentLoadingContent(C41681s6 c41681s6, AttributeSet attributeSet) {
        super(c41681s6.A0C, attributeSet);
        this.A0A = C271818c.A00(132785);
        this.A0B = C271818c.A00(3);
        this.A0C = new ViewOnClickListenerC27913DEm(this, 4);
        this.A0D = new ViewOnClickListenerC27913DEm(this, 5);
        this.A0F = new C27050Co1(this);
        this.A0E = c41681s6;
        A00();
    }

    public QuicksilverComponentLoadingContent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0A = C271818c.A00(132785);
        this.A0B = C271818c.A00(3);
        this.A0C = new ViewOnClickListenerC27913DEm(this, 4);
        this.A0D = new ViewOnClickListenerC27913DEm(this, 5);
        this.A0F = new C27050Co1(this);
        this.A0E = AbstractC22352AkD.A0L(context);
        A00();
    }

    public QuicksilverComponentLoadingContent(C41681s6 c41681s6) {
        this(c41681s6, (AttributeSet) null);
    }
}
