package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class EVO extends C62082rd {
    public static final String __redex_internal_original_name = "ReshareHubMediaContentFragment";
    public NQ2 A00;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(487982205);
        this.A00 = AbstractC22355AkG.A0H(115493).A1O(getActivity());
        Bundle bundle2 = this.mArguments;
        ReshareHubTabModel reshareHubTabModel = bundle2 != null ? (ReshareHubTabModel) bundle2.getParcelable(AbstractC22351AkC.A00(717)) : null;
        Bundle bundle3 = this.mArguments;
        MigColorScheme migColorScheme = bundle3 != null ? (MigColorScheme) bundle3.getParcelable("color_scheme") : null;
        Context contextRequireContext = requireContext();
        FE3 fe3 = new FE3();
        ECF.A1J(contextRequireContext, fe3);
        if (reshareHubTabModel != null) {
            fe3.A01 = reshareHubTabModel;
            fe3.A00 = 3;
            if (migColorScheme != null) {
                fe3.A02 = migColorScheme;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(__redex_internal_original_name);
                LoggingConfiguration loggingConfigurationA00 = LoggingConfiguration.A00(AnonymousClass001.A0b(reshareHubTabModel.A03, sbA0k)).A00();
                NQ2 nq2 = this.A00;
                if (nq2 != null) {
                    nq2.A0E(this, loggingConfigurationA00, fe3);
                    NQ2 nq22 = this.A00;
                    if (nq22 != null) {
                        LithoView lithoViewA0A = nq22.A0A(getActivity());
                        C0DX.A08(434807374, iA02);
                        return lithoViewA0A;
                    }
                }
                C24750yX.A0O("surfaceHelper");
                throw C0RU.createAndThrow();
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1233034427;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1192484323;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }
}
