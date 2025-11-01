package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7t9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7t9 {
    public View A00;
    public InterfaceC21908AcS A01;
    public boolean A02;
    public final GestureDetector A03;
    public final C273418w A04;
    public final boolean A05;
    public final boolean A06;

    public C7t9(final Context context, final InterfaceC22181AhA interfaceC22181AhA, final InterfaceC22136AgM interfaceC22136AgM, final InterfaceC22137AgN interfaceC22137AgN, boolean z, boolean z2) {
        C24750yX.A0G(context, 1);
        this.A06 = z;
        this.A05 = z2;
        this.A04 = C273318u.A01(context, 65552);
        this.A03 = new C184748mW(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.7tB
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                C7t9 c7t9 = this;
                InterfaceC21908AcS interfaceC21908AcS = c7t9.A01;
                if (interfaceC21908AcS != null) {
                    InterfaceC22136AgM interfaceC22136AgM2 = interfaceC22136AgM;
                    if (interfaceC22136AgM2 != null && interfaceC22136AgM2.BVO(interfaceC21908AcS)) {
                        interfaceC22136AgM2.C1R(interfaceC21908AcS);
                        c7t9.A01 = null;
                        c7t9.A00 = null;
                        return true;
                    }
                    c7t9.A01 = null;
                    c7t9.A00 = null;
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                View view;
                C24750yX.A0G(motionEvent, 0);
                C7t9 c7t9 = this;
                InterfaceC21908AcS interfaceC21908AcS = c7t9.A01;
                if (interfaceC21908AcS == null || (view = c7t9.A00) == null) {
                    return;
                }
                InterfaceC22137AgN interfaceC22137AgN2 = interfaceC22137AgN;
                if (interfaceC22137AgN2 != null && interfaceC22137AgN2.BVO(interfaceC21908AcS)) {
                    FbUserSession fbUserSession = C19p.A07;
                    interfaceC22137AgN2.CDX(context, motionEvent, view, C273418w.A04(c7t9.A04), interfaceC21908AcS);
                }
                c7t9.A01 = null;
                c7t9.A00 = null;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                View view;
                InterfaceC22181AhA interfaceC22181AhA2;
                C7t9 c7t9 = this;
                InterfaceC21908AcS interfaceC21908AcS = c7t9.A01;
                if (interfaceC21908AcS != null && (view = c7t9.A00) != null) {
                    if ((!c7t9.A06 || c7t9.A02) && (interfaceC22181AhA2 = interfaceC22181AhA) != null && interfaceC22181AhA2.BVO(interfaceC21908AcS)) {
                        interfaceC22181AhA2.Bud(context, view, interfaceC21908AcS);
                        c7t9.A01 = null;
                        c7t9.A00 = null;
                        return true;
                    }
                    c7t9.A01 = null;
                    c7t9.A00 = null;
                }
                return false;
            }
        });
    }

    public final boolean A00(MotionEvent motionEvent, View view, InterfaceC21908AcS interfaceC21908AcS) {
        boolean zOnTouchEvent = true;
        C24750yX.A0G(interfaceC21908AcS, 1);
        this.A01 = interfaceC21908AcS;
        this.A00 = view;
        if (this.A06 && motionEvent.getAction() == 0) {
            this.A02 = true;
        } else {
            zOnTouchEvent = this.A03.onTouchEvent(motionEvent);
            if (motionEvent.getAction() == 3) {
                this.A01 = null;
                this.A00 = null;
                return zOnTouchEvent;
            }
        }
        return zOnTouchEvent;
    }
}
