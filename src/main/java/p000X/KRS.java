package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.internalprefs.fxpf.FXPFServiceCacheDebugFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.collect.ImmutableMap;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KRS implements Runnable {
    public static final String __redex_internal_original_name = "FXPFServiceCacheDebugFragment$genData$1";
    public final /* synthetic */ FXPFServiceCacheDebugFragment A00;

    public KRS(FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment) {
        this.A00 = fXPFServiceCacheDebugFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment = this.A00;
        ViewGroup viewGroup = (ViewGroup) fXPFServiceCacheDebugFragment.A2e(R.id._name_removed__res_0x7f0b144a);
        viewGroup.removeAllViews();
        CIN cin = fXPFServiceCacheDebugFragment.A00;
        if (cin != null) {
            CallerContext callerContext = fXPFServiceCacheDebugFragment.A03;
            List list = fXPFServiceCacheDebugFragment.A05;
            String strA00 = AbstractC76793hO.A00(80);
            C18P.A1I(callerContext, list);
            cin.A0A(list);
            AbstractC90454Kb.A01(cin.A00(), "service_cache_access", strA00, list, AbstractC76803hP.A0K(callerContext.A0G()));
            Map mapA04 = cin.A04();
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(mapA04);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (list.contains(entryA13.getKey())) {
                    AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
                }
            }
            LinkedHashMap linkedHashMapA102 = AbstractC36438HSt.A10(linkedHashMapA10);
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entry = (Map.Entry) itA10.next();
                linkedHashMapA102.put(entry.getKey(), ((NGR) entry.getValue()).A01);
            }
            CIN cin2 = fXPFServiceCacheDebugFragment.A00;
            if (cin2 != null) {
                LinkedHashMap linkedHashMapA03 = cin2.A03(callerContext, strA00, list);
                CIN cin3 = fXPFServiceCacheDebugFragment.A00;
                if (cin3 != null) {
                    LinkedHashMap linkedHashMapA02 = cin3.A02(callerContext, strA00, list);
                    CIN cin4 = fXPFServiceCacheDebugFragment.A00;
                    if (cin4 != null) {
                        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                        builder.putAll(cin4.A06);
                        ImmutableMap immutableMapBuild = builder.build();
                        C24750yX.A0C(immutableMapBuild);
                        TextView textViewA0m = AbstractC36435HSq.A0m(fXPFServiceCacheDebugFragment, R.id._name_removed__res_0x7f0b144b);
                        textViewA0m.setText(AbstractC93744aC.A0v("Cache contains data for %d services.", Arrays.copyOf(new Object[]{Integer.valueOf(linkedHashMapA102.size())}, 1)));
                        LinearLayout.LayoutParams layoutParams = fXPFServiceCacheDebugFragment.A02;
                        textViewA0m.setLayoutParams(layoutParams);
                        FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment2 = fXPFServiceCacheDebugFragment.A04;
                        C24750yX.A0K(fXPFServiceCacheDebugFragment2, "null cannot be cast to non-null type android.content.Context");
                        FbLinearLayout fbLinearLayout = new FbLinearLayout(fXPFServiceCacheDebugFragment2);
                        fbLinearLayout.setOrientation(1);
                        FbTextView fbTextViewA0R = AbstractC36440HSv.A0R(fXPFServiceCacheDebugFragment2, layoutParams, "Services");
                        fbTextViewA0R.setTypeface(null, 1);
                        fbTextViewA0R.setTextSize(14.0f);
                        fbLinearLayout.addView(fbTextViewA0R);
                        Iterator itA102 = AnonymousClass001.A10(linkedHashMapA102);
                        while (itA102.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) itA102.next();
                            FbTextView fbTextViewA0R2 = AbstractC36440HSv.A0R(fXPFServiceCacheDebugFragment2, layoutParams, (String) entry2.getKey());
                            fbTextViewA0R2.setTypeface(null, 1);
                            fbTextViewA0R2.setTextSize(16.0f);
                            fbLinearLayout.addView(fbTextViewA0R2);
                            fbLinearLayout.addView(FXPFServiceCacheDebugFragment.A1A(fXPFServiceCacheDebugFragment, AnonymousClass000.A00(188), (String) entry2.getValue(), 0, false));
                            List<NGJ> list2 = (List) linkedHashMapA03.get(entry2.getKey());
                            if (list2 != null) {
                                for (NGJ ngj : list2) {
                                    fbLinearLayout.addView(FXPFServiceCacheDebugFragment.A1A(fXPFServiceCacheDebugFragment, "Source ID: ", ngj.A00, 0, false));
                                    for (NGQ ngq : ngj.A01) {
                                        fbLinearLayout.addView(FXPFServiceCacheDebugFragment.A1A(fXPFServiceCacheDebugFragment, "Destination ID: ", ngq.A00, 8, false));
                                        fbLinearLayout.addView(FXPFServiceCacheDebugFragment.A1A(fXPFServiceCacheDebugFragment, "Obfuscated destination ID: ", ngq.A02, 8, false));
                                        fbLinearLayout.addView(FXPFServiceCacheDebugFragment.A1A(fXPFServiceCacheDebugFragment, "Destination ID type: ", ngq.A01, 8, false));
                                    }
                                }
                            }
                            Map map = (Map) linkedHashMapA02.get(entry2.getKey());
                            fbLinearLayout.addView(FXPFServiceCacheDebugFragment.A1A(fXPFServiceCacheDebugFragment, "Custom data fields: ", String.valueOf(map != null ? map.size() : 0), 0, false));
                            Map map2 = (Map) linkedHashMapA02.get(entry2.getKey());
                            if (map2 != null) {
                                Iterator itA122 = AnonymousClass001.A12(map2);
                                while (itA122.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                    fbLinearLayout.addView(FXPFServiceCacheDebugFragment.A1A(fXPFServiceCacheDebugFragment, AbstractC10760Rg.A0Z(AnonymousClass001.A0j(entryA132), " \u2192 "), AnonymousClass001.A0i(entryA132), 8, true));
                                }
                            }
                            NGR ngr = (NGR) immutableMapBuild.get(entry2.getKey());
                            String str = DateFormat.getDateTimeInstance().format(new Date(ngr != null ? ngr.A00 : 0L));
                            C24750yX.A0C(str);
                            fbLinearLayout.addView(FXPFServiceCacheDebugFragment.A1A(fXPFServiceCacheDebugFragment, "Last updated: ", str, 0, false));
                            C24750yX.A0K(fXPFServiceCacheDebugFragment2, "null cannot be cast to non-null type android.content.Context");
                            View view = new View(fXPFServiceCacheDebugFragment2);
                            AbstractC36437HSs.A1J(view, -1, 4);
                            view.setBackgroundResource(C01872._name_removed__res_0x7f180188);
                            fbLinearLayout.addView(view);
                        }
                        viewGroup.addView(fbLinearLayout);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("serviceCacheHelper");
        throw C0RU.createAndThrow();
    }
}
