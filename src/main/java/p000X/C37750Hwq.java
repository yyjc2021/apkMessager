package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.Hwq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37750Hwq extends C62082rd {
    public static final String __redex_internal_original_name = "OfflineExperimentListFragment";
    public N27 A00;
    public C37496Hrr A01;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = (N27) AbstractC272018e.A05(131833);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2004537798);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0540);
        Context context = viewA0C.getContext();
        N27 n27 = this.A00;
        Preconditions.checkNotNull(n27);
        ArrayList arrayListA00 = n27.A00();
        Collections.sort(arrayListA00, new C36851HeM(this, 4));
        C37496Hrr c37496Hrr = new C37496Hrr();
        c37496Hrr.A01 = AnonymousClass001.A0t();
        c37496Hrr.A00 = context;
        this.A01 = c37496Hrr;
        c37496Hrr.A01 = arrayListA00;
        c37496Hrr.A07();
        RecyclerView recyclerView = (RecyclerView) viewA0C.requireViewById(R.id._name_removed__res_0x7f0b0fc3);
        recyclerView.A19(this.A01);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.A0j();
        recyclerView.A1G(linearLayoutManager);
        C0DX.A08(67785389, iA02);
        return viewA0C;
    }
}
