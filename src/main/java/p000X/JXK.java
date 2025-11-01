package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class JXK {
    public FbUserSession A00;
    public C273418w A01;
    public C42041JuR A02;
    public C40903JXg A03;
    public C40656JMy A04;
    public InterfaceC44444Kwm A05;
    public InterfaceC44289KuA A06;
    public InterfaceC36407HRh A07;
    public InterfaceC44621Kzf A08;
    public InterfaceC44292KuD A09;
    public boolean A0A;

    public static final void A00(C2D2 c2d2, C40882JWl c40882JWl, JXK jxk, boolean z) {
        try {
            InterfaceC44621Kzf interfaceC44621Kzf = jxk.A08;
            int iAyf = interfaceC44621Kzf.Ayf();
            C5VV c5vvAyL = interfaceC44621Kzf.AyL();
            C24750yX.A0G(c5vvAyL, 2);
            if (c40882JWl.A02 != null) {
                C40828JUf.A00(c40882JWl.A01);
            }
            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2.A07());
            C24750yX.A0G(bitmapA0C, 0);
            String strValueOf = String.valueOf(JEI.A00(bitmapA0C));
            C40828JUf c40828JUf = c40882JWl.A01;
            FbUserSession fbUserSession = c40882JWl.A00;
            MediaResourceSendSource mediaResourceSendSourceA0c = AbstractC36439HSu.A0c(c40828JUf.A0D, null, iAyf, z);
            MediaResourceCameraPosition mediaResourceCameraPositionA00 = AbstractC157977az.A00(iAyf);
            C2D2 c2d2A07 = c2d2.A07();
            ListenableFuture listenableFutureA09 = C1E6.A09(c2d2A07.A09());
            JTO jto = (JTO) C273418w.A0D(c40828JUf.A06);
            C2AH c2ahA02 = C2AA.A02(new KJ2(fbUserSession, (N22) C1C7.A03(jto.A03, fbUserSession, 114893), jto, new C40825JUc(null, c5vvAyL, C5VT.A0S, EnumC113715Vc.A03, mediaResourceCameraPositionA00, mediaResourceSendSourceA0c, null, null, null, null, 0, 0), strValueOf), listenableFutureA09, ECH.A18(c40828JUf.A04));
            c2ahA02.addListener(new KS1(c2d2A07), C273418w.A0E(c40828JUf.A08));
            C137366cA c137366cA = (C137366cA) C273418w.A0D(c40828JUf.A05);
            CallerContext callerContext = c40828JUf.A02;
            Context context = c40828JUf.A00;
            InterfaceC165107nL interfaceC165107nL = c40828JUf.A0E;
            RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
            c137366cA.A03(context, fbUserSession, callerContext, interfaceC165107nL, c2ahA02, null, false);
            c2d2.close();
        } catch (Throwable th) {
            C2D2.A04(c2d2);
            throw th;
        }
    }

    public void A01(boolean z) {
        if (this.A0A != z) {
            this.A0A = z;
            C42349K4c c42349K4c = this.A04.A00;
            CallerContext callerContext = C42349K4c.A1j;
            C41977Jt8 c41977Jt8 = c42349K4c.A1G;
            C6HZ c6hzA04 = c41977Jt8.A04();
            JZM jzmAl3 = c42349K4c.A1L.A0G.Al3();
            Iterator it = c41977Jt8.A0A.iterator();
            while (it.hasNext()) {
                AbstractC36435HSq.A0u(it).A0K(c6hzA04, jzmAl3, z);
            }
        }
    }
}
