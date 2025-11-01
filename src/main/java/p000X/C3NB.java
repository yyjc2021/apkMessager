package p000X;

import android.view.View;
import com.facebook.resources.impl.WaitingForStringsActivity;

/* renamed from: X.3NB */
/* loaded from: classes2.dex */
public final class C3NB implements View.OnClickListener {

    /* renamed from: $t */
    public final int f302$t;
    public final Object A00;

    public C3NB(C40271pN c40271pN) {
        this.f302$t = 0;
        this.A00 = c40271pN;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f302$t) {
            case 0:
                iA05 = C0DX.A05(72116689);
                C40271pN c40271pN = (C40271pN) this.A00;
                ((AbstractC30199ECs) C273418w.A0D(c40271pN.A05)).A06(c40271pN.A03);
                c40271pN.A04.A00("click", "android_button", "MuteGlobalWarningNotification");
                C40271pN.A00(c40271pN);
                i = 102823721;
                break;
            case 1:
            case 2:
            default:
                WaitingForStringsActivity waitingForStringsActivity = (WaitingForStringsActivity) this.A00;
                waitingForStringsActivity.A0D = true;
                WaitingForStringsActivity.A1B(waitingForStringsActivity, true);
                return;
            case 3:
                iA05 = C0DX.A05(-1050234738);
                WaitingForStringsActivity waitingForStringsActivity2 = (WaitingForStringsActivity) this.A00;
                C62112rg.A0A(C273418w.A03(waitingForStringsActivity2.A09.A00), "fbresources_use_english");
                C1Ct c1Ct = waitingForStringsActivity2.A08;
                C1Ct.A01(c1Ct, "temporarilyDisableDownloadableStrings");
                synchronized (c1Ct) {
                    ((C1FG) c1Ct.A08.get()).A00.set(AnonymousClass001.A0K());
                    C1Ct.A00(c1Ct, C0RG.A0C, c1Ct.A0F);
                }
                WaitingForStringsActivity.A1A(waitingForStringsActivity2);
                i = 1380996950;
                break;
        }
        C0DX.A0B(i, iA05);
    }

    public C3NB(WaitingForStringsActivity waitingForStringsActivity, int i) {
        this.f302$t = i;
        switch (i) {
            case 1:
            case 2:
                this.A00 = waitingForStringsActivity;
                break;
            default:
                this.A00 = waitingForStringsActivity;
                break;
        }
    }
}
