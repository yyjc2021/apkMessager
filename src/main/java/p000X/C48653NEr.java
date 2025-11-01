package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;

/* renamed from: X.NEr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48653NEr {
    public final C0M4 A01 = C271818c.A00(67699);
    public final Context A00 = FbInjector.A00();

    public static final C48653NEr A00() {
        return new C48653NEr();
    }

    public void A01(ViewGroup viewGroup, int i, boolean z) {
        if (!z) {
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        AbstractC36436HSr.A0Q(viewGroup, R.id._name_removed__res_0x7f0b0a2b).setImageDrawable(((C45801zo) this.A01.get()).A01(C01903.fb_ic_caution_triangle_20, AbstractC22353AkE.A03(viewGroup.getContext(), EnumC41571rt.A0z)));
        TextWithEntitiesView textWithEntitiesView = (TextWithEntitiesView) viewGroup.requireViewById(R.id._name_removed__res_0x7f0b16b1);
        Context context = this.A00;
        textWithEntitiesView.A03(AbstractC33466Fq5.A00(context.getString(i), context.getString(2132024632), "https://www.facebook.com/"), new C49845O0x(this, 3));
    }
}
