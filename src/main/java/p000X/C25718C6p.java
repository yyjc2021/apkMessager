package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* renamed from: X.C6p, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25718C6p extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "ManageAiDigestSettingsFragment";
    public InterfaceC875145m A00;
    public C27633Cz0 A01;

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1699082489);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(169516254, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-79150151);
        super.onResume();
        C27633Cz0 c27633Cz0 = this.A01;
        if (c27633Cz0 != null) {
            c27633Cz0.A02();
        }
        C0DX.A08(751604708, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        C27633Cz0 c27633Cz0 = new C27633Cz0(this, C22602AoL.A01(this, 22));
        this.A01 = c27633Cz0;
        c27633Cz0.A01();
    }
}
