package p000X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.IXo */
/* loaded from: classes8.dex */
public abstract class AbstractC38751IXo extends KAH {
    public RecyclerView A00;
    public C52222Tb A01;
    public final AbstractC882949k A02;
    public final AbstractC89334Eq A03;
    public final C37495Hrq A04;

    public AbstractC38751IXo(Context context, AbstractC882949k abstractC882949k, C38753IXq c38753IXq) {
        super.A01 = View.MeasureSpec.makeMeasureSpec(0, 0);
        super.A00 = View.MeasureSpec.makeMeasureSpec(0, 0);
        super.A02 = AbstractC22352AkD.A0L(context);
        super.A03 = new C41872Jqs();
        AbstractC40134J1y abstractC40134J1y = this.A05;
        if (abstractC40134J1y != null) {
            abstractC40134J1y.A00 = null;
        }
        this.A05 = c38753IXq;
        ((AbstractC40134J1y) c38753IXq).A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = abstractC882949k;
        C37495Hrq c37495Hrq = new C37495Hrq();
        c37495Hrq.A00 = context;
        c37495Hrq.A01 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c37495Hrq;
        C37546Hsf c37546Hsf = new C37546Hsf();
        c37546Hsf.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c37546Hsf;
        super.A04 = c37495Hrq;
    }
}
