package p000X;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K3R implements InterfaceC44628Kzm {
    public final /* synthetic */ C48951Ndv A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ C36624HaZ A02;
    public final /* synthetic */ HTZ A03;
    public final /* synthetic */ HTZ A04;
    public final /* synthetic */ boolean A05;

    public K3R(C48951Ndv c48951Ndv, C118825ig c118825ig, C36624HaZ c36624HaZ, HTZ htz, HTZ htz2, boolean z) {
        this.A03 = htz;
        this.A01 = c118825ig;
        this.A00 = c48951Ndv;
        this.A05 = z;
        this.A04 = htz2;
        this.A02 = c36624HaZ;
    }

    public static void A00(int i) {
        if (i == 16542) {
            C1Ed c1Ed = AbstractC69233Ew.A00;
        } else if (i != 16700 && i != 16790) {
            throw AbstractC22362AkN.A0v(i);
        }
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        int i;
        boolean z;
        HYA hyaA00;
        Activity activity;
        Activity activity2;
        Activity activity3;
        InterfaceC875145m interfaceC875145mA00 = null;
        C24750yX.A0G(context, 0);
        if (c118825ig != null) {
            HTZ htz = this.A04;
            HTZ htz2 = this.A03;
            C48951Ndv c48951Ndv = this.A00;
            C36624HaZ c36624HaZ = this.A02;
            i = htz2.A05;
            C118825ig c118825ig2 = c36624HaZ.A03;
            if (c118825ig2 != null) {
                SparseArray sparseArray = c118825ig2.A01;
                String str = (String) sparseArray.get(R.id._name_removed__res_0x7f0b025a);
                if (str != null) {
                    String str2 = c48951Ndv.A07;
                    InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(57);
                    InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(58);
                    String str3 = (String) sparseArray.get(R.id._name_removed__res_0x7f0b0235);
                    String str4 = c48951Ndv.A06;
                    if (interfaceC44543KyPAnO != null) {
                        A00(i);
                        C36871Heg c36871Heg = new C36871Heg(c36624HaZ, interfaceC44543KyPAnO);
                        C24750yX.A0G(str2, 2);
                        C40339JAi c40339JAi = new C40339JAi();
                        c40339JAi.A05 = str;
                        c40339JAi.A03 = str2;
                        c40339JAi.A01 = c36871Heg;
                        c40339JAi.A04 = str3;
                        c40339JAi.A02 = str4;
                        c40339JAi.A07 = AnonymousClass001.A0t();
                        c40339JAi.A06 = AnonymousClass001.A0t();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c40339JAi.A02(C43410Kf1.A00);
                        C36822Hdq.A00 = c40339JAi;
                    }
                    if (interfaceC44543KyPAnO2 != null) {
                        A00(i);
                        C36871Heg c36871Heg2 = new C36871Heg(c36624HaZ, interfaceC44543KyPAnO2);
                        C24750yX.A0G(str2, 1);
                        C40339JAi c40339JAi2 = new C40339JAi();
                        c40339JAi2.A05 = str2;
                        c40339JAi2.A03 = str;
                        c40339JAi2.A01 = c36871Heg2;
                        c40339JAi2.A04 = str4;
                        c40339JAi2.A02 = str3;
                        c40339JAi2.A07 = AnonymousClass001.A0t();
                        c40339JAi2.A06 = AnonymousClass001.A0t();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c40339JAi2.A02(new C29103DnC(str, 0));
                        JKD jkd = new JKD(str);
                        Set set = (Set) c118825ig2.A00(R.id._name_removed__res_0x7f0b0239);
                        if (set.contains(jkd)) {
                            AbstractC36971HgL.A02("IBloksContextCleanupCallback", "Attempting to add a cleanup callback that already exists.");
                        } else {
                            set.add(jkd);
                        }
                        C36822Hdq.A02.put(str, c40339JAi2);
                    }
                }
            }
            hyaA00 = new HYA(c118825ig.A02.ALG());
        } else {
            i = this.A03.A05;
            new HYA(this.A01.A02.ALG());
            if (i == 16542) {
                C1Ed c1Ed = AbstractC69233Ew.A00;
                interfaceC875145mA00 = null;
                if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
                    View viewFindViewById = activity.findViewById(android.R.id.content);
                    if (viewFindViewById != null) {
                        interfaceC875145mA00 = AbstractC44921yC.A00(viewFindViewById);
                    }
                    z = true;
                    if (interfaceC875145mA00 == null) {
                    }
                    hyaA00 = AbstractC40364JBh.A00(context, interfaceC875145mA00, z);
                    C24750yX.A0F(hyaA00);
                }
                z = false;
                hyaA00 = AbstractC40364JBh.A00(context, interfaceC875145mA00, z);
                C24750yX.A0F(hyaA00);
            } else if (i == 16700) {
                interfaceC875145mA00 = null;
                if ((context instanceof FragmentActivity) && (activity2 = (Activity) context) != null) {
                    View viewFindViewById2 = activity2.findViewById(android.R.id.content);
                    if (viewFindViewById2 != null) {
                        interfaceC875145mA00 = AbstractC44921yC.A00(viewFindViewById2);
                    }
                    z = true;
                    if (interfaceC875145mA00 == null) {
                    }
                    hyaA00 = AbstractC40364JBh.A00(context, interfaceC875145mA00, z);
                    C24750yX.A0F(hyaA00);
                }
                z = false;
                hyaA00 = AbstractC40364JBh.A00(context, interfaceC875145mA00, z);
                C24750yX.A0F(hyaA00);
            } else {
                if (i != 16790) {
                    throw AbstractC22362AkN.A0v(i);
                }
                interfaceC875145mA00 = null;
                if ((context instanceof FragmentActivity) && (activity3 = (Activity) context) != null) {
                    View viewFindViewById3 = activity3.findViewById(android.R.id.content);
                    if (viewFindViewById3 != null) {
                        interfaceC875145mA00 = AbstractC44921yC.A00(viewFindViewById3);
                    }
                    z = true;
                    if (interfaceC875145mA00 == null) {
                    }
                    hyaA00 = AbstractC40364JBh.A00(context, interfaceC875145mA00, z);
                    C24750yX.A0F(hyaA00);
                }
                z = false;
                hyaA00 = AbstractC40364JBh.A00(context, interfaceC875145mA00, z);
                C24750yX.A0F(hyaA00);
            }
        }
        AbstractC33121bL.A0G(context, this.A00, hyaA00, i, this.A05);
    }
}
