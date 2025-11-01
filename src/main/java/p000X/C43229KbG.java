package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.zero.optin.activity.NativeTermsAndConditionsActivity;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KbG */
/* loaded from: classes8.dex */
public final class C43229KbG implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2472$t;
    public final Object A00;

    public C43229KbG(Object obj, int i) {
        this.f2472$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C41800Jnn c41800Jnn;
        ViewOnClickListenerC37330Hnr viewOnClickListenerC37330Hnr;
        LithoView lithoView;
        switch (this.f2472$t) {
            case 0:
            case 1:
            case 2:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 3:
                ((IZ8) this.A00).A06.A00();
                return AnonymousClass001.A0K();
            case 4:
                Sticker sticker = (Sticker) obj;
                C42349K4c c42349K4c = ((C41976Jt4) this.A00).A00;
                CallerContext callerContext = C42349K4c.A1j;
                InterfaceC44588Kz8 interfaceC44588Kz8 = c42349K4c.A1D.A07;
                if (interfaceC44588Kz8 != null) {
                    interfaceC44588Kz8.CWl(sticker);
                }
                C42349K4c.A09(c42349K4c);
                return C0Es.A00;
            case 5:
            case 6:
                C41976Jt4 c41976Jt4 = (C41976Jt4) this.A00;
                MediaResource mediaResource = (MediaResource) obj;
                C5VO c5vo = mediaResource.A0R;
                C5VO c5vo2 = C5VO.A0G;
                C42349K4c c42349K4c2 = c41976Jt4.A00;
                if (c5vo == c5vo2) {
                    CallerContext callerContext2 = C42349K4c.A1j;
                    KDA kda = c42349K4c2.A1L;
                    FbUserSession fbUserSession = c42349K4c2.A06;
                    C24750yX.A0G(fbUserSession, 0);
                    kda.A0J.A03(fbUserSession, mediaResource, 8);
                } else {
                    c42349K4c2.A1L.A07(c42349K4c2.A06, mediaResource, 8, C6HV.A00.A08(c42349K4c2.A1D.A0A));
                }
                return C0Es.A00;
            case 7:
                C37332Hnu c37332Hnu = (C37332Hnu) this.A00;
                c37332Hnu.A08.A05 = "done_button";
                c41800Jnn = c37332Hnu.A09;
                c41800Jnn.A04();
                return null;
            case 8:
                c41800Jnn = (C41800Jnn) this.A00;
                c41800Jnn.A04();
                return null;
            case 9:
                viewOnClickListenerC37330Hnr = (ViewOnClickListenerC37330Hnr) this.A00;
                lithoView = viewOnClickListenerC37330Hnr.A04;
                viewOnClickListenerC37330Hnr.onClick(lithoView);
                return null;
            case 10:
                viewOnClickListenerC37330Hnr = (ViewOnClickListenerC37330Hnr) this.A00;
                lithoView = viewOnClickListenerC37330Hnr.A03;
                viewOnClickListenerC37330Hnr.onClick(lithoView);
                return null;
            case 11:
            case 12:
                Context context = ((C41681s6) this.A00).A0C;
                Intent intentA0E = C18N.A0E(context, NativeTermsAndConditionsActivity.class);
                intentA0E.setFlags(268435456);
                AbstractC22359AkK.A16(context, intentA0E);
                return null;
            case 13:
                return NOC.A02((NOC) this.A00, (InterfaceC09350Kg) obj);
            default:
                return null;
        }
    }
}
