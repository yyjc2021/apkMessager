package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import com.facebook.xapp.messaging.composer.theme.customization.event.OpenThemeCustomizationEvent;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6pG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144706pG extends GestureDetector.SimpleOnGestureListener implements InterfaceC162947je, InterfaceC162957jf {
    public final FbUserSession A00;
    public final C144666pC A01;
    public final C144676pD A02;
    public final List A03;
    public final List A04;

    public C144706pG(FbUserSession fbUserSession, C144666pC c144666pC, C144676pD c144676pD) {
        this.A00 = fbUserSession;
        this.A01 = c144666pC;
        this.A02 = c144676pD;
        this.A03 = AbstractC061004r.A0C(new InterfaceC162947je[]{null, c144676pD});
        this.A04 = AbstractC061004r.A0C(new InterfaceC162957jf[]{null, c144676pD});
    }

    @Override // p000X.InterfaceC162947je
    public void CxB(Capabilities capabilities) {
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            ((InterfaceC162947je) it.next()).CxB(capabilities);
        }
    }

    @Override // p000X.InterfaceC162957jf
    public void D6b(View view) {
        C24750yX.A0G(view, 0);
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            ((InterfaceC162957jf) it.next()).D6b(view);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return (this.A01 == null && this.A02 == null) ? false : true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        C144676pD c144676pD = this.A02;
        if (c144676pD != null) {
            C1BN.A0A();
            if (c144676pD.A00.A00(6) && C18N.A1X(C1CO.A08(), 2342158843192813882L)) {
                C4H5 c4h5 = c144676pD.A02;
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                OpenThemeCustomizationEvent openThemeCustomizationEvent = new OpenThemeCustomizationEvent();
                openThemeCustomizationEvent.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4h5.ARf(openThemeCustomizationEvent);
                View view = (View) c144676pD.A01.A00.get();
                if (view != null) {
                    view.post(new KTR(view));
                }
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        C144666pC c144666pC = this.A01;
        if (c144666pC == null) {
            return false;
        }
        c144666pC.A00.ARf(DeactivatePluginsAndSoftInputEvent.A03);
        return true;
    }
}
