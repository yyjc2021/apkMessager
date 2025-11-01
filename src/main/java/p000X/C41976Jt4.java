package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.photos.editing.model.LayerPosition;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Jt4 */
/* loaded from: classes8.dex */
public final class C41976Jt4 {
    public final /* synthetic */ C42349K4c A00;

    public C41976Jt4(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    public static LayerPosition A00(C41976Jt4 c41976Jt4) {
        C42349K4c c42349K4c = c41976Jt4.A00;
        CallerContext callerContext = C42349K4c.A1j;
        Context context = c42349K4c.A01;
        return new LayerPosition(0, C0CS.A00(context, 150.0f), 0, 0, c42349K4c.A03.getWidth(), C0CS.A00(context, 90.0f));
    }

    public static void A01(C41976Jt4 c41976Jt4, MediaResource mediaResource) {
        C6HV c6hv;
        C40974Ja4 c40974Ja4A00;
        C2KN c2kn;
        C2KO c2ko;
        C2KS c2ks;
        C5VO c5vo = C5VO.A0I;
        C5VO c5vo2 = mediaResource.A0R;
        if (c5vo.equals(c5vo2) || C5VO.A07.equals(c5vo2)) {
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            C41951JsL c41951JsLA0l = AbstractC36437HSs.A0l(c42349K4c);
            c6hv = c42349K4c.A1D.A0A;
            C24750yX.A0G(c6hv, 1);
            c40974Ja4A00 = C41951JsL.A00(c41951JsLA0l);
            c2kn = C2KN.A0U;
            c2ko = C2KO.A1A;
            c2ks = C2KS.A17;
        } else {
            C42349K4c c42349K4c2 = c41976Jt4.A00;
            CallerContext callerContext2 = C42349K4c.A1j;
            C41951JsL c41951JsLA0l2 = AbstractC36437HSs.A0l(c42349K4c2);
            c6hv = c42349K4c2.A1D.A0A;
            C24750yX.A0G(c6hv, 1);
            c40974Ja4A00 = C41951JsL.A00(c41951JsLA0l2);
            c2kn = C2KN.A0U;
            c2ko = C2KO.A1A;
            c2ks = C2KS.A0c;
        }
        c40974Ja4A00.A00(null, c2kn, c2ko, c2ks, c6hv);
    }

    public static void A02(C41976Jt4 c41976Jt4, String str) {
        C42349K4c c42349K4c = c41976Jt4.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C41883Jr4 c41883Jr4 = (C41883Jr4) c42349K4c.A0Y.get();
        FbUserSession fbUserSession = c42349K4c.A06;
        J8Q j8q = c42349K4c.A16;
        C6HV c6hv = j8q.A01.A0A;
        String str2 = c42349K4c.A1b;
        boolean zA01 = j8q.A01();
        ThreadKey threadKey = c42349K4c.A1D.A0B.A05;
        AbstractC93754aD.A1N(fbUserSession, c6hv, 1);
        if (!C41883Jr4.A01(c41883Jr4) || str2 == null || C18P.A1Z(c41883Jr4.A03)) {
            return;
        }
        if (c41883Jr4.A04) {
            C41883Jr4.A00(EnumC40053IzT.VIDEO, threadKey, c41883Jr4, c6hv, str2, str, zA01);
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1827));
        if (c62112rgA0A.isSampled()) {
            AbstractC41817JoA.A02(c62112rgA0A, c6hv, true);
            AbstractC36439HSu.A1L(c62112rgA0A, str2, zA01);
            c62112rgA0A.A7f(TraceFieldType.Duration, str);
            c62112rgA0A.Beo();
        }
    }

    public void A03() {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        if (c42349K4c.A1G.A04() == C6HZ.A02) {
            C42349K4c.A09(c42349K4c);
            MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
            InterfaceC44281Ku2 interfaceC44281Ku2 = montageComposerFragment.A05;
            if (interfaceC44281Ku2 != null) {
                interfaceC44281Ku2.CfP(montageComposerFragment.A0B);
            }
        }
    }

    public void A04() {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C41977Jt8 c41977Jt8 = c42349K4c.A1G;
        if (c41977Jt8 != null) {
            c41977Jt8.A08(C6HZ.A06, true);
            ((C40913JXq) c42349K4c.A0E.get()).A00(c42349K4c.A1D.A0A, c42349K4c.A1b, "tap_text_base");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(C40821JTx c40821JTx, MediaResource mediaResource, boolean z) {
        boolean z2;
        C42349K4c c42349K4c = this.A00;
        J4O j4o = c42349K4c.A1L.A0L;
        if (j4o.A02) {
            z2 = j4o.A00;
        }
        j4o.A01 = AbstractC36437HSs.A1b(z2);
        C40913JXq c40913JXq = (C40913JXq) c42349K4c.A0E.get();
        FbUserSession fbUserSession = c42349K4c.A06;
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        C6HV c6hv = montageComposerFragment.A0A;
        String str = c42349K4c.A1b;
        int i = c40821JTx != null ? c40821JTx.A01 : -1;
        String str2 = str;
        boolean zA0V = C24750yX.A0V(fbUserSession, c6hv);
        if (!((C40850JVc) C273418w.A0D(c40913JXq.A00)).A00(fbUserSession)) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40913JXq.A01), "montage_client_unification_debug_event");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("action", "gallery_select");
                AbstractC93734aB.A1M(c62112rgA0A, c6hv.name());
                if (str == null) {
                    str2 = "";
                }
                c62112rgA0A.A7f("montage_session_id", str2);
                c62112rgA0A.A6X(AbstractC44809L6o.A00(58), C18N.A0l(i));
                c62112rgA0A.Beo();
            }
        }
        A01(this, mediaResource);
        if (C6HW.A04(montageComposerFragment.A0A)) {
            if (!c42349K4c.A1h) {
                c42349K4c.A1h = zA0V;
                ThreadKey threadKey = montageComposerFragment.A0B.A05;
                if (threadKey != null) {
                    ((C131586Hi) c42349K4c.A0G.get()).A02(threadKey.A06, C0RG.A0C, C0RG.A01, JEY.A00(montageComposerFragment.A0A), str);
                }
                C42349K4c.A0J(c42349K4c, mediaResource);
            }
        } else if (z) {
            ArrayList arrayListA15 = ECG.A15(mediaResource);
            InterfaceC44588Kz8 interfaceC44588Kz8 = montageComposerFragment.A07;
            if (interfaceC44588Kz8 != null) {
                interfaceC44588Kz8.CGJ(arrayListA15);
            }
            montageComposerFragment.A0z();
        } else {
            c42349K4c.A0Z(c40821JTx, mediaResource, 3);
        }
        c42349K4c.A0S();
    }

    public void A06(boolean z) {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KD6 kd6 = c42349K4c.A1L.A0P;
        kd6.A0D = z;
        if (!z) {
            kd6.A0C.clear();
        }
        C41977Jt8 c41977Jt8 = c42349K4c.A1G;
        C6HZ c6hzA04 = c41977Jt8.A04();
        JZM jzmAl3 = c41977Jt8.A03.A00.A1L.A0G.Al3();
        Iterator it = c41977Jt8.A0A.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0u(it).A0H(c6hzA04, jzmAl3);
        }
        if (c42349K4c.A1D.A0B.A0I.contains(C6HZ.A02)) {
            return;
        }
        boolean z2 = c42349K4c.A1L.A0P.A0D;
        C93814aK c93814aK = c42349K4c.A07;
        if (z2) {
            c93814aK.A02();
        } else {
            c93814aK.A04();
        }
    }
}
