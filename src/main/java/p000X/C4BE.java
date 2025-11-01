package p000X;

import android.content.Context;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.p103ui.FbFrameLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4BE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4BE extends FbFrameLayout {
    public final FbUserSession A00;
    public final C0K4 A01;

    @NeverInline
    public C4BE(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC89444Fd interfaceC89444Fd) {
        super(context);
        this.A00 = fbUserSession;
        this.A01 = AnonymousClass016.A00(C0RG.A0C, new C22368AkU(46, context, c0x0, this, interfaceC89444Fd));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        TRr tRr = (TRr) this.A01.getValue();
        C24750yX.A0G(this.A00, 0);
        if (!tRr.A00) {
            TLN tln = tRr.A0A;
            C6Z0 c6z0 = tRr.A08;
            SHS shs = tRr.A09;
            C27575Cxt c27575Cxt = tRr.A07;
            C58424TEs c58424TEs = tRr.A06;
            C24750yX.A0G(c6z0, 0);
            C18P.A1J(shs, c27575Cxt);
            C24750yX.A0G(c58424TEs, 4);
            tln.A05 = c6z0;
            tln.A06 = shs;
            tln.A02 = c27575Cxt;
            tln.A01 = c58424TEs;
            ((C4ZV) tln.A09.getValue()).D5I(c58424TEs.A00());
            tRr.A00 = true;
        }
        return ((C4ZV) tRr.A0A.A09.getValue()).C9m(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1822318448);
        C24750yX.A0G(motionEvent, 0);
        TRr tRr = (TRr) this.A01.getValue();
        C24750yX.A0G(this.A00, 0);
        boolean zCae = ((C4ZV) tRr.A0A.A09.getValue()).Cae(motionEvent, this);
        C0DX.A0B(-1249944, iA05);
        return zCae;
    }
}
