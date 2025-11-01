package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.D4j, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27791D4j {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C4KS A05;
    public InterfaceC88664Bi A06;
    public C23106AxD A07;
    public ImmutableList A08;
    public ConcurrentHashMap A09;
    public C4D0 A0A;

    public static final ImmutableList A00(List list) {
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C22614AoY c22614AoY = (C22614AoY) obj;
            String str = c22614AoY.A03;
            String str2 = c22614AoY.A06;
            String str3 = c22614AoY.A05;
            int iOrdinal = c22614AoY.A01.ordinal();
            EnumC25922CJu enumC25922CJu = iOrdinal != 5 ? iOrdinal != 4 ? EnumC25922CJu.A03 : EnumC25922CJu.A04 : EnumC25922CJu.A02;
            InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(c22614AoY.A07);
            C18P.A1I(str, str2);
            C24750yX.A0G(interfaceC60216UDyA00, 5);
            BVu bVu = new BVu();
            bVu.A01 = str;
            bVu.A03 = str2;
            bVu.A02 = str3;
            bVu.A00 = enumC25922CJu;
            bVu.A04 = interfaceC60216UDyA00;
            bVu.A05 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(bVu);
            i = i2;
        }
        return C18N.A0d(arrayListA1R);
    }

    public static final void A01(C27791D4j c27791D4j) {
        C23106AxD c23106AxD = c27791D4j.A07;
        ImmutableList immutableList = c27791D4j.A08;
        Map mapA0A = C05A.A0A(c27791D4j.A09);
        C24750yX.A0G(immutableList, 0);
        AbstractC22356AkH.A1U(c23106AxD.A09, C18N.A17(immutableList, mapA0A));
    }

    public void A02(EnumC25922CJu enumC25922CJu, BVu bVu) {
        ArrayList arrayListA1S;
        boolean zA0V = C24750yX.A0V(bVu, enumC25922CJu);
        boolean zA1W = C18O.A1W(enumC25922CJu, EnumC25922CJu.A05);
        ImmutableList immutableList = this.A08;
        if (zA1W) {
            InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(immutableList);
            arrayListA1S = AnonymousClass001.A0t();
            for (Object obj : interfaceC60216UDyA00) {
                AbstractC22358AkJ.A1V(((BVu) obj).A03, bVu.A03, obj, arrayListA1S);
            }
        } else {
            arrayListA1S = AnonymousClass177.A1S(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                BVu bVu2 = (BVu) it.next();
                if (C24750yX.areEqual(bVu2.A03, bVu.A03)) {
                    String str = bVu2.A01;
                    String str2 = bVu2.A03;
                    String str3 = bVu2.A02;
                    InterfaceC60216UDy interfaceC60216UDy = bVu2.A04;
                    boolean z = bVu2.A05;
                    C24750yX.A0G(str, 0);
                    C18O.A1M(str2, zA0V ? 1 : 0, interfaceC60216UDy);
                    bVu2 = new BVu();
                    bVu2.A01 = str;
                    bVu2.A03 = str2;
                    bVu2.A02 = str3;
                    bVu2.A00 = enumC25922CJu;
                    bVu2.A04 = interfaceC60216UDy;
                    bVu2.A05 = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                arrayListA1S.add(bVu2);
            }
        }
        this.A08 = ImmutableList.copyOf((Collection) arrayListA1S);
        ConcurrentHashMap concurrentHashMap = this.A09;
        Set setEntrySet = concurrentHashMap.entrySet();
        C24750yX.A0C(setEntrySet);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(setEntrySet);
        Iterator it2 = setEntrySet.iterator();
        while (true) {
            int i = -1;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entryA13 = AnonymousClass001.A13(it2);
            C24750yX.A0F(entryA13);
            Object key = entryA13.getKey();
            C24750yX.A0C(key);
            Object value = entryA13.getValue();
            C24750yX.A0C(value);
            Iterator itA10 = AbstractC22353AkE.A10(value);
            int i2 = 0;
            while (true) {
                if (!itA10.hasNext()) {
                    break;
                }
                if (C24750yX.areEqual(((BVu) itA10.next()).A03, bVu.A03)) {
                    i = i2;
                    break;
                }
                i2++;
            }
            arrayListA1S2.add(C18O.A0y(key, i));
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : arrayListA1S2) {
            if (AbstractC22356AkH.A04((C03R) obj2) != -1) {
                arrayListA0t.add(obj2);
            }
        }
        Iterator it3 = arrayListA0t.iterator();
        while (it3.hasNext()) {
            C03R c03rA12 = AbstractC22353AkE.A12(it3);
            Object obj3 = c03rA12.first;
            int iA04 = AbstractC22356AkH.A04(c03rA12);
            Collection collection = (Collection) concurrentHashMap.get(obj3);
            if (collection != null) {
                String str4 = bVu.A01;
                String str5 = bVu.A03;
                String str6 = bVu.A02;
                InterfaceC60216UDy interfaceC60216UDy2 = bVu.A04;
                boolean z2 = bVu.A05;
                C24750yX.A0G(str4, 0);
                C18O.A1M(str5, zA0V ? 1 : 0, interfaceC60216UDy2);
                BVu bVu3 = new BVu();
                bVu3.A01 = str4;
                bVu3.A03 = str5;
                bVu3.A02 = str6;
                bVu3.A00 = enumC25922CJu;
                bVu3.A04 = interfaceC60216UDy2;
                bVu3.A05 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ArrayList arrayListA0v = AnonymousClass001.A0v(collection);
                if (zA1W) {
                    arrayListA0v.remove(iA04);
                } else {
                    arrayListA0v.set(iA04, bVu3);
                }
                concurrentHashMap.replace(obj3, arrayListA0v);
            }
        }
        A01(this);
    }
}
