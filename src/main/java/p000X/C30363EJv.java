package p000X;

import android.app.Activity;
import android.net.Uri;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.familycenter.dailytimelimit.blockingscreen.DailyTimeLimitBlockingScreenActivity;
import com.facebook.messaging.memories.model.MemoryHiddenThreadModel;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.secrettypes.SecretString;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.EJv */
/* loaded from: classes7.dex */
public final class C30363EJv implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f1673$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C30363EJv(Object obj, Object obj2, int i) {
        this.f1673$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:267:0x011d  */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        EK9 ek9;
        HT4 ht4A0F;
        HT4 ht4A0D;
        HT4 ht4A0O;
        HT4 ht4A0J;
        HT4 ht4A0I;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        TreeJNI treeJNIA0L;
        TreeJNI treeJNIA0L2;
        HT4 ht4A0J6;
        int intValue;
        HT4 ht4A0I2;
        String strA0t;
        String strA0t2;
        Long lA0g;
        Long lA0g2;
        ParticipantInfo participantInfo;
        SecretString secretString;
        HT4 ht4A0J7;
        switch (this.f1673$t) {
            case 0:
                if (interfaceC50532OXf == null) {
                    ((C30362EJu) this.A00).A00.A07.set(false);
                    break;
                } else {
                    EK8 ek8 = (EK8) C273418w.A0D(((C30365EJx) this.A01).A02);
                    HT4 ht4A0I3 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                    if (ht4A0I3 == null || (ht4A0F = AbstractC165607oQ.A0F(ht4A0I3, EK7.class, 139874104)) == null || (ht4A0D = ECH.A0D(ht4A0F, EK6.class, 758223500)) == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0D, EK4.class, 1590339812, 2645995, 305248937)) == null || (ht4A0J = C18N.A0J(ht4A0O, C30373EKf.class, -664008627, -37804246)) == null || !ht4A0J.getBooleanValue(-719005771)) {
                        ek9 = ek8.A00;
                    } else {
                        List listA0c = ht4A0J.A0c(-760270266, C30375EKh.class, -885931683);
                        if (listA0c == null) {
                            listA0c = C17700kr.A00;
                        }
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0c);
                        Iterator it = listA0c.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(((HT4) it.next()).A0M(1982634631, C30374EKg.class, 2006618978));
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it2 = arrayListA1R.iterator();
                        while (it2.hasNext()) {
                            C30374EKg c30374EKg = (C30374EKg) it2.next();
                            ek8.A01.A00.get();
                            C22641Ap3 c22641Ap3A00 = C22677Apd.A00(c30374EKg, null, 1, false);
                            if (c22641Ap3A00 != null) {
                                arrayListA0t.add(c22641Ap3A00);
                            }
                        }
                        ek9 = new EK9(arrayListA0t);
                    }
                    C30362EJu c30362EJu = (C30362EJu) this.A00;
                    C24750yX.A0G(ek9, 0);
                    C22627Aop c22627Aop = c30362EJu.A00;
                    List<C22641Ap3> list = ek9.A00;
                    if (!list.isEmpty()) {
                        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319080973745052L);
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        for (C22641Ap3 c22641Ap3 : list) {
                            Uri uri = c22641Ap3.A03;
                            if (uri != null) {
                                arrayListA0t2.add(new C22642Ap4(uri, c22641Ap3.A01, c22641Ap3));
                            }
                        }
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        Iterator it3 = arrayListA0t2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            if (hashSetA0x.add(((C22642Ap4) next).A02.A05.A02)) {
                                arrayListA0t3.add(next);
                            }
                        }
                        c22627Aop.A08.set(arrayListA0t3);
                        Iterator it4 = c22627Aop.A05.iterator();
                        while (it4.hasNext()) {
                            C30318EHz c30318EHz = ((EI0) it4.next()).A00;
                            c30318EHz.A01 = arrayListA0t3;
                            c30318EHz.A05 = false;
                            AbstractC42681u7.A02(null, null, new C22589Ao8(c30318EHz, null, 11), AbstractC93754aD.A10(), 3);
                        }
                    }
                    c22627Aop.A07.set(false);
                    break;
                }
                break;
            case 1:
                if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (ht4A0J2 = C18N.A0J(ht4A0I, C30914Ee3.class, -708702006, 1317715889)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C30913Ee2.class, -349370106, 1433065016)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, C30912Ee1.class, 545142747, 1574071519)) != null && (ht4A0J5 = C18N.A0J(ht4A0J4, C30911Ee0.class, -43077952, -2110378895)) != null && (treeJNIA0L = ht4A0J5.A0L(-1639984446, C30910Edz.class, 496990292)) != null) {
                    int intValue2 = treeJNIA0L.getIntValue(1748033536);
                    HT4 ht4A0J8 = C18N.A0J(ht4A0J3, C30909Edy.class, -566933834, -69119465);
                    if (ht4A0J8 == null || (treeJNIA0L2 = ht4A0J8.A0L(-43077952, C30908Edx.class, 1698945611)) == null || !treeJNIA0L2.getBooleanValue(890242084)) {
                        C95174cw c95174cw = ((Fv7) this.A00).A00;
                        C95174cw.A01(c95174cw);
                        c95174cw.A01.removeCallbacksAndMessages(null);
                        c95174cw.A07 = false;
                        break;
                    } else {
                        HT4 ht4A0J9 = C18N.A0J(ht4A0J3, C30909Edy.class, -566933834, -69119465);
                        if (ht4A0J9 != null && (ht4A0J6 = C18N.A0J(ht4A0J9, C30908Edx.class, -43077952, 1698945611)) != null) {
                            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J6, C30907Edw.class, -1934748638, 815164688);
                            Fv7 fv7 = (Fv7) this.A00;
                            Date time = Calendar.getInstance().getTime();
                            C24750yX.A0C(time);
                            String str = new SimpleDateFormat("EEEE", Locale.ENGLISH).format(Long.valueOf(time.getTime()));
                            C24750yX.A0C(str);
                            Locale locale = Locale.ROOT;
                            String strA1B = AbstractC93734aB.A1B(locale, str);
                            C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                            while (true) {
                                if (c4ggA0e.hasNext()) {
                                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                                    String strA0v = ht4A0V.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(249), -43636807);
                                    if (strA0v != null && AbstractC93734aB.A1B(locale, strA0v).equals(strA1B)) {
                                        intValue = ht4A0V.getIntValue(1247403426);
                                    }
                                } else {
                                    intValue = -1;
                                }
                            }
                            C95174cw c95174cw2 = fv7.A00;
                            Activity activityA0D = ((C1GO) C273418w.A0D(c95174cw2.A03)).A0D();
                            if (activityA0D != null) {
                                int i = c95174cw2.A00;
                                if (intValue2 > i) {
                                    c95174cw2.A00 = intValue2;
                                    i = intValue2;
                                }
                                if (i < intValue) {
                                    C95174cw.A01(c95174cw2);
                                }
                                if (c95174cw2.A00 < intValue || (activityA0D instanceof DailyTimeLimitBlockingScreenActivity)) {
                                    int i2 = intValue - intValue2;
                                    if (i2 <= 600) {
                                        C95174cw.A02(c95174cw2, i2);
                                    }
                                    if (!c95174cw2.A07) {
                                        c95174cw2.A07 = c95174cw2.A01.postDelayed(new RunnableC36030HBy(c95174cw2, intValue), 10000L);
                                        break;
                                    }
                                } else {
                                    C95174cw.A00(c95174cw2);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                if (interfaceC50532OXf != null && (ht4A0I2 = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null) {
                    ImmutableList immutableListA0c = ht4A0I2.A0c(205507841, C31093Egw.class, 1329087438);
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                    Iterator<E> it5 = immutableListA0c.iterator();
                    while (it5.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it5);
                        String strA0t3 = ht4A0V2.A0t(1930845088);
                        HT4 ht4A0J10 = C18N.A0J(ht4A0V2, C31092Egv.class, -1184643414, -1771038454);
                        if (ht4A0J10 != null) {
                            strA0t = ht4A0J10.A0t(1930607596);
                            strA0t2 = ht4A0J10.A0t(1333068768);
                        } else {
                            strA0t = null;
                            strA0t2 = null;
                        }
                        HT4 ht4A0J11 = C18N.A0J(ht4A0V2, C31090Egt.class, -1224321666, -592198140);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        if (ht4A0J11 != null) {
                            ImmutableList immutableListA0b = ht4A0J11.A0b(-710360522, C31089Egs.class);
                            ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0b);
                            Iterator<E> it6 = immutableListA0b.iterator();
                            while (it6.hasNext()) {
                                HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it6), C31088Egr.class, 67546775);
                                if (ht4A0N != null && (ht4A0J7 = C18N.A0J(ht4A0N, C31087Egq.class, 266399994, -1625507381)) != null) {
                                    C2ME c2me = new C2ME();
                                    AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
                                    C1CS c1cs = C1CS.A04;
                                    C79113lz c79113lzA0l = ECF.A0l();
                                    c79113lzA0l.A0C = c1cs;
                                    String strA0m = ht4A0J7.A0m();
                                    if (strA0m == null) {
                                        strA0m = "";
                                    }
                                    c79113lzA0l.A0A = C18N.A0a(strA0m);
                                    String strA0l = ht4A0J7.A0l();
                                    c79113lzA0l.A0E = strA0l != null ? strA0l : "";
                                    HT4 ht4A0O2 = ECF.A0O(ht4A0J7, C31086Egp.class, -2015966383);
                                    c79113lzA0l.A0G = ht4A0O2 != null ? ht4A0O2.A0n() : null;
                                    arrayListA0y2.add(ECI.A0Q(c79113lzA0l, c2me));
                                }
                            }
                            builder.addAll(arrayListA0y2);
                        }
                        ImmutableList immutableListA01 = C1C4.A01(builder);
                        ThreadParticipant threadParticipant = (ThreadParticipant) AbstractC12100Xa.A0V(immutableListA01);
                        String str2 = (threadParticipant == null || (participantInfo = threadParticipant.A05) == null || (secretString = participantInfo.A0A) == null) ? null : secretString.A00;
                        if (strA0t3 != null || str2 != null) {
                            if (strA0t != null) {
                                lA0g = AbstractC18180ln.A0g(strA0t);
                                if (strA0t2 == null) {
                                    lA0g2 = null;
                                }
                                C2TI c2ti = (C2TI) ht4A0V2.A0h(C2TI.A0W, 1931046991);
                                HT4 ht4A0Q = ECF.A0Q(ht4A0V2, C31091Egu.class, 2006791622);
                                String strA0n = ht4A0Q != null ? ht4A0Q.A0n() : null;
                                MemoryHiddenThreadModel memoryHiddenThreadModel = new MemoryHiddenThreadModel();
                                memoryHiddenThreadModel.A03 = lA0g;
                                memoryHiddenThreadModel.A02 = lA0g2;
                                memoryHiddenThreadModel.A04 = str2;
                                memoryHiddenThreadModel.A06 = strA0t3;
                                memoryHiddenThreadModel.A00 = c2ti;
                                memoryHiddenThreadModel.A05 = strA0n;
                                memoryHiddenThreadModel.A01 = immutableListA01;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0y.add(memoryHiddenThreadModel);
                            } else if (strA0t2 != null) {
                                lA0g = null;
                            }
                            lA0g2 = AbstractC18180ln.A0g(strA0t2);
                            C2TI c2ti2 = (C2TI) ht4A0V2.A0h(C2TI.A0W, 1931046991);
                            HT4 ht4A0Q2 = ECF.A0Q(ht4A0V2, C31091Egu.class, 2006791622);
                            if (ht4A0Q2 != null) {
                            }
                            MemoryHiddenThreadModel memoryHiddenThreadModel2 = new MemoryHiddenThreadModel();
                            memoryHiddenThreadModel2.A03 = lA0g;
                            memoryHiddenThreadModel2.A02 = lA0g2;
                            memoryHiddenThreadModel2.A04 = str2;
                            memoryHiddenThreadModel2.A06 = strA0t3;
                            memoryHiddenThreadModel2.A00 = c2ti2;
                            memoryHiddenThreadModel2.A05 = strA0n;
                            memoryHiddenThreadModel2.A01 = immutableListA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0y.add(memoryHiddenThreadModel2);
                        }
                    }
                    AbstractC22352AkD.A1V(this.A00, arrayListA0y);
                    break;
                }
                break;
            default:
                ((C4LW) this.A01).onSuccess(interfaceC50532OXf);
                break;
        }
    }
}
