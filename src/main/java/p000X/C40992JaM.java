package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentsSystrace;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.JaM */
/* loaded from: classes8.dex */
public final class C40992JaM {
    public FbUserSession A00;
    public C41676Jlb A01;
    public L02 A02;
    public Object A03;

    public static List A00(C118825ig c118825ig) {
        return AbstractC42032JuC.A03(c118825ig).A04();
    }

    public L02 A01() {
        L02 l02;
        synchronized (this.A03) {
            l02 = this.A02;
        }
        return l02;
    }

    public L02 A02(C118825ig c118825ig, int i) {
        C41676Jlb c41676Jlb = this.A01;
        C42033JuD.A05();
        if (!c41676Jlb.A00) {
            AbstractC36939Hfp.A00(c118825ig);
            C41676Jlb.A00(c41676Jlb, c118825ig);
            c41676Jlb.A00 = true;
        }
        try {
            return (L02) c41676Jlb.A01.get(i);
        } catch (ArrayIndexOutOfBoundsException e) {
            AbstractC41934Js0.A00(c118825ig, e);
            return null;
        }
    }

    public L02 A03(C118825ig c118825ig, String str) {
        C41676Jlb c41676Jlb = this.A01;
        C42033JuD.A05();
        if (!c41676Jlb.A00) {
            AbstractC36939Hfp.A00(c118825ig);
            C41676Jlb.A00(c41676Jlb, c118825ig);
            c41676Jlb.A00 = true;
        }
        return (L02) c41676Jlb.A02.get(str);
    }

    public List A04() {
        List listA09;
        synchronized (this.A03) {
            listA09 = L02.A09(this.A02);
        }
        return listA09;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x005e A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:53:0x003c, B:54:0x0044, B:56:0x004a, B:58:0x0054, B:62:0x006c, B:61:0x005e), top: B:82:0x003c, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(JU1 ju1, C118825ig c118825ig, List list) {
        L00 l00A06 = AbstractC42032JuC.A06(c118825ig);
        KK2 kk2A02 = AbstractC42032JuC.A02(c118825ig);
        C42033JuD.A08(C18O.A1W(AbstractC42032JuC.A03(c118825ig), this));
        AbstractC36436HSr.A1T(c118825ig);
        AbstractC36436HSr.A1T(c118825ig);
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            l00A06.ABK("initializeWithTemplates");
        }
        try {
            if (!list.equals(A04())) {
                kk2A02.ABS("initialize_templates");
                if (zBc3) {
                    try {
                        l00A06.ABK("removeAllTemplates");
                    } catch (Throwable th) {
                        kk2A02.ARZ();
                        AbstractC42032JuC.A01(c118825ig);
                        throw th;
                    }
                }
                try {
                    Iterator it = A04().iterator();
                    while (it.hasNext()) {
                        AbstractC41936Js2.A02(AbstractC36435HSq.A14(it), c118825ig);
                    }
                    if (ju1 != null) {
                        L02 l02 = ju1.A02;
                        L02 l02A00 = l02;
                        if (!((C42731KJe) l02).A02) {
                            l02A00 = AbstractC41105JcE.A00(A01(), AbstractC41936Js2.A01(c118825ig, list), 32);
                        }
                        A06(l02A00);
                        C41676Jlb c41676Jlb = this.A01;
                        L02 l02A01 = A01();
                        C42033JuD.A08(((C42731KJe) l02A01).A02);
                        c41676Jlb.A01(l02A01);
                        kk2A02.A08 = true;
                        if (zBc3) {
                            l00A06.ART();
                        }
                        kk2A02.ARZ();
                        AbstractC42032JuC.A01(c118825ig);
                    }
                } finally {
                }
            }
        } finally {
            if (zBc3) {
                l00A06.ART();
            }
        }
    }

    public void A06(L02 l02) {
        synchronized (this.A03) {
            this.A02 = l02;
        }
    }
}
