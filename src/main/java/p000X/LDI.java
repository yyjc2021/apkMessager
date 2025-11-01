package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class LDI extends AbstractC12040Wu implements C0NN {
    public boolean A00;
    public String A01;
    public final int A02;
    public final Fragment A03;
    public final C0X0 A04;
    public final Function1 A05;

    public LDI(Fragment fragment, C0X0 c0x0, Function1 function1, int i) {
        this.A03 = fragment;
        this.A04 = c0x0;
        this.A02 = i;
        this.A05 = function1;
    }

    @Override // p000X.AbstractC12040Wu
    public void A01() {
        Function1 function1;
        LDR ldr;
        int iA0T = this.A04.A0T() - this.A02;
        if (iA0T == 1) {
            function1 = this.A05;
            ldr = LDR.A04;
        } else {
            if (iA0T > -1) {
                return;
            }
            function1 = this.A05;
            ldr = LDR.A03;
        }
        function1.invoke(ldr);
    }

    @Override // p000X.AbstractC12040Wu
    public void A03(Bundle bundle, Fragment fragment) {
        if (!fragment.equals(this.A03) && this.A01 == null && bundle == null) {
            String hexString = Integer.toHexString(System.identityHashCode(fragment));
            C24750yX.A0C(hexString);
            this.A01 = hexString;
            this.A05.invoke(LDR.A04);
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A0C(Fragment fragment, C0X0 c0x0) {
        C24750yX.A0G(fragment, 1);
        String hexString = Integer.toHexString(System.identityHashCode(fragment));
        C24750yX.A0C(hexString);
        if (hexString.equals(this.A01)) {
            this.A01 = null;
            if (this.A03.isAdded()) {
                this.A05.invoke(LDR.A02);
            }
        }
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqx(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqy(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public void onBackStackChanged() {
        Function1 function1;
        LDR ldr;
        int iA0T = this.A04.A0T() - this.A02;
        if (iA0T == 1) {
            function1 = this.A05;
            ldr = LDR.A04;
        } else if (iA0T <= -1) {
            function1 = this.A05;
            ldr = LDR.A03;
        } else {
            if (iA0T != 0 || !this.A03.isAdded()) {
                return;
            }
            function1 = this.A05;
            ldr = LDR.A02;
        }
        function1.invoke(ldr);
    }
}
