package p000X;

import android.app.Application;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27972DGu implements ViewModelProvider.Factory {
    public final LifecycleOwner A00;
    public final FbUserSession A01;

    public C27972DGu(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        this.A00 = lifecycleOwner;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls) {
        throw AbstractC22363AkO.A0q();
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        String strA0k;
        ?? A0t;
        int i;
        Object objA0j = AbstractC22357AkI.A0j(abstractC63202tV, 1);
        if (objA0j != null) {
            Application application = (Application) objA0j;
            FbUserSession fbUserSession = this.A01;
            LifecycleOwner lifecycleOwner = this.A00;
            C24750yX.A0G(application, 1);
            C23106AxD c23106AxD = new C23106AxD(application);
            c23106AxD.A00 = fbUserSession;
            c23106AxD.A02 = C273318u.A00(82994);
            C271918d.A00(147913).get();
            CXm cXm = new CXm();
            cXm.A00 = application;
            cXm.A02 = fbUserSession;
            cXm.A01 = lifecycleOwner;
            cXm.A03 = C273318u.A00(82875);
            Integer num = C0RG.A01;
            cXm.A06 = C22590Ao9.A00(num, cXm, 2);
            cXm.A04 = C273318u.A00(147885);
            cXm.A07 = C22590Ao9.A00(num, cXm, 3);
            cXm.A05 = C273318u.A00(147895);
            cXm.A09 = C22590Ao9.A00(num, cXm, 5);
            cXm.A08 = C22590Ao9.A00(num, cXm, 4);
            cXm.A0A = C22590Ao9.A00(num, cXm, 6);
            cXm.A0B = C22590Ao9.A00(num, cXm, 7);
            cXm.A0C = C22590Ao9.A00(num, cXm, 8);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c23106AxD.A03 = cXm;
            c23106AxD.A01 = C273518x.A00(66949);
            if (C18N.A1X(AbstractC165617oR.A0Q(((C26965CmT) C273418w.A0D(c23106AxD.A02)).A00), 72342595184436138L)) {
                strA0k = C18O.A0k(C1CO.A03(), 72905545137455572L);
            } else {
                strA0k = "";
            }
            if (strA0k.length() > 0) {
                try {
                    List listA0N = AbstractC18130li.A0N(strA0k, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA0N);
                    Iterator it = listA0N.iterator();
                    while (it.hasNext()) {
                        AnonymousClass001.A1J(arrayListA1R, Integer.parseInt(AbstractC93744aC.A0r(AnonymousClass001.A0h(it))));
                    }
                    A0t = AnonymousClass001.A0t();
                    Iterator it2 = arrayListA1R.iterator();
                    while (it2.hasNext()) {
                        int iA08 = C18P.A08(it2);
                        try {
                        } catch (NoSuchElementException unused) {
                        }
                        for (CLL cll : CLL.values()) {
                            if (cll.f1142id == iA08) {
                                A0t.add(cll);
                            }
                        }
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                } catch (NumberFormatException unused2) {
                }
            } else {
                A0t = AbstractC93734aB.A1E(new CLL[]{CLL.A02, CLL.A03, CLL.A05});
            }
            c23106AxD.A06 = A0t;
            ArrayList arrayListA1R2 = AnonymousClass177.A1R(A0t);
            Iterator it3 = A0t.iterator();
            while (it3.hasNext()) {
                arrayListA1R2.add(cXm.A00((CLL) it3.next()));
            }
            c23106AxD.A07 = arrayListA1R2;
            c23106AxD.A05 = (C26470Ce5) AbstractC272018e.A05(82996);
            CV6 cv6 = new CV6();
            cv6.A00 = application;
            cv6.A01 = fbUserSession;
            C0VW c0vwA10 = AbstractC22352AkD.A10(new BTN(2, true));
            cv6.A04 = c0vwA10;
            cv6.A05 = AbstractC22352AkD.A0z(c0vwA10);
            cv6.A02 = C273318u.A01(application, 98306);
            cv6.A03 = new C30219EDq(cv6, 3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c23106AxD.A04 = cv6;
            c23106AxD.A0A = AbstractC22352AkD.A10(CLL.A02);
            c23106AxD.A09 = AbstractC22352AkD.A10(C18N.A17(C17700kr.A00, C05A.A0E()));
            c23106AxD.A08 = C22590Ao9.A00(num, c23106AxD, 9);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23106AxD;
        }
        throw AnonymousClass001.A0O();
    }
}
