package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.JzC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42193JzC implements View.OnClickListener {
    public Context A00;
    public C273418w A01;
    public C6IC A02;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(-2079793440);
        Context context = this.A00;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        Context context2 = c41681s6A0L.A0C;
        CallerContext callerContextA00 = CallerContext.A00(context2);
        Activity activityA00 = C0A0.A00(context);
        if (callerContextA00 == null || activityA00 == null) {
            i = 719189544;
        } else {
            boolean zAc7 = C273418w.A0B(this.A01).Ac7(AbstractC1735188k.A00, false);
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context2);
            JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
            jyrA00.A01 = activityA00;
            C24750yX.A0G(fbUserSessionA0G, 1);
            IK6 ik6 = new IK6();
            ik6.A00 = fbUserSessionA0G;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jyrA00.A0F = ik6;
            C38673IUo c38673IUo = new C38673IUo();
            IJ5 ij5 = new IJ5(c38673IUo, c41681s6A0L, 0, 0);
            String[] strArr = {"fbUserSession", "isGroot", "isLowLatencyEnabled", "richVideoPlayerEventBus"};
            ij5.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            ij5.A02 = bitSetA1D;
            ij5.A01 = c38673IUo;
            ij5.A00 = c41681s6A0L;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38673IUo.A00 = fbUserSessionA0G;
            bitSetA1D.set(0);
            c38673IUo.A02 = zAc7;
            bitSetA1D.set(2);
            c38673IUo.A01 = this.A02;
            bitSetA1D.set(3);
            bitSetA1D.set(1);
            AbstractC88894Cm.A02(bitSetA1D, strArr);
            ij5.A0D();
            jyrA00.A0E = ij5.A01;
            jyrA00.A01(callerContextA00).A02();
            i = -36680799;
        }
        C0DX.A0B(i, iA05);
    }
}
