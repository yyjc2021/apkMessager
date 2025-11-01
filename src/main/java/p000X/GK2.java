package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rsys.camera.gen.CameraModel;
import com.facebook.user.model.UserKey;

/* loaded from: classes7.dex */
public final class GK2 {
    public C1Ae A00;
    public C273418w A01;
    public C201089gN A02;

    public static final void A00(FbUserSession fbUserSession, GK2 gk2, boolean z) {
        C78353kW c78353kW = C78343kV.A03;
        if (!z) {
            c78353kW.A05("FRXHelper", "Showing FRX flow", new Object[0]);
        } else {
            c78353kW.A05("FRXHelper", "Showing FRX flow, pausing camera", new Object[0]);
            gk2.A02 = ((C8GQ) AbstractC93754aD.A0m(gk2.A00, fbUserSession, 68174)).A01(fbUserSession, null, "FRXHelper");
        }
    }

    public static final void A01(GK2 gk2, boolean z) {
        C78343kV.A03.A05("FRXHelper", z ? "FRX flow dismissed, resuming camera" : "FRX flow dismissed", new Object[0]);
        C201089gN c201089gN = gk2.A02;
        if (c201089gN != null) {
            c201089gN.A00(null, "FRXHelper", false);
        }
        gk2.A02 = null;
    }

    public final void A02(Context context, FbUserSession fbUserSession, HRJ hrj, MigColorScheme migColorScheme, UserKey userKey, EnumC113315Th enumC113315Th, String str) {
        FragmentActivity fragmentActivity;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC93754aD.A0m(this.A00, fbUserSession, 68177)).A01();
        InterfaceC881448s interfaceC881448s = CameraModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CameraModel cameraModel = (CameraModel) abstractC186988qxA01.A05(interfaceC881448s);
        if (str == null || userKey == null || (fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class)) == null) {
            return;
        }
        boolean z = cameraModel != null ? cameraModel.cameraOn : false;
        A00(fbUserSession, this, z);
        ThreadKey threadKeyA0A = ThreadKey.A0A(0L);
        C0X0 c0x0BH4 = fragmentActivity.BH4();
        if (c0x0BH4 == null) {
            throw AnonymousClass001.A0O();
        }
        hrj.D9p(c0x0BH4, EnumC113335Tj.A0q, threadKeyA0A, migColorScheme, userKey, enumC113315Th, str);
        fragmentActivity.BH4().A0Z.add(new C34549GbM(fragmentActivity, hrj, new C28143DNt(2, this, z), 1));
    }
}
