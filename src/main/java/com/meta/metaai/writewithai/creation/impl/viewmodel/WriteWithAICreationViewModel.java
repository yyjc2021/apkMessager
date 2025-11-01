package com.meta.metaai.writewithai.creation.impl.viewmodel;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22363AkO;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36441HSw;
import p000X.AbstractC40255J6s;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass189;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0JZ;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C209539xm;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C29026Dlo;
import p000X.C36488HVg;
import p000X.C39700ItS;
import p000X.C39701ItT;
import p000X.C40328J9x;
import p000X.C40345JAo;
import p000X.C40946JZb;
import p000X.C40947JZc;
import p000X.C40959JZo;
import p000X.C40971Ja0;
import p000X.C41745Jmq;
import p000X.C41746Jmr;
import p000X.C41751Jmw;
import p000X.C41757Jn2;
import p000X.C41775JnL;
import p000X.C41862Jqi;
import p000X.C42017Jtt;
import p000X.C42023Ju0;
import p000X.C43258Kbm;
import p000X.C43339Kdg;
import p000X.C56332fO;
import p000X.ECK;
import p000X.EnumC39756IuP;
import p000X.EnumC39955Ixc;
import p000X.EnumC40028Iys;
import p000X.EnumC40032Iyw;
import p000X.EnumC40033Iyx;
import p000X.EnumC40063Izd;
import p000X.EnumC40065Izf;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44627Kzl;
import p000X.JZ7;
import p000X.KPU;
import p000X.KPV;
import p000X.KPW;
import p000X.KPZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class WriteWithAICreationViewModel extends ViewModel {
    public Application A00;
    public AnonymousClass473 A01;
    public C41862Jqi A02;
    public C42017Jtt A03;
    public WriteSuggestionsRepository A04;
    public JZ7 A05;
    public C40971Ja0 A06;
    public String A07;
    public C0WC A08;
    public C0WC A09;
    public C0WC A0A;
    public C0WF A0B;
    public C0WF A0C;
    public C0WF A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public static C40971Ja0 A00(WriteWithAICreationViewModel writeWithAICreationViewModel, C40971Ja0 c40971Ja0) {
        C40946JZb c40946JZb = c40971Ja0.A02;
        C0WC c0wc = writeWithAICreationViewModel.A0A;
        String str = ((C40959JZo) c0wc.getValue()).A06;
        String str2 = c40946JZb.A04;
        String str3 = c40946JZb.A05;
        String str4 = c40946JZb.A03;
        C40946JZb c40946JZb2 = new C40946JZb(c40946JZb.A00, c40946JZb.A01, str, str2, str3, str4);
        String str5 = c40971Ja0.A0A;
        String str6 = c40971Ja0.A06;
        int i = c40971Ja0.A00;
        Integer num = c40971Ja0.A05;
        String str7 = c40971Ja0.A0B;
        boolean z = c40971Ja0.A0J;
        C41751Jmw c41751Jmw = c40971Ja0.A04;
        boolean z2 = c40971Ja0.A0H;
        String str8 = c40971Ja0.A07;
        MetaAILoggingParams metaAILoggingParams = c40971Ja0.A01;
        boolean z3 = c40971Ja0.A0D;
        boolean z4 = c40971Ja0.A0E;
        boolean z5 = c40971Ja0.A0G;
        boolean z6 = c40971Ja0.A0F;
        boolean z7 = c40971Ja0.A0L;
        C209539xm c209539xm = c40971Ja0.A03;
        List list = c40971Ja0.A0C;
        C40971Ja0 c40971Ja02 = new C40971Ja0(metaAILoggingParams, c40946JZb2, c209539xm, c41751Jmw, num, str5, str6, str7, str8, c40971Ja0.A08, c40971Ja0.A09, list, i, z, z2, z3, z4, z5, z6, z7, c40971Ja0.A0I, c40971Ja0.A0K);
        c0wc.getValue();
        return c40971Ja02;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(C39701ItT c39701ItT, WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC44627Kzl interfaceC44627Kzl, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        List list;
        String str2;
        String str3;
        WriteWithAICreationViewModel writeWithAICreationViewModel2 = writeWithAICreationViewModel;
        InterfaceC44627Kzl interfaceC44627Kzl2 = interfaceC44627Kzl;
        C39701ItT c39701ItT2 = c39701ItT;
        if (C22712AqD.A02(40, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(writeWithAICreationViewModel, interfaceC09350Kg, 40);
            }
        }
        Object objA02 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            WriteSuggestionsRepository writeSuggestionsRepository = writeWithAICreationViewModel.A04;
            C40971Ja0 c40971Ja0A00 = A00(writeWithAICreationViewModel, writeWithAICreationViewModel.A06);
            C22712AqD.A00(writeWithAICreationViewModel, interfaceC44627Kzl, c39701ItT, c22712AqD, 1);
            objA02 = writeSuggestionsRepository.A02(interfaceC44627Kzl, c40971Ja0A00, str, c22712AqD);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c39701ItT2 = (C39701ItT) c22712AqD.A03;
            interfaceC44627Kzl2 = (InterfaceC44627Kzl) c22712AqD.A02;
            writeWithAICreationViewModel2 = (WriteWithAICreationViewModel) c22712AqD.A01;
            C0AX.A01(objA02);
        }
        C40947JZc c40947JZc = (C40947JZc) objA02;
        List list2 = c40947JZc.A05;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list2) {
            if (!AbstractC18130li.A0Q(((JZ7) obj).A01)) {
                arrayListA0t.add(obj);
            }
        }
        int i3 = 0;
        List listA0p = AbstractC12100Xa.A0p(arrayListA0t, writeWithAICreationViewModel2.A06.A00);
        if (listA0p.isEmpty()) {
            C41746Jmr c41746Jmr = c40947JZc.A00;
            A04(writeWithAICreationViewModel2, c41746Jmr);
            if (c39701ItT2 != null) {
                list = c39701ItT2.A03;
                str2 = c39701ItT2.A00;
                str3 = c39701ItT2.A01;
            } else {
                list = null;
                str2 = null;
                str3 = null;
            }
            A05(writeWithAICreationViewModel2, c41746Jmr, interfaceC44627Kzl2, str2, str3, null, c40947JZc.A01, list, false);
        } else {
            ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
            for (Object obj2 : listA0p) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                JZ7 jz7 = (JZ7) obj2;
                C24750yX.A0G(jz7, 2);
                KPV kpv = new KPV();
                kpv.A00 = i3;
                kpv.A01 = jz7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1R.add(kpv);
                i3 = i4;
            }
            A07(writeWithAICreationViewModel2, interfaceC44627Kzl2, c40947JZc.A02, c40947JZc.A03, c40947JZc.A04, c40947JZc.A01, arrayListA1R, false, false, false);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C39701ItT c39701ItT, WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC44627Kzl interfaceC44627Kzl, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        Object obj;
        Object obj2 = writeWithAICreationViewModel;
        Object obj3 = interfaceC44627Kzl;
        if (C22712AqD.A02(41, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(writeWithAICreationViewModel, interfaceC09350Kg, 41);
            }
        }
        Object objA03 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            C40971Ja0 c40971Ja0 = writeWithAICreationViewModel.A06;
            WriteSuggestionsRepository writeSuggestionsRepository = writeWithAICreationViewModel.A04;
            C40971Ja0 c40971Ja0A00 = A00(writeWithAICreationViewModel, c40971Ja0);
            C22712AqD.A00(writeWithAICreationViewModel, interfaceC44627Kzl, c39701ItT, c22712AqD, 2);
            objA03 = writeSuggestionsRepository.A03(interfaceC44627Kzl, c40971Ja0A00, str, c22712AqD);
            obj = c39701ItT;
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                return C0Es.A00;
            }
            Object obj4 = c22712AqD.A03;
            obj3 = c22712AqD.A02;
            obj2 = c22712AqD.A01;
            C0AX.A01(objA03);
            obj = obj4;
        }
        AnonymousClass189 anonymousClass189 = new AnonymousClass189(new C43339Kdg(obj2, obj3, obj, null, 4), objA03, 0);
        C43258Kbm c43258Kbm = new C43258Kbm(obj2, obj3, 22);
        c22712AqD.A01 = null;
        c22712AqD.A02 = null;
        c22712AqD.A03 = null;
        c22712AqD.A00 = 3;
        if (anonymousClass189.collect(c43258Kbm, c22712AqD) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static final String A03(WriteWithAICreationViewModel writeWithAICreationViewModel) {
        String strA0e;
        if (writeWithAICreationViewModel.A07 != null || (strA0e = writeWithAICreationViewModel.A06.A02.A03) == null || strA0e.length() <= 0) {
            strA0e = C18O.A0e();
            C24750yX.A0F(strA0e);
        }
        writeWithAICreationViewModel.A07 = strA0e;
        return strA0e;
    }

    public static final void A04(WriteWithAICreationViewModel writeWithAICreationViewModel, C41746Jmr c41746Jmr) {
        C0WC c0wc = writeWithAICreationViewModel.A0A;
        C40959JZo c40959JZo = (C40959JZo) c0wc.getValue();
        InterfaceC44627Kzl interfaceC44627Kzl = c40959JZo.A04;
        String str = c40959JZo.A06;
        String str2 = c40959JZo.A07;
        String str3 = c40959JZo.A05;
        c0wc.D60(C40959JZo.A00(c40959JZo.A00, c40959JZo.A01, c40959JZo.A02, c41746Jmr, interfaceC44627Kzl, str, str2, str3, c40959JZo.A08, c40959JZo.A09));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A05(WriteWithAICreationViewModel writeWithAICreationViewModel, C41746Jmr c41746Jmr, InterfaceC44627Kzl interfaceC44627Kzl, String str, String str2, String str3, String str4, List list, boolean z) {
        C0WC c0wc;
        C40959JZo c40959JZoA00;
        if (!z) {
            writeWithAICreationViewModel.A03.A06();
        }
        if (list == null || list.isEmpty()) {
            C0WC c0wc2 = writeWithAICreationViewModel.A0A;
            C40959JZo c40959JZo = (C40959JZo) c0wc2.getValue();
            C24750yX.A0G(c41746Jmr, 1);
            C39700ItS c39700ItS = new C39700ItS();
            c39700ItS.A00 = c41746Jmr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41757Jn2 c41757Jn2 = AbstractC36435HSq.A1F(c0wc2).A02;
            boolean z2 = !c41746Jmr.A01;
            c40959JZoA00 = C40959JZo.A00(new C41745Jmq(AbstractC36435HSq.A1F(c0wc2).A00.A01, z2), c39700ItS, new C41757Jn2(c41757Jn2.A00, c41757Jn2.A03, c41757Jn2.A02, z2), c40959JZo.A03, interfaceC44627Kzl, c40959JZo.A06, c40959JZo.A07, c40959JZo.A05, c40959JZo.A08, c40959JZo.A09);
            c0wc = c0wc2;
        } else {
            A07(writeWithAICreationViewModel, interfaceC44627Kzl, str, str2, str3, str4, list, !c41746Jmr.A01, false, false);
            C0WC c0wc3 = writeWithAICreationViewModel.A08;
            KPW kpw = new KPW();
            kpw.A00 = c41746Jmr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c40959JZoA00 = kpw;
            c0wc = c0wc3;
        }
        c0wc.D60(c40959JZoA00);
    }

    public static final void A06(WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC44627Kzl interfaceC44627Kzl, String str, String str2) {
        writeWithAICreationViewModel.A0E = false;
        writeWithAICreationViewModel.A0F = false;
        C0WC c0wc = writeWithAICreationViewModel.A0A;
        AbstractC40255J6s abstractC40255J6s = AbstractC36435HSq.A1F(c0wc).A01;
        AbstractC40255J6s abstractC40255J6s2 = abstractC40255J6s instanceof C39701ItT ? abstractC40255J6s : null;
        AbstractC36435HSq.A1F(c0wc).A04.equals(interfaceC44627Kzl);
        C0WC c0wc2 = writeWithAICreationViewModel.A0A;
        C40959JZo c40959JZo = (C40959JZo) c0wc2.getValue();
        C40971Ja0 c40971Ja0 = writeWithAICreationViewModel.A06;
        int i = c40971Ja0.A00;
        boolean z = c40971Ja0.A0J;
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA09 = 0;
        while (iA09 < i) {
            KPU kpu = new KPU();
            kpu.A00 = iA09;
            iA09 = ECK.A09(kpu, arrayListA0u, iA09);
        }
        C39701ItT c39701ItT = new C39701ItT(null, null, null, arrayListA0u, z);
        C41757Jn2 c41757Jn2 = AbstractC36435HSq.A1F(c0wc2).A02;
        c0wc2.D60(C40959JZo.A00(new C41745Jmq(AbstractC36435HSq.A1F(c0wc2).A00.A01, true), c39701ItT, new C41757Jn2(c41757Jn2.A00, c41757Jn2.A03, c41757Jn2.A02, true), c40959JZo.A03, interfaceC44627Kzl, c40959JZo.A06, c40959JZo.A07, c40959JZo.A05, c40959JZo.A08, c40959JZo.A09));
        writeWithAICreationViewModel.A09.D60(writeWithAICreationViewModel.A08());
        if (str2 != null) {
            C0WC c0wc3 = writeWithAICreationViewModel.A0A;
            C40959JZo c40959JZo2 = (C40959JZo) c0wc3.getValue();
            InterfaceC44627Kzl interfaceC44627Kzl2 = c40959JZo2.A04;
            String str3 = c40959JZo2.A07;
            String str4 = c40959JZo2.A05;
            c0wc3.D60(C40959JZo.A00(c40959JZo2.A00, c40959JZo2.A01, c40959JZo2.A02, c40959JZo2.A03, interfaceC44627Kzl2, str2, str3, str4, c40959JZo2.A08, c40959JZo2.A09));
            List list = writeWithAICreationViewModel.A06.A0C;
            if (!list.isEmpty() && ((KPZ) list.get(0)).A00 == EnumC39756IuP.A02) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    AbstractC22358AkJ.A1V(((KPZ) obj).A03, str2, obj, arrayListA0t);
                }
                C40959JZo c40959JZoA1F = AbstractC36435HSq.A1F(c0wc3);
                C41757Jn2 c41757Jn22 = AbstractC36435HSq.A1F(c0wc3).A02;
                C41757Jn2 c41757Jn23 = new C41757Jn2(arrayListA0t, c41757Jn22.A03, false, c41757Jn22.A01);
                InterfaceC44627Kzl interfaceC44627Kzl3 = c40959JZoA1F.A04;
                String str5 = c40959JZoA1F.A06;
                String str6 = c40959JZoA1F.A07;
                String str7 = c40959JZoA1F.A05;
                c0wc3.D60(C40959JZo.A00(c40959JZoA1F.A00, c40959JZoA1F.A01, c41757Jn23, c40959JZoA1F.A03, interfaceC44627Kzl3, str5, str6, str7, c40959JZoA1F.A08, c40959JZoA1F.A09));
            }
        }
        AbstractC42681u7.A02(null, null, new C29026Dlo(writeWithAICreationViewModel, interfaceC44627Kzl, abstractC40255J6s2, str, null, 21), ViewModelKt.getViewModelScope(writeWithAICreationViewModel), 3);
    }

    public static final void A07(WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC44627Kzl interfaceC44627Kzl, String str, String str2, String str3, String str4, List list, boolean z, boolean z2, boolean z3) {
        List listA0e = list;
        if (z2) {
            int size = listA0e.size();
            int i = writeWithAICreationViewModel.A06.A00;
            if (size < i) {
                int size2 = i - listA0e.size();
                ArrayList arrayListA0u = AnonymousClass001.A0u(size2);
                int iA09 = 0;
                while (iA09 < size2) {
                    int size3 = (listA0e.size() + iA09) - 1;
                    KPU kpu = new KPU();
                    kpu.A00 = size3;
                    iA09 = ECK.A09(kpu, arrayListA0u, iA09);
                }
                listA0e = AbstractC12100Xa.A0e(arrayListA0u, listA0e);
            }
        }
        C39701ItT c39701ItT = new C39701ItT(str, str2, str3, listA0e, writeWithAICreationViewModel.A06.A0J);
        C0WC c0wc = writeWithAICreationViewModel.A0A;
        C40959JZo c40959JZo = (C40959JZo) c0wc.getValue();
        C41757Jn2 c41757Jn2 = AbstractC36435HSq.A1F(c0wc).A02;
        c0wc.D60(C40959JZo.A00(new C41745Jmq(AbstractC36435HSq.A1F(c0wc).A00.A01, z), c39701ItT, new C41757Jn2(c41757Jn2.A00, c41757Jn2.A03, c41757Jn2.A02, z), c40959JZo.A03, interfaceC44627Kzl, c40959JZo.A06, null, str4, c40959JZo.A08, z3));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C42023Ju0 A08() {
        List listA07;
        C24750yX.A0G(this.A01, 0);
        Application application = this.A00;
        String strA0v = AbstractC22353AkE.A0v(application, 2132026582);
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        Integer num = C0RG.A00;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0V;
        if (((C40959JZo) this.A0D.getValue()).A00.A01) {
            listA07 = C17700kr.A00;
        } else {
            C0WC c0wc = this.A0A;
            if (!AbstractC36435HSq.A1F(c0wc).A01.A00()) {
                boolean z = AbstractC36435HSq.A1F(c0wc).A03.A01;
                String strA0t = C18N.A0t(application, 2132026844);
                EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1o;
                C36488HVg c36488HVg = new C36488HVg(this, 21);
                listA07 = C24750yX.A07(new C41775JnL(enumC40032Iyw, z ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1G, z ? EnumC40033Iyx.A2G : EnumC40033Iyx.A1G, EnumC40028Iys.A0P, null, num, strA0t, c36488HVg, z));
            }
        }
        return new C42023Ju0(null, null, enumC39955Ixc, null, null, null, null, enumC40028Iys, strA0v, null, listA07, 16510844, false, false, false, false, false);
    }

    public final void A09() {
        Object value;
        C40959JZo c40959JZo;
        InterfaceC44627Kzl interfaceC44627Kzl;
        String str;
        String str2;
        String str3;
        C0WC c0wc = this.A0A;
        do {
            value = c0wc.getValue();
            c40959JZo = (C40959JZo) this.A0D.getValue();
            interfaceC44627Kzl = c40959JZo.A04;
            str = c40959JZo.A06;
            str2 = c40959JZo.A07;
            str3 = c40959JZo.A05;
        } while (!c0wc.AH4(value, C40959JZo.A00(c40959JZo.A00, c40959JZo.A01, c40959JZo.A02, c40959JZo.A03, interfaceC44627Kzl, str, str2, str3, false, c40959JZo.A09)));
    }

    public final void A0A(InterfaceC44627Kzl interfaceC44627Kzl) {
        C24750yX.A0G(interfaceC44627Kzl, 0);
        String strA03 = A03(this);
        C41862Jqi c41862Jqi = this.A02;
        EnumC40065Izf enumC40065Izf = EnumC40065Izf.SUGGESTED_PROMPT;
        C41862Jqi.A00(null, enumC40065Izf, c41862Jqi, null, "retry_on_error_click", null, null, c41862Jqi.A05.A02.A03);
        String strBIU = interfaceC44627Kzl.BIU();
        String str = this.A07;
        EnumC40063Izd enumC40063Izd = c41862Jqi.A00;
        if (enumC40063Izd == null) {
            enumC40063Izd = EnumC40063Izd.SERVER_GENERATED;
        }
        C41862Jqi.A01(enumC40063Izd, enumC40065Izf, c41862Jqi, strBIU, str);
        A06(this, interfaceC44627Kzl, strA03, null);
    }

    public final void A0B(InterfaceC44627Kzl interfaceC44627Kzl, EnumC39756IuP enumC39756IuP) {
        String strA03 = A03(this);
        C41862Jqi c41862Jqi = this.A02;
        String strBIU = interfaceC44627Kzl.BIU();
        C41862Jqi.A01(enumC39756IuP == EnumC39756IuP.A02 ? EnumC40063Izd.SUGGESTED_CONTENT : (strBIU == null || strBIU.length() == 0) ? EnumC40063Izd.SERVER_GENERATED : EnumC40063Izd.SUGGESTED, EnumC40065Izf.BOTTOM_SHEET_OPEN, c41862Jqi, strBIU, this.A07);
        if (c41862Jqi.A05.A05 == C0RG.A0Y) {
            C56332fO c56332fO = new C56332fO(C18O.A0A(c41862Jqi.A01, C18M.A00(1597)), 93);
            C0JZ c0jz = c56332fO.A00;
            if (c0jz.isSampled()) {
                c0jz.A69("action_type", 10);
                AbstractC22363AkO.A19(c56332fO, "view_name", 54);
                c56332fO.A0C("agent_id", "867051314767696");
                c56332fO.A0C("thread_session_id", null);
                c56332fO.A0C("creation_session_id", null);
                c56332fO.Beo();
            }
        }
        A06(this, interfaceC44627Kzl, strA03, null);
    }

    public final void A0C(InterfaceC44627Kzl interfaceC44627Kzl, Boolean bool, String str) {
        EnumC40063Izd enumC40063Izd;
        EnumC40065Izf enumC40065Izf;
        C24750yX.A0G(interfaceC44627Kzl, 0);
        String strA03 = A03(this);
        C41862Jqi c41862Jqi = this.A02;
        String strBIU = interfaceC44627Kzl.BIU();
        String str2 = this.A07;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (strBIU != null && strBIU.length() != 0) {
            if (zBooleanValue) {
                EnumC40063Izd enumC40063Izd2 = c41862Jqi.A00;
                enumC40063Izd = EnumC40063Izd.SUGGESTED;
                if (enumC40063Izd2 == enumC40063Izd) {
                }
                C41862Jqi.A01(enumC40063Izd, enumC40065Izf, c41862Jqi, strBIU, str2);
                A06(this, interfaceC44627Kzl, strA03, str);
            }
            enumC40063Izd = EnumC40063Izd.USER_GENERATED;
            enumC40065Izf = EnumC40065Izf.NEW_PROMPT_INPUT;
            C41862Jqi.A01(enumC40063Izd, enumC40065Izf, c41862Jqi, strBIU, str2);
            A06(this, interfaceC44627Kzl, strA03, str);
        }
        enumC40063Izd = EnumC40063Izd.SERVER_GENERATED;
        enumC40065Izf = EnumC40065Izf.REGENERATE_BUTTON;
        C41862Jqi.A01(enumC40063Izd, enumC40065Izf, c41862Jqi, strBIU, str2);
        A06(this, interfaceC44627Kzl, strA03, str);
    }

    public final void A0D(Function0 function0, Function1 function1) {
        String str;
        String str2;
        C39701ItT c39701ItT;
        AbstractC40255J6s abstractC40255J6s = AbstractC36435HSq.A1F(this.A0A).A01;
        String str3 = null;
        if (!(abstractC40255J6s instanceof C39701ItT) || (c39701ItT = (C39701ItT) abstractC40255J6s) == null) {
            str = null;
            str2 = null;
        } else {
            str = c39701ItT.A00;
            str2 = c39701ItT.A01;
            str3 = c39701ItT.A02;
        }
        JZ7 jz7 = this.A05;
        if (jz7 == null) {
            function0.invoke();
            return;
        }
        String strA03 = jz7.A01;
        if (this.A06.A0H) {
            StringBuilder sb = new StringBuilder(strA03);
            Iterator itA0I = AbstractC36441HSw.A0I(strA03);
            while (itA0I.hasNext()) {
                C40328J9x c40328J9x = (C40328J9x) itA0I.next();
                sb.replace(c40328J9x.A01, c40328J9x.A00 + 1, c40328J9x.A02);
            }
            strA03 = C24750yX.A03(sb);
        }
        String str4 = this.A07;
        if (str4 == null) {
            str4 = "";
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        String str5 = this.A06.A07;
        String str6 = jz7.A00;
        boolean z = jz7.A02;
        C40345JAo c40345JAo = new C40345JAo();
        c40345JAo.A04 = strA03;
        c40345JAo.A02 = str4;
        c40345JAo.A01 = str;
        c40345JAo.A03 = str2;
        c40345JAo.A06 = str3;
        c40345JAo.A00 = str5;
        c40345JAo.A05 = str6;
        c40345JAo.A07 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c40345JAo);
    }
}
