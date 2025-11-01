package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.JuC */
/* loaded from: classes8.dex */
public abstract class AbstractC42032JuC {
    public static final InterfaceC163337kH A00 = new C42732KJf();

    public static C38916IcM A00(C118825ig c118825ig, String str) {
        AbstractC36708Hbw abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig);
        if (abstractC36708HbwA0x instanceof C38916IcM) {
            return (C38916IcM) abstractC36708HbwA0x;
        }
        AbstractC41934Js0.A00(c118825ig, AbstractC10760Rg.A04("Trying to access a Bloks only universalTemplateContextStore in :", str));
        return null;
    }

    public static C36598Ha9 A01(C118825ig c118825ig) {
        return (C36598Ha9) c118825ig.A00(R.id._name_removed__res_0x7f0b0f9e);
    }

    public static KK2 A02(C118825ig c118825ig) {
        return (KK2) c118825ig.A00(R.id._name_removed__res_0x7f0b0f99);
    }

    public static C40992JaM A03(C118825ig c118825ig) {
        return (C40992JaM) c118825ig.A00(R.id._name_removed__res_0x7f0b0f9a);
    }

    public static C36599HaA A04(C118825ig c118825ig) {
        return (C36599HaA) c118825ig.A00(R.id._name_removed__res_0x7f0b0f9d);
    }

    public static C118825ig A05(Context context, FbUserSession fbUserSession, C36598Ha9 c36598Ha9, C118825ig c118825ig, L00 l00, String str, String str2, boolean z) {
        boolean zA1N = AnonymousClass001.A1N(z ? 1 : 0);
        C36599HaA c36599HaA = new C36599HaA();
        C40992JaM c40992JaM = new C40992JaM();
        c40992JaM.A03 = AnonymousClass001.A0S();
        c40992JaM.A00 = fbUserSession;
        c40992JaM.A01 = new C41676Jlb();
        C42731KJe c42731KJeA00 = AbstractC40440JEj.A00(56, 10);
        c42731KJeA00.put(32, Collections.emptyList());
        c42731KJeA00.A02 = true;
        c42731KJeA00.A03 = HYY.A00.incrementAndGet();
        c40992JaM.A02 = c42731KJeA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        KK2 kk2 = new KK2();
        kk2.A07 = new AtomicInteger();
        kk2.A00 = kk2.hashCode();
        kk2.A04 = new JWX();
        kk2.A03 = c40992JaM;
        kk2.A06 = str2;
        kk2.A01 = c36598Ha9;
        kk2.A05 = l00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c36598Ha9.A02.A01.get();
        if (c118825ig != null) {
            c118825ig.hashCode();
        }
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0f9e, c36598Ha9);
        if (str != null) {
            sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0f97, str);
        }
        if (str2 != null) {
            sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0f98, str2);
        }
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0f99, kk2);
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0f9a, c40992JaM);
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0f9d, c36599HaA);
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0f9c, Boolean.valueOf(z));
        if (c118825ig != null) {
            sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0f9b, c118825ig);
        }
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b026b, fbUserSession);
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b024a, l00);
        C118825ig c118825ig2 = new C118825ig(context, sparseArrayA0f, c36598Ha9);
        if (zA1N) {
            AbstractC36708Hbw abstractC36708Hbw = c36598Ha9.A01;
            if (abstractC36708Hbw instanceof C38916IcM) {
                C38916IcM c38916IcM = (C38916IcM) abstractC36708Hbw;
                LinkedList linkedList = ((AbstractC36708Hbw) c38916IcM).A01;
                synchronized (linkedList) {
                    int i = c38916IcM.A01 + 1;
                    c38916IcM.A01 = i;
                    if (i == 1024) {
                        c38916IcM.A01 = 0;
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            if (((WeakReference) it.next()).get() == null) {
                                it.remove();
                            }
                        }
                    }
                    linkedList.addFirst(AbstractC93734aB.A1C(c118825ig2));
                }
                return c118825ig2;
            }
            A06(c118825ig2).Bfm("bloks_unsupported_global_mutation", A09(c118825ig2), A08(c118825ig2));
        }
        return c118825ig2;
    }

    public static L00 A06(C118825ig c118825ig) {
        return (L00) c118825ig.A00(R.id._name_removed__res_0x7f0b024a);
    }

    public static Object A07(L02 l02, C118825ig c118825ig) {
        if (!(l02 instanceof C42731KJe) || ((C42731KJe) l02).A02) {
            return c118825ig.A01(l02, A00, R.id._name_removed__res_0x7f0b023c);
        }
        return null;
    }

    public static String A08(C118825ig c118825ig) {
        SparseArray sparseArray = c118825ig.A01;
        String str = (String) sparseArray.get(R.id._name_removed__res_0x7f0b0f98);
        return str == null ? (String) sparseArray.get(R.id._name_removed__res_0x7f0b0247) : str;
    }

    public static String A09(C118825ig c118825ig) {
        return (String) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0f97);
    }
}
