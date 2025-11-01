package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLF extends Fragment {
    public static final String __redex_internal_original_name = "MediaPickerFragment";
    public Function1 A00;
    public AbstractC10740Re A01;

    public final void A00(Function1 function1) {
        this.A00 = function1;
        AbstractC10740Re abstractC10740Re = this.A01;
        if (abstractC10740Re == null) {
            C24750yX.A0O("mediaPickerLauncher");
            throw C0RU.createAndThrow();
        }
        C0S0 c0s0 = C0S0.A00;
        int iA00 = C0Rt.A00();
        C0Rx c0Rx = C0Rx.A00;
        AbstractC93754aD.A1L(c0s0, c0Rx);
        C0Rt.A00();
        C48386N1y c48386N1y = new C48386N1y();
        c48386N1y.A02 = c0s0;
        c48386N1y.A00 = iA00;
        c48386N1y.A01 = c0Rx;
        abstractC10740Re.A01(c48386N1y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        C0S1 c0s1;
        int iA02 = C0DX.A02(174565966);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        C0RN c0rn = requireActivity().activityResultRegistry;
        int i = bundleRequireArguments.getInt(AbstractC36434HSp.A00(339));
        if (i > 1) {
            C10860Ru c10860Ru = new C10860Ru();
            c10860Ru.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0s1 = c10860Ru;
        } else {
            c0s1 = new C0S1();
        }
        this.A01 = c0rn.A01(new C48852Nc9(this, 7), c0s1, this, "foa_common_media_picker_registration_key");
        C0DX.A08(1442956955, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-213664962);
        AbstractC10740Re abstractC10740Re = this.A01;
        if (abstractC10740Re == null) {
            C24750yX.A0O("mediaPickerLauncher");
            throw C0RU.createAndThrow();
        }
        abstractC10740Re.A00();
        this.A00 = null;
        super.onDestroy();
        C0DX.A08(-1018930127, iA02);
    }
}
