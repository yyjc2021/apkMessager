package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.BugReporterProgressDialog;
import com.facebook.bugreporter.activity.chooser.ChooserFragment;
import com.facebook.bugreporter.activity.chooser.ChooserOption;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterMenuBottomSheetDialogFragment;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.quicklog.EventBuilder;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* renamed from: X.52W */
/* loaded from: classes4.dex */
public final class C52W {
    public static final String A0S = AbstractC10760Rg.A0M("BugReporter", '.');
    public Map A00;
    public boolean A01;
    public String A02;
    public String A03;
    public final Context A04;
    public final AnonymousClass061 A05;
    public final AnonymousClass061 A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final Set A0P;
    public final Set A0Q;
    public final C273418w A0R;

    public C52W() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = contextA00;
        this.A0G = C273518x.A00(16960);
        this.A0N = C273518x.A00(16398);
        this.A0C = C273518x.A00(100716);
        this.A0O = C273318u.A00(115042);
        this.A0B = C273318u.A00(132417);
        this.A0I = C273318u.A00(66263);
        this.A0A = C273318u.A00(132423);
        this.A0L = C273518x.A00(131291);
        this.A0M = C273318u.A01(contextA00, 132750);
        this.A0H = C273518x.A00(65663);
        this.A0D = C273518x.A00(132447);
        this.A0K = C273518x.A00(16658);
        this.A08 = C273318u.A00(132416);
        this.A0E = C273318u.A01(contextA00, 82089);
        this.A0R = C273518x.A00(132418);
        this.A09 = C273518x.A00(132461);
        this.A07 = C273518x.A00(66303);
        this.A0F = C273518x.A00(132456);
        Set setA02 = C272118f.A02(45);
        C24750yX.A0C(setA02);
        this.A0P = setA02;
        this.A0J = C273518x.A00(131142);
        this.A05 = new AnonymousClass061();
        this.A06 = new AnonymousClass061();
        this.A00 = new HashMap();
        Set setA022 = C272118f.A02(87);
        C24750yX.A0C(setA022);
        this.A0Q = setA022;
    }

    private final Bundle A00() throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        ArrayList arrayListA00 = new N0C().A00();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (arrayListA00 != null) {
            Iterator it = arrayListA00.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(((MQQ) it.next()).A00);
            }
        }
        C3M7 c3m7 = (C3M7) C273418w.A0D(this.A0O);
        C24750yX.A0G(C0RG.A0C, 1);
        Bundle bundleA0G = C18N.A0G();
        ArrayList<? extends Parcelable> arrayListA002 = AbstractC29301Ir.A00(arrayListA0t.size());
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            C24750yX.A0G(view, 0);
            arrayListA002.add(C3M7.A00(view, c3m7, 0));
        }
        bundleA0G.putParcelableArrayList("root_views", arrayListA002);
        return bundleA0G;
    }

    public static final C48409N3p A01(C52W c52w) {
        return (C48409N3p) C273418w.A0D(c52w.A0R);
    }

    public static final ListenableFuture A02(Context context, C52W c52w, Callable callable) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        String string;
        PackageManager packageManager;
        try {
            packageManager = context.getPackageManager();
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0I("BugReporter", e.getMessage(), e);
            string = null;
        }
        if (packageManager == null) {
            throw AnonymousClass001.A0O();
        }
        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
        C24750yX.A0C(applicationInfo);
        CharSequence applicationLabel = packageManager.getApplicationLabel(applicationInfo);
        C24750yX.A0C(applicationLabel);
        string = applicationLabel.toString();
        if (string == null || string.length() == 0) {
            string = context.getString(2132019479);
        }
        String strA0k = AbstractC93744aC.A0k(c52w.A04.getResources(), 2132019466);
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(c52w.A0G)).submit(callable);
        C24750yX.A0F(listenableFutureSubmit);
        DialogInterfaceOnDismissListenerC21091A6z dialogInterfaceOnDismissListenerC21091A6z = new DialogInterfaceOnDismissListenerC21091A6z(listenableFutureSubmit, c52w, 0);
        C37430HqV c37430HqVA05 = C37430HqV.A05(strA0k, -1, 0, true, true);
        String str = string == null ? "" : string;
        Dialog dialog = c37430HqVA05.mDialog;
        if (dialog != null) {
            dialog.setTitle(str);
        }
        c37430HqVA05.requireArguments().putString("title", str.toString());
        c37430HqVA05.A01 = dialogInterfaceOnDismissListenerC21091A6z;
        BugReporterProgressDialog bugReporterProgressDialog = new BugReporterProgressDialog();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("title", string);
        bundleA0G.putString("message", strA0k);
        bundleA0G.putString(FalcoACSProvider.TAG, "generation");
        bugReporterProgressDialog.setArguments(bundleA0G);
        bugReporterProgressDialog.A00 = dialogInterfaceOnDismissListenerC21091A6z;
        C0X0 c0x0A00 = AbstractC47094McC.A00(context);
        if (c0x0A00 != null) {
            bugReporterProgressDialog.A1H(c0x0A00, "bug_report_in_progress", true);
        }
        C273418w.A0J(c52w.A0N, new O53(context, bugReporterProgressDialog, 0), listenableFutureSubmit);
        return listenableFutureSubmit;
    }

    private final String A03() {
        C48442Bl c48442BlA00 = ((C48432Bk) ((C35221fa) C273418w.A0D(this.A0K)).A00.get()).A02.A00();
        String strA00 = AbstractC56232fB.A00(c48442BlA00.A03, c48442BlA00.A02);
        if (strA00 != null && !AbstractC18130li.A0V(strA00, "BugReport", false)) {
            this.A03 = strA00;
        }
        return this.A03;
    }

    public static final String A04(C52W c52w) {
        String strA01 = C19510oB.A01();
        if (!AbstractC18130li.A0V(strA01, "BugReport", false)) {
            c52w.A02 = strA01;
        }
        String str = c52w.A02;
        if (str == null || str.equals(LigerHttpResponseHandler.DEFAULT_REASON) || str.equals(XplatRemoteAsset.UNKNOWN)) {
            String strA03 = c52w.A03();
            if (strA03 == null) {
                strA03 = "";
            }
            c52w.A02 = strA03;
        }
        String str2 = c52w.A02;
        return str2 == null ? "" : str2;
    }

    private final ArrayList A05(NE8 ne8) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            WeakReference weakReference = ((C7YZ) itA0u.next()).A01;
            if (weakReference != null) {
                arrayListA0t.add(weakReference);
            }
        }
        ArrayList arrayList = ne8.A0P;
        if (arrayList != null) {
            arrayListA0t.addAll(arrayList);
        }
        return arrayListA0t;
    }

    public static final ArrayList A06(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        BitmapFactory.Options options = new BitmapFactory.Options();
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(((BugReportAttachment) it.next()).A03, options);
            C24750yX.A0F(bitmapDecodeFile);
            arrayListA0t.add(bitmapDecodeFile);
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        return arrayListA0t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A07(C0X0 c0x0, FbUserSession fbUserSession, ImmutableMap.Builder builder) {
        if (c0x0 != null) {
            String[] strArr = C7W0.A00;
            int i = 0;
            do {
                Fragment fragmentA0a = c0x0.A0a(strArr[i]);
                if (fragmentA0a instanceof C44B) {
                    A0B((C44B) fragmentA0a, builder);
                }
                if (fragmentA0a != 0) {
                    A07(fragmentA0a.getChildFragmentManager(), fbUserSession, builder);
                }
                i++;
            } while (i < 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:281:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x02c6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08(FbUserSession fbUserSession, NE8 ne8, String str, long j) throws NoSuchFieldException, Resources.NotFoundException, PackageManager.NameNotFoundException, ClassNotFoundException, SecurityException {
        ImmutableSet immutableSetA08;
        ListenableFuture listenableFutureSubmit;
        List listA0t;
        int length;
        Activity activityA00;
        Intent intent;
        if (this.A01) {
            return;
        }
        this.A01 = true;
        InterfaceC50562OYs interfaceC50562OYs = (InterfaceC50562OYs) C273418w.A0D(this.A0C);
        String str2 = ne8.A0I;
        String strA04 = str2;
        if (str2 == null) {
            strA04 = A04(this);
        }
        C0M4 c0m4 = this.A09.A00;
        NMI nmi = (NMI) c0m4.get();
        FN1 fn1 = ne8.A05;
        C24750yX.A0B(fn1);
        NMI.A00(nmi).markEventBuilder(30539800, "bug_report_start").annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn1.description).report();
        OW4 ow4 = ne8.A03;
        if (ow4 != null) {
            ow4.BsG();
        }
        for (OW4 ow42 : this.A06.A00()) {
            if (ow42 != null) {
                ow42.BsG();
            }
        }
        A0A(ne8);
        Map map = ne8.A0T;
        C24750yX.A0B(map);
        map.put("endpointV2", A03());
        C0M4 c0m42 = this.A08.A00;
        NKY nky = (NKY) c0m42.get();
        String str3 = fn1.description;
        long jA00 = NKY.A00(nky, j);
        C18O.A1I(NKY.A01(nky), "bugreportcoreinfrafunnellogger", jA00, false);
        NKY.A01(nky).flowAnnotate(jA00, Property.SYMBOL_Z_ORDER_SOURCE, str3);
        A01(this).A03(j, "client_bugreport_id", String.valueOf(j));
        ImmutableMap.Builder builderA0O = C18O.A0O();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36315477496375110L);
        WeakReference weakReference = ne8.A0N;
        Context context = (Context) weakReference.get();
        if (!zA1X) {
            C44B c44b = (C44B) AnonymousClass039.A00(context, C44B.class);
            if (c44b != null) {
                A0B(c44b, builderA0O);
            }
            C0X0 c0x0A00 = AbstractC47094McC.A00(context);
            if (c0x0A00 != null) {
                A07(c0x0A00, fbUserSession, builderA0O);
            }
        }
        Bundle bundleA00 = null;
        if (context != null && (activityA00 = C0A0.A00(context)) != null && (intent = activityA00.getIntent()) != null && intent.getExtras() != null) {
            builderA0O.put(AbstractC76793hO.A00(72), String.valueOf(intent.getExtras()));
        }
        InterfaceC83863v3 interfaceC83863v3 = (InterfaceC83863v3) AnonymousClass039.A00(context, InterfaceC83863v3.class);
        if (interfaceC83863v3 != null) {
            try {
                String strAYw = interfaceC83863v3.AYw();
                if (strAYw != null) {
                    builderA0O.put("activity_analytics_tag", strAYw);
                }
            } catch (Exception e) {
                NHJ.A02(AbstractC10760Rg.A0Z(A0S, "addActivityAnalyticsInfo"), "failed to get analytics name", e);
            }
        }
        NKY nky2 = (NKY) c0m42.get();
        NKY.A01(nky2).flowMarkPoint(NKY.A00(nky2, j), "AddExtraDataFromUI");
        A09(fbUserSession, builderA0O, this.A0P);
        A09(fbUserSession, builderA0O, C273318u.A08(this.A04, 307));
        ImmutableMap immutableMapBuild = builderA0O.build();
        if (AnonymousClass039.A00(context, Activity.class) != null || AnonymousClass039.A00(context, ORO.class) != null) {
            if (C18N.A1X(C1CO.A08(), 2342157735090594555L) && (!ne8.A0W)) {
                NKY nky3 = (NKY) c0m42.get();
                NKY.A01(nky3).flowMarkPoint(NKY.A00(nky3, j), "AddScreenshot");
                ne8.A0R.addAll(((C46943MXk) C273418w.A0D(this.A0M)).A00(context, ne8.A0O, A05(ne8)));
            }
            List list = ne8.A0Q;
            if (list != null) {
                ne8.A0R.addAll(A06(list));
            }
            bundleA00 = ne8.A02;
            if (bundleA00 == null) {
                bundleA00 = A00();
            }
        }
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            map.putAll(((C7YZ) itA0u.next()).A02);
        }
        Iterator it = this.A0Q.iterator();
        while (it.hasNext()) {
            BTM btm = ((C191208zJ) it.next()).A00;
            Map mapA0D = C05A.A0D(C18N.A17("sharedCallId", String.valueOf(btm.A03)), C18N.A17("localCallId", String.valueOf(btm.A02)), C18N.A17("endCallReason", String.valueOf(btm.A00)), C18N.A17("abortedReason", String.valueOf(btm.A01)));
            LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(mapA0D.size()));
            Iterator itA12 = AnonymousClass001.A12(mapA0D);
            while (itA12.hasNext()) {
                Map.Entry entry = (Map.Entry) itA12.next();
                linkedHashMap.put(AbstractC10760Rg.A0Z("rtc_", AnonymousClass001.A0j(entry)), entry.getValue());
            }
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMap);
            C24750yX.A0C(immutableMapCopyOf);
            map.putAll(immutableMapCopyOf);
        }
        String strA00 = C18M.A00(1455);
        if (immutableMapBuild.containsKey(strA00)) {
            map.put(strA00, immutableMapBuild.get(strA00));
        }
        map.put("analytics_session_id", ((C1MV) C273418w.A0D(this.A07)).A06());
        if (ne8.A0U) {
            map.put("userId", ConstantsKt.CAMERA_ID_FRONT);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C0X0 c0x0A002 = AbstractC47094McC.A00((Context) weakReference.get());
        if (c0x0A002 != null) {
            List listA0B = c0x0A002.A0U.A0B();
            C24750yX.A0C(listA0B);
            if (!listA0B.isEmpty()) {
                Iterator it2 = listA0B.iterator();
                while (it2.hasNext()) {
                    String canonicalName = it2.next().getClass().getCanonicalName();
                    if (canonicalName != null) {
                        List listA0x = AbstractC93744aC.A0x(canonicalName, "\\.", 0);
                        if (listA0x.isEmpty()) {
                            listA0t = C17700kr.A00;
                            String[] strArrA1b = C18N.A1b(listA0t, 0);
                            length = strArrA1b.length;
                            if (length <= 0) {
                            }
                        } else {
                            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                            while (listIteratorA0z.hasPrevious()) {
                                if (C18P.A09(listIteratorA0z) != 0) {
                                    listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                    break;
                                }
                            }
                            listA0t = C17700kr.A00;
                            String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                            length = strArrA1b2.length;
                            if (length <= 0) {
                                String str4 = strArrA1b2[length - 1];
                                if (!C24750yX.areEqual(str4, AbstractC44809L6o.A00(249)) && !C24750yX.areEqual(str4, "BugReporterMenuBottomSheetDialogFragment")) {
                                    arrayListA0t.add(str4);
                                }
                            }
                        }
                    }
                }
            }
        }
        AbstractC93734aB.A1S(arrayListA0t, "fragments_active_during_rageshake", map);
        map.put("top_fragment_during_rageshake", !arrayListA0t.isEmpty() ? arrayListA0t.get(arrayListA0t.size() - 1) : "No fragments active during RageShake.");
        map.put("is_low_memory", String.valueOf(((C86093zc) C272118f.A01(131129)).A00().A01.lowMemory));
        map.put("caa_waterfall_id", AbstractC93754aD.A0q(C273418w.A0B(this.A0H), L87.A00));
        if (zA1X) {
            immutableSetA08 = RegularImmutableSet.A05;
        } else {
            ImmutableSet immutableSet = ne8.A09;
            C24750yX.A0B(immutableSet);
            HashSet hashSetA0y = C18N.A0y(immutableSet);
            Iterator itA0u2 = C18O.A0u(this.A00);
            while (itA0u2.hasNext()) {
                ImmutableSet immutableSet2 = ((C7YZ) itA0u2.next()).A00;
                if (immutableSet2 != null) {
                    hashSetA0y.addAll(immutableSet2);
                }
            }
            immutableSetA08 = ImmutableSet.A08(hashSetA0y);
            C24750yX.A0C(immutableSetA08);
        }
        NMI nmi2 = (NMI) c0m4.get();
        EventBuilder eventBuilderAnnotate = NMI.A00(nmi2).markEventBuilder(30539800, "generate_start").annotate(AbstractC44809L6o.A00(339), j);
        String strA002 = AbstractC44809L6o.A00(106);
        eventBuilderAnnotate.annotate(strA002, str).annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn1.description).report();
        int i = (int) (j % 1000000);
        NMI.A00(nmi2).markerStart(30545646, i);
        NMI.A00(nmi2).markerAnnotate(30545646, i, Property.SYMBOL_Z_ORDER_SOURCE, fn1.description);
        NMI.A00(nmi2).markerAnnotate(30545646, i, strA002, str);
        OHI ohi = new OHI(bundleA00, fbUserSession, ne8, this, interfaceC50562OYs, immutableMapBuild, immutableSetA08, str, strA04, map, j);
        if (!ne8.A0V || context == null) {
            listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(this.A0G)).submit(ohi);
            C24750yX.A0F(listenableFutureSubmit);
        } else {
            listenableFutureSubmit = A02(context, this, ohi);
        }
        C273418w.A0J(this.A0N, new C49928O4n(fbUserSession, ne8, this, interfaceC50562OYs, str, j), listenableFutureSubmit);
    }

    public static final void A09(FbUserSession fbUserSession, ImmutableMap.Builder builder, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            OXY oxy = (OXY) it.next();
            try {
                ImmutableMap immutableMapAnd = oxy.And(fbUserSession);
                if (immutableMapAnd != null) {
                    builder.putAll(immutableMapAnd);
                }
            } catch (Exception e) {
                NHJ.A02(AbstractC10760Rg.A0k(A0S, "addExtraDataFromUI.", oxy.getName()), "failed to get extra data from UI thread", e);
            }
        }
    }

    private final void A0A(NE8 ne8) {
        this.A00 = AnonymousClass001.A0w();
        InterfaceC163477kW interfaceC163477kW = null;
        try {
            try {
                for (InterfaceC163477kW interfaceC163477kW2 : this.A05.A00()) {
                    if (interfaceC163477kW2 != null) {
                        try {
                            C7YZ c7yzAXp = interfaceC163477kW2.AXp(ne8);
                            if (c7yzAXp != null) {
                                this.A00.put(interfaceC163477kW2.getName(), c7yzAXp);
                            }
                            interfaceC163477kW = interfaceC163477kW2;
                        } catch (Exception e) {
                            e = e;
                            C18960nH.A0Q("BugReporter", e, "Failed to collect additional data");
                            HashMap mapA0w = AnonymousClass001.A0w();
                            AbstractC93744aC.A1M(e, "exception", mapA0w);
                            if (interfaceC163477kW2 != null) {
                                mapA0w.put("listener", interfaceC163477kW2.getName());
                            }
                            NNL.A02((NNL) C273418w.A0D(this.A0B), "BUG_REPORT_ADDITIONAL_DATA_COLLECTION_FAILED", mapA0w);
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
                interfaceC163477kW2 = interfaceC163477kW;
            }
        } finally {
            this.A05.A01();
        }
    }

    public static final void A0B(C44B c44b, ImmutableMap.Builder builder) {
        try {
            Map mapAil = c44b.Ail();
            if (mapAil != null) {
                builder.putAll(mapAil);
            }
        } catch (Exception e) {
            NHJ.A02(AbstractC10760Rg.A0Z(A0S, "addComponentDebugInfo"), "failed to get debug info", e);
        }
    }

    public void A0C(NE8 ne8) {
        C24750yX.A0G(ne8, 0);
        Long l = ne8.A0E;
        long jLongValue = l != null ? l.longValue() : ((NNX) C273418w.A0D(this.A0D)).A03();
        String strA02 = ne8.A0G;
        if (strA02 == null) {
            C273418w.A0G(this.A0D);
            strA02 = NNX.A02();
        }
        if (ne8.A05 == FN1.A08) {
            NHJ.A02(AbstractC10760Rg.A0Z(A0S, "startBugReporter"), "Unexpected default bug report source. All bug reporting entry points should be explicitly defined.", null);
        }
        A0D(ne8, strA02, jLongValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(NE8 ne8, String str, long j) {
        C52W c52w;
        NE8 ne82;
        ChooserFragment chooserFragment;
        C24750yX.A0G(ne8, 2);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93754aD.A0l(65552));
        C0M4 c0m4 = this.A0C.A00;
        Boolean boolA0K = ((InterfaceC50562OYs) c0m4.get()).BAV() ? ne8.A0C : AnonymousClass001.A0K();
        Boolean bool = ne8.A0D;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : ((InterfaceC50562OYs) c0m4.get()).BE5();
        long jCurrentTimeMillis = ne8.A00;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        String strA04 = ne8.A0I;
        if (strA04 == null) {
            strA04 = A04(this);
        }
        N3P n3pA00 = NE8.A00(ne8);
        n3pA00.A0C = boolA0K;
        n3pA00.A02(zBooleanValue);
        n3pA00.A00 = jCurrentTimeMillis;
        n3pA00.A0I = strA04;
        NE8 ne83 = new NE8(n3pA00);
        C48409N3p c48409N3pA01 = A01(this);
        FN1 fn1 = ne8.A05;
        C24750yX.A0B(fn1);
        c48409N3pA01.A05(fn1, str, strA04, j);
        Boolean bool2 = true;
        if (bool2.equals(ne83.A0D)) {
            N3P n3pA002 = NE8.A00(ne83);
            n3pA002.A02(false);
            NE8 ne84 = new NE8(n3pA002);
            NMI nmi = (NMI) C273418w.A0D(this.A09);
            FN1 fn12 = ne84.A05;
            C24750yX.A0B(fn12);
            NMI.A00(nmi).markEventBuilder(30539800, "chooser_start").annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn12.description).report();
            WeakReference weakReference = ne84.A0N;
            Context context = (Context) weakReference.get();
            ((NNL) C273418w.A0D(this.A0B)).A03(EnumC46610MHs.A0K);
            C0M4 c0m42 = this.A0H.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
            C28051Cd c28051Cd = AbstractC99374ka.A08;
            C24750yX.A0D(c28051Cd);
            if (fbSharedPreferencesA0R.Ac7(c28051Cd, false) && TriState.YES != C273418w.A0D(this.A0I)) {
                FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m42);
                ImmutableSet immutableSetA03 = ImmutableSet.A03(c28051Cd, AbstractC99374ka.A09);
                C24750yX.A0C(immutableSetA03);
                fbSharedPreferencesA0R2.AFq(immutableSetA03);
            }
            C48409N3p c48409N3pA012 = A01(this);
            String strValueOf = String.valueOf(ne84.A0U);
            String strA00 = AbstractC44809L6o.A00(453);
            c48409N3pA012.A03(j, strA00, strValueOf);
            Map map = ne84.A0T;
            C24750yX.A0B(map);
            map.put("endpointV2", A03());
            N3P n3pA003 = NE8.A00(ne84);
            if (C18N.A1X(C1CO.A08(), 2342157735090594555L) && (!ne84.A0W)) {
                A0A(ne84);
                ArrayList arrayListA00 = ((C46943MXk) C273418w.A0D(this.A0M)).A00((Context) weakReference.get(), ne84.A0O, A05(ne84));
                List listA0t = n3pA003.A0R;
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                    n3pA003.A0R = listA0t;
                }
                listA0t.addAll(arrayListA00);
            }
            n3pA003.A0W = true;
            n3pA003.A02 = A00();
            NE8 ne85 = new NE8(n3pA003);
            ImmutableList immutableListAec = ((InterfaceC50562OYs) c0m4.get()).Aec(null);
            C24750yX.A0C(immutableListAec);
            C0X0 c0x0A00 = AbstractC47094McC.A00(context);
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if ((!AnonymousClass001.A1U(this.A0J.A00.get()) || !C18N.A1X(interfaceC90164IoA08, 36316010071992833L)) && !C18N.A1X(interfaceC90164IoA08, 36312904816138316L)) {
                if (!immutableListAec.isEmpty()) {
                    if (immutableListAec.size() == 1) {
                        String str2 = ChooserOption.A06;
                        String str3 = ((ChooserOption) immutableListAec.get(0)).A04;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (!C24750yX.areEqual(str2, str3) || !(!AnonymousClass001.A1U(r13.get()))) {
                            if (c0x0A00 != null) {
                                C0M4 c0m43 = this.A0E.A00;
                                c0m43.get();
                                if (c0x0A00.A0a("bug_reporter_chooser") == null) {
                                    Bundle bundleA0G = C18N.A0G();
                                    bundleA0G.putString("report_a_problem_url", ((InterfaceC50562OYs) c0m4.get()).BAF());
                                    bundleA0G.putBoolean(strA00, ne85.A0U);
                                    bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, ne85.A05.name());
                                    bundleA0G.putLong(AbstractC44809L6o.A00(456), j);
                                    bundleA0G.putString(AbstractC44809L6o.A00(106), str);
                                    bundleA0G.putString("endpoint", ne85.A0I);
                                    if (((C48666NFs) ((C7YK) c0m43.get()).A00.get()).A01(C1BN.A06((InterfaceC90234Iy) AbstractC93744aC.A0b(65552)))) {
                                        MessengerBugReporterMenuBottomSheetDialogFragment messengerBugReporterMenuBottomSheetDialogFragment = new MessengerBugReporterMenuBottomSheetDialogFragment();
                                        messengerBugReporterMenuBottomSheetDialogFragment.A0H = ne85;
                                        chooserFragment = messengerBugReporterMenuBottomSheetDialogFragment;
                                    } else {
                                        Bundle bundleA0G2 = C18N.A0G();
                                        bundleA0G2.putParcelableArrayList("CHOOSER_OPTIONS", AbstractC29301Ir.A02(immutableListAec));
                                        ChooserFragment chooserFragment2 = new ChooserFragment();
                                        chooserFragment2.setArguments(bundleA0G2);
                                        chooserFragment2.A01 = ne85;
                                        chooserFragment = chooserFragment2;
                                    }
                                    chooserFragment.setArguments(bundleA0G);
                                    chooserFragment.A1H(c0x0A00, "bug_reporter_chooser", true);
                                    chooserFragment.A1K(ne85.A07);
                                    A01(this).A01(j, "bug_report_menu");
                                    C48409N3p c48409N3pA013 = A01(this);
                                    C7YK c7yk = (C7YK) c0m43.get();
                                    FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC93744aC.A0b(65552));
                                    c7yk.A01.get();
                                    c48409N3pA013.A03(j, "menu_version", ((C48666NFs) c7yk.A00.get()).A01(fbUserSessionA06) ? MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME : "classic");
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                c52w = this;
                ne82 = ne85;
            }
        } else {
            c52w = this;
            ne82 = ne83;
        }
        c52w.A08(fbUserSessionA08, ne82, str, j);
    }
}
