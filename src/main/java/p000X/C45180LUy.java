package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.LUy */
/* loaded from: classes9.dex */
public final class C45180LUy extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay {
    public float A00;
    public int A01;
    public int A02;
    public Context A03;
    public GestureDetector A04;
    public C48210Mvz A05;
    public MW3 A06;
    public ViewOnTouchListenerC45174LUs A07;
    public N14 A08;
    public OZ4 A09;
    public String A0A;

    public static void A00(C45180LUy c45180LUy, Iterator it) {
        ((InterfaceC44638Kzx) it.next()).CI7(c45180LUy.A0A);
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onSetChromeTitle(String str) {
        C24750yX.A0G(str, 0);
        OZ4 oz4 = this.A09;
        if (oz4 != null) {
            oz4.BmZ();
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onTouchEvent(View view, MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        this.A04.onTouchEvent(motionEvent);
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onUrlMayChange(String str) {
        C48210Mvz c48210Mvz = this.A05;
        if ((c48210Mvz == null && this.A06 == null) || C24750yX.areEqual(str, this.A0A)) {
            return;
        }
        this.A0A = str;
        if (c48210Mvz != null) {
            InterfaceC44638Kzx interfaceC44638Kzx = c48210Mvz.A05;
            if (interfaceC44638Kzx != null) {
                interfaceC44638Kzx.CI7(str);
            }
            List list = c48210Mvz.A0M;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    A00(this, it);
                }
            }
            List list2 = c48210Mvz.A0K;
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    A00(this, it2);
                }
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    A00(this, it3);
                }
            }
        }
        MW3 mw3 = this.A06;
        if (mw3 != null) {
            List list3 = mw3.A0A;
            if (list3 != null) {
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    A00(this, it4);
                }
            }
            List list4 = mw3.A0C;
            if (list4 != null) {
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    A00(this, it5);
                }
            }
            List list5 = mw3.A0B;
            if (list5 != null) {
                Iterator it6 = list5.iterator();
                while (it6.hasNext()) {
                    A00(this, it6);
                }
            }
        }
    }
}
