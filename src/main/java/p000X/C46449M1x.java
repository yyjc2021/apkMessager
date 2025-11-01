package p000X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import com.facebook.litho.ComponentHost;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.M1x */
/* loaded from: classes9.dex */
public class C46449M1x extends SMV {
    public static final InterfaceC50541OXp A00 = new C49824O0c(0);

    public C46449M1x(ComponentHost componentHost, NMM nmm) {
        super(componentHost, nmm);
        A07();
        A06();
        A05();
    }

    public static C57144Sgw A00(Object obj) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Class<?> cls = obj.getClass();
        Method declaredMethod = cls.getDeclaredMethod("getDelegateBounds", null);
        declaredMethod.setAccessible(true);
        Rect rect = (Rect) declaredMethod.invoke(obj, null);
        Field declaredField = cls.getDeclaredField(AbstractC36434HSp.A00(116));
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(obj);
        if (obj2 == null || rect == null || rect.isEmpty()) {
            return null;
        }
        Long lA0l = C18N.A0l(System.identityHashCode(obj2));
        SX7 sx7 = SX7.A1T;
        C57144Sgw c57144Sgw = new C57144Sgw();
        c57144Sgw.A00 = rect;
        c57144Sgw.A02 = lA0l;
        c57144Sgw.A01 = sx7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57144Sgw;
    }

    public ArrayList A01() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        AbstractC65272xU abstractC65272xU = (AbstractC65272xU) ((NMM) this).A00;
        C24750yX.A0G(abstractC65272xU, 0);
        int iA0R = abstractC65272xU.A0R();
        for (int i = 0; i < iA0R; i++) {
            C68653Ch c68653Ch = C49912Hs.A00(abstractC65272xU.A0S(i).A01.A08).A05;
            if (c68653Ch != null) {
                A08(c68653Ch, arrayListA0t, arrayListA0t2);
            }
        }
        return arrayListA0t2;
    }

    public List A03() throws NoSuchFieldException, SecurityException {
        C57144Sgw c57144SgwA00;
        TouchDelegate touchDelegate = ((NMM) this).A00.getTouchDelegate();
        if (touchDelegate != null) {
            Field declaredField = touchDelegate.getClass().getDeclaredField("mDelegates");
            declaredField.setAccessible(true);
            C0AF c0af = (C0AF) declaredField.get(touchDelegate);
            if (c0af != null && c0af.A00() != 0) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (int iA00 = c0af.A00() - 1; iA00 >= 0; iA00--) {
                    Object objA05 = c0af.A05(iA00);
                    if (objA05 != null && (c57144SgwA00 = A00(objA05)) != null) {
                        arrayListA0t.add(c57144SgwA00);
                    }
                }
                return arrayListA0t;
            }
        }
        return Collections.emptyList();
    }

    private void A05() {
        NFD nfd = this.A04;
        NMM.A0C(nfd, SX7.A15, this, 32);
        NMM.A0C(nfd, SX7.A1Y, this, 31);
    }

    private void A06() {
        NFD nfd = this.A04;
        nfd.A03.add(SX7.A15);
    }

    private void A07() {
        this.A06.add(SUN.COMPONENT_HOST);
    }

    public static void A08(C68653Ch c68653Ch, List list, List list2) {
        List<C1GB> list3 = c68653Ch.A03;
        if (list3 != null) {
            for (C1GB c1gb : list3) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((C1GB) it.next()).isEquivalentTo(c1gb)) {
                            break;
                        }
                    } else {
                        list2.add(AbstractC10760Rg.A0x(AnonymousClass001.A0Y(c1gb), "(", c1gb.getSimpleName(), ")"));
                        list.add(c1gb);
                        break;
                    }
                }
            }
        }
        C68653Ch c68653Ch2 = c68653Ch.A02;
        if (c68653Ch2 != null) {
            A08(c68653Ch2, list, list2);
        }
    }

    @Override // p000X.SMV, p000X.NMM
    public List A0q() {
        return Collections.singletonList(((NMM) this).A00.getBackground());
    }
}
