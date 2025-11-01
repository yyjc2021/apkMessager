package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Owq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51643Owq extends C62082rd implements InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "ThreadViewNotificationExtensionFragment";
    public FbUserSession A00;
    public InterfaceC44599KzJ A01;
    public C6WT A02;
    public C51536Ov0 A03;
    public RecyclerView A04;
    public final QFK A05 = new QFK(this);

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1M(Bundle bundle) {
        super.A1M(bundle);
        this.A02 = (C6WT) C28231Dh.A01(requireContext(), 49356);
        this.A03 = (C51536Ov0) AbstractC272018e.A05(148558);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ((C19p) C272118f.A01(66011)).A05(this);
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        this.A01 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1350980895);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0538, viewGroup, false);
        this.A04 = (RecyclerView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0f95);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(viewInflate.getContext());
        linearLayoutManager.A0j();
        this.A04.A1G(linearLayoutManager);
        this.A04.A19(this.A03);
        C0DX.A08(-1125119962, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1608144100);
        super.onDestroy();
        C6WT c6wt = this.A02;
        c6wt.A0B.remove(this.A05);
        C0DX.A08(-1883785024, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C6WT c6wt = this.A02;
        c6wt.A0B.add(this.A05);
        ImmutableList immutableListA03 = this.A02.A03();
        C51536Ov0 c51536Ov0 = this.A03;
        QFL qfl = new QFL(this);
        c51536Ov0.A01 = immutableListA03;
        c51536Ov0.A00 = qfl;
        c51536Ov0.A07();
    }
}
