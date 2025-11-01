package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hru */
/* loaded from: classes8.dex */
public final class C37499Hru extends C4K7 {
    public MigColorScheme A00;
    public List A01;
    public Function1 A02;
    public Function2 A03;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        String strA0E;
        C37588HtM c37588HtM = (C37588HtM) c44c;
        C24750yX.A0G(c37588HtM, 0);
        List list = this.A01;
        MultiLocationDirectionViewModel multiLocationDirectionViewModel = (MultiLocationDirectionViewModel) list.get(i);
        CardView cardView = c37588HtM.A01;
        cardView.setOnClickListener(new ViewOnClickListenerC42237Jzu(i, 2, this, multiLocationDirectionViewModel));
        MigColorScheme migColorScheme = this.A00;
        cardView.A02(migColorScheme.AeB());
        FbTextView fbTextView = c37588HtM.A03;
        if (list.size() > 1) {
            strA0E = AbstractC10760Rg.A0E(multiLocationDirectionViewModel.A02, ". ", multiLocationDirectionViewModel.A05);
        } else {
            strA0E = multiLocationDirectionViewModel.A05;
            C24750yX.A0C(strA0E);
        }
        fbTextView.setText(strA0E);
        AbstractC22355AkG.A16(fbTextView, migColorScheme);
        FbTextView fbTextView2 = c37588HtM.A02;
        fbTextView2.setText(multiLocationDirectionViewModel.A03);
        ECG.A1B(fbTextView2, migColorScheme);
        K0A.A02(c37588HtM.A00, this, multiLocationDirectionViewModel, 35);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0513, viewGroup, false);
        List list = C44C.A0J;
        AbstractC22357AkI.A1P(viewInflate);
        C37588HtM c37588HtM = new C37588HtM(viewInflate);
        c37588HtM.A01 = (CardView) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b0f1f);
        c37588HtM.A03 = (FbTextView) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b1707);
        c37588HtM.A02 = (FbTextView) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b15d0);
        c37588HtM.A00 = (CardView) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b0604);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37588HtM;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A01.size();
    }
}
