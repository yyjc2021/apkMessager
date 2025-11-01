package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.oxygen.preloads.integration.install.profile.ProfileData;
import com.facebook.user.profilepic.PicSquare;

/* loaded from: classes6.dex */
public final class CD8 extends CDA {
    public static final String __redex_internal_original_name = "Fb4aInstallProfileScreen";
    public PicSquare A00;
    public String A01;
    public final BSZ A02;
    public final AbstractC26202CYj A03 = new C25799CDl(0);

    public CD8() {
        BSh bShA05 = CHM.A05();
        C23911BQo c23911BQo = new C23911BQo(Integer.valueOf(R.id._name_removed__res_0x7f0b01e1), C01932._name_removed__res_0x7f1e01f4, 96);
        C23913BQq c23913BQq = new C23913BQq(null, C01932._name_removed__res_0x7f1e01f5, 768);
        BSP bsp = new BSP(C01932._name_removed__res_0x7f1e035d);
        C23930BRh c23930BRh = new C23930BRh();
        this.A02 = new BSZ(bShA05, CHM.A06(), CHM.A07(this), c23930BRh, bsp, (C23887BPo) null, c23911BQo, c23913BQq, 384);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @Override // p000X.CHM, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        ProfileData profileData;
        Parcelable.Creator creator;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Object objA0r = AbstractC22355AkG.A0r(ProfileData.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(ProfileData.class);
            }
            profileData = (ProfileData) AbstractC22358AkJ.A0I(bundle2, creator, ProfileData.class, ECE.A00(655));
            if (profileData == null) {
                profileData = new ProfileData(null, "", "", "");
            }
        }
        PicSquare picSquare = profileData.A00;
        if (picSquare != null) {
            this.A00 = picSquare;
            this.A01 = profileData.A01;
        }
    }
}
