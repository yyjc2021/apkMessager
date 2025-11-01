package p000X;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

/* renamed from: X.HmE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37273HmE extends ArrayAdapter {
    public final /* synthetic */ L02 A00;
    public final /* synthetic */ C118825ig A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37273HmE(Context context, L02 l02, C118825ig c118825ig) {
        super(context, R.layout.simple_spinner_item);
        this.A01 = c118825ig;
        this.A00 = l02;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 2);
        View view2 = super.getView(i, view, viewGroup);
        C24750yX.A0C(view2);
        if (view2 instanceof TextView) {
            C118825ig c118825ig = this.A01;
            AbstractC36939Hfp.A00(c118825ig);
            if (C18N.A1X(C1CO.A08(), 36310770221974894L)) {
                L02 l02 = this.A00;
                Context context = c118825ig.A00;
                C41611rx c41611rx = C41601rw.A02;
                ((TextView) view2).setTextColor(l02.Af3(c118825ig, 59, 68, c41611rx.A02(context)));
                AbstractC165617oR.A11(view2, l02.Af3(c118825ig, 58, 67, c41611rx.A03(context, EnumC41571rt.A2S)));
            }
        }
        return view2;
    }
}
