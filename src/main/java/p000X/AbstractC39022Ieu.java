package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;

/* renamed from: X.Ieu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39022Ieu extends Fragment {
    public static final String __redex_internal_original_name = "DrawableProviderFragment";
    public C41788JnZ A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (context instanceof InterfaceC44337Kuy) {
            this.A00 = ((InterfaceC44337Kuy) context).Akd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(86582017);
        super.onDetach();
        this.A00 = null;
        C0DX.A08(456156007, iA02);
    }
}
