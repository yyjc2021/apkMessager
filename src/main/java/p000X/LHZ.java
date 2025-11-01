package p000X;

import android.os.AsyncTask;
import android.util.Pair;
import android.view.View;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LHZ extends AsyncTask {
    public C48325MzK A00;
    public C48383N1o A01;
    public C46447M1v A02;
    public N1b A03;
    public List A04;
    public Map A05;
    public boolean A06;

    private final Pair A00(View view, NMM nmm, Object obj) throws ClassNotFoundException {
        boolean z;
        View viewA0X;
        boolean zA1U = false;
        try {
            Class.forName("com.facebook.testing.uitest.accessibility.AccessibilityTest");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        if ((view.isShown() || z) && ((view.getVisibility() == 0 || !z) && view.getAlpha() != 0.0f)) {
            NMM nmmA00 = this.A01.A00(view, nmm, obj);
            if (nmmA00 != null && nmmA00.A0l()) {
                boolean z2 = this.A06;
                C48325MzK c48325MzK = this.A00;
                List listA0e = z2 ? nmmA00.A0e() : nmmA00.A0h(this.A05);
                C24750yX.A0C(listA0e);
                c48325MzK.A01.addAll(listA0e);
                for (Object obj2 : nmmA00.A0q()) {
                    if (obj2 instanceof View) {
                        viewA0X = (View) obj2;
                    } else {
                        viewA0X = nmmA00.A0X();
                        C24750yX.A0C(viewA0X);
                    }
                    Pair pairA00 = A00(viewA0X, nmmA00, obj2);
                    nmmA00.A0j((NMM) pairA00.first);
                    Object obj3 = pairA00.second;
                    C24750yX.A0B(obj3);
                    zA1U |= AnonymousClass001.A1U(obj3);
                }
                return AbstractC36435HSq.A0e(nmmA00, Boolean.valueOf(zA1U));
            }
            if (obj != null) {
                C48325MzK c48325MzK2 = this.A00;
                String strA0y = AbstractC10760Rg.A0y("Evaluation node for ", AnonymousClass001.A0X(obj), " was ", nmmA00 == null ? StrictModeDI.empty : "not included in tree", '.');
                C24750yX.A0G(strA0y, 0);
                c48325MzK2.A00.add(strA0y);
            }
        }
        return AbstractC36435HSq.A0e(null, false);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        C46447M1v c46447M1v;
        QuickPerformanceLogger quickPerformanceLogger;
        int i;
        short s;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (isCancelled()) {
            c46447M1v = this.A02;
        } else {
            N1b n1b = this.A03;
            n1b.A00(C0RG.A00);
            c46447M1v = this.A02;
            if (c46447M1v == null) {
                quickPerformanceLogger = n1b.A00;
                if (quickPerformanceLogger != null) {
                    i = 0;
                    s = 3;
                    quickPerformanceLogger.markerEnd(45219841, i, s);
                }
            } else {
                List<N3S> list = this.A04;
                if (!list.isEmpty()) {
                    List<NMM> listA0f = c46447M1v.A0f();
                    C24750yX.A0C(listA0f);
                    for (N3S n3s : list) {
                        for (NMM nmm : listA0f) {
                            if (!Collections.disjoint(nmm.A0i(), n3s.A02())) {
                                arrayListA0t.add(n3s.A00(nmm));
                            }
                        }
                    }
                }
                quickPerformanceLogger = n1b.A00;
                if (quickPerformanceLogger != null) {
                    i = 0;
                    s = 2;
                    quickPerformanceLogger.markerEnd(45219841, i, s);
                }
            }
        }
        C48325MzK c48325MzK = this.A00;
        C24750yX.A0G(c48325MzK, 3);
        MT2 mt2 = new MT2();
        mt2.A02 = arrayListA0t;
        mt2.A01 = c46447M1v;
        mt2.A00 = c48325MzK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mt2;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onCancelled(Object obj) {
        QuickPerformanceLogger quickPerformanceLogger = this.A03.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(45219841, 0, (short) 3);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() throws ClassNotFoundException {
        Object obj;
        N1b n1b = this.A03;
        QuickPerformanceLogger quickPerformanceLogger = n1b.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(45219841, 0);
        }
        if (!this.A06) {
            this.A05 = AnonymousClass001.A0w();
            for (SUN sun : (SUN[]) AbstractC47517Mje.A00.toArray(new SUN[0])) {
                this.A05.put(sun, AnonymousClass001.A0x());
            }
            for (N3S n3s : this.A04) {
                for (SX7 sx7 : n3s.A03()) {
                    for (Object obj2 : n3s.A02()) {
                        if (sx7.mGlobal) {
                            obj = this.A05.get(SUN.ROOT);
                            if (obj == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        } else {
                            obj = this.A05.get(obj2);
                            if (obj == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        }
                        ((Set) obj).add(sx7);
                    }
                }
            }
        }
        C46447M1v c46447M1v = this.A02;
        C24750yX.A0F(c46447M1v);
        View viewA0X = c46447M1v.A0X();
        View viewA0X2 = c46447M1v.A0X();
        C24750yX.A0C(viewA0X2);
        Pair pairA00 = A00(viewA0X2, c46447M1v, viewA0X);
        c46447M1v.A0j(AnonymousClass001.A1U(pairA00.second) ? null : (NMM) pairA00.first);
        boolean z = this.A06;
        C48325MzK c48325MzK = this.A00;
        List listA0e = z ? c46447M1v.A0e() : c46447M1v.A0h(this.A05);
        C24750yX.A0C(listA0e);
        c48325MzK.A01.addAll(listA0e);
        n1b.A00(C0RG.A01);
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
        n1b.A00(C0RG.A0C);
    }
}
