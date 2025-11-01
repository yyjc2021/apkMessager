package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IsT */
/* loaded from: classes8.dex */
public final class C39639IsT extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "PromptPiecePreviewLauncherFragment";
    public EnumC39955Ixc A00;
    public C40343JAm A01;
    public ImagineVideoViewModel A02;
    public Function0 A03 = C43636Kig.A00;

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-332411265);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e043b, viewGroup, false);
        viewInflate.findViewById(R.id._name_removed__res_0x7f0b0e4b).setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        C0DX.A08(1014864350, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39629IsJ.class);
    }
}
