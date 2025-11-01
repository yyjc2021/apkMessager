package p000X;

import android.widget.AbsListView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nbt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48842Nbt implements AbsListView.OnScrollListener {
    public final /* synthetic */ C45148LTc A00;

    public C48842Nbt(C45148LTc c45148LTc) {
        this.A00 = c45148LTc;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        if (i3 <= i2 || i + i2 < i3 || i3 == 0) {
            return;
        }
        C45148LTc c45148LTc = this.A00;
        EnumC46559MFm enumC46559MFm = c45148LTc.A07;
        int iOrdinal = enumC46559MFm.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                return;
            }
            throw AnonymousClass002.A05(enumC46559MFm, AbstractC36434HSp.A00(90), AnonymousClass001.A0k());
        }
        MJ0 mj0 = c45148LTc.A09;
        MFQ mfq = MFQ.MORE;
        MXP mxp = new MXP();
        mxp.A01 = mj0;
        mxp.A02 = null;
        mxp.A00 = mfq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45148LTc.A05.A01(mxp);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }
}
