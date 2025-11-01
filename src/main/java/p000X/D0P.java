package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class D0P {
    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, Function0 function0) {
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1Z = AbstractC22357AkI.A1Z(c0x0);
        C26847CkX c26847CkX = new C26847CkX();
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0b = zA1Z;
        builder.A0B = C6HU.A02;
        EnumC131556Ha enumC131556Ha = EnumC131556Ha.A05;
        builder.A07 = enumC131556Ha;
        builder.A03(C24750yX.A07(enumC131556Ha));
        builder.A04(AbstractC16250gj.A1D(C6HZ.A02));
        builder.A0E = C6HV.A0A;
        builder.A0D = C6HY.A04;
        builder.A0S = C29688Dwh.A01(function0, 44);
        builder.A0T = new E49(9, context, function0, c26847CkX, fbUserSession);
        AbstractC157367Zs.A01(c0x0, builder.A00(), NavigationTrigger.A03("eb_network_verification_qr_code"), 0);
    }
}
