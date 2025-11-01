package p000X;

import android.content.Context;
import java.util.List;

/* renamed from: X.Imf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC39307Imf extends DialogC36869Hee {
    public final /* synthetic */ MDS A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC39307Imf(Context context, MDS mds, int i) {
        super(context, i);
        this.A00 = mds;
    }

    @Override // p000X.DialogC36869Hee, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void onBackPressed() {
        MDS mds = this.A00;
        if (mds.getChildFragmentManager().A0T() <= 1) {
            super.onBackPressed();
            return;
        }
        List listA0B = mds.getChildFragmentManager().A0U.A0B();
        C24750yX.A0C(listA0B);
        AbstractC12100Xa.A0W(listA0B);
    }
}
