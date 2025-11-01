package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes8.dex */
public final class HUB implements View.OnAttachStateChangeListener {

    /* renamed from: $t */
    public final int f2120$t;
    public final Object A00;

    @NeverInline
    public HUB(Object obj, int i) {
        this.f2120$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        switch (this.f2120$t) {
            case 3:
                HWK hwk = (HWK) this.A00;
                C113475Ty c113475Ty = hwk.A05;
                if (c113475Ty != null) {
                    InterfaceC164477mF interfaceC164477mF = hwk.A06;
                    if (interfaceC164477mF != null) {
                        c113475Ty.A0A(interfaceC164477mF);
                        return;
                    }
                    Preconditions.checkNotNull(interfaceC164477mF);
                } else {
                    Preconditions.checkNotNull(c113475Ty);
                }
                throw C0RU.createAndThrow();
            case 4:
            default:
                return;
            case 5:
                C40896JWz c40896JWz = (C40896JWz) this.A00;
                KEJ kej = c40896JWz.A04;
                kej.A00(c40896JWz.A03, c40896JWz.A00);
                c40896JWz.A00(kej);
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        List list;
        switch (this.f2120$t) {
            case 0:
                ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos = (ViewOnKeyListenerC37369Hos) this.A00;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC37369Hos.A0E;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC37369Hos.A0E = view.getViewTreeObserver();
                    }
                    viewTreeObserver = viewOnKeyListenerC37369Hos.A0E;
                    onGlobalLayoutListener = viewOnKeyListenerC37369Hos.A0D;
                    viewTreeObserver.removeGlobalOnLayoutListener(onGlobalLayoutListener);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                ViewOnKeyListenerC37370Hot viewOnKeyListenerC37370Hot = (ViewOnKeyListenerC37370Hot) this.A00;
                ViewTreeObserver viewTreeObserver3 = viewOnKeyListenerC37370Hot.A0A;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        viewOnKeyListenerC37370Hot.A0A = view.getViewTreeObserver();
                    }
                    viewTreeObserver = viewOnKeyListenerC37370Hot.A0A;
                    onGlobalLayoutListener = viewOnKeyListenerC37370Hot.A09;
                    viewTreeObserver.removeGlobalOnLayoutListener(onGlobalLayoutListener);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                view.removeOnAttachStateChangeListener(this);
                ((InterfaceC880948m) this.A00).ADv(null);
                break;
            case 3:
                HWK hwk = (HWK) this.A00;
                C113475Ty c113475Ty = hwk.A05;
                Preconditions.checkNotNull(c113475Ty);
                InterfaceC164477mF interfaceC164477mF = hwk.A06;
                Preconditions.checkNotNull(interfaceC164477mF);
                c113475Ty.A0B(interfaceC164477mF);
                break;
            case 4:
                C24750yX.A0G(view, 0);
                view.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) this.A00);
                view.removeOnAttachStateChangeListener(this);
                break;
            case 5:
                C40896JWz c40896JWz = (C40896JWz) this.A00;
                KEJ kej = c40896JWz.A04;
                J3V j3v = c40896JWz.A00;
                C40859JVl c40859JVl = c40896JWz.A03;
                if (j3v != null) {
                    kej.A01.remove(j3v.A01, c40859JVl);
                    break;
                }
                break;
            default:
                C40986JaG c40986JaG = (C40986JaG) this.A00;
                C39318Imr c39318Imr = c40986JaG.A01;
                if (c39318Imr != null) {
                    C39319Imt c39319Imt = c40986JaG.A02;
                    c39318Imr.A01(c39319Imt, 3);
                    AbstractC40250J6n abstractC40250J6n = c39319Imt.A01;
                    if (abstractC40250J6n != null && (list = c39319Imt.A0G) != null) {
                        list.remove(abstractC40250J6n);
                    }
                    c39319Imt.A01 = null;
                    break;
                }
                break;
        }
    }
}
