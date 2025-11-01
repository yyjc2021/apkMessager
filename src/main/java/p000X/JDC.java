package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.ComponentsSystrace;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JDC {
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(BTS bts, C41681s6 c41681s6, AnonymousClass476 anonymousClass476, C873844v c873844v, J52 j52, C37521HsG c37521HsG, JXF jxf, Function0 function0, C08R c08r, int i) {
        Boolean boolValueOf;
        RecyclerView recyclerViewA02 = c873844v.A02();
        if (recyclerViewA02 != null && recyclerViewA02.A04 > 0) {
            if (i <= 100) {
                C123435rV.A00().A01(new IXE(bts, c41681s6, anonymousClass476, c873844v, j52, c37521HsG, jxf, function0, c08r, i));
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Too many retries -- RecyclerView is stuck in layout,\n                   recyclerView: ");
            sbA0k.append(recyclerViewA02);
            sbA0k.append(",\n                   isAttachedToWindow: ");
            RecyclerView recyclerViewA022 = c873844v.A02();
            String strA1C = null;
            sbA0k.append(recyclerViewA022 != null ? Boolean.valueOf(recyclerViewA022.A0Z) : null);
            sbA0k.append(",\n                   isAnimating: ");
            RecyclerView recyclerViewA023 = c873844v.A02();
            if (recyclerViewA023 != null) {
                C4FK c4fk = recyclerViewA023.A0J;
                if (c4fk != null) {
                    boolean z = c4fk.A0B();
                    boolValueOf = Boolean.valueOf(z);
                }
            } else {
                boolValueOf = null;
            }
            sbA0k.append(boolValueOf);
            sbA0k.append("\n                   state: ");
            RecyclerView recyclerViewA024 = c873844v.A02();
            if (recyclerViewA024 != null) {
                try {
                    Field declaredField = RecyclerView.class.getDeclaredField("mState");
                    declaredField.setAccessible(true);
                    strA1C = declaredField.get(recyclerViewA024).toString();
                } catch (Exception e) {
                    AbstractC82113rT.A00(C1HA.A02, "Collection", new C22399Akz(e, 5), -1);
                    strA1C = AbstractC10760Rg.A1C(C18M.A00(714), e);
                }
            }
            sbA0k.append(strA1C);
            throw C82753sd.A00(c41681s6, AnonymousClass001.A0T(AbstractC18280lx.A0m(AnonymousClass001.A0e(AbstractC165597oP.A00(234), sbA0k))));
        }
        C24750yX.A0G(bts, 0);
        C2IO.A02(null);
        synchronized (jxf.A00) {
            jxf.A07 = ((C42317K2w) bts.A01).A00;
            List list = (List) bts.A00;
            if (list != null) {
                jxf.A08 = list;
            }
        }
        List list2 = jxf.A08;
        C24750yX.A0G(list2, 0);
        j52.A03 = list2;
        C22368AkU c22368AkU = new C22368AkU(9, bts, function0, c08r, anonymousClass476);
        C2IO.A02(null);
        try {
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01("applyChangeset");
            }
            List list3 = (List) bts.A00;
            if (list3 != null) {
                C2IO.A02(null);
                if (c37521HsG.A03 && !c37521HsG.A01.isEmpty() && !list3.isEmpty() && c37521HsG.A01.size() != list3.size()) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("Circular lists do not support insert or delete operations as they would disrupt the infinite scrolling behavior and cause index inconsistencies. old size[", "] vs new size[", ']', c37521HsG.A01.size(), list3.size()));
                }
                synchronized (c37521HsG.A04) {
                    try {
                        c37521HsG.A01 = list3;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = c37521HsG.A05.iterator();
                while (it.hasNext()) {
                    KGN kgn = ((JLI) it.next()).A00;
                    C37560Hst c37560Hst = kgn.A0B;
                    J38 j38 = null;
                    int i2 = 0;
                    J38 j382 = null;
                    J38 j383 = null;
                    for (Object obj : c37560Hst.A06.A0K()) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        if (((J8E) obj).A01.BbU()) {
                            J38 j384 = new J38();
                            j384.A00 = i2;
                            j384.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (j383 != null) {
                                j383.A01 = j384;
                            }
                            if (j382 == null) {
                                j382 = j384;
                            }
                            j383 = j384;
                        }
                        i2 = i3;
                    }
                    c37560Hst.A03 = j382;
                    if (j382 != null) {
                        int iAUL = c37560Hst.A05.AUL();
                        for (J38 j385 = c37560Hst.A03; j385 != null && j385.A00 <= iAUL; j385 = j385.A01) {
                            j38 = j385;
                        }
                        C37560Hst.A02(c37560Hst, j38 != null ? Integer.valueOf(j38.A00) : null, new C22399Akz(c37560Hst, 7));
                    }
                    C27557CxW c27557CxW = kgn.A08;
                    c27557CxW.A09.A02 = true;
                    c27557CxW.A00(c27557CxW.A06.AUL(), c27557CxW.A06.AUP());
                }
                for (JSX jsx : ((C42317K2w) bts.A01).A01) {
                    int iIntValue = jsx.A03.intValue();
                    if (iIntValue == 0) {
                        int i4 = jsx.A00;
                        if (i4 > 1) {
                            ((C4K7) c37521HsG).A01.A02(jsx.A01, i4);
                        } else {
                            ((C4K7) c37521HsG).A01.A02(jsx.A01, 1);
                        }
                    } else if (iIntValue == 2) {
                        int i5 = jsx.A00;
                        if (i5 > 1) {
                            ((C4K7) c37521HsG).A01.A03(jsx.A01, i5);
                        } else {
                            c37521HsG.A09(jsx.A01);
                        }
                    } else if (iIntValue == 3) {
                        ((C4K7) c37521HsG).A01.A01(jsx.A01, jsx.A02);
                    } else if (iIntValue == 1) {
                        int i6 = jsx.A00;
                        if (i6 > 1) {
                            c37521HsG.A0A(jsx.A01, i6);
                        } else {
                            c37521HsG.A08(jsx.A01);
                        }
                    }
                }
            }
            c22368AkU.invoke();
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A00();
            }
        } catch (Throwable th2) {
            C18P.A0u();
            throw th2;
        }
    }
}
