package p000X;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.util.SparseArray;
import android.view.Choreographer;
import com.facebook.orca.R;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hcy */
/* loaded from: classes8.dex */
public final class C36768Hcy {
    public AbstractC36771Hd1 A00;
    public final Object A01;
    public final Executor A02;
    public final AtomicBoolean A03 = AbstractC36435HSq.A1K(false);
    public final AtomicReference A04;
    public final InterfaceC44129KrZ A05;
    public final C36773Hd3 A06;
    public final C118825ig A07;
    public final HYP A08;
    public final Object A09;
    public final List A0A;
    public final AtomicReference A0B;

    public C36768Hcy(Context context, SparseArray sparseArray, HYD hyd, InterfaceC44480KxM interfaceC44480KxM, Map map, Map map2) {
        AtomicReference atomicReference = new AtomicReference();
        this.A04 = atomicReference;
        this.A09 = AnonymousClass001.A0S();
        this.A01 = AnonymousClass001.A0S();
        List list = hyd.A01.A02;
        this.A0A = list;
        HYM.A01.incrementAndGet();
        SparseArray sparseArrayClone = sparseArray.clone();
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b024b, new HYI());
        HYP hyp = new HYP(hyd, C36704Hbr.A00);
        this.A08 = hyp;
        sparseArray.get(R.id._name_removed__res_0x7f0b0235);
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0244, false);
        this.A02 = new ExecutorC36774Hd4(this, 0);
        C118825ig c118825igA02 = HYL.A02(context, sparseArrayClone, hyp, interfaceC44480KxM, hyd.A03);
        this.A07 = c118825igA02;
        this.A0B = new AtomicReference(HYD.A02(list, map));
        C36786HdG c36786HdG = new C36786HdG(hyp);
        this.A05 = c36786HdG;
        this.A06 = new C36773Hd3(context, c36786HdG, c118825igA02, this.A02, AbstractC36654Hb3.A00(c118825igA02));
        C1GT.A00(atomicReference, null, hyp.A05(c118825igA02, new C36788HdI(this), map2));
        A01(this);
    }

    public static void A00(C36768Hcy c36768Hcy) {
        if (c36768Hcy.A03.get()) {
            AbstractC36971HgL.A02("BloksHostingComponent", "Trying to detach a view from a destroyed BloksHostingComponent");
            return;
        }
        AbstractC36771Hd1 abstractC36771Hd1 = c36768Hcy.A00;
        if (abstractC36771Hd1 != null) {
            abstractC36771Hd1.setTag(R.id._name_removed__res_0x7f0b0231, null);
            c36768Hcy.A00.A0a(null);
            c36768Hcy.A00 = null;
        }
    }

    public static void A01(C36768Hcy c36768Hcy) {
        synchronized (c36768Hcy.A09) {
            if (!c36768Hcy.A03.get()) {
                C36611HaM c36611HaM = (C36611HaM) c36768Hcy.A04.get();
                Map map = (Map) c36768Hcy.A0B.get();
                if (c36611HaM == null || map == null) {
                    throw AnonymousClass001.A0P("TreeState was null but it should have been initialised by the constructor");
                }
                C118825ig c118825ig = c36768Hcy.A07;
                C36773Hd3.A00(new C42643KFm(c118825ig, new C36772Hd2(c118825ig, c36611HaM, map)), c36768Hcy.A06, true);
            }
        }
    }

    public C118825ig A02() {
        if (this.A03.get()) {
            AbstractC36971HgL.A02("BloksHostingComponent", "Trying to access a BloksContext form a destroyed BloksHostingComponent");
        }
        return this.A07;
    }

    public void A03() {
        A00(this);
        C118825ig c118825igA02 = A02();
        HashMap map = (HashMap) c118825igA02.A00(R.id._name_removed__res_0x7f0b0234);
        Iterator itA11 = AnonymousClass001.A11((AbstractMap) map.clone());
        while (itA11.hasNext()) {
            ((Animator) itA11.next()).cancel();
        }
        if (!map.isEmpty()) {
            map.clear();
        }
        HashMap map2 = (HashMap) c118825igA02.A00(R.id._name_removed__res_0x7f0b0251);
        Iterator itA112 = AnonymousClass001.A11((AbstractMap) map2.clone());
        while (itA112.hasNext()) {
            ((MY5) itA112.next()).A00();
        }
        if (!map2.isEmpty()) {
            AbstractC36971HgL.A02("BloksTimer", "Timer map is non-empty after cleanup!");
            map2.clear();
        }
        ((AbstractMap) c118825igA02.A00(R.id._name_removed__res_0x7f0b0253)).clear();
        ((C36602HaD) c118825igA02.A00(R.id._name_removed__res_0x7f0b0242)).A00.clear();
        HashSet hashSet = (HashSet) c118825igA02.A00(R.id._name_removed__res_0x7f0b0239);
        Iterator it = ((Set) hashSet.clone()).iterator();
        while (it.hasNext()) {
            C36822Hdq.A02.remove(((JKD) it.next()).A00);
        }
        hashSet.clear();
        HYP hypA04 = HYL.A04(c118825igA02);
        hypA04.A0O = true;
        hypA04.A03 = null;
        C41973Jsq c41973Jsq = hypA04.A07;
        if (c41973Jsq != null) {
            int i = c41973Jsq.A00;
            J7S j7s = c41973Jsq.A03;
            JA7 ja7 = c41973Jsq.A02;
            C36626Hab c36626Hab = new C36626Hab(JJK.A00, c41973Jsq.A05.A01.A01);
            J5P j5p = new J5P();
            j5p.A01 = c36626Hab;
            j5p.A02 = AnonymousClass001.A0S();
            j5p.A03 = null;
            j5p.A00 = AbstractC36435HSq.A0f();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41973Jsq c41973JsqA01 = C41973Jsq.A01(ja7, null, j7s, j5p, i);
            hypA04.A07 = c41973JsqA01;
            C40704JOx c40704JOx = hypA04.A0D;
            C2IO.A02("EvaluationContext can only be set from the UI Thread");
            c40704JOx.A00 = c41973JsqA01;
        }
        List list = hypA04.A0F;
        synchronized (list) {
            list.clear();
        }
        List list2 = hypA04.A0G;
        synchronized (list2) {
            list2.clear();
        }
        List list3 = hypA04.A0H;
        synchronized (list3) {
            list3.clear();
        }
        C36604HaF c36604HaF = hypA04.A02;
        if (c36604HaF != null) {
            c36604HaF.A00();
        }
        c118825igA02.A06 = true;
        HYI hyi = (HYI) c118825igA02.A01.get(R.id._name_removed__res_0x7f0b024b);
        if (hyi != null) {
            hyi.A00 = true;
            ((Handler) hyi.A05.getValue()).removeCallbacksAndMessages(hyi.A03);
            Choreographer.getInstance().removeFrameCallback(hyi.A02);
        }
        this.A03.set(true);
        C36767Hcx.A00().removeCallbacksAndMessages(this.A01);
        HYM.A03.incrementAndGet();
    }

    public void A04(AbstractC36771Hd1 abstractC36771Hd1) {
        if (this.A03.get()) {
            AbstractC36971HgL.A02("BloksHostingComponent", "Trying to attach a view to a destroyed BloksHostingComponent");
            return;
        }
        AbstractC36771Hd1 abstractC36771Hd12 = this.A00;
        if (abstractC36771Hd12 != null && abstractC36771Hd12 != abstractC36771Hd1) {
            A00(this);
        }
        this.A00 = abstractC36771Hd1;
        abstractC36771Hd1.A0a(this.A06);
        this.A00.requestLayout();
        if (HY0.A0D == null) {
            HY0.A00();
        }
    }
}
