package com.meta.metaai.task.core.viewmodel;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import com.meta.metaai.task.core.data.TaskRepository;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC36436HSr;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C22384Akk;
import p000X.C24750yX;
import p000X.C29008Dky;
import p000X.C39680It8;
import p000X.C39682ItA;
import p000X.C39685ItD;
import p000X.C39686ItE;
import p000X.C40933JYn;
import p000X.C40945JZa;
import p000X.C40982JaC;
import p000X.C41972Jsm;
import p000X.C43306Kco;
import p000X.C43336Kdd;
import p000X.C43337Kde;
import p000X.C43707Kjp;
import p000X.C43708Kjq;
import p000X.C4A5;
import p000X.C4SO;
import p000X.CKR;
import p000X.CO1;
import p000X.ECK;
import p000X.EnumC26019CNt;
import p000X.EnumC39752IuL;
import p000X.EnumC39894Iwd;
import p000X.EnumC40070Izk;
import p000X.HT5;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44398Kw1;
import p000X.J9Z;
import p000X.KPH;
import p000X.KPJ;
import p000X.KPK;
import p000X.KPM;
import p000X.KPN;
import p000X.KPO;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class TaskViewModel extends ViewModel {
    public static C0WC A09;
    public static C0WC A0A;
    public LifecycleCoroutineScope A00;
    public AnonymousClass473 A01;
    public C22384Akk A02;
    public TaskRepository A03;
    public C40982JaC A04;
    public C0WC A05;
    public C0WC A06;
    public C0WF A07;
    public C0WF A08;

    public static final C40945JZa A00(TaskViewModel taskViewModel) {
        C40945JZa c40945JZaA00 = HT5.A00(taskViewModel.A06);
        if (c40945JZaA00 != null) {
            return c40945JZaA00;
        }
        EnumC39752IuL enumC39752IuL = taskViewModel.A0D() ? EnumC39752IuL.A02 : EnumC39752IuL.A03;
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        Date time = calendar.getTime();
        C24750yX.A0C(time);
        EnumC39894Iwd enumC39894Iwd = EnumC39894Iwd.A05;
        long time2 = time.getTime();
        C40945JZa c40945JZa = new C40945JZa();
        c40945JZa.A03 = "";
        c40945JZa.A04 = "";
        c40945JZa.A05 = time;
        c40945JZa.A01 = enumC39894Iwd;
        c40945JZa.A00 = time2;
        c40945JZa.A02 = enumC39752IuL;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40945JZa;
    }

    public static final C40945JZa A01(TaskViewModel taskViewModel, int i) {
        Object next;
        C0WC c0wc = taskViewModel.A06;
        if (((HT5) c0wc.getValue()).A05 instanceof C39685ItD) {
            Iterator it = HT5.A04(c0wc).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((InterfaceC44398Kw1) next).getIndex() == i) {
                    break;
                }
            }
            InterfaceC44398Kw1 interfaceC44398Kw1 = (InterfaceC44398Kw1) next;
            if (interfaceC44398Kw1 != null && (interfaceC44398Kw1 instanceof KPK)) {
                return ((KPK) interfaceC44398Kw1).A01;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0095  */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Number] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C40945JZa c40945JZa, TaskViewModel taskViewModel, Integer num, InterfaceC09350Kg interfaceC09350Kg, Function0 function0, Function0 function02) {
        C29008Dky c29008Dky;
        Integer num2;
        if (C29008Dky.A02(27, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(taskViewModel, interfaceC09350Kg, 27);
            }
        }
        Object objA08 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA08);
            taskViewModel.A02.A03();
            C0WC c0wc = taskViewModel.A05;
            while (!c0wc.AH4(c0wc.getValue(), new KPN(2132026735))) {
            }
            TaskRepository taskRepository = taskViewModel.A03;
            List listA07 = C24750yX.A07(c40945JZa.A03);
            c29008Dky.A01 = taskViewModel;
            C29008Dky.A00(function0, function02, num, c29008Dky, 1);
            objA08 = taskRepository.A08(listA07, c29008Dky);
            num2 = num;
            if (objA08 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ?? r9 = (Number) c29008Dky.A04;
            function02 = (Function0) c29008Dky.A03;
            function0 = (Function0) c29008Dky.A02;
            taskViewModel = (TaskViewModel) c29008Dky.A01;
            C0AX.A01(objA08);
            num2 = r9;
        }
        if (AnonymousClass001.A1U(objA08)) {
            if (num2 != null) {
                List listA04 = HT5.A04(taskViewModel.A06);
                ArrayList<InterfaceC44398Kw1> arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : listA04) {
                    if (((InterfaceC44398Kw1) obj).getIndex() != num2.intValue()) {
                        arrayListA0t.add(obj);
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (InterfaceC44398Kw1 interfaceC44398Kw1 : arrayListA0t) {
                    if (interfaceC44398Kw1 instanceof KPK) {
                        arrayListA0t2.add(((KPK) interfaceC44398Kw1).A01);
                    }
                }
                A08(taskViewModel, arrayListA0t2);
            }
            C0WC c0wc2 = taskViewModel.A05;
            while (!c0wc2.AH4(c0wc2.getValue(), KPO.A00)) {
            }
            function0.invoke();
        } else {
            C0WC c0wc3 = taskViewModel.A05;
            do {
            } while (!C41972Jsm.A01(C0RG.A01, c0wc3.getValue(), function0, function02, c0wc3));
            function02.invoke();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(C40945JZa c40945JZa, TaskViewModel taskViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        if (C43306Kco.A02(38, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(taskViewModel, interfaceC09350Kg, 38);
            }
        }
        Object objA09 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA09);
            C0WC c0wc = taskViewModel.A05;
            while (!c0wc.AH4(c0wc.getValue(), new KPN(2132026770))) {
            }
            TaskRepository taskRepository = taskViewModel.A03;
            List listA07 = C24750yX.A07(c40945JZa.A03);
            c43306KcoA01.A01 = taskViewModel;
            c43306KcoA01.A00 = 1;
            objA09 = taskRepository.A09(listA07, c43306KcoA01);
            if (objA09 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            taskViewModel = (TaskViewModel) c43306KcoA01.A01;
            C0AX.A01(objA09);
        }
        boolean zA1U = AnonymousClass001.A1U(objA09);
        C0WC c0wc2 = taskViewModel.A05;
        if (zA1U) {
            while (!c0wc2.AH4(c0wc2.getValue(), KPO.A00)) {
            }
        } else {
            while (!c0wc2.AH4(c0wc2.getValue(), new KPM(new C41972Jsm(null, "Failed to trigger update for task", C43707Kjp.A00, C43708Kjq.A00)))) {
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(TaskViewModel taskViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        Object value;
        HT5 ht5A0l;
        C39682ItA c39682ItA;
        String str;
        String str2;
        if (C43306Kco.A02(36, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(taskViewModel, interfaceC09350Kg, 36);
            }
        }
        Object objA02 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            C40982JaC c40982JaC = taskViewModel.A04;
            boolean z = c40982JaC.A0H;
            TaskRepository taskRepository = taskViewModel.A03;
            if (z) {
                String str3 = c40982JaC.A05;
                String str4 = str3 != null ? str3 : "";
                CKR ckr = c40982JaC.A01;
                c43306KcoA01.A01 = taskViewModel;
                c43306KcoA01.A00 = 1;
                objA02 = taskRepository.A03(ckr, str4, c43306KcoA01);
            } else {
                String str5 = c40982JaC.A08;
                String str6 = c40982JaC.A06;
                if (str6 == null) {
                    str6 = "";
                }
                CKR ckr2 = c40982JaC.A01;
                String str7 = c40982JaC.A09;
                c43306KcoA01.A01 = taskViewModel;
                c43306KcoA01.A00 = 2;
                objA02 = taskRepository.A02(ckr2, str5, str6, str7, c43306KcoA01);
            }
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            taskViewModel = (TaskViewModel) c43306KcoA01.A01;
            C0AX.A01(objA02);
        }
        J9Z j9z = (J9Z) objA02;
        if (j9z != null && (str2 = j9z.A01) != null) {
            C22384Akk c22384Akk = taskViewModel.A02;
            c22384Akk.A01.A01(str2);
            C40933JYn c40933JYn = c22384Akk.A01;
            c40933JYn.A02(str2);
            c40933JYn.A03(str2);
        }
        C0WC c0wc = taskViewModel.A06;
        do {
            value = c0wc.getValue();
            ht5A0l = AbstractC36436HSr.A0l(c0wc);
            if (j9z == null || (str = j9z.A00) == null || str.length() == 0) {
                c39682ItA = C39682ItA.A00;
            } else {
                C39680It8 c39680It8 = new C39680It8();
                c39680It8.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39682ItA = c39680It8;
            }
        } while (!c0wc.AH4(value, HT5.A01(null, null, c39682ItA, null, null, ht5A0l, null, null, 479)));
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(TaskViewModel taskViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        if (C43306Kco.A02(37, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(taskViewModel, interfaceC09350Kg, 37);
            }
        }
        Object objA06 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA06);
            boolean zA0D = taskViewModel.A0D();
            C40982JaC c40982JaC = taskViewModel.A04;
            String strA00 = zA0D ? c40982JaC.A08 : c40982JaC.A00();
            TaskRepository taskRepository = taskViewModel.A03;
            String str = c40982JaC.A07;
            if (str != null) {
                strA00 = str;
            }
            c43306KcoA01.A01 = taskViewModel;
            c43306KcoA01.A00 = 1;
            objA06 = taskRepository.A06(strA00, c43306KcoA01);
            if (objA06 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            taskViewModel = (TaskViewModel) c43306KcoA01.A01;
            C0AX.A01(objA06);
        }
        List list = (List) objA06;
        if (list != null) {
            A08(taskViewModel, list);
        }
        return C0Es.A00;
    }

    public static final void A06(TaskViewModel taskViewModel) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(A00(taskViewModel).A05);
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        calendar.setTimeInMillis(A00(taskViewModel).A00);
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, i3);
        Date time = calendar.getTime();
        C24750yX.A0C(time);
        taskViewModel.A0B(time);
    }

    public static final void A07(TaskViewModel taskViewModel, Integer num) {
        C40945JZa c40945JZaA01 = num != null ? A01(taskViewModel, num.intValue()) : null;
        C0WC c0wc = taskViewModel.A06;
        do {
        } while (!c0wc.AH4(c0wc.getValue(), HT5.A01(c40945JZaA01 == null ? A00(taskViewModel) : c40945JZaA01, null, null, null, null, (HT5) c0wc.getValue(), num, null, 499)));
    }

    public static final void A08(TaskViewModel taskViewModel, List list) {
        int iA09;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : list) {
            C40945JZa c40945JZa = (C40945JZa) obj;
            if (c40945JZa.A01 != EnumC39894Iwd.A05 || c40945JZa.A05.compareTo(new Date()) > 0) {
                arrayListA0t2.add(obj);
            }
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            C40945JZa c40945JZa2 = (C40945JZa) obj2;
            if (c40945JZa2.A01 == EnumC39894Iwd.A05 && c40945JZa2.A05.compareTo(new Date()) <= 0) {
                arrayListA0t3.add(obj2);
            }
        }
        if (arrayListA0t2.isEmpty() && arrayListA0t3.isEmpty()) {
            C0WC c0wc = taskViewModel.A06;
            do {
            } while (!c0wc.AH4(c0wc.getValue(), HT5.A01(null, null, null, null, C39686ItE.A00, AbstractC36436HSr.A0l(c0wc), null, null, 510)));
            return;
        }
        if (arrayListA0t2.isEmpty()) {
            iA09 = 0;
        } else {
            KPH kph = new KPH();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(kph);
            iA09 = 1;
        }
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(new KPK((C40945JZa) it.next(), iA09, true));
            iA09++;
        }
        if (!arrayListA0t3.isEmpty()) {
            KPJ kpj = new KPJ();
            kpj.A00 = iA09;
            iA09 = ECK.A09(kpj, arrayListA0t, iA09);
        }
        Iterator it2 = arrayListA0t3.iterator();
        while (it2.hasNext()) {
            arrayListA0t.add(new KPK((C40945JZa) it2.next(), iA09, false));
            iA09++;
        }
        C39685ItD c39685ItD = new C39685ItD(arrayListA0t);
        C0WC c0wc2 = taskViewModel.A06;
        while (!c0wc2.AH4(c0wc2.getValue(), HT5.A01(null, null, null, null, c39685ItD, AbstractC36436HSr.A0l(c0wc2), null, null, 510))) {
        }
    }

    public static final void A09(TaskViewModel taskViewModel, Function0 function0, Function0 function02) {
        AbstractC42681u7.A02(null, null, new C43336Kdd(function02, taskViewModel, function0, (InterfaceC09350Kg) null, 28), taskViewModel.A00, 3);
    }

    public final void A0A(String str) {
        Object value;
        HT5 ht5A0l;
        String str2;
        Date date;
        C24750yX.A0G(str, 0);
        C40945JZa c40945JZaA00 = A00(this);
        if (str.equals(c40945JZaA00.A04)) {
            return;
        }
        C0WC c0wc = this.A06;
        do {
            value = c0wc.getValue();
            ht5A0l = AbstractC36436HSr.A0l(c0wc);
            str2 = c40945JZaA00.A03;
            date = c40945JZaA00.A05;
        } while (!c0wc.AH4(value, HT5.A01(C40945JZa.A00(c40945JZaA00.A01, c40945JZaA00.A02, str2, str, date, c40945JZaA00.A00), null, null, null, null, ht5A0l, null, null, 507)));
    }

    public final void A0B(Date date) {
        Object value;
        HT5 ht5A0l;
        String str;
        String str2;
        C40945JZa c40945JZaA00 = A00(this);
        C0WC c0wc = this.A06;
        do {
            value = c0wc.getValue();
            ht5A0l = AbstractC36436HSr.A0l(c0wc);
            str = c40945JZaA00.A03;
            str2 = c40945JZaA00.A04;
        } while (!c0wc.AH4(value, HT5.A01(C40945JZa.A00(c40945JZaA00.A01, c40945JZaA00.A02, str, str2, date, c40945JZaA00.A00), null, null, null, null, ht5A0l, null, null, 507)));
    }

    public final void A0C(Function0 function0, C08Q c08q) {
        A06(this);
        C22384Akk c22384Akk = this.A02;
        C40945JZa c40945JZaA00 = HT5.A00(this.A06);
        String strA00 = (A0D() && C18O.A1W(c40945JZaA00 != null ? c40945JZaA00.A02 : null, EnumC39752IuL.A02)) ? this.A04.A08 : this.A04.A00();
        EnumC26019CNt enumC26019CNt = EnumC26019CNt.BOTTOM_SHEET;
        C24750yX.A0G(strA00, 0);
        C22384Akk.A01(C4SO.A02, C22384Akk.A00(c22384Akk.A02.A01), EnumC40070Izk.A07, enumC26019CNt, CO1.A09, c22384Akk, null, null, null, strA00);
        AbstractC42681u7.A02(null, null, new C43337Kde(c08q, this, function0, null, 9), this.A00, 3);
    }

    public final boolean A0D() {
        C40982JaC c40982JaC = this.A04;
        if (c40982JaC.A0G) {
            return false;
        }
        boolean z = c40982JaC.A0H;
        C24750yX.A0G(this.A01, 0);
        C1BN.A0A();
        C4A5 c4a5A03 = C1CO.A03();
        return z ? C18N.A1X(c4a5A03, 72341736189795927L) : C18N.A1X(c4a5A03, 72341736189730390L);
    }
}
