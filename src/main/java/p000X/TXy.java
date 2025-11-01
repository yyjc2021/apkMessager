package p000X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.xapp.messaging.composer.audio.event.RequestCancelRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestStartRecording;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.Random;

/* loaded from: classes11.dex */
public final class TXy implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f3342$t;
    public final Object A00;

    public TXy(Object obj, int i) {
        this.f3342$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0186  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zDispatchTouchEvent;
        C89744Gn c89744Gn;
        C170877yM c170877yM;
        ComposerEvent composerEvent;
        Integer num;
        String str;
        Integer num2;
        switch (this.f3342$t) {
            case 0:
                THE the = (THE) this.A00;
                C24750yX.A0F(motionEvent);
                Rect rect = the.A00;
                float f = rect.left;
                float f2 = rect.top;
                motionEvent.offsetLocation(f, f2);
                zDispatchTouchEvent = the.A02.dispatchTouchEvent(motionEvent);
                motionEvent.offsetLocation(-f, -f2);
                if (motionEvent.getAction() == 0) {
                    the.A02();
                }
                return zDispatchTouchEvent;
            case 1:
                ((C57336Sla) this.A00).A02();
                Rect rectA0Y = AbstractC36435HSq.A0Y();
                if (view.getTouchDelegate() != null) {
                    view.getTouchDelegate().onTouchEvent(motionEvent);
                    return true;
                }
                if (!(view instanceof ViewGroup)) {
                    return true;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    childAt.getHitRect(rectA0Y);
                    if (C18P.A1R(rectA0Y, motionEvent) && childAt.dispatchTouchEvent(motionEvent)) {
                        return true;
                    }
                }
                return true;
            default:
                int action = motionEvent.getAction();
                if (action != 0) {
                    zDispatchTouchEvent = false;
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3) {
                                C56629SMl c56629SMl = (C56629SMl) this.A00;
                                C24750yX.A0F(view);
                                Random random = C56629SMl.A0i;
                                AbstractC36438HSt.A1D(view, false);
                                c56629SMl.A0T = C0RG.A00;
                                C89744Gn c89744Gn2 = c56629SMl.A0I;
                                if (c89744Gn2 != null) {
                                    C170877yM c170877yM2 = new C170877yM();
                                    c170877yM2.A02(RequestCancelRecording.A03);
                                    c89744Gn2.A00(c170877yM2);
                                }
                                C113475Ty c113475Ty = c56629SMl.A0L;
                                if (c113475Ty != null) {
                                    c113475Ty.A03();
                                    c113475Ty.A02();
                                    return true;
                                }
                            }
                            return zDispatchTouchEvent;
                        }
                        C56629SMl c56629SMl2 = (C56629SMl) this.A00;
                        boolean zA09 = C56629SMl.A09(motionEvent, c56629SMl2.A0S, c56629SMl2);
                        if (c56629SMl2.A0T == C0RG.A00) {
                            return true;
                        }
                        boolean z = c56629SMl2.A0c;
                        if (zA09) {
                            if (z) {
                                return true;
                            }
                            if (C56629SMl.A0A(c56629SMl2)) {
                                c56629SMl2.A0T = C0RG.A0N;
                                c56629SMl2.A0K.setTextColor(c56629SMl2.A06);
                                C56629SMl.A05(c56629SMl2);
                            } else {
                                Integer num3 = C0RG.A01;
                                c56629SMl2.A0T = num3;
                                c56629SMl2.A0T = num3;
                                C56629SMl.A08(c56629SMl2);
                                C113475Ty c113475Ty2 = c56629SMl2.A0L;
                                if (c113475Ty2 != null) {
                                    c113475Ty2.A07(0.8d);
                                }
                            }
                            c56629SMl2.A0c = true;
                            return true;
                        }
                        if (!z) {
                            return true;
                        }
                        c56629SMl2.A0c = false;
                        c56629SMl2.A0K.setTextColor(c56629SMl2.A05);
                        if (C56629SMl.A0A(c56629SMl2)) {
                            C56629SMl.A04(c56629SMl2);
                            num2 = C0RG.A0Y;
                        } else {
                            num2 = C0RG.A0C;
                            c56629SMl2.A0T = num2;
                            C56629SMl.A07(c56629SMl2);
                            C113475Ty c113475Ty3 = c56629SMl2.A0L;
                            if (c113475Ty3 != null) {
                                c113475Ty3.A04();
                            }
                        }
                        c56629SMl2.A0T = num2;
                        return true;
                        str = "recordButtonSpring";
                    } else {
                        C56629SMl c56629SMl3 = (C56629SMl) this.A00;
                        C24750yX.A0F(view);
                        Random random2 = C56629SMl.A0i;
                        AbstractC36438HSt.A1D(view, false);
                        C56629SMl.A06(c56629SMl3);
                        boolean zA092 = C56629SMl.A09(motionEvent, c56629SMl3.A0S, c56629SMl3);
                        boolean zA1T = C18O.A1T(((C273418w.A00(c56629SMl3.A0F) - c56629SMl3.A08) > 500L ? 1 : ((C273418w.A00(c56629SMl3.A0F) - c56629SMl3.A08) == 500L ? 0 : -1)));
                        if (zA092) {
                            if (zA1T) {
                                Integer num4 = c56629SMl3.A0T;
                                if (num4 == C0RG.A01 || num4 == C0RG.A0C || num4 == C0RG.A0N) {
                                    c56629SMl3.A0T = C0RG.A00;
                                    C56629SMl.A02(c56629SMl3);
                                    c56629SMl3.A0J.setVisibility(8);
                                    c56629SMl3.A0S.setVisibility(4);
                                    c56629SMl3.A0e = true;
                                    c56629SMl3.A0A.setVisibility(0);
                                    C113475Ty c113475Ty4 = c56629SMl3.A0M;
                                    str = "redSpring";
                                    if (c113475Ty4 != null) {
                                        c113475Ty4.A05 = false;
                                        c113475Ty4.A07(c56629SMl3.A00);
                                        c56629SMl3.A09.setVisibility(8);
                                        c56629SMl3.A0E(0.0d);
                                        c56629SMl3.postDelayed(new Tu7(c56629SMl3), 500L);
                                        return true;
                                    }
                                }
                                num = C0RG.A00;
                            }
                            C56629SMl.A06(c56629SMl3);
                            num = !zA092 ? C0RG.A0j : C0RG.A0u;
                        } else if (zA1T) {
                            num = C0RG.A00;
                        } else {
                            C56629SMl.A06(c56629SMl3);
                            if (!zA092) {
                            }
                        }
                        c56629SMl3.A0T = num;
                        c89744Gn = c56629SMl3.A0I;
                        if (c89744Gn == null) {
                            return true;
                        }
                        c170877yM = new C170877yM();
                        composerEvent = RequestCancelRecording.A03;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C56629SMl c56629SMl4 = (C56629SMl) this.A00;
                C24750yX.A0F(view);
                Random random3 = C56629SMl.A0i;
                AbstractC36438HSt.A1D(view, true);
                if (!C56629SMl.A09(motionEvent, c56629SMl4.A0S, c56629SMl4)) {
                    return true;
                }
                c56629SMl4.A08 = C273418w.A00(c56629SMl4.A0F);
                boolean zA1S = AbstractC93754aD.A1S(((C273418w.A00(c56629SMl4.A0F) - c56629SMl4.A07) > 500L ? 1 : ((C273418w.A00(c56629SMl4.A0F) - c56629SMl4.A07) == 500L ? 0 : -1)));
                c56629SMl4.A07 = C273418w.A00(c56629SMl4.A0F);
                if (zA1S) {
                    return true;
                }
                c56629SMl4.A0T = C0RG.A01;
                c89744Gn = c56629SMl4.A0I;
                if (c89744Gn == null) {
                    return true;
                }
                c170877yM = new C170877yM();
                composerEvent = RequestStartRecording.A03;
                c170877yM.A02(composerEvent);
                c89744Gn.A00(c170877yM);
                return true;
        }
    }
}
