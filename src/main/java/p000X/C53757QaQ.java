package p000X;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.analytics.dsp.point.DspPointContextHelper;
import com.facebook.analytics.dsp.point.FbPointContextProvider;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QaQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53757QaQ {
    public C54649RGs A01;
    public C54647RGq A02;
    public C69763Hf A03;
    public InterfaceC55812eU A04;
    public final Context A05;
    public final C52696Pro A07;
    public final C52697Prp A08;
    public final C56132f0 A09;
    public final C51722OzI A0A;
    public final /* synthetic */ C56092ew A0C;
    public final Map A0B = AnonymousClass001.A0w();
    public long A00 = 0;
    public final C48492Bq A06 = (C48492Bq) C272118f.A01(66004);

    public C53757QaQ(Context context, C52696Pro c52696Pro, C56132f0 c56132f0, C56092ew c56092ew) {
        this.A0C = c56092ew;
        this.A05 = context.getApplicationContext();
        this.A09 = c56132f0;
        this.A07 = c52696Pro;
        Handler handler = c56132f0.A00;
        C3CJ c3cj = c52696Pro.A02;
        InterfaceC12750aj interfaceC12750aj = c56132f0.A0E;
        C24750yX.A0G(c3cj, 3);
        C24750yX.A0G(interfaceC12750aj, 4);
        C51722OzI c51722OzI = new C51722OzI();
        c51722OzI.A00 = context;
        c51722OzI.A01 = handler;
        c51722OzI.A03 = c3cj;
        c51722OzI.A06 = interfaceC12750aj;
        c51722OzI.A04 = this;
        c51722OzI.A02 = new GestureDetector(context, c51722OzI, handler);
        Object obj = interfaceC12750aj.get();
        C24750yX.A0C(obj);
        c51722OzI.A05 = (String) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = c51722OzI;
        C0Js c0Js = c56132f0.A04;
        C56152f2 c56152f2 = c56132f0.A01;
        C56182f6 c56182f6 = c56132f0.A03;
        QX2 qx2 = c52696Pro.A00;
        C24750yX.A0J(c56152f2, c56182f6);
        C18O.A1N(handler, 4, qx2);
        C52697Prp c52697Prp = new C52697Prp();
        c52697Prp.A05 = c0Js;
        c52697Prp.A01 = c56152f2;
        c52697Prp.A04 = c56182f6;
        c52697Prp.A00 = handler;
        c52697Prp.A02 = qx2;
        c52697Prp.A08 = C18N.A11();
        c52697Prp.A07 = C18N.A11();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c52697Prp;
    }

    public static void A00(C53757QaQ c53757QaQ) {
        long j;
        float f;
        float f2;
        long j2;
        AnonymousClass088 anonymousClass088;
        String str;
        String strBEu;
        String str2;
        C54647RGq c54647RGq;
        C52696Pro c52696Pro = c53757QaQ.A07;
        QX2 qx2 = c52696Pro.A00;
        if (!qx2.A03 || c53757QaQ.A04 == null || c53757QaQ.A03 == null || c52696Pro.A08) {
            return;
        }
        C54649RGs c54649RGs = qx2.A05 ? c53757QaQ.A08.A03 : c53757QaQ.A01;
        if (!c52696Pro.A04 && (c54647RGq = c53757QaQ.A02) != null) {
            QIY qiy = c54647RGq.A08;
            if (qiy.A01 && c54647RGq.A0B.now() - c54647RGq.A02 > qiy.A00) {
                return;
            }
        }
        C69763Hf c69763Hf = c53757QaQ.A03;
        String str3 = c69763Hf.A02.A0D;
        if (str3 == null) {
            str3 = "";
        }
        InterfaceC55812eU interfaceC55812eU = c53757QaQ.A04;
        if (AbstractC29281Ij.A0B(str3, interfaceC55812eU.An0())) {
            C56182f6 c56182f6 = c53757QaQ.A09.A03;
            C54647RGq c54647RGq2 = c53757QaQ.A02;
            C56172f5 c56172f5 = c56182f6.A01;
            boolean z = false;
            boolean z2 = c54647RGq2 != null ? c54647RGq2.A0O : false;
            if (c54649RGs != null) {
                c54649RGs.BEv();
            }
            C0Ma c56332fO = new C56332fO(C1NF.A00((C1NF) c56172f5.A00, z2 ? C1OD.A03 : C1OD.A02, "central_gesture_with_nav"), 21);
            if (C0JZ.A00(c56332fO)) {
                AnonymousClass088 anonymousClass0882 = Piu.UNDEFINED;
                List listA01 = C17700kr.A00;
                List listA00 = listA01;
                List listBLq = listA01;
                String strBEv = "";
                if (c54647RGq2 != null) {
                    anonymousClass0882 = c54647RGq2.A0A;
                    listA01 = NJ6.A01(c54647RGq2.A0M);
                    listA00 = NJ6.A00(c54647RGq2.A0L);
                    listBLq = c54647RGq2.BLq();
                    z = c54647RGq2.A0O;
                    str = c54647RGq2.A0H;
                    dLongValue = interfaceC55812eU.Agx() != null ? (r0.longValue() - c54647RGq2.A02) / 1000.0d : 0.0d;
                    j2 = c54647RGq2.A04;
                    f2 = c54647RGq2.A00;
                    f = c54647RGq2.A01;
                    anonymousClass088 = c54647RGq2.A09;
                    j = c54647RGq2.A05;
                } else {
                    j = 0;
                    f = 0.0f;
                    f2 = 0.0f;
                    j2 = 0;
                    anonymousClass088 = anonymousClass0882;
                    str = "";
                }
                if (c54649RGs != null) {
                    strBEv = c54649RGs.BEv();
                    strBEu = c54649RGs.BEu();
                } else {
                    strBEu = null;
                }
                c56332fO.A0D("gesture_tracking_nodes", listA01);
                c56332fO.A0D("gesture_tracking_models", listA00);
                c56332fO.A0D("gesture_class_names", listBLq);
                c56332fO.A0C("gesture_module", strBEv);
                c56332fO.A0A(C18M.A00(1357), Boolean.valueOf(z));
                c56332fO.A0C(C18M.A00(1358), str);
                c56332fO.A0C("gesture_module_class", strBEu);
                c56332fO.A0B("gesture_timestamp", Long.valueOf(j2));
                c56332fO.A08(anonymousClass088, C18M.A00(543));
                c56332fO.A0B("previous_gesture_timestamp", Long.valueOf(j));
                c56332fO.A0C("nav_event_name", interfaceC55812eU.Amv());
                c56332fO.A0C("nav_source_module", interfaceC55812eU.BEv());
                c56332fO.A0C("nav_source_module_class", interfaceC55812eU.BEu());
                c56332fO.A0C("nav_dest_module", interfaceC55812eU.Ajg());
                c56332fO.A0C("nav_dest_module_class", interfaceC55812eU.Ajf());
                c56332fO.A0C("nav_dest_uri", interfaceC55812eU.Ajh());
                String strAxo = interfaceC55812eU.Axo();
                c56332fO.A0C("nav_manual_logging_reason", strAxo);
                C0K4 c0k4 = NJ6.A00;
                C672332t c672332t = c69763Hf.A02;
                c56332fO.A0D("al_tracking_nodes", NJ6.A01(C3K7.A01(c672332t.A01)));
                c56332fO.A0D("al_trackings", c69763Hf.A00);
                c56332fO.A0A("al_is_ad", Boolean.valueOf(c69763Hf.A01));
                String str4 = c672332t.A0D;
                if (str4 == null) {
                    str4 = "";
                }
                c56332fO.A0C("al_event_trace_id", str4);
                c56332fO.A08(anonymousClass0882, "gesture_type");
                c56332fO.A00.A5g("gesture_to_nav_time_span", Double.valueOf(dLongValue));
                c56332fO.A00.A5g("gesture_coordinate_x", Double.valueOf(f2));
                c56332fO.A00.A5g("gesture_coordinate_y", Double.valueOf(f));
                c56332fO.A0C("nav_manual_logging_reason", strAxo);
                if (c54647RGq2 != null && (str2 = c54647RGq2.A0E) != null) {
                    c56332fO.A0C("gesture_click_handler", str2);
                }
                if (!c56182f6.A04) {
                    c56332fO.A0C("nav_chain", (String) c56182f6.A03.get());
                }
                c56332fO.Beo();
            }
            c53757QaQ.A04 = null;
            c53757QaQ.A03 = null;
        }
    }

    public void A01(QIX qix) {
        Handler handler;
        Runnable runnableC54838RPp;
        if (this.A07.A00.A05) {
            C52697Prp c52697Prp = this.A08;
            handler = c52697Prp.A00;
            runnableC54838RPp = new RPk(qix, c52697Prp);
        } else {
            handler = this.A09.A00;
            runnableC54838RPp = new RunnableC54838RPp(qix, this);
        }
        handler.post(runnableC54838RPp);
    }

    public void A02(InterfaceC55812eU interfaceC55812eU) {
        Handler handler;
        Runnable runnableC54835RPm;
        if (this.A07.A00.A05) {
            C52697Prp c52697Prp = this.A08;
            String strAmv = interfaceC55812eU.Amv();
            if ("navigation".equals(strAmv) || "navigation_v2".equals(strAmv)) {
                handler = c52697Prp.A00;
                runnableC54835RPm = new RunnableC54834RPl(c52697Prp, interfaceC55812eU);
            }
            ((C4C8) C273418w.A0D(this.A09.A06)).Chn(new RunnableC54836RPn(this, interfaceC55812eU));
        }
        handler = this.A09.A00;
        runnableC54835RPm = new RunnableC54835RPm(this, interfaceC55812eU);
        handler.post(runnableC54835RPm);
        ((C4C8) C273418w.A0D(this.A09.A06)).Chn(new RunnableC54836RPn(this, interfaceC55812eU));
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x03a8, code lost:
    
        r1 = p000X.AnonymousClass001.A0i(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0641, code lost:
    
        r1 = r6.A02;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0255  */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v14, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(MotionEvent motionEvent, Piu piu, long j, boolean z) {
        Piu piu2;
        String str;
        C53566QOi c53566QOi;
        C52433PnE c52433PnE;
        Double dValueOf;
        Boolean bool;
        Boolean bool2;
        Long lA0l;
        Long lA0l2;
        Long lA0l3;
        Long lA0l4;
        long j2;
        Boolean boolA0g;
        Boolean bool3;
        String str2;
        long j3;
        List listUnmodifiableList;
        Window window;
        View decorView;
        ?? A0t;
        QIW qiw;
        Window window2;
        C56132f0 c56132f0 = this.A09;
        C0Js c0Js = c56132f0.A04;
        C54647RGq c54647RGq = this.A02;
        C52696Pro c52696Pro = this.A07;
        QIY qiy = c52696Pro.A01;
        C24750yX.A0G(qiy, 6);
        C54647RGq c54647RGq2 = new C54647RGq();
        c54647RGq2.A0B = c0Js;
        c54647RGq2.A0A = piu;
        c54647RGq2.A06 = motionEvent;
        c54647RGq2.A03 = j;
        c54647RGq2.A0C = c54647RGq;
        c54647RGq2.A08 = qiy;
        c54647RGq2.A0F = "DSPGnvData";
        c54647RGq2.A0M = AnonymousClass001.A0t();
        c54647RGq2.A0L = AnonymousClass001.A0t();
        c54647RGq2.A0K = AnonymousClass001.A0t();
        c54647RGq2.A0N = AnonymousClass001.A0w();
        c54647RGq2.A0J = AnonymousClass001.A0t();
        c54647RGq2.A0I = AnonymousClass001.A0t();
        c54647RGq2.A00 = motionEvent != null ? motionEvent.getRawX() : 0.0f;
        c54647RGq2.A01 = motionEvent != null ? motionEvent.getRawY() : 0.0f;
        if (c54647RGq == null || (piu2 = c54647RGq.A0A) == null) {
            piu2 = Piu.UNDEFINED;
        }
        c54647RGq2.A09 = piu2;
        c54647RGq2.A05 = c54647RGq != null ? c54647RGq.A04 : 0L;
        String strA0e = C18O.A0e();
        c54647RGq2.A0H = strA0e;
        c54647RGq2.A0G = strA0e;
        long jNow = c0Js.now();
        c54647RGq2.A02 = jNow;
        if (motionEvent != null) {
            jNow = motionEvent.getEventTime();
        }
        c54647RGq2.A04 = jNow;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c52696Pro.A05 && z && motionEvent != null) {
            FbPointContextProvider fbPointContextProvider = c56132f0.A02;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            Activity activityA0D = fbPointContextProvider.A01.A0D();
            C56162f3 c56162f3 = fbPointContextProvider.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (activityA0D != null) {
                C3MQ c3mq = C3MQ.A00;
                if (activityA0D instanceof FragmentActivity) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    List listA0B = ((FragmentActivity) activityA0D).BH4().A0U.A0B();
                    C24750yX.A0C(listA0B);
                    C3MQ.A01(c3mq, listA0B, arrayListA0t);
                    listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
                    C24750yX.A0C(listUnmodifiableList);
                } else {
                    listUnmodifiableList = C17700kr.A00;
                }
                int iA05 = AnonymousClass001.A05(listUnmodifiableList);
                if (iA05 >= 0) {
                    while (true) {
                        int i = iA05 - 1;
                        Fragment fragment = (Fragment) listUnmodifiableList.get(iA05);
                        if (fragment instanceof C09Z) {
                            C09Z c09z = (C09Z) fragment;
                            C24750yX.A0G(c09z, 0);
                            Dialog dialog = c09z.mDialog;
                            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                                decorView = window2.getDecorView();
                                C24750yX.A0C(decorView);
                                View viewFindViewById = decorView.findViewById(R.id.content);
                                if (viewFindViewById == null || viewFindViewById.getRootView() == null || (decorView = viewFindViewById.getRootView()) != null) {
                                    break;
                                }
                            }
                        }
                        if (i < 0) {
                            break;
                        }
                        iA05 = i;
                    }
                    window = activityA0D.getWindow();
                    if (window != null) {
                        decorView = window.getDecorView();
                        C24750yX.A0C(decorView);
                        View viewFindViewById2 = decorView.findViewById(R.id.content);
                        if (viewFindViewById2 != null && viewFindViewById2.getRootView() != null) {
                            decorView = viewFindViewById2.getRootView();
                        }
                        if (decorView != null) {
                            C52713Ps5 c52713Ps5 = new C52713Ps5();
                            c52713Ps5.A06 = AnonymousClass001.A0t();
                            c52713Ps5.A08 = AnonymousClass001.A0t();
                            c52713Ps5.A07 = AnonymousClass001.A0t();
                            c52713Ps5.A09 = AnonymousClass001.A0w();
                            c52713Ps5.A05 = AnonymousClass001.A0t();
                            c52713Ps5.A04 = AnonymousClass001.A0t();
                            c52713Ps5.A02 = c56162f3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C3H4 c3h4 = new C3H4();
                            c3h4.A00 = c56162f3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            DspPointContextHelper.A00(decorView, null, c56162f3, c52713Ps5, c3h4, rawX, rawY);
                            NMA nma = c52713Ps5.A00;
                            if (nma != null) {
                                c52713Ps5.A08.addAll(NL4.A00(nma));
                                List list = c52713Ps5.A07;
                                NMA nma2 = nma;
                                do {
                                    AbstractC38141kx abstractC38141kxA03 = nma2.A03();
                                    if (abstractC38141kxA03 == null) {
                                        A0t = C17700kr.A00;
                                    } else {
                                        A0t = AnonymousClass001.A0t();
                                        if (abstractC38141kxA03.A0U()) {
                                            Iterator it = abstractC38141kxA03.iterator();
                                            C24750yX.A0C(it);
                                            while (it.hasNext()) {
                                                try {
                                                    String strA0L = ((AbstractC38141kx) it.next()).A0L();
                                                    if (strA0L != null && strA0L.length() != 0 && !"{}".equals(strA0L)) {
                                                        AbstractC38141kx abstractC38141kxA0F = C37991kY.A00().A0F(strA0L);
                                                        C24750yX.A0C(abstractC38141kxA0F);
                                                        A0t.add(new C48085MtN(abstractC38141kxA0F));
                                                    }
                                                } catch (IOException e) {
                                                    C18960nH.A05(NL4.class, "fail to parse tracking code", e);
                                                }
                                            }
                                        }
                                    }
                                    nma2 = nma2.A04;
                                    if (nma2 == null) {
                                        break;
                                    }
                                } while (A0t.isEmpty());
                                list.addAll(A0t);
                                C0K4 c0k4 = NJ6.A00;
                                boolean z2 = false;
                                int size = list.size();
                                while (true) {
                                    int i2 = size - 1;
                                    if (size <= 0) {
                                        break;
                                    }
                                    C48085MtN c48085MtN = (C48085MtN) list.get(i2);
                                    AbstractC38141kx abstractC38141kxA0G = c48085MtN.A03.A0G(AbstractC76793hO.A00(3));
                                    if (abstractC38141kxA0G != null) {
                                        if (abstractC38141kxA0G.A06() > 0) {
                                            break;
                                        }
                                        size = i2;
                                    } else {
                                        if (c48085MtN.A00 != null) {
                                            break;
                                        }
                                        size = i2;
                                    }
                                }
                                z2 = true;
                                c52713Ps5.A0A = z2;
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    String str3 = ((C48085MtN) it2.next()).A01;
                                    if (str3 != null) {
                                        try {
                                            AbstractC38141kx abstractC38141kxA0F2 = C37991kY.A00().A0F(str3);
                                            qiw = abstractC38141kxA0F2 != null ? new QIW(nma, abstractC38141kxA0F2) : null;
                                        } catch (IOException unused) {
                                            continue;
                                        }
                                    }
                                }
                                c52713Ps5.A01 = qiw;
                            }
                            List list2 = c52713Ps5.A07;
                            List list3 = c52713Ps5.A08;
                            boolean z3 = c52713Ps5.A0A;
                            List list4 = c52713Ps5.A06;
                            QIW qiw2 = c52713Ps5.A01;
                            Map map = c52713Ps5.A09;
                            String str4 = c52713Ps5.A03;
                            List list5 = c52713Ps5.A05;
                            List list6 = c52713Ps5.A04;
                            c54647RGq2.A0M.addAll(list3);
                            c54647RGq2.A0L.addAll(list2);
                            c54647RGq2.A07 = qiw2;
                            c54647RGq2.A0K.addAll(list4);
                            c54647RGq2.A0O = z3;
                            c54647RGq2.A0N.putAll(map);
                            c54647RGq2.A0E = str4;
                            c54647RGq2.A0J.addAll(list5);
                            c54647RGq2.A0I.addAll(list6);
                        }
                    }
                    C18960nH.A02(FbPointContextProvider.class, AbstractC36434HSp.A00(429));
                } else {
                    window = activityA0D.getWindow();
                    if (window != null) {
                    }
                    C18960nH.A02(FbPointContextProvider.class, AbstractC36434HSp.A00(429));
                }
            } else {
                C18960nH.A02(FbPointContextProvider.class, AbstractC36434HSp.A00(429));
            }
        }
        if (c52696Pro.A02.A0E) {
            C54647RGq c54647RGq3 = this.A02;
            if (c54647RGq3 == null || c54647RGq3.A0A != Piu.TOUCH_UP) {
                j3 = 0;
                this.A00 = j3;
                c54647RGq2.A0D = Long.valueOf(j3);
            } else {
                long j4 = c54647RGq2.A04 - c54647RGq3.A04;
                if (j4 >= r8.A01 && j4 <= r8.A00) {
                    float f = c54647RGq2.A00 - c54647RGq3.A00;
                    float f2 = c54647RGq2.A01 - c54647RGq3.A01;
                    if ((f * f) + (f2 * f2) <= r8.A02) {
                        j3 = this.A00 + 1;
                    }
                    this.A00 = j3;
                    c54647RGq2.A0D = Long.valueOf(j3);
                }
            }
        }
        if (c52696Pro.A07) {
            ((C1PO) C273418w.A0D(this.A06.A01)).A05.A01(c54647RGq2);
        }
        QX2 qx2 = c52696Pro.A00;
        if (qx2.A05) {
            C52697Prp c52697Prp = this.A08;
            c52697Prp.A00.post(new RPj(c52697Prp, c54647RGq2));
        } else {
            C0K4 c0k42 = NJ6.A00;
            List list7 = c54647RGq2.A0L;
            C24750yX.A0G(list7, 0);
            Iterator it3 = list7.iterator();
            while (it3.hasNext() && ((str = ((C48085MtN) it3.next()).A02) == null || str.length() <= 0)) {
            }
            C56152f2 c56152f2 = c56132f0.A01;
            String str5 = c54647RGq2.A0H;
            C54649RGs c54649RGs = new C54649RGs(c56152f2);
            if (qx2.A03) {
                QIX qixA00 = c54649RGs.A00.A00();
                if (qixA00 != null) {
                    c54649RGs.A00(qixA00);
                }
                this.A01 = c54649RGs;
                C48492Bq c48492Bq = this.A06;
                ((C1PO) C273418w.A0D(c48492Bq.A01)).A05.A01(new C54648RGr(c48492Bq, c54649RGs));
                this.A0B.put(str5, AnonymousClass001.A0t());
                c56132f0.A00.postDelayed(new RVE(c54649RGs, c54647RGq2, this, 0, c52696Pro.A06), qx2.A00);
            }
        }
        C3CJ c3cj = c52696Pro.A02;
        if (c3cj.A0A) {
            Object obj = c56132f0.A0E.get();
            Iterator itA12 = AnonymousClass001.A12(c3cj.A07);
            loop5: while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                C24750yX.A0G(strA0j, 0);
                List list8 = c54647RGq2.A0K;
                C24750yX.A0G(list8, 0);
                int iA052 = AnonymousClass001.A05(list8);
                if (iA052 >= 0) {
                    while (true) {
                        int i3 = iA052 - 1;
                        c53566QOi = (C53566QOi) list8.get(iA052);
                        if (strA0j.equals(c53566QOi.A09) || strA0j.equals(c53566QOi.A08)) {
                            break loop5;
                        }
                        if (i3 >= 0) {
                            iA052 = i3;
                        }
                    }
                }
            }
            Map map2 = c3cj.A08;
            if (!map2.isEmpty()) {
                Iterator it4 = C0X7.A0B(c54647RGq2.A0M).iterator();
                while (it4.hasNext()) {
                    C47892Mq2 c47892Mq2 = (C47892Mq2) it4.next();
                    String strA0c = AnonymousClass001.A0c(c47892Mq2.A00.toString(), map2);
                    if (strA0c != null) {
                        c53566QOi = (C53566QOi) c54647RGq2.A0N.get(c47892Mq2);
                        c52433PnE = new C52433PnE();
                        c52433PnE.A01 = strA0c;
                        break;
                    }
                }
            }
            loop8: for (QIZ qiz : c3cj.A03) {
                String str6 = qiz.A01;
                if (AbstractC18130li.A0Q(str6) || str6.equals(obj)) {
                    String str7 = qiz.A00;
                    boolean z4 = c54647RGq2.A08.A02;
                    List list9 = c54647RGq2.A0K;
                    if (z4) {
                        C24750yX.A0G(list9, 0);
                        C03L c03lA0y = AbstractC22352AkD.A0y(str7);
                        int iA053 = AnonymousClass001.A05(list9);
                        if (iA053 >= 0) {
                            while (true) {
                                int i4 = iA053 - 1;
                                c53566QOi = (C53566QOi) list9.get(iA053);
                                String str8 = c53566QOi.A07;
                                if (str8 != null && c03lA0y.A08(str8)) {
                                    break loop8;
                                }
                                if (i4 >= 0) {
                                    iA053 = i4;
                                }
                            }
                        } else {
                            continue;
                        }
                    } else {
                        C24750yX.A0G(list9, 0);
                        int iA054 = AnonymousClass001.A05(list9);
                        if (iA054 >= 0) {
                            while (true) {
                                int i5 = iA054 - 1;
                                c53566QOi = (C53566QOi) list9.get(iA054);
                                if (str7.equals(c53566QOi.A07)) {
                                    break loop8;
                                }
                                if (i5 >= 0) {
                                    iA054 = i5;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            c53566QOi = null;
            if (c3cj.A0B) {
                String strA0i = "generic_click";
                C24750yX.A0G(strA0i, 1);
                c52433PnE = new C52433PnE();
                c52433PnE.A01 = strA0i;
                c52433PnE.A00 = c53566QOi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C56182f6 c56182f6 = c56132f0.A03;
                QIX qixA002 = c56132f0.A01.A00();
                C54647RGq c54647RGq4 = this.A02;
                long j5 = 0;
                QIW qiw3 = (this.A00 == 0 || c54647RGq4 == null || c54647RGq2.A07 != null) ? null : c54647RGq4.A07;
                String str9 = null;
                C56332fO c56332fO = new C56332fO(C1NF.A00((C1NF) c56182f6.A01.A00, c54647RGq2.A0O ? C1OD.A03 : C1OD.A02, "gnv_generic_click"), 66);
                if (C0JZ.A00(c56332fO)) {
                    C53566QOi c53566QOi2 = c52433PnE.A00;
                    if (c53566QOi2 != null) {
                        bool = c53566QOi2.A05;
                        bool2 = c53566QOi2.A06;
                        lA0l = C18N.A0l(c53566QOi2.A02);
                        lA0l2 = C18N.A0l(c53566QOi2.A03);
                        lA0l3 = C18N.A0l(c53566QOi2.A04);
                        lA0l4 = C18N.A0l(c53566QOi2.A01);
                        dValueOf = Double.valueOf(c53566QOi2.A00);
                    } else {
                        dValueOf = null;
                        bool = null;
                        bool2 = null;
                        lA0l = null;
                        lA0l2 = null;
                        lA0l3 = null;
                        lA0l4 = null;
                    }
                    QIW qiw4 = c54647RGq2.A07;
                    if (qiw3 != null) {
                        j5 = qiw3.A00;
                        j2 = qiw3.A01;
                        bool3 = qiw3.A02;
                        boolA0g = C18N.A0g();
                    } else if (qiw4 != null) {
                        j5 = qiw4.A00;
                        j2 = qiw4.A01;
                        bool3 = qiw4.A02;
                        boolA0g = C18N.A0g();
                    } else {
                        j2 = 0;
                        boolA0g = null;
                        bool3 = null;
                    }
                    C1PO c1po = c56182f6.A00;
                    String strA00 = c1po != null ? c1po.A00(C0RG.A0C) : null;
                    c56332fO.A0C("purpose", "mutation_2nd_channel");
                    c56332fO.A0C("clicked_target_description", c52433PnE.A01);
                    c56332fO.A0A("clicked_target_is_enabled", bool);
                    c56332fO.A0A("clicked_target_is_selected", bool2);
                    c56332fO.A0B("clicked_target_origin_x", lA0l);
                    c56332fO.A0B("clicked_target_origin_y", lA0l2);
                    c56332fO.A0B("clicked_target_width", lA0l3);
                    c56332fO.A0B("clicked_target_height", lA0l4);
                    c56332fO.A00.A5g("clicked_target_alpha", dValueOf);
                    if (qixA002 != null) {
                        String str10 = qixA002.A01;
                        str9 = str10;
                        str2 = str10;
                    } else {
                        str2 = null;
                    }
                    if (str9 == null) {
                        str2 = "";
                    }
                    c56332fO.A0C("module", str2);
                    c56332fO.A0C("module_class", qixA002 != null ? qixA002.A00 : "");
                    c56332fO.A0B(C18M.A00(386), Long.valueOf(j5));
                    c56332fO.A0B(ECE.A00(472), Long.valueOf(j2));
                    c56332fO.A0A("content_is_liked", bool3);
                    c56332fO.A0A("content_is_saved", null);
                    c56332fO.A0A("content_can_save", boolA0g);
                    c56332fO.A0A("content_can_comment", boolA0g);
                    c56332fO.A0A("content_can_share", boolA0g);
                    c56332fO.A0D("recipient_users", null);
                    c56332fO.A0D(C18M.A00(2182), NJ6.A01(c54647RGq2.A0M));
                    c56332fO.A0D(C18M.A00(2181), NJ6.A00(c54647RGq2.A0L));
                    c56332fO.A0D("class_names", c54647RGq2.BLq());
                    c56332fO.A08(c54647RGq2.A0A, "gesture_type");
                    c56332fO.A0B("tap_index", c54647RGq2.A0D);
                    c56332fO.A0B("gesture_timestamp", Long.valueOf(c54647RGq2.A04));
                    c56332fO.A0B("gesture_duration", Long.valueOf(c54647RGq2.A03));
                    c56332fO.A00.A5g("gesture_coordinate_x", Double.valueOf(c54647RGq2.A00));
                    c56332fO.A00.A5g("gesture_coordinate_y", Double.valueOf(c54647RGq2.A01));
                    c56332fO.A08(c54647RGq2.A09, C18M.A00(543));
                    c56332fO.A0B("previous_gesture_timestamp", Long.valueOf(c54647RGq2.A05));
                    InterfaceC90244Iz interfaceC90244Iz = c56182f6.A02;
                    if (interfaceC90244Iz != null) {
                        c56332fO.A0C("correlation_id", interfaceC90244Iz.Agm());
                    }
                    if (strA00 != null) {
                        c56332fO.A0C("trigger_id", strA00);
                    }
                    if (!c56182f6.A04) {
                        c56332fO.A0C("nav_chain", (String) c56182f6.A03.get());
                    }
                    c56332fO.Beo();
                    if (strA00 != null) {
                        c1po.A02(strA00);
                    }
                }
            }
        }
        ((C1PO) C273418w.A0D(this.A06.A01)).A05.A01(c54647RGq2);
        this.A02 = c54647RGq2;
        return true;
    }
}
