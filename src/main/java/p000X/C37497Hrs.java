package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hrs */
/* loaded from: classes8.dex */
public final class C37497Hrs extends C4K7 {
    public ImmutableList A00;
    public Context A01;

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        int i2;
        int i3;
        HT4 ht4A0G = AbstractC165607oQ.A0G(this.A00, i);
        BetterTextView betterTextView = ((C37582HtG) c44c).A00;
        String strA0k = ht4A0G.A0k();
        if (strA0k == null) {
            i2 = 8;
        } else {
            betterTextView.setText(strA0k);
            String strA0v = ht4A0G.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextAlignment", 1767875043);
            int i4 = 17;
            if (strA0v != null) {
                int iHashCode = strA0v.hashCode();
                if (iHashCode != 2332679) {
                    if (iHashCode == 77974012 && strA0v.equals("RIGHT")) {
                        i4 = 5;
                    }
                } else if (strA0v.equals("LEFT")) {
                    i4 = 3;
                }
            }
            betterTextView.setGravity(i4);
            Resources resources = this.A01.getResources();
            String strA0v2 = ht4A0G.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextSize", 3530753);
            int iA06 = C0CS.A06(resources, C01882._name_removed__res_0x7f190017);
            if (strA0v2 != null) {
                int iHashCode2 = strA0v2.hashCode();
                if (iHashCode2 != 72205083) {
                    if (iHashCode2 == 79011047 && strA0v2.equals("SMALL")) {
                        i3 = C01882._name_removed__res_0x7f190030;
                        iA06 = C0CS.A06(resources, i3);
                    }
                } else if (strA0v2.equals("LARGE")) {
                    i3 = C01882._name_removed__res_0x7f1900c6;
                    iA06 = C0CS.A06(resources, i3);
                }
            }
            betterTextView.setTextSize(iA06);
            AbstractC36439HSu.A0z(this.A01, betterTextView, C01872._name_removed__res_0x7f1800da);
            i2 = 0;
        }
        betterTextView.setVisibility(i2);
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        this.A01 = context;
        BetterTextView betterTextView = (BetterTextView) ECF.A0C(LayoutInflater.from(context), viewGroup, C01932._name_removed__res_0x7f1e0754);
        C37582HtG c37582HtG = new C37582HtG(betterTextView);
        c37582HtG.A00 = betterTextView;
        return c37582HtG;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.size();
    }
}
