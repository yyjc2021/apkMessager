package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.Hwr */
/* loaded from: classes8.dex */
public final class C37751Hwr extends C62082rd {
    public static final String __redex_internal_original_name = "AppointmentReminderAlertFragment";
    public C40666JNi A00;
    public RecyclerView A01;
    public C37514Hs9 A02;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(366128279);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e006c);
        C0DX.A08(1889513865, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A01 = (RecyclerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b012c);
        C37514Hs9 c37514Hs9 = new C37514Hs9();
        this.A02 = c37514Hs9;
        c37514Hs9.A00 = this.A00;
        this.A01.A1G(new LinearLayoutManager(getContext(), 1, false));
        this.A01.A19(this.A02);
    }
}
