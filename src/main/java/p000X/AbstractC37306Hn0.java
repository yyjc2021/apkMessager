package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.inspiration.view.InspirationGestureHandlingLayout;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hn0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37306Hn0 extends FrameLayout {
    public float A00;
    public float A01;
    public int A02;
    public GestureDetector A03;
    public JYP A04;
    public JYP A05;
    public Integer A06;
    public Integer A07;
    public Set A08;
    public Set A09;
    public Set A0A;
    public Set A0B;
    public Set A0C;
    public Set A0D;
    public Set A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public C30288EGs A0I;
    public JYQ A0J;

    public static final void A00(MotionEvent motionEvent, AbstractC37306Hn0 abstractC37306Hn0) {
        Set<InterfaceC44432Kwa> set = abstractC37306Hn0.A0C;
        for (InterfaceC44432Kwa interfaceC44432Kwa : set) {
            if (set.contains(interfaceC44432Kwa)) {
                interfaceC44432Kwa.CRw(motionEvent);
            }
        }
    }

    public static void A01(InspirationGestureHandlingLayout inspirationGestureHandlingLayout) {
        Integer num = C0RG.A00;
        inspirationGestureHandlingLayout.A07 = num;
        inspirationGestureHandlingLayout.A06 = num;
        inspirationGestureHandlingLayout.A0D = Collections.newSetFromMap(new ConcurrentHashMap());
        inspirationGestureHandlingLayout.A0B = Collections.newSetFromMap(new ConcurrentHashMap());
        inspirationGestureHandlingLayout.A0E = Collections.newSetFromMap(new ConcurrentHashMap());
        inspirationGestureHandlingLayout.A08 = Collections.newSetFromMap(new ConcurrentHashMap());
        inspirationGestureHandlingLayout.A0C = Collections.newSetFromMap(new ConcurrentHashMap());
        inspirationGestureHandlingLayout.A0A = Collections.newSetFromMap(new ConcurrentHashMap());
        inspirationGestureHandlingLayout.A09 = Collections.newSetFromMap(new ConcurrentHashMap());
        A02(inspirationGestureHandlingLayout);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        inspirationGestureHandlingLayout.A01 = true;
    }

    public static final void A02(AbstractC37306Hn0 abstractC37306Hn0) {
        Context context = abstractC37306Hn0.getContext();
        abstractC37306Hn0.A03 = new GestureDetector(context, new C37836HyV(AbstractC165637oT.A0G(context), abstractC37306Hn0));
        Set set = abstractC37306Hn0.A0B;
        C24750yX.A0B(set);
        abstractC37306Hn0.A04 = new JYP(context, new C39258Ikc(abstractC37306Hn0, set));
        Set set2 = abstractC37306Hn0.A0E;
        C24750yX.A0B(set2);
        JYP jyp = new JYP(context, new C39258Ikc(abstractC37306Hn0, set2));
        abstractC37306Hn0.A05 = jyp;
        jyp.A08 = 0;
        abstractC37306Hn0.A0J = new JYQ(context, new KFV(abstractC37306Hn0));
        JYP jyp2 = abstractC37306Hn0.A04;
        if (jyp2 == null) {
            C24750yX.A0O("scaleGestureDetector");
            throw C0RU.createAndThrow();
        }
        jyp2.A0B = false;
        C30288EGs c30288EGs = new C30288EGs(context);
        abstractC37306Hn0.A0I = c30288EGs;
        Integer[] numArr = {C0RG.A0C, C0RG.A0N, C0RG.A00, C0RG.A01};
        c30288EGs.A04 = 0;
        int i = 0;
        do {
            Integer num = numArr[i];
            if (num != null) {
                c30288EGs.A04 = AbstractC30289EGt.A00(num) | c30288EGs.A04;
            }
            i++;
        } while (i < 4);
        abstractC37306Hn0.A02 = AbstractC36437HSs.A08(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A03(MotionEvent motionEvent) {
        JYP jyp;
        Integer num;
        String str;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A00 = motionEvent.getRawX();
            this.A01 = motionEvent.getRawY();
            this.A0F = false;
        }
        if (!this.A0F) {
            float rawX = this.A00 - motionEvent.getRawX();
            float rawY = this.A01 - motionEvent.getRawY();
            double d = (rawX * rawX) + (rawY * rawY);
            int i = this.A02;
            if (d > i * i) {
                this.A0G = AbstractC93754aD.A1S((Math.abs(rawY) > Math.abs(rawX) ? 1 : (Math.abs(rawY) == Math.abs(rawX) ? 0 : -1)));
                this.A0F = true;
            }
        }
        if (this.A0H && action == 1 && this.A07 == C0RG.A0C) {
            this.A07 = C0RG.A00;
        }
        if (this.A07 == C0RG.A0C) {
            AbstractC36439HSu.A19(this);
            jyp = this.A04;
            if (jyp != null) {
                str = "scaleGestureDetector";
            } else {
                jyp.A01(motionEvent);
                if (this.A0E.isEmpty()) {
                    num = this.A07;
                    if (num != C0RG.A01) {
                        return true;
                    }
                    if (action == 1 && num == C0RG.A0N && !this.A0C.isEmpty()) {
                        A00(motionEvent, this);
                        this.A07 = C0RG.A00;
                    }
                    GestureDetector gestureDetector = this.A03;
                    if (gestureDetector == null) {
                        str = "gestureDetector";
                    } else {
                        gestureDetector.onTouchEvent(motionEvent);
                        C30288EGs c30288EGs = this.A0I;
                        if (c30288EGs != null) {
                            C30288EGs.A02(motionEvent, c30288EGs);
                            return false;
                        }
                        str = "dragDetector";
                    }
                } else {
                    JYP jyp2 = this.A05;
                    if (jyp2 == null) {
                        str = "zoomCropScaleGestureDetector";
                    } else {
                        jyp2.A01(motionEvent);
                        if (this.A07 == C0RG.A01 && this.A06 == C0RG.A0N) {
                            this.A06 = C0RG.A00;
                            A00(motionEvent, this);
                        }
                        num = this.A07;
                        if (num != C0RG.A01) {
                        }
                    }
                }
            }
        } else {
            JYQ jyq = this.A0J;
            if (jyq == null) {
                str = "rotateGestureDetector";
            } else {
                jyq.A01(motionEvent);
                AbstractC36439HSu.A19(this);
                jyp = this.A04;
                if (jyp != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A04(InterfaceC44254Ktb interfaceC44254Ktb) {
        C24750yX.A0G(interfaceC44254Ktb, 0);
        this.A09.add(interfaceC44254Ktb);
    }

    public final void A05(InterfaceC44254Ktb interfaceC44254Ktb) {
        C24750yX.A0G(interfaceC44254Ktb, 0);
        this.A09.remove(interfaceC44254Ktb);
    }

    public final void A06(InterfaceC44432Kwa interfaceC44432Kwa) {
        C24750yX.A0G(interfaceC44432Kwa, 0);
        this.A0C.add(interfaceC44432Kwa);
    }

    public final void A07(InterfaceC44432Kwa interfaceC44432Kwa) {
        C24750yX.A0G(interfaceC44432Kwa, 0);
        this.A0C.remove(interfaceC44432Kwa);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            ((InterfaceC44254Ktb) it.next()).C9l(motionEvent);
        }
        return A03(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int iA09 = AbstractC165627oS.A09(motionEvent, 1779392830);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            z = true;
        } else {
            z = false;
            if (motionEvent.getPointerCount() < 2) {
            }
        }
        Integer num = this.A07;
        if ((num == C0RG.A01 || num == C0RG.A0C) && z) {
            Set<InterfaceC44550KyW> set = this.A0E;
            if (!set.isEmpty()) {
                for (InterfaceC44550KyW interfaceC44550KyW : set) {
                    if (set.contains(interfaceC44550KyW)) {
                        interfaceC44550KyW.CGK();
                    }
                }
            }
        }
        boolean z2 = motionEvent.getAction() == 0 || A03(motionEvent);
        C0DX.A0B(172192951, iA09);
        return z2;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        throw AnonymousClass001.A0q("This class handles its own touch overriding, hence does not support setting a touch listener.");
    }
}
