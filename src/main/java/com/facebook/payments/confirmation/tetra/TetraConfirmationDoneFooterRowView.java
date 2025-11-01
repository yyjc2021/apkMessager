package com.facebook.payments.confirmation.tetra;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.BitSet;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.C41681s6;
import p000X.IIU;
import p000X.IUJ;
import p000X.JOF;
import p000X.M2J;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class TetraConfirmationDoneFooterRowView extends M2J {
    public TetraConfirmationDoneFooterRowView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) throws Resources.NotFoundException {
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        LithoView lithoViewA0k = AbstractC36437HSs.A0k(this);
        IUJ iuj = new IUJ();
        IIU iiu = new IIU(iuj, c41681s6A0L, 0, 0);
        iiu.A03 = new String[]{"label", "onClickListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        iiu.A02 = bitSetA1D;
        iiu.A01 = iuj;
        iiu.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String string = AbstractC165607oQ.A09(c41681s6A0L).getString(2132020706);
        IUJ iuj2 = iiu.A01;
        iuj2.A01 = string;
        BitSet bitSet = iiu.A02;
        bitSet.set(0);
        iuj2.A00 = new JOF(this);
        bitSet.set(1);
        AbstractC88894Cm.A05(bitSet, iiu.A03, 2);
        iiu.A0D();
        AbstractC165627oS.A1J(ComponentTree.A01(iiu.A01, c41681s6A0L), lithoViewA0k, false);
        addView(lithoViewA0k, AbstractC36438HSt.A0T());
    }

    public TetraConfirmationDoneFooterRowView(Context context) throws Resources.NotFoundException {
        super(context);
        A00(context);
    }

    public TetraConfirmationDoneFooterRowView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        A00(context);
    }
}
