package p000X;

import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.messaging.internalprefs.fxpf.FXPFDeviceLibraryDebugFragment;
import com.facebook.orca.R;
import java.util.List;

/* loaded from: classes7.dex */
public final class HEZ implements Runnable {
    public static final String __redex_internal_original_name = "FXPFDeviceLibraryDebugFragment$genData$1";
    public final /* synthetic */ FXPFDeviceLibraryDebugFragment A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ List A03;

    public HEZ(FXPFDeviceLibraryDebugFragment fXPFDeviceLibraryDebugFragment, List list, List list2, List list3) {
        this.A00 = fXPFDeviceLibraryDebugFragment;
        this.A03 = list;
        this.A01 = list2;
        this.A02 = list3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FXPFDeviceLibraryDebugFragment fXPFDeviceLibraryDebugFragment = this.A00;
        ViewGroup viewGroup = (ViewGroup) fXPFDeviceLibraryDebugFragment.A2e(R.id._name_removed__res_0x7f0b0581);
        viewGroup.removeAllViews();
        String strA0t = C18N.A0t(fXPFDeviceLibraryDebugFragment, 2132024318);
        TextView textView = (TextView) fXPFDeviceLibraryDebugFragment.A2e(R.id._name_removed__res_0x7f0b09bc);
        textView.setText(strA0t);
        textView.setLayoutParams(fXPFDeviceLibraryDebugFragment.A00);
        viewGroup.addView(FXPFDeviceLibraryDebugFragment.A1A(fXPFDeviceLibraryDebugFragment, "Messenger", this.A03));
        viewGroup.addView(FXPFDeviceLibraryDebugFragment.A1A(fXPFDeviceLibraryDebugFragment, C18M.A00(63), this.A01));
        viewGroup.addView(FXPFDeviceLibraryDebugFragment.A1A(fXPFDeviceLibraryDebugFragment, AbstractC22351AkC.A00(40), this.A02));
    }
}
