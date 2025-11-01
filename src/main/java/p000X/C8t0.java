package p000X;

import android.view.View;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeTimeout;
import java.util.Map;

/* renamed from: X.8t0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8t0 extends HU3 {

    /* renamed from: $t */
    public final int f552$t;
    public final Object A00;
    public final Object A01;

    public C8t0(Object obj, Object obj2, int i) {
        this.f552$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        if (2 - this.f552$t == 0) {
            C24750yX.A0G(c113475Ty, 0);
            if (c113475Ty.A01 == 1.0d) {
                ((View) this.A00).setVisibility(0);
            }
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        switch (this.f552$t) {
            case 0:
                ((JV8) this.A01).A00();
                break;
            case 2:
                C24750yX.A0G(c113475Ty, 0);
                if (c113475Ty.A01 == 0.0d) {
                    ((View) this.A00).setVisibility(8);
                    break;
                }
                break;
            case 3:
                C9sL c9sL = (C9sL) this.A00;
                if (c9sL != null) {
                    C209179ww c209179ww = (C209179ww) this.A01;
                    if (c209179ww.A03.A0C() && c209179ww.A01.A0C()) {
                        c9sL.A00.A00();
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C209179ww c209179ww;
        C77x c77x;
        C137236bs c137236bs;
        switch (this.f552$t) {
            case 1:
                S3O.A00((S3O) this.A00);
                return;
            case 2:
                C24750yX.A0G(c113475Ty, 0);
                boolean z = ((C38783IZd) this.A01).A00;
                View view = (View) this.A00;
                float f = (float) c113475Ty.A09.A00;
                float fA00 = AbstractC18590mV.A00(f, 0.0f, 1.0f);
                if (!z) {
                    view.setAlpha(fA00);
                    return;
                }
                view.setAlpha(fA00);
                float f2 = (f * 0.2f) + 0.8f;
                view.setScaleX(f2);
                view.setScaleY(f2);
                return;
            case 3:
                c209179ww = (C209179ww) this.A01;
                break;
            case 4:
                c209179ww = (C209179ww) this.A01;
                if (c209179ww.A02.A09.A00 > 0.800000011920929d) {
                    C9sL c9sL = (C9sL) this.A00;
                    if (c9sL != null) {
                        C7ZR c7zr = c9sL.A00;
                        C61Q c61q = c7zr.A01;
                        if (c61q != null) {
                            String strA00 = c9sL.A01;
                            if (strA00 == null) {
                                strA00 = AbstractC93724aA.A00(632);
                            }
                            C61O c61o = c61q.A00;
                            Map map = c61o.A06;
                            if (map.remove(strA00) == null) {
                                C18960nH.A0G(AbstractC93724aA.A00(718), AbstractC93724aA.A00(804));
                            } else {
                                map.remove(strA00);
                                C61P c61p = c61o.A05;
                                synchronized (c61p) {
                                    c77x = c61p.A00;
                                }
                                if (c77x != null && (c137236bs = (C137236bs) c77x.A00.get()) != null) {
                                    AbstractC167517se.A02(c137236bs, HotLikeTimeout.A03);
                                }
                                C61O.A00(c61o);
                            }
                        }
                        c7zr.A00();
                        return;
                    }
                    return;
                }
                break;
            default:
                return;
        }
        C8tC c8tC = c209179ww.A04;
        if (c8tC != null) {
            c8tC.A00(c209179ww);
        }
    }
}
