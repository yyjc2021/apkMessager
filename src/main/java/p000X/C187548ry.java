package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderEnd;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnUnsentMessageDetected;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187548ry extends C0RQ implements Function1 {
    public final /* synthetic */ EnumC40731qI $contextHostSurface;
    public final /* synthetic */ C2JG $dataRendered;
    public final /* synthetic */ C147656ub $loggingIdStrategy;
    public final /* synthetic */ ThreadThemeInfo $threadThemeInfo;
    public final /* synthetic */ C146156s1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187548ry(C2JG c2jg, C146156s1 c146156s1, C147656ub c147656ub, EnumC40731qI enumC40731qI, ThreadThemeInfo threadThemeInfo) {
        super(1);
        this.this$0 = c146156s1;
        this.$loggingIdStrategy = c147656ub;
        this.$contextHostSurface = enumC40731qI;
        this.$threadThemeInfo = threadThemeInfo;
        this.$dataRendered = c2jg;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05cf  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws ClassNotFoundException {
        String str;
        C9HP c9hp;
        ArrayList arrayListA00;
        C144636p9 c144636p9;
        List listB9h;
        final C169137vQ c169137vQ;
        C03R c03rA0z;
        ArrayList arrayListA1R;
        View view;
        C130376Bm c130376Bm;
        Integer numValueOf;
        String str2;
        C170917yR c170917yR = (C170917yR) obj;
        C24750yX.A0G(c170917yR, 0);
        C146156s1 c146156s1 = this.this$0;
        C147656ub c147656ub = this.$loggingIdStrategy;
        EnumC40731qI enumC40731qI = this.$contextHostSurface;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.$dataRendered.A00();
        InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
        InterfaceC22249AiT interfaceC22249AiT = c170917yR.A03;
        if (interfaceC22249AiT != null) {
            boolean z = c170917yR.A04;
            C45201yg c45201yg = c170917yR.A02;
            if (c45201yg != null) {
                if (interfaceC22249AiT.Awf() == 2) {
                    FbUserSession fbUserSession = c146156s1.A00;
                    C24750yX.A0G(fbUserSession, 1);
                    List<C2Q9> list = c45201yg.A00;
                    boolean z2 = false;
                    if (!AbstractC165607oQ.A1a(list)) {
                        for (C2Q9 c2q9 : list) {
                            List list2 = c2q9.A06;
                            if (list2 != null || c2q9.A05 != null) {
                                boolean z3 = false;
                                if (list2 != null && !list2.isEmpty() && ImmutableList.copyOf((Collection) AbstractC1072852c.A00(new Predicates.InstanceOfPredicate(InterfaceC21908AcS.class), list2)).size() > 0) {
                                    z3 = true;
                                }
                                List list3 = c2q9.A05;
                                boolean z4 = false;
                                if (list3 != null && !list3.isEmpty() && ImmutableList.copyOf((Collection) AbstractC1072852c.A00(new Predicates.InstanceOfPredicate(InterfaceC21908AcS.class), list3)).size() > 0) {
                                    z4 = true;
                                }
                                if (z3 || z4) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                    }
                    List listB9h2 = interfaceC22249AiT.B9h();
                    if (listB9h2 == null) {
                        listB9h2 = C17700kr.A00;
                    }
                    int size = listB9h2.size();
                    C4H1 c4h1 = (C4H1) C272118f.A01(32951);
                    ThreadKey threadKey = c146156s1.A05;
                    c4h1.A01(threadKey, AbstractC10760Rg.A0V("MessagesContainerRootComponent onDataRendered numRenderableMessages = ", size));
                    ArrayList arrayListA0t = null;
                    ArrayList arrayListA0t2 = null;
                    ((MessagingPerformanceLogger) C272118f.A01(66918)).A0T(fbUserSession, threadKey, enumC40731qI, null, null);
                    List listB9h3 = interfaceC22249AiT.B9h();
                    if (listB9h3 == null) {
                        c03rA0z = new C03R(null, null);
                    } else {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        Iterator it = listB9h3.iterator();
                        while (it.hasNext()) {
                            C131016Ek c131016Ek = (C131016Ek) ((InterfaceC21908AcS) it.next());
                            C2ZY c2zy = ((AbstractC187088rA) c131016Ek.A00).A04;
                            Number number = (Number) linkedHashMapA102.get(c2zy);
                            linkedHashMapA102.put(c2zy, Integer.valueOf((number != null ? number.intValue() : 0) + 1));
                            C6ET c6et = (C6ET) c131016Ek.A01.A01.A00(C6ET.A01);
                            if (c6et != null) {
                                String str3 = c6et.A00;
                                Number number2 = (Number) linkedHashMapA10.get(str3);
                                linkedHashMapA10.put(str3, Integer.valueOf((number2 != null ? number2.intValue() : 0) + 1));
                            }
                        }
                        c03rA0z = AbstractC165617oR.A0z(linkedHashMapA102, linkedHashMapA10);
                    }
                    Map map = (Map) c03rA0z.first;
                    String str4 = (String) c03rA0z.second;
                    List listB9h4 = interfaceC22249AiT.B9h();
                    if (listB9h4 == null) {
                        arrayListA1R = null;
                    } else {
                        arrayListA1R = AnonymousClass177.A1R(listB9h4);
                        Iterator it2 = listB9h4.iterator();
                        while (it2.hasNext()) {
                            arrayListA1R.add(((AbstractC187088rA) ((C131016Ek) ((InterfaceC21908AcS) it2.next())).A00).A04.toString());
                        }
                    }
                    List listB9h5 = interfaceC22249AiT.B9h();
                    if (listB9h5 != null) {
                        arrayListA0t = AnonymousClass001.A0t();
                        Iterator it3 = listB9h5.iterator();
                        while (it3.hasNext()) {
                            C6ET c6et2 = (C6ET) ((C131016Ek) ((InterfaceC21908AcS) it3.next())).A01.A01.A00(C6ET.A01);
                            if (c6et2 != null && (str2 = c6et2.A00) != null) {
                                arrayListA0t.add(str2);
                            }
                        }
                    }
                    List listB9h6 = interfaceC22249AiT.B9h();
                    if (listB9h6 != null) {
                        arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it4 = listB9h6.iterator();
                        while (it4.hasNext()) {
                            C186228pe c186228pe = (C186228pe) ((C131016Ek) ((InterfaceC21908AcS) it4.next())).A00.B09(C1295168c.A00);
                            if (c186228pe != null && (numValueOf = Integer.valueOf(c186228pe.A00)) != null) {
                                arrayListA0t2.add(numValueOf);
                            }
                        }
                    }
                    InterfaceC22186AhF interfaceC22186AhFAwd = interfaceC22249AiT.Awd();
                    C24750yX.A0C(interfaceC22186AhFAwd);
                    C03R c03r = (!(interfaceC22186AhFAwd instanceof C130376Bm) || (c130376Bm = (C130376Bm) interfaceC22186AhFAwd) == null) ? new C03R(null, null) : C18O.A0y(Integer.valueOf(c130376Bm.A01), c130376Bm.A02);
                    Integer num = (Integer) c03r.first;
                    Integer num2 = (Integer) c03r.second;
                    C066307b c066307b = new C066307b(c170917yR.A00, c170917yR.A01);
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    List listB9h7 = interfaceC22249AiT.B9h();
                    if (listB9h7 != null) {
                        int i = 0;
                        for (Object obj2 : listB9h7) {
                            int i2 = i + 1;
                            if (i < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) obj2;
                            int i3 = c066307b.A00;
                            if (i > c066307b.A01 || i3 > i) {
                                arrayListA0t4.add(((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A08);
                            } else {
                                arrayListA0t3.add(((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A08);
                            }
                            i = i2;
                        }
                    }
                    MessageListOnDataRendered messageListOnDataRendered = new MessageListOnDataRendered(Boolean.valueOf(atomicBoolean.get()), C18O.A03(threadKey), z2);
                    C140056gy c140056gyA00 = AbstractC141026ih.A00();
                    c140056gyA00.A07 = enumC40731qI.name();
                    Integer numValueOf2 = Integer.valueOf(size);
                    c140056gyA00.A04 = numValueOf2;
                    c140056gyA00.A0J = map;
                    c140056gyA00.A0E = arrayListA0t;
                    c140056gyA00.A0I = arrayListA0t2;
                    c140056gyA00.A0A = str4;
                    c140056gyA00.A0F = arrayListA1R;
                    c140056gyA00.A0C = threadKey.A06.toString();
                    c140056gyA00.A02 = num;
                    c140056gyA00.A03 = num2;
                    c140056gyA00.A0H = arrayListA0t3;
                    c140056gyA00.A0D = arrayListA0t4;
                    C25W.A01(c140056gyA00, messageListOnDataRendered);
                    c146156s1.A0F.Cjl(new OnMessageListDataRendered(numValueOf2));
                    InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                    C130656Ct c130656Ct = (C130656Ct) interfaceC22249AiT.B06().A00(C130656Ct.A01);
                    interfaceC875945wA00.Cjl(new MessageListOnDataRenderEnd(threadKey, c130656Ct != null ? c130656Ct.A00 : null, z));
                    Object objA01 = C272118f.A01(67031);
                    ((C29321Iv) objA01).A05(5505032, (short) 2);
                    if (objA01 == null) {
                        objA01 = C272118f.A01(67031);
                    }
                    ((C29321Iv) objA01).A05(937170214, (short) 2);
                    synchronized (C272118f.A01(66919)) {
                    }
                    ((C141566jn) C272118f.A01(66652)).A01();
                    C144566p2 c144566p2 = c146156s1.A06.A00;
                    if (!c144566p2.A00) {
                        c144566p2.A00 = true;
                        InterfaceC22063Aez[] interfaceC22063AezArr = c144566p2.A01;
                        int i4 = 0;
                        do {
                            interfaceC22063AezArr[i4].A86();
                            i4++;
                        } while (i4 < 2);
                    }
                    if (z) {
                        C52082Sn c52082Sn = c146156s1.A04;
                        C130566Ck c130566CkAZ0 = interfaceC22249AiT.AZ0();
                        C24750yX.A0C(c130566CkAZ0);
                        C24750yX.A0G(c52082Sn, 0);
                        if (!c130566CkAZ0.equals(C130566Ck.A03)) {
                            int i5 = c130566CkAZ0.A00 + 2;
                            int height = 0;
                            if (c130566CkAZ0.A01 == C0RG.A01) {
                                c52082Sn.A05(i5, false);
                            } else {
                                RecyclerView recyclerViewA02 = c52082Sn.A02();
                                if (recyclerViewA02 != null) {
                                    C44C c44cA0l = recyclerViewA02.A0l(i5);
                                    if (c44cA0l != null && (view = c44cA0l.A0I) != null) {
                                        height = view.getHeight();
                                    }
                                    height = (recyclerViewA02.getHeight() / 2) - height;
                                }
                                c52082Sn.A04(i5, height);
                            }
                        }
                        InterfaceC22242AiM interfaceC22242AiM = c146156s1.A0Q;
                        interfaceC22242AiM.DIC(interfaceC22249AiT.B9h());
                        C131056Eo c131056Eo = (C131056Eo) interfaceC22249AiT.B06().A00(C131056Eo.A01);
                        interfaceC22242AiM.CZc(c131056Eo != null ? c131056Eo.A00 : null);
                        c9hp = (C9HP) interfaceC22249AiT.B06().A00(C9HP.A03);
                        if (c9hp != null) {
                            interfaceC22242AiM.CQE(c9hp.A02, c9hp.A01, c9hp.A00);
                        }
                        List listB9h8 = interfaceC22249AiT.B9h();
                        C4H5 c4h5 = c146156s1.A0D;
                        C24750yX.A0G(c147656ub, 0);
                        C24750yX.A0G(c4h5, 2);
                        arrayListA00 = AbstractC169187vW.A00(listB9h8);
                        if (arrayListA00 != null) {
                            C171247z0 c171247z0 = new C171247z0();
                            new C186588qH(arrayListA00, 12).invoke(c171247z0);
                            c4h5.ARf(new C1513672j(c171247z0));
                        }
                        c144636p9 = c146156s1.A0T;
                        listB9h = interfaceC22249AiT.B9h();
                        if (listB9h != null && !listB9h.isEmpty() && !c144636p9.A07) {
                            if (c144636p9.A06) {
                                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                                for (Object obj3 : listB9h) {
                                    InterfaceC164647mX interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) obj3)).A00;
                                    InterfaceC164647mX interfaceC164647mX2 = c144636p9.A02;
                                    C24750yX.A0G(interfaceC164647mX, 0);
                                    if (AbstractC171267z2.A00.compare(interfaceC164647mX, interfaceC164647mX2) <= 0) {
                                        break;
                                    }
                                    arrayListA0t6.add(obj3);
                                }
                                Iterator it5 = arrayListA0t6.iterator();
                                while (it5.hasNext()) {
                                    arrayListA0t5.add(it5.next());
                                }
                                InterfaceC21908AcS interfaceC21908AcS2 = (InterfaceC21908AcS) AbstractC12100Xa.A0V(arrayListA0t5);
                                if (interfaceC21908AcS2 != null) {
                                    c144636p9.A02 = ((C131016Ek) interfaceC21908AcS2).A00;
                                }
                                Iterator it6 = AbstractC12100Xa.A0k(arrayListA0t5).iterator();
                                while (it6.hasNext()) {
                                    InterfaceC164647mX interfaceC164647mX3 = ((C131016Ek) ((InterfaceC21908AcS) it6.next())).A00;
                                    if (!((AbstractC187088rA) interfaceC164647mX3).A0F) {
                                        c144636p9.A0A.ChO((AnonymousClass806) c144636p9.A09.A00.get(), interfaceC164647mX3);
                                    }
                                }
                                InterfaceC164647mX interfaceC164647mX4 = c144636p9.A04;
                                HashMap mapA0w = AnonymousClass001.A0w();
                                int size2 = listB9h.size() - c144636p9.A00;
                                int iIntValue = 0;
                                if (size2 < 0) {
                                    size2 = 0;
                                }
                                int i6 = size2 + c144636p9.A01;
                                ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                                for (Object obj4 : listB9h) {
                                    InterfaceC164647mX interfaceC164647mX5 = ((C131016Ek) ((InterfaceC21908AcS) obj4)).A00;
                                    C24750yX.A0G(interfaceC164647mX5, 0);
                                    if (AbstractC171267z2.A00.compare(interfaceC164647mX5, interfaceC164647mX4) < 0 && i6 < 0) {
                                        break;
                                    }
                                    arrayListA0t7.add(obj4);
                                }
                                Iterator it7 = arrayListA0t7.iterator();
                                int i7 = 0;
                                boolean z5 = false;
                                while (it7.hasNext()) {
                                    InterfaceC164647mX interfaceC164647mX6 = ((C131016Ek) ((InterfaceC21908AcS) it7.next())).A00;
                                    i7++;
                                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX6;
                                    if (abstractC187088rA.A0F) {
                                        if (C6E4.A02(interfaceC164647mX6)) {
                                            C24750yX.A0G(interfaceC164647mX6, 0);
                                            String str5 = abstractC187088rA.A0A;
                                            if (str5 == null) {
                                                str5 = abstractC187088rA.A08;
                                            }
                                            mapA0w.put(str5, interfaceC164647mX6);
                                            interfaceC164647mX4 = interfaceC164647mX6;
                                        }
                                        Map map2 = c144636p9.A05;
                                        C24750yX.A0G(interfaceC164647mX6, 0);
                                        String str6 = abstractC187088rA.A0A;
                                        String str7 = str6;
                                        if (str6 == null) {
                                            str6 = abstractC187088rA.A08;
                                        }
                                        if (map2.containsKey(str6) && (!C6E4.A01(interfaceC164647mX6))) {
                                            Map map3 = c144636p9.A0C;
                                            String str8 = str7;
                                            if (str7 == null) {
                                                str8 = abstractC187088rA.A08;
                                            }
                                            if (!map3.containsKey(str8)) {
                                                ((AnonymousClass806) c144636p9.A09.A00.get()).A0B(EnumC1720081a.A0A);
                                                String str9 = str7;
                                                if (str7 == null) {
                                                    str9 = abstractC187088rA.A08;
                                                }
                                                map3.put(str9, interfaceC164647mX6);
                                            }
                                        }
                                        Map map4 = c144636p9.A0B;
                                        String str10 = str7;
                                        if (str7 == null) {
                                            str10 = abstractC187088rA.A08;
                                        }
                                        if ((!map4.containsKey(str10)) && abstractC187088rA.A04 == C2ZY.A06) {
                                            if (str7 == null) {
                                                str7 = abstractC187088rA.A08;
                                            }
                                            map4.put(str7, interfaceC164647mX6);
                                            if (AbstractC171267z2.A00.compare(interfaceC164647mX6, c144636p9.A03) > 0 && !z5) {
                                                c144636p9.A03 = interfaceC164647mX6;
                                                ((AnonymousClass806) c144636p9.A09.A00.get()).A0B(EnumC1720081a.A09);
                                                z5 = true;
                                            }
                                        }
                                    }
                                }
                                c144636p9.A04 = interfaceC164647mX4;
                                c144636p9.A05 = mapA0w;
                                Integer numValueOf3 = Integer.valueOf(i7);
                                if (!mapA0w.isEmpty() && numValueOf3 != null) {
                                    iIntValue = numValueOf3.intValue();
                                }
                                c144636p9.A01 = iIntValue;
                            } else {
                                c144636p9.A02 = ((C131016Ek) ((InterfaceC21908AcS) AbstractC12100Xa.A0U(listB9h))).A00;
                                c144636p9.A04 = ((C131016Ek) ((InterfaceC21908AcS) AbstractC12100Xa.A0U(listB9h))).A00;
                                Iterator it8 = listB9h.iterator();
                                while (it8.hasNext()) {
                                    InterfaceC164647mX interfaceC164647mX7 = ((C131016Ek) ((InterfaceC21908AcS) it8.next())).A00;
                                    C24750yX.A0G(interfaceC164647mX7, 0);
                                    AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX7;
                                    if (abstractC187088rA2.A04 == C2ZY.A06) {
                                        Map map5 = c144636p9.A0B;
                                        String str11 = abstractC187088rA2.A0A;
                                        if (str11 == null) {
                                            str11 = abstractC187088rA2.A08;
                                        }
                                        map5.put(str11, interfaceC164647mX7);
                                        if (AbstractC171267z2.A00.compare(interfaceC164647mX7, c144636p9.A03) > 0) {
                                            c144636p9.A03 = interfaceC164647mX7;
                                        }
                                    }
                                }
                                c144636p9.A06 = false;
                            }
                            c144636p9.A00 = listB9h.size();
                        }
                        c146156s1.A0M.A01(c147656ub, interfaceC22249AiT.B9h());
                        c169137vQ = c146156s1.A0N;
                        if (c169137vQ != null) {
                            final FbUserSession fbUserSession2 = c146156s1.A00;
                            final HeterogeneousMap heterogeneousMapB06 = interfaceC22249AiT.B06();
                            C24750yX.A0C(heterogeneousMapB06);
                            C24750yX.A0G(fbUserSession2, 0);
                            if (!C24750yX.areEqual(c169137vQ.A03.getAndSet(heterogeneousMapB06), heterogeneousMapB06) && !c169137vQ.A02.get()) {
                                C273418w.A0E(c169137vQ.A00).execute(new Runnable() { // from class: X.89q
                                    public static final String __redex_internal_original_name = "MessageStreamMetadataChangeTracker$onDataRendered$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C169137vQ c169137vQ2 = c169137vQ;
                                        if (heterogeneousMapB06.A00(C6SO.A00) != null) {
                                            c169137vQ2.A01.Cjl(new OnUnsentMessageDetected());
                                        }
                                    }
                                });
                            }
                        }
                    }
                } else if (z) {
                    InterfaceC22242AiM interfaceC22242AiM2 = c146156s1.A0Q;
                    interfaceC22242AiM2.DIC(interfaceC22249AiT.B9h());
                    C131056Eo c131056Eo2 = (C131056Eo) interfaceC22249AiT.B06().A00(C131056Eo.A01);
                    interfaceC22242AiM2.CZc(c131056Eo2 != null ? c131056Eo2.A00 : null);
                    c9hp = (C9HP) interfaceC22249AiT.B06().A00(C9HP.A03);
                    if (c9hp != null) {
                    }
                    List listB9h82 = interfaceC22249AiT.B9h();
                    C4H5 c4h52 = c146156s1.A0D;
                    C24750yX.A0G(c147656ub, 0);
                    C24750yX.A0G(c4h52, 2);
                    arrayListA00 = AbstractC169187vW.A00(listB9h82);
                    if (arrayListA00 != null) {
                    }
                    c144636p9 = c146156s1.A0T;
                    listB9h = interfaceC22249AiT.B9h();
                    if (listB9h != null) {
                        if (c144636p9.A06) {
                        }
                        c144636p9.A00 = listB9h.size();
                    }
                    c146156s1.A0M.A01(c147656ub, interfaceC22249AiT.B9h());
                    c169137vQ = c146156s1.A0N;
                    if (c169137vQ != null) {
                    }
                }
                return C0Es.A00;
            }
            str = "changesInfo";
        } else {
            str = "messages";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
