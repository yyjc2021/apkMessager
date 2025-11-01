package androidx.compose.p002ui.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC36434HSp;
import p000X.AbstractC43451vZ;
import p000X.AbstractC56224RyX;
import p000X.AbstractC57432SnB;
import p000X.AbstractC58316T9g;
import p000X.AbstractC58466THk;
import p000X.AbstractC58467THl;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C18N;
import p000X.C22460Am0;
import p000X.C22476AmG;
import p000X.C24750yX;
import p000X.C43161ux;
import p000X.C56373S3s;
import p000X.C57101Sds;
import p000X.C57306Skt;
import p000X.C57316SlF;
import p000X.C57327SlQ;
import p000X.C58348TBa;
import p000X.C58567TSv;
import p000X.C58572TUr;
import p000X.C59557TsM;
import p000X.C59567Tsa;
import p000X.HTW;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC60178UCi;
import p000X.S7C;
import p000X.T9h;
import p000X.TGG;
import p000X.TGV;
import p000X.THB;
import p000X.THI;
import p000X.TNO;
import p000X.TNS;
import p000X.TUF;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class AndroidContentCaptureManager implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {
    public long A00;
    public Handler A01;
    public THB A02;
    public C56373S3s A03;
    public AndroidComposeView A04;
    public C58348TBa A05;
    public THI A06;
    public Integer A07;
    public Runnable A08;
    public List A09;
    public Function0 A0A;
    public InterfaceC43091uq A0B;
    public boolean A0C;
    public boolean A0D;

    private final void A00() {
        THI thi = this.A06;
        if (thi == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        List list = this.A09;
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C57316SlF c57316SlF = (C57316SlF) list.get(i);
            int iIntValue = c57316SlF.A03.intValue();
            if (iIntValue == 0) {
                C57101Sds c57101Sds = c57316SlF.A02;
                if (c57101Sds != null) {
                    thi.A04((ViewStructure) c57101Sds.A00);
                }
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                AutofillId autofillIdA01 = thi.A01(c57316SlF.A00);
                if (autofillIdA01 != null) {
                    thi.A05(autofillIdA01);
                }
            }
        }
        thi.A03();
        list.clear();
    }

    public static final void A01(AndroidContentCaptureManager androidContentCaptureManager, int i) {
        List list = androidContentCaptureManager.A09;
        long j = androidContentCaptureManager.A00;
        Integer num = C0RG.A01;
        C57316SlF c57316SlF = new C57316SlF();
        c57316SlF.A00 = i;
        c57316SlF.A01 = j;
        c57316SlF.A03 = num;
        c57316SlF.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c57316SlF);
    }

    public static final void A02(AndroidContentCaptureManager androidContentCaptureManager, C58348TBa c58348TBa, C58572TUr c58572TUr) {
        androidContentCaptureManager.A06(c58572TUr, new C22476AmG(0, androidContentCaptureManager, c58348TBa));
        List listA0A = c58572TUr.A0A(false, true);
        int size = listA0A.size();
        for (int i = 0; i < size; i++) {
            C58572TUr c58572TUr2 = (C58572TUr) listA0A.get(i);
            if (androidContentCaptureManager.A07().A03(c58572TUr2.A02)) {
                C56373S3s c56373S3s = androidContentCaptureManager.A03;
                if (c56373S3s.A03(c58572TUr2.A02)) {
                    Object objA02 = c56373S3s.A02(c58572TUr2.A02);
                    if (objA02 == null) {
                        throw AnonymousClass001.A0P("node not present in pruned tree before this change");
                    }
                    A02(androidContentCaptureManager, (C58348TBa) objA02, c58572TUr2);
                } else {
                    continue;
                }
            }
        }
    }

    public static final void A03(AndroidContentCaptureManager androidContentCaptureManager, C58572TUr c58572TUr, int i) {
        TGV tgvA00;
        Function1 function1;
        C57101Sds c57101SdsA02;
        String strA01;
        Function1 function12;
        if (androidContentCaptureManager.A06 != null) {
            C59567Tsa c59567Tsa = c58572TUr.A05;
            Object objA01 = AbstractC58467THl.A01(c59567Tsa, T9h.A0J);
            Integer num = androidContentCaptureManager.A07;
            Integer num2 = C0RG.A00;
            if (num == num2 && C24750yX.areEqual(objA01, true)) {
                TGV tgvA002 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0Q);
                if (tgvA002 != null && (function12 = (Function1) tgvA002.A01) != null) {
                    function12.invoke(false);
                }
            } else if (androidContentCaptureManager.A07 == C0RG.A01 && C24750yX.areEqual(objA01, false) && (tgvA00 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0Q)) != null && (function1 = (Function1) tgvA00.A01) != null) {
                function1.invoke(true);
            }
            int i2 = c58572TUr.A02;
            THI thi = androidContentCaptureManager.A06;
            if (thi != null && Build.VERSION.SDK_INT >= 29) {
                AutofillId autofillId = androidContentCaptureManager.A04.getAutofillId();
                if ((c58572TUr.A09() == null || (autofillId = thi.A01(r0.A02)) != null) && (c57101SdsA02 = thi.A02(autofillId, i2)) != null && !C59567Tsa.A00(c59567Tsa, T9h.A0P)) {
                    Bundle extras = ((ViewStructure) c57101SdsA02.A00).getExtras();
                    if (extras != null) {
                        extras.putLong("android.view.contentcapture.EventTimestamp", androidContentCaptureManager.A00);
                        extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                    }
                    String str = (String) AbstractC58467THl.A01(c59567Tsa, T9h.A0W);
                    if (str != null) {
                        ((ViewStructure) c57101SdsA02.A00).setId(i2, null, null, str);
                    }
                    if (AbstractC58467THl.A01(c59567Tsa, T9h.A0K) != null) {
                        ((ViewStructure) c57101SdsA02.A00).setClassName("android.widget.ViewGroup");
                    }
                    List list = (List) AbstractC58467THl.A01(c59567Tsa, T9h.A0X);
                    if (list != null) {
                        ((ViewStructure) c57101SdsA02.A00).setClassName("android.widget.TextView");
                        ((ViewStructure) c57101SdsA02.A00).setText(AbstractC57432SnB.A00("\n", list));
                    }
                    C59557TsM c59557TsM = (C59557TsM) AbstractC58467THl.A01(c59567Tsa, T9h.A06);
                    if (c59557TsM != null) {
                        ((ViewStructure) c57101SdsA02.A00).setClassName(AbstractC36434HSp.A00(17));
                        ((ViewStructure) c57101SdsA02.A00).setText(c59557TsM);
                    }
                    List list2 = (List) AbstractC58467THl.A01(c59567Tsa, T9h.A03);
                    if (list2 != null) {
                        ((ViewStructure) c57101SdsA02.A00).setContentDescription(AbstractC57432SnB.A00("\n", list2));
                    }
                    TGG tgg = (TGG) AbstractC58467THl.A01(c59567Tsa, T9h.A0R);
                    if (tgg != null && (strA01 = AbstractC58466THk.A01(tgg.A00)) != null) {
                        ((ViewStructure) c57101SdsA02.A00).setClassName(strA01);
                    }
                    TNS tnsA00 = AbstractC58466THk.A00(c59567Tsa);
                    if (tnsA00 != null) {
                        C57327SlQ c57327SlQ = tnsA00.A04;
                        long j = c57327SlQ.A04.A02.A01;
                        C57306Skt[] c57306SktArr = C58567TSv.A02;
                        float fA03 = AbstractC56224RyX.A03(j);
                        InterfaceC60178UCi interfaceC60178UCi = c57327SlQ.A06;
                        ((ViewStructure) c57101SdsA02.A00).setTextStyle(fA03 * interfaceC60178UCi.AjX() * interfaceC60178UCi.ApI(), 0, 0, 0);
                    }
                    S7C s7cA07 = c58572TUr.A07();
                    TNO tnoA00 = (s7cA07 == null || !s7cA07.A0h().A09) ? TNO.A04 : C58572TUr.A00(s7cA07, c58572TUr);
                    float f = tnoA00.A01;
                    float f2 = tnoA00.A03;
                    ((ViewStructure) c57101SdsA02.A00).setDimens((int) f, (int) f2, 0, 0, (int) (tnoA00.A02 - f), (int) (tnoA00.A00 - f2));
                    List list3 = androidContentCaptureManager.A09;
                    long j2 = androidContentCaptureManager.A00;
                    C57316SlF c57316SlF = new C57316SlF();
                    c57316SlF.A00 = i2;
                    c57316SlF.A01 = j2;
                    c57316SlF.A03 = num2;
                    c57316SlF.A02 = c57101SdsA02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    list3.add(c57316SlF);
                }
            }
            androidContentCaptureManager.A06(c58572TUr, new HTW(androidContentCaptureManager, 1));
        }
    }

    public static final void A04(AndroidContentCaptureManager androidContentCaptureManager, String str, int i) {
        THI thi;
        if (Build.VERSION.SDK_INT < 29 || (thi = androidContentCaptureManager.A06) == null) {
            return;
        }
        AutofillId autofillIdA01 = thi.A01(i);
        if (autofillIdA01 == null) {
            throw AnonymousClass001.A0P("Invalid content capture ID");
        }
        thi.A06(autofillIdA01, str);
    }

    private final void A05(C58572TUr c58572TUr) {
        if (this.A06 != null) {
            A01(this, c58572TUr.A02);
            List listA0A = c58572TUr.A0A(false, true);
            int size = listA0A.size();
            for (int i = 0; i < size; i++) {
                A05((C58572TUr) listA0A.get(i));
            }
        }
    }

    private final void A06(C58572TUr c58572TUr, Function2 function2) {
        List listA0A = c58572TUr.A0A(false, true);
        int size = listA0A.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listA0A.get(i2);
            if (A07().A03(((C58572TUr) obj).A02)) {
                function2.invoke(Integer.valueOf(i), obj);
                i++;
            }
        }
    }

    public final THB A07() {
        if (this.A0D) {
            this.A0D = false;
            this.A02 = TUF.A00(this.A04.A0v);
            this.A00 = System.currentTimeMillis();
        }
        return this.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x007c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0064 -> B:45:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22460Am0 c22460Am0;
        C43161ux c43161uxBcq;
        if (C22460Am0.A02(8, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 8);
            }
        }
        Object objA01 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c43161uxBcq = this.A0B.Bcq();
        } else if (i2 == 1) {
            c43161uxBcq = (C43161ux) c22460Am0.A01;
            C0AX.A01(objA01);
            if (AnonymousClass001.A1U(objA01)) {
                return C0Es.A00;
            }
            c43161uxBcq.A00();
            if (this.A06 != null) {
                A00();
            }
            if (!this.A0C) {
                this.A0C = true;
                this.A01.post(this.A08);
            }
            c22460Am0.A01 = c43161uxBcq;
            c22460Am0.A00 = 2;
            if (AbstractC43451vZ.A01(c22460Am0, 100L) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            c43161uxBcq = (C43161ux) c22460Am0.A01;
            C0AX.A01(objA01);
        }
        c22460Am0.A01 = c43161uxBcq;
        c22460Am0.A00 = 1;
        objA01 = c43161uxBcq.A01(c22460Am0);
        if (objA01 == c0ay) {
            return c0ay;
        }
        if (AnonymousClass001.A1U(objA01)) {
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        this.A06 = (THI) this.A0A.invoke();
        A03(this, this.A04.A0v.A00(), -1);
        A00();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        A05(this.A04.A0v.A00());
        A00();
        this.A06 = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.A01.removeCallbacks(this.A08);
        this.A06 = null;
    }
}
