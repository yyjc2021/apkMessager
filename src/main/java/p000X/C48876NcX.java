package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.List;

/* renamed from: X.NcX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48876NcX implements C0NN {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ LFR A01;
    public final /* synthetic */ C36809Hdd A02;

    public C48876NcX(C0X0 c0x0, LFR lfr, C36809Hdd c36809Hdd) {
        this.A01 = lfr;
        this.A00 = c0x0;
        this.A02 = c36809Hdd;
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqx(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqy(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public void onBackStackChanged() {
        C36809Hdd c36809Hdd;
        LFR lfr = this.A01;
        C0X0 c0x0 = this.A00;
        if (lfr.isAdded()) {
            C07L c07l = c0x0.A0U;
            if (c07l.A0B().contains(lfr)) {
                if (lfr.isAdded()) {
                    List listA0B = c07l.A0B();
                    C24750yX.A0C(listA0B);
                    if (C24750yX.areEqual(AbstractC12100Xa.A0X(listA0B), lfr)) {
                        LFR.A03(lfr, this.A02);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (AbstractC44813L6s.A0W(c0x0) instanceof LFR) {
            View view = lfr.mView;
            if ((view instanceof C36809Hdd) && (c36809Hdd = (C36809Hdd) view) != null) {
                c36809Hdd.A01();
            }
        } else {
            LFR.A02(lfr);
        }
        c0x0.A0A.remove(this);
    }
}
