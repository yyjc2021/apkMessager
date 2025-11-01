package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;

/* loaded from: classes9.dex */
public abstract class NFz {
    public DynamicDescriptorParams A00;
    public LSh A01;
    public String A02;

    public static FragmentActivity A01(NFz nFz) {
        LSh lSh = nFz.A01;
        C24750yX.A0F(lSh);
        FragmentActivity activity = lSh.getActivity();
        C24750yX.A0F(activity);
        return activity;
    }

    public static void A02(Parcelable parcelable, Fragment fragment) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("Params_Key", parcelable);
        fragment.setArguments(bundle);
    }

    public int A03() {
        if (this instanceof C46317Lwd) {
            return 2132021354;
        }
        if (this instanceof C46315Lwb) {
            return 2132021353;
        }
        if (this instanceof C46316Lwc) {
            return ((C48145Mue) AbstractC165627oS.A12(((C46316Lwc) this).A00, 132305)).A03 ? 2132021352 : 2132021355;
        }
        return 2132021356;
    }

    public View.OnClickListener A04() {
        if (this instanceof C46317Lwd) {
            return ViewOnClickListenerC48815NbS.A00(this, 8);
        }
        if (this instanceof C46315Lwb) {
            return ViewOnClickListenerC48813NbQ.A00;
        }
        if (!(this instanceof C46316Lwc)) {
            return ViewOnClickListenerC48815NbS.A00(this, 7);
        }
        C46316Lwc c46316Lwc = (C46316Lwc) this;
        return new ViewOnClickListenerC48816NbT(C27791Ba.A00(c46316Lwc.A00, 132305), c46316Lwc, 24);
    }
}
