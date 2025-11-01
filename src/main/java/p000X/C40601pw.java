package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.util.Rational;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.views.rtcomnigridview.RtcOmniGridView;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;
import com.facebook.rtc.views.omnigrid.OmniGridLayoutManager;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.1pw */
/* loaded from: classes2.dex */
public final class C40601pw {
    public int A00;
    public InterfaceC21879Aby A01;
    public C175258Fy A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final FbUserSession A06;
    public final Set A07;

    public C40601pw(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A04 = C273518x.A00(65727);
        this.A03 = C273518x.A00(81999);
        this.A07 = new CopyOnWriteArraySet();
    }

    @NeverInline
    public static final void A00(C40601pw c40601pw) {
        Iterator it = c40601pw.A07.iterator();
        while (it.hasNext()) {
            ((C4JB) it.next()).CK3();
        }
        ((C40561pr) c40601pw.A05.A00.get()).A04(EnumC175668Hv.A0H);
    }

    public final Rational A01() {
        InterfaceC21879Aby interfaceC21879Aby = this.A01;
        if (interfaceC21879Aby == null) {
            return null;
        }
        RtcOmniGridView rtcOmniGridView = (RtcOmniGridView) interfaceC21879Aby;
        if (((List) ((C189628wW) rtcOmniGridView).A02.A04).isEmpty()) {
            return null;
        }
        OmniGridLayoutManager omniGridLayoutManager = rtcOmniGridView.A0H;
        C8H8 c8h8A00 = omniGridLayoutManager.A07;
        if (omniGridLayoutManager.A05.A01 != C190108xP.A00 || c8h8A00.A03 == 0 || c8h8A00.A02 == 0) {
            AbstractC189798wn abstractC189798wn = AbstractC189798wn.A00;
            C8H4 c8h4 = new C8H4(null, abstractC189798wn, abstractC189798wn, abstractC189798wn, abstractC189798wn, abstractC189798wn, abstractC189798wn, null, AbstractC190008xE.A00(C18P.A1Z(rtcOmniGridView.A02)), 12224, false, false, false, true);
            List list = (List) ((C189628wW) rtcOmniGridView).A02.A04;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(C189628wW.A03((C190058xK) it.next(), (Map) ((C189628wW) rtcOmniGridView).A02.A05));
            }
            Context context = rtcOmniGridView.getContext();
            C24750yX.A0C(context);
            GridLayoutInput gridLayoutInput = new GridLayoutInput(arrayListA1R, c8h4.A00(context), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            c8h8A00 = AbstractC190028xH.A00(gridLayoutInput);
            C78353kW c78353kW = C78343kV.A03;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Computed grid layout for pip aspect ratio calculation, input: ");
            sbA0k.append(gridLayoutInput);
            c78353kW.A05(AbstractC165597oP.A00(381), AnonymousClass001.A0Z(c8h8A00, " output: ", sbA0k), new Object[0]);
        }
        Rect rect = new Rect();
        C24750yX.A0G(c8h8A00, 0);
        List list2 = c8h8A00.A09;
        if (!list2.isEmpty()) {
            rect.top = Integer.MAX_VALUE;
            rect.bottom = 0;
            rect.left = Integer.MAX_VALUE;
            rect.right = 0;
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C51033Oir c51033Oir = ((C189998xD) it2.next()).A02;
                int i = c51033Oir.A01;
                if (i > 0 || c51033Oir.A03 > 0 || c51033Oir.A02 > 0 || c51033Oir.A00 > 0) {
                    rect.left = Math.min(rect.left, i);
                    rect.top = Math.min(rect.top, c51033Oir.A03);
                    rect.right = Math.max(rect.right, c51033Oir.A02);
                    rect.bottom = Math.max(rect.bottom, c51033Oir.A00);
                }
            }
        }
        return new Rational(rect.width(), rect.height());
    }

    public final void A02(C4JB c4jb) {
        C24750yX.A0G(c4jb, 0);
        this.A07.add(c4jb);
    }

    public final void A03(C4JB c4jb) {
        C24750yX.A0G(c4jb, 0);
        this.A07.remove(c4jb);
    }

    public final void A04(boolean z) {
        int i = this.A00;
        if (z) {
            if (i == 2) {
                return;
            }
            C0M4 c0m4 = this.A03.A00;
            c0m4.get();
            c0m4.get();
            C03S.A01(C18N.A17(AbstractC56223RyW.A00(15), String.valueOf(i)));
            this.A00 = 2;
            if (i == 1) {
                c0m4.get();
                return;
            }
            C78343kV.A03.A08("PictureInPictureSharedState", "Unexpected previous state=%d", AnonymousClass001.A1Z(2));
        } else if (i == 0) {
            return;
        } else {
            this.A00 = 0;
        }
        A00(this);
    }

    public final boolean A05() {
        int i = this.A00;
        return i == 1 || i == 2;
    }
}
