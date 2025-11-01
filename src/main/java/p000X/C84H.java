package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.messaging.livelocation.staticmultilocationmap.LocationMultiLocationMapCardDialogFragment;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.84H, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84H implements InterfaceC22350AkB {
    public static final Set A01;
    public final Fragment A00;

    static {
        Set setSingleton = Collections.singleton("xma_meta_ai_location");
        C24750yX.A0C(setSingleton);
        A01 = setSingleton;
    }

    @NeverInline
    public C84H(Fragment fragment) {
        C24750yX.A0G(fragment, 1);
        this.A00 = fragment;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.0kr] */
    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        String string;
        List listA0t;
        ?? A1R;
        ?? A1R2;
        List listA0t2;
        ?? A1R3;
        Set<String> queryParameterNames;
        C24750yX.A0G(c130906Du, 2);
        Uri uri = c130906Du.A00;
        if (uri == null || (string = uri.toString()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        try {
            Uri uriA04 = C0C4.A04(string);
            if (uriA04 != null && (queryParameterNames = uriA04.getQueryParameterNames()) != null) {
                Iterator<String> it = queryParameterNames.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C24750yX.A0F(strA0h);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    int length = strA0h.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = strA0h.charAt(i);
                        if (!Character.isDigit(cCharAt)) {
                            sbA0k.append(cCharAt);
                        }
                    }
                    String string2 = sbA0k.toString();
                    String queryParameter = uriA04.getQueryParameter(strA0h);
                    if (queryParameter != null) {
                        Object objA0w = linkedHashMapA10.get(string2);
                        if (objA0w == null) {
                            objA0w = AbstractC165617oR.A0w(string2, linkedHashMapA10);
                        }
                        ((List) objA0w).add(queryParameter);
                    }
                }
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        List list = (List) linkedHashMapA10.get("latLong[]");
        if (list != null) {
            listA0t = AnonymousClass001.A0t();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AbstractC11850Vz.A05(C18O.A0w(AnonymousClass001.A0h(it2), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0), listA0t);
            }
        } else {
            listA0t = C17700kr.A00;
        }
        if (listA0t.size() % 2 != 0) {
            A1R = C17700kr.A00;
        } else {
            ArrayList arrayListA0c = AbstractC12100Xa.A0c(listA0t, 2);
            A1R = AnonymousClass177.A1R(arrayListA0c);
            Iterator it3 = arrayListA0c.iterator();
            while (it3.hasNext()) {
                List list2 = (List) it3.next();
                A1R.add(C18N.A17(Double.valueOf(Double.parseDouble(C18N.A0w(list2, 0))), Double.valueOf(Double.parseDouble(C18N.A0w(list2, 1)))));
            }
        }
        List list3 = (List) linkedHashMapA10.get("placeName[]");
        if (list3 == null) {
            list3 = C17700kr.A00;
        }
        List list4 = (List) linkedHashMapA10.get("placeAddress[]");
        if (list4 == null) {
            list4 = C17700kr.A00;
        }
        if (!A1R.isEmpty() && A1R.size() == list3.size() && list3.size() == list4.size()) {
            List list5 = (List) linkedHashMapA10.get("latLong[]");
            if (list5 != null) {
                listA0t2 = AnonymousClass001.A0t();
                Iterator it4 = list5.iterator();
                while (it4.hasNext()) {
                    AbstractC11850Vz.A05(C18O.A0w(AnonymousClass001.A0h(it4), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0), listA0t2);
                }
            } else {
                listA0t2 = C17700kr.A00;
            }
            if (listA0t2.size() % 2 != 0) {
                A1R3 = C17700kr.A00;
            } else {
                ArrayList arrayListA0c2 = AbstractC12100Xa.A0c(listA0t2, 2);
                A1R3 = AnonymousClass177.A1R(arrayListA0c2);
                Iterator it5 = arrayListA0c2.iterator();
                while (it5.hasNext()) {
                    List list6 = (List) it5.next();
                    A1R3.add(C18N.A17(Double.valueOf(Double.parseDouble(C18N.A0w(list6, 0))), Double.valueOf(Double.parseDouble(C18N.A0w(list6, 1)))));
                }
            }
            List list7 = (List) linkedHashMapA10.get("placeName[]");
            if (list7 == null) {
                list7 = C17700kr.A00;
            }
            List list8 = (List) linkedHashMapA10.get("placeAddress[]");
            if (list8 == null) {
                list8 = C17700kr.A00;
            }
            C066307b c066307bA1J = AbstractC16250gj.A1J(A1R3);
            A1R2 = AnonymousClass177.A1R(c066307bA1J);
            Iterator it6 = c066307bA1J.iterator();
            while (it6.hasNext()) {
                int iA00 = ((AbstractC09700Me) it6).A00();
                C03R c03r = (C03R) A1R3.get(iA00);
                double dDoubleValue = ((Number) c03r.first).doubleValue();
                double dDoubleValue2 = ((Number) c03r.second).doubleValue();
                String strA0w = C18N.A0w(list7, iA00);
                String strA0w2 = C18N.A0w(list8, iA00);
                String strA00 = ECE.A00(68);
                C2N6.A07(strA0w2, strA00);
                C2N6.A07(strA0w, "placeName");
                int i2 = iA00 + 1;
                MultiLocationDirectionViewModel multiLocationDirectionViewModel = new MultiLocationDirectionViewModel();
                C2N6.A07(strA0w2, strA00);
                multiLocationDirectionViewModel.A03 = strA0w2;
                multiLocationDirectionViewModel.A00 = dDoubleValue;
                multiLocationDirectionViewModel.A01 = dDoubleValue2;
                multiLocationDirectionViewModel.A04 = "";
                C2N6.A07(strA0w, "placeName");
                multiLocationDirectionViewModel.A05 = strA0w;
                multiLocationDirectionViewModel.A02 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A1R2.add(multiLocationDirectionViewModel);
            }
        } else {
            A1R2 = C17700kr.A00;
        }
        if (A1R2.isEmpty()) {
            return false;
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(A1R2);
        LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment = new LocationMultiLocationMapCardDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelableArrayList("arg_locations", AnonymousClass001.A0v(arrayListA0v));
        locationMultiLocationMapCardDialogFragment.setArguments(bundleA0G);
        Fragment fragment = this.A00;
        C32879Fdt c32879FdtA00 = AbstractC33083Fjf.A00(fragment);
        Bundle bundle = fragment.mArguments;
        if (bundle == null) {
            return false;
        }
        c32879FdtA00.A00(bundle);
        locationMultiLocationMapCardDialogFragment.A0x(fragment.getChildFragmentManager(), "open_fullscreen_dialog");
        return true;
    }
}
