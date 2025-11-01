package p000X;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.orca.R;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tz6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59875Tz6 implements Function3 {
    public final /* synthetic */ InterfaceC60058U5s A00;
    public final /* synthetic */ TDQ A01;
    public final /* synthetic */ U7V A02;
    public final /* synthetic */ UCC A03;

    public C59875Tz6(InterfaceC60058U5s interfaceC60058U5s, TDQ tdq, U7V u7v, UCC ucc) {
        this.A01 = tdq;
        this.A03 = ucc;
        this.A00 = interfaceC60058U5s;
        this.A02 = u7v;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0174  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        float refreshRate;
        U99 u99 = (U99) obj;
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj2, obj3);
        U7V u7v = this.A02;
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960SgA0R;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        Object obj4 = C10950Sf.A00;
        Object obj5 = objA0G;
        if (objA0G == obj4) {
            C59819TyB c59819TyBA00 = C59819TyB.A00(u7v, 15);
            SkQ skQ = new SkQ();
            skQ.A01 = u99;
            skQ.A02 = c59819TyBA00;
            skQ.A00 = AbstractC56237Ryl.A03();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C11000Sk.A0n(c11000Sk, skQ);
            obj5 = skQ;
        }
        SkQ skQ2 = (SkQ) obj5;
        Object objA0G2 = C11000Sk.A0G(c11000Sk);
        if (objA0G2 == obj4) {
            C58719TbW c58719TbW = new C58719TbW();
            c58719TbW.A01 = skQ2;
            C56375S3u c56375S3u = AbstractC57734SuI.A00;
            c58719TbW.A00 = C56375S3u.A02();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA0G2 = new TLB(c58719TbW);
            C11000Sk.A0n(c11000Sk, objA0G2);
        }
        TLB tlb = (TLB) objA0G2;
        TDQ tdq = this.A01;
        if (tdq != null) {
            interfaceC10960SgA0R.DCf(1743490539);
            interfaceC10960SgA0R.DCf(887527095);
            Object obj6 = AbstractC57746SuU.A00;
            if (obj6 != null) {
                interfaceC10960SgA0R.DCf(1345648624);
            } else {
                interfaceC10960SgA0R.DCf(1345697697);
                View view = (View) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A02);
                boolean zAEg = interfaceC10960SgA0R.AEg(view);
                Object objA0G3 = C11000Sk.A0G(c11000Sk);
                Object obj7 = objA0G3;
                if (zAEg || objA0G3 == obj4) {
                    Object tag = view.getTag(R.id._name_removed__res_0x7f0b0529);
                    if (tag instanceof U7R) {
                        U7R u7r = (U7R) tag;
                        U7R u7r2 = u7r;
                        if (u7r == null) {
                            RunnableC59745Twg runnableC59745Twg = new RunnableC59745Twg();
                            runnableC59745Twg.A01 = view;
                            runnableC59745Twg.A03 = new PriorityQueue(11, new C56262RzE(0));
                            runnableC59745Twg.A00 = Choreographer.getInstance();
                            runnableC59745Twg.A02 = new TZT();
                            if (RunnableC59745Twg.A07 == 0) {
                                Display display = view.getDisplay();
                                if (view.isInEditMode() || display == null) {
                                    refreshRate = 60.0f;
                                    RunnableC59745Twg.A07 = (long) (1.0E9f / refreshRate);
                                } else {
                                    refreshRate = display.getRefreshRate();
                                    if (refreshRate < 30.0f) {
                                    }
                                    RunnableC59745Twg.A07 = (long) (1.0E9f / refreshRate);
                                }
                            }
                            view.addOnAttachStateChangeListener(runnableC59745Twg);
                            if (view.isAttachedToWindow()) {
                                runnableC59745Twg.onViewAttachedToWindow(view);
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            view.setTag(R.id._name_removed__res_0x7f0b0529, runnableC59745Twg);
                            u7r2 = runnableC59745Twg;
                        }
                        C11000Sk.A0n(c11000Sk, u7r2);
                        obj7 = u7r2;
                    }
                }
                obj6 = (U7R) obj7;
            }
            C11000Sk.A0p(c11000Sk, false);
            C11000Sk.A0p(c11000Sk, false);
            Object[] objArr = {tdq, skQ2, tlb, obj6};
            boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960SgA0R, tlb, interfaceC10960SgA0R.AEg(tdq), interfaceC10960SgA0R.AEi(skQ2)) | interfaceC10960SgA0R.AEi(obj6);
            Object objA0G4 = C11000Sk.A0G(c11000Sk);
            if (zA1S || objA0G4 == obj4) {
                objA0G4 = new C59828TyK(5, obj6, tlb, skQ2, tdq);
                C11000Sk.A0n(c11000Sk, objA0G4);
            }
            TUE.A03(interfaceC10960SgA0R, (Function1) objA0G4, objArr);
        } else {
            interfaceC10960SgA0R.DCf(1744076749);
        }
        C11000Sk.A0p(c11000Sk, false);
        UCC ucc = this.A03;
        if (tdq != null) {
            TraversablePrefetchStateModifierElement traversablePrefetchStateModifierElement = new TraversablePrefetchStateModifierElement();
            traversablePrefetchStateModifierElement.A00 = tdq;
            UCC uccA0X = AbstractC56225RyY.A0X(ucc, traversablePrefetchStateModifierElement);
            if (uccA0X != null) {
                ucc = uccA0X;
            }
        }
        boolean zAEg2 = interfaceC10960SgA0R.AEg(skQ2);
        InterfaceC60058U5s interfaceC60058U5s = this.A00;
        boolean zAEg3 = zAEg2 | interfaceC10960SgA0R.AEg(interfaceC60058U5s);
        Object objA0G5 = C11000Sk.A0G(c11000Sk);
        if (zAEg3 || objA0G5 == obj4) {
            objA0G5 = new C59840TyW(interfaceC60058U5s, skQ2, 1);
            C11000Sk.A0n(c11000Sk, objA0G5);
        }
        TIp.A00(interfaceC10960SgA0R, ucc, tlb, (Function2) objA0G5, 8, 0);
        return C0Es.A00;
    }
}
