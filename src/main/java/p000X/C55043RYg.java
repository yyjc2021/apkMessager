package p000X;

import android.app.Activity;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.fragment.NavHostFragment;
import com.facebook.orca.R;
import com.facebook.wearable.airshield.stream.CipherBuilder;
import com.facebook.wearable.applinks.IAppLinkServiceV2$Stub$Proxy;
import com.facebook.wearable.datax.LocalChannel;
import com.meta.wearable.applinks.sdk.LinkedAppManagerImpl$listenToDeviceConnectionState$1$1$1;
import com.oculus.atc.RequestEncryption;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.RYg */
/* loaded from: classes10.dex */
public final class C55043RYg implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3232$t;
    public final Object A00;

    public C55043RYg(Object obj, int i) {
        this.f3232$t = i;
        this.A00 = obj;
    }

    public static C03b A00(Object obj, int i) {
        return AnonymousClass016.A01(new C55043RYg(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:341:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x05a1 A[PHI: r2 r4
      0x05a1: PHI (r2v22 int) = (r2v21 int), (r2v23 int) binds: [B:517:0x058f, B:521:0x059f] A[DONT_GENERATE, DONT_INLINE]
      0x05a1: PHI (r4v3 android.os.Bundle) = (r4v2 android.os.Bundle), (r4v4 android.os.Bundle) binds: [B:517:0x058f, B:521:0x059f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        AtomicBoolean atomicBoolean;
        String str;
        String str2;
        UUID uuidRandomUUID;
        EnumC52261PjT enumC52261PjT;
        Object c0ak;
        C0Es c0Es;
        Object next;
        Object next2;
        Bundle bundle;
        Bundle[] bundleArr;
        Lifecycle lifecycle;
        Object obj;
        boolean z;
        switch (this.f3232$t) {
            case 0:
                C52877Pux c52877Pux = ((C54193Qy1) this.A00).A05;
                if (!c52877Pux.A0E) {
                    throw AnonymousClass001.A0P("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                }
                if (c52877Pux.A04.state == Lifecycle.State.DESTROYED) {
                    throw AnonymousClass001.A0P("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                }
                C54193Qy1 c54193Qy1 = c52877Pux.A06;
                ViewModelProvider.Factory factory = (ViewModelProvider.Factory) c52877Pux.A0D.getValue();
                C24750yX.A0G(c54193Qy1, 0);
                AbstractC63202tV defaultViewModelCreationExtras = c54193Qy1 instanceof HasDefaultViewModelProviderFactory ? c54193Qy1.getDefaultViewModelCreationExtras() : C33771ck.A00;
                C18P.A1I(factory, defaultViewModelCreationExtras);
                return ((C51411Osn) new ViewModelProvider(c54193Qy1.getViewModelStore(), factory, defaultViewModelCreationExtras).get(AbstractC93734aB.A1G(C51411Osn.class))).A00;
            case 1:
                AbstractC52687Prf abstractC52687Prf = (AbstractC52687Prf) this.A00;
                C0RY c0ry = abstractC52687Prf.A02;
                if (abstractC52687Prf.A07) {
                    C06E c06e = abstractC52687Prf.A04.A0G;
                    int i = 0;
                    if (!(c06e instanceof Collection) || !c06e.isEmpty()) {
                        Iterator<E> it = c06e.iterator();
                        while (it.hasNext()) {
                            if (!(AbstractC50863Ofy.A0S(it).A01 instanceof C51513OuY) && (i = i + 1) < 0) {
                                AbstractC16250gj.A1K();
                                throw C0RU.createAndThrow();
                            }
                        }
                        boolean z2 = i > 1;
                        c0ry.A04(z2);
                    }
                }
                return C0Es.A00;
            case 2:
                AbstractC52687Prf abstractC52687Prf2 = (AbstractC52687Prf) this.A00;
                Context context = abstractC52687Prf2.A01;
                QZP qzp = abstractC52687Prf2.A04.A07;
                C18P.A1I(context, qzp);
                Qlu qlu = new Qlu();
                qlu.A00 = context;
                qlu.A01 = qzp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return qlu;
            case 3:
                String str3 = ((C54050Qn6) this.A00).A01;
                if (str3 != null) {
                    return new C03L(str3, EnumC18340m4.A04);
                }
                return null;
            case 4:
                String str4 = ((C54050Qn6) this.A00).A06;
                if (str4 != null) {
                    z = C54050Qn6.A0I.A08(str4);
                }
                return Boolean.valueOf(z);
            case 5:
                C54050Qn6 c54050Qn6 = (C54050Qn6) this.A00;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (C18P.A1Z(c54050Qn6.A0C)) {
                    String str5 = c54050Qn6.A06;
                    C24750yX.A0F(str5);
                    C24750yX.A0G(str5, 0);
                    Uri uri = Uri.parse(str5);
                    C24750yX.A0C(uri);
                    Iterator<String> it2 = uri.getQueryParameterNames().iterator();
                    while (it2.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it2);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        List<String> queryParameters = uri.getQueryParameters(strA0h);
                        if (queryParameters.size() > 1) {
                            throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Query parameter ", strA0h, " must only be present once in ", str5, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                        }
                        String str6 = (String) AbstractC12100Xa.A0V(queryParameters);
                        if (str6 == null) {
                            c54050Qn6.A03 = true;
                            str6 = strA0h;
                        }
                        int i2 = 0;
                        QH6 qh6 = new QH6();
                        for (C10610Qo c10610QoA00 = C03L.A00(str6, C54050Qn6.A0G); c10610QoA00 != null; c10610QoA00 = c10610QoA00.A03()) {
                            C18610mX c18610mXA09 = c10610QoA00.A02.A09(1);
                            C24750yX.A0F(c18610mXA09);
                            String str7 = c18610mXA09.A00;
                            C24750yX.A0G(str7, 0);
                            qh6.A01.add(str7);
                            if (c10610QoA00.A02().A00 > i2) {
                                String strQuote = Pattern.quote(C24750yX.A05(str6, i2, c10610QoA00.A02().A00));
                                C24750yX.A0C(strQuote);
                                sbA0k.append(strQuote);
                            }
                            sbA0k.append("([\\s\\S]+?)?");
                            i2 = c10610QoA00.A02().A01 + 1;
                        }
                        if (i2 < str6.length()) {
                            String strQuote2 = Pattern.quote(AbstractC93734aB.A18(str6, i2));
                            C24750yX.A0C(strQuote2);
                            sbA0k.append(strQuote2);
                        }
                        String strA0e = AnonymousClass001.A0e("$", sbA0k);
                        C24750yX.A0C(strA0e);
                        qh6.A00 = C54050Qn6.A00(strA0e);
                        linkedHashMapA10.put(strA0h, qh6);
                    }
                }
                return linkedHashMapA10;
            case 6:
                String str8 = ((C54050Qn6) this.A00).A06;
                if (str8 == null) {
                    return null;
                }
                Uri uri2 = Uri.parse(str8);
                C24750yX.A0C(uri2);
                if (uri2.getFragment() == null) {
                    return null;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Uri uri3 = Uri.parse(str8);
                C24750yX.A0C(uri3);
                String fragment = uri3.getFragment();
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                C24750yX.A0F(fragment);
                C54050Qn6.A02(fragment, sbA0k2, arrayListA0t);
                return C18N.A17(arrayListA0t, sbA0k2.toString());
            case 7:
                C03R c03r = (C03R) ((C54050Qn6) this.A00).A09.getValue();
                return (c03r == null || (obj = c03r.first) == null) ? AnonymousClass001.A0t() : obj;
            case 8:
                C03R c03r2 = (C03R) ((C54050Qn6) this.A00).A09.getValue();
                if (c03r2 != null) {
                    return c03r2.second;
                }
                return null;
            case 9:
                String str9 = (String) ((C54050Qn6) this.A00).A0B.getValue();
                if (str9 != null) {
                    return new C03L(str9, EnumC18340m4.A04);
                }
                return null;
            case 10:
                String str10 = ((C54050Qn6) this.A00).A00;
                if (str10 != null) {
                    return AbstractC22352AkD.A0y(str10);
                }
                return null;
            case 11:
                NavHostFragment navHostFragment = (NavHostFragment) this.A00;
                Context context2 = navHostFragment.getContext();
                if (context2 == null) {
                    throw AnonymousClass001.A0P("NavController cannot be created before the fragment is attached");
                }
                C51509OuU c51509OuU = new C51509OuU();
                c51509OuU.A01 = context2;
                C55043RYg c55043RYg = new C55043RYg(c51509OuU, 1);
                C54076Qnv c54076Qnv = new C54076Qnv();
                c54076Qnv.A04 = c51509OuU;
                c54076Qnv.A0H = c55043RYg;
                c54076Qnv.A0G = new C06E();
                C17700kr c17700kr = C17700kr.A00;
                C0VW c0vwA00 = AbstractC07270Ab.A00(c17700kr);
                c54076Qnv.A0L = c0vwA00;
                Bundle bundle2 = null;
                c54076Qnv.A0N = new C07290Ad(null, c0vwA00);
                C0VW c0vwA002 = AbstractC07270Ab.A00(c17700kr);
                c54076Qnv.A0M = c0vwA002;
                c54076Qnv.A0O = new C07290Ad(null, c0vwA002);
                c54076Qnv.A0C = C18N.A10();
                c54076Qnv.A0F = C18N.A10();
                c54076Qnv.A0A = C18N.A10();
                c54076Qnv.A0B = C18N.A10();
                c54076Qnv.A09 = AnonymousClass001.A0t();
                c54076Qnv.A01 = Lifecycle.State.INITIALIZED;
                c54076Qnv.A02 = new C54191Qxz(c54076Qnv, 3);
                c54076Qnv.A07 = new QZP();
                c54076Qnv.A0E = C18N.A10();
                c54076Qnv.A0D = C18N.A10();
                c54076Qnv.A08 = AnonymousClass001.A0t();
                c54076Qnv.A0K = C0Am.A00(C0RG.A01, 1, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51509OuU.A04 = c54076Qnv;
                C52360Ply c52360Ply = new C52360Ply();
                c52360Ply.A00 = context2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51509OuU.A03 = c52360Ply;
                Iterator it3 = C51134Oki.A00(context2, 3).iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (next instanceof Activity) {
                        }
                    } else {
                        next = null;
                    }
                }
                c51509OuU.A00 = (Activity) next;
                c51509OuU.A02 = new C51393OsP(c51509OuU);
                c51509OuU.A07 = true;
                QZP qzp2 = c51509OuU.A04.A07;
                C24750yX.A0G(qzp2, 1);
                C51526Oul c51526Oul = new C51526Oul();
                c51526Oul.A00 = qzp2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qzp2.A01(c51526Oul);
                QZP qzp3 = c51509OuU.A04.A07;
                Context context3 = c51509OuU.A01;
                C24750yX.A0G(context3, 1);
                C51527Oum c51527Oum = new C51527Oum();
                c51527Oum.A01 = context3;
                Iterator it4 = C51134Oki.A00(context3, 2).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next2 = it4.next();
                        if (next2 instanceof Activity) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                c51527Oum.A00 = (Activity) next2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qzp3.A01(c51527Oum);
                c51509OuU.A05 = A00(c51509OuU, 2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C54076Qnv c54076Qnv2 = c51509OuU.A04;
                if (!navHostFragment.equals(c54076Qnv2.A03)) {
                    LifecycleOwner lifecycleOwner = c54076Qnv2.A03;
                    if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                        lifecycle.removeObserver(c54076Qnv2.A02);
                    }
                    c54076Qnv2.A03 = navHostFragment;
                    navHostFragment.getLifecycle().addObserver(c54076Qnv2.A02);
                }
                ViewModelStore viewModelStore = navHostFragment.getViewModelStore();
                C54076Qnv c54076Qnv3 = c51509OuU.A04;
                C51414Osq c51414Osq = c54076Qnv3.A05;
                ViewModelProvider.Factory factory2 = QBJ.A00;
                C33771ck c33771ck = C33771ck.A00;
                C24750yX.A0G(factory2, 1);
                C24750yX.A0G(c33771ck, 2);
                if (!C24750yX.areEqual(c51414Osq, ViewModelProvider.A00(new C33781cl(viewModelStore, factory2, c33771ck), AbstractC93734aB.A1G(C51414Osq.class)))) {
                    if (!c54076Qnv3.A0G.isEmpty()) {
                        throw AnonymousClass001.A0P("ViewModelStore should be set before setGraph call");
                    }
                    c54076Qnv3.A05 = (C51414Osq) ViewModelProvider.A00(new C33781cl(viewModelStore, factory2, c33771ck), AbstractC93734aB.A1G(C51414Osq.class));
                }
                QZP qzp4 = c51509OuU.A04.A07;
                Context contextRequireContext = navHostFragment.requireContext();
                C0X0 childFragmentManager = navHostFragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                C51528Oun c51528Oun = new C51528Oun();
                c51528Oun.A00 = contextRequireContext;
                c51528Oun.A01 = childFragmentManager;
                c51528Oun.A04 = AbstractC165607oQ.A1B();
                c51528Oun.A02 = new C54191Qxz(c51528Oun, 1);
                c51528Oun.A03 = C18N.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qzp4.A01(c51528Oun);
                Context contextRequireContext2 = navHostFragment.requireContext();
                C0X0 childFragmentManager2 = navHostFragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager2);
                int i3 = navHostFragment.mFragmentId;
                if (i3 == 0 || i3 == -1) {
                    i3 = R.id._name_removed__res_0x7f0b0f4b;
                }
                C51529Ouo c51529Ouo = new C51529Ouo();
                c51529Ouo.A01 = contextRequireContext2;
                c51529Ouo.A02 = childFragmentManager2;
                c51529Ouo.A00 = i3;
                c51529Ouo.A05 = AbstractC165607oQ.A1B();
                c51529Ouo.A04 = AnonymousClass001.A0t();
                c51529Ouo.A03 = new C54191Qxz(c51529Ouo, 2);
                c51529Ouo.A06 = new C55046RYj(c51529Ouo, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qzp4.A01(c51529Ouo);
                Bundle bundleA00 = navHostFragment.mSavedStateRegistryController.A00.A00("android-support-nav:fragment:navControllerState");
                if (bundleA00 != null) {
                    bundleA00.setClassLoader(c51509OuU.A01.getClassLoader());
                    C54076Qnv c54076Qnv4 = c51509OuU.A04;
                    String str11 = "android-support-nav:controller:navigatorState";
                    if (bundleA00.containsKey("android-support-nav:controller:navigatorState")) {
                        bundle = bundleA00.getBundle("android-support-nav:controller:navigatorState");
                        if (bundle != null) {
                        }
                        AbstractC52910PvY.A00(str11);
                        throw C0RU.createAndThrow();
                    }
                    bundle = null;
                    c54076Qnv4.A00 = bundle;
                    String strA0Z = "android-support-nav:controller:backStack";
                    int i4 = 0;
                    if (bundleA00.containsKey("android-support-nav:controller:backStack")) {
                        ArrayList arrayListA02 = AbstractC069908w.A02(bundleA00, AbstractC069308o.A00(AbstractC93734aB.A1G(Bundle.class)), "android-support-nav:controller:backStack");
                        bundleArr = arrayListA02 != null ? (Bundle[]) arrayListA02.toArray(new Bundle[0]) : null;
                        AbstractC52910PvY.A00(strA0Z);
                        throw C0RU.createAndThrow();
                    }
                    c54076Qnv4.A0P = bundleArr;
                    Map map = c54076Qnv4.A0B;
                    map.clear();
                    strA0Z = "android-support-nav:controller:backStackDestIds";
                    if (bundleA00.containsKey("android-support-nav:controller:backStackDestIds")) {
                        str11 = "android-support-nav:controller:backStackIds";
                        if (bundleA00.containsKey("android-support-nav:controller:backStackIds")) {
                            int[] intArray = bundleA00.getIntArray("android-support-nav:controller:backStackDestIds");
                            if (intArray != null) {
                                ArrayList<String> stringArrayList = bundleA00.getStringArrayList("android-support-nav:controller:backStackIds");
                                if (stringArrayList != null) {
                                    int length = intArray.length;
                                    int i5 = 0;
                                    while (i4 < length) {
                                        int i6 = i5 + 1;
                                        c54076Qnv4.A0A.put(Integer.valueOf(intArray[i4]), !C24750yX.areEqual(stringArrayList.get(i5), "") ? stringArrayList.get(i5) : null);
                                        i4++;
                                        i5 = i6;
                                    }
                                }
                                AbstractC52910PvY.A00(str11);
                                throw C0RU.createAndThrow();
                            }
                            AbstractC52910PvY.A00(strA0Z);
                            throw C0RU.createAndThrow();
                        }
                    }
                    strA0Z = "android-support-nav:controller:backStackStates";
                    if (bundleA00.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundleA00.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 != null) {
                            Iterator<String> it5 = stringArrayList2.iterator();
                            while (it5.hasNext()) {
                                String strA0h2 = AnonymousClass001.A0h(it5);
                                String strA0Z2 = AbstractC10760Rg.A0Z("android-support-nav:controller:backStackStates:", strA0h2);
                                C24750yX.A0G(strA0Z2, 1);
                                if (bundleA00.containsKey(strA0Z2)) {
                                    strA0Z = AbstractC10760Rg.A0Z("android-support-nav:controller:backStackStates:", strA0h2);
                                    C24750yX.A0G(strA0Z, 1);
                                    ArrayList arrayListA022 = AbstractC069908w.A02(bundleA00, AbstractC069308o.A00(AbstractC93734aB.A1G(Bundle.class)), strA0Z);
                                    if (arrayListA022 != null) {
                                        C06E c06e2 = new C06E(arrayListA022.size());
                                        Iterator it6 = arrayListA022.iterator();
                                        while (it6.hasNext()) {
                                            c06e2.add(new QZL((Bundle) it6.next()));
                                        }
                                        map.put(strA0h2, c06e2);
                                    }
                                }
                            }
                        }
                        AbstractC52910PvY.A00(strA0Z);
                        throw C0RU.createAndThrow();
                    }
                    boolean z3 = bundleA00.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    if ((!z3 && bundleA00.getBoolean("android-support-nav:controller:deepLinkHandled", true)) || Boolean.valueOf(z3) == null) {
                        z3 = false;
                    }
                    c51509OuU.A06 = z3;
                }
                navHostFragment.mSavedStateRegistryController.A00.A01(new R13(c51509OuU, 3), "android-support-nav:fragment:navControllerState");
                Bundle bundleA002 = navHostFragment.mSavedStateRegistryController.A00.A00("android-support-nav:fragment:graphId");
                if (bundleA002 != null) {
                    navHostFragment.A00 = bundleA002.getInt("android-support-nav:fragment:graphId");
                }
                navHostFragment.mSavedStateRegistryController.A00.A01(new R13(navHostFragment, 4), "android-support-nav:fragment:graphId");
                int i7 = navHostFragment.A00;
                if (i7 != 0) {
                    c51509OuU.A04.A0D(bundle2, ((Qlu) c51509OuU.A05.getValue()).A04(i7));
                } else {
                    Bundle bundle3 = navHostFragment.mArguments;
                    if (bundle3 != null) {
                        i7 = bundle3.getInt("android-support-nav:fragment:graphId");
                        bundle2 = bundle3.getBundle("android-support-nav:fragment:startDestinationArgs");
                        if (i7 != 0) {
                        }
                    }
                }
                return c51509OuU;
            case 12:
                C54038Qmm c54038Qmm = (C54038Qmm) this.A00;
                synchronized (c54038Qmm.A0A) {
                    if (c54038Qmm.A0D.get()) {
                        c54038Qmm.A0G.invoke(new P78("Unable to encrypt, link setup has been detached"));
                        c0Es = C0Es.A00;
                    } else {
                        C52852PuX c52852PuX = c54038Qmm.A08;
                        Handler handler = c54038Qmm.A03;
                        if (handler != null) {
                            handler.postDelayed(c54038Qmm.A0B, c52852PuX.A00);
                        }
                        CipherBuilder cipherBuilderA00 = C54038Qmm.A00(c54038Qmm);
                        try {
                            LocalChannel localChannel = c54038Qmm.A02;
                            byte[] bArrSerialize = cipherBuilderA00.privateKey.recoverPublicKey().serialize();
                            PjS pjS = PjS.Secp256r1;
                            byte[] bArr = cipherBuilderA00.challenge;
                            AbstractC93754aD.A1K(bArrSerialize, bArr);
                            C52105PWb c52105PWbNewBuilder = RequestEncryption.newBuilder();
                            ((RequestEncryption) c52105PWbNewBuilder.A00).publicKey_ = AbstractC51238Oo2.A02(c52105PWbNewBuilder, bArrSerialize, bArrSerialize.length);
                            ((RequestEncryption) c52105PWbNewBuilder.A00).challenge_ = AbstractC51238Oo2.A02(c52105PWbNewBuilder, bArr, bArr.length);
                            RequestEncryption requestEncryption = (RequestEncryption) AbstractC51198OmT.A00(c52105PWbNewBuilder);
                            requestEncryption.keyType_ = Integer.valueOf(pjS.getNumber());
                            requestEncryption.keyTypeCase_ = 3;
                            ((RequestEncryption) AbstractC51198OmT.A00(c52105PWbNewBuilder)).supportedParameters_ = 1;
                            localChannel.send(Q97.A00(c52105PWbNewBuilder.A01(), QTi.A00(C0RG.A00)));
                            c0ak = C0Es.A00;
                        } catch (Throwable th) {
                            c0ak = new C0AK(th);
                        }
                        Throwable thA00 = C0AW.A00(c0ak);
                        if (thA00 != null) {
                            C18960nH.A0E("LinkSetup", AnonymousClass001.A0Z(thA00, "Failed to send RequestEncryption: ", AnonymousClass001.A0k()));
                            c54038Qmm.A0G.invoke(thA00);
                        }
                        c0Es = C0Es.A00;
                    }
                }
                return c0Es;
            case 13:
                C51251OoY c51251OoY = (C51251OoY) this.A00;
                AbstractC51209Omj.A00("lam:LinkedAppManager", "listenToDeviceConnectionState:");
                IAppLinkServiceV2$Stub$Proxy iAppLinkServiceV2$Stub$Proxy = c51251OoY.A03;
                if (iAppLinkServiceV2$Stub$Proxy != null) {
                    LinkedAppManagerImpl$listenToDeviceConnectionState$1$1$1 linkedAppManagerImpl$listenToDeviceConnectionState$1$1$1 = new LinkedAppManagerImpl$listenToDeviceConnectionState$1$1$1(c51251OoY);
                    int iA03 = C0DX.A03(-270093195);
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.facebook.wearable.applinks.IAppLinkServiceV2");
                        parcelObtain.writeStrongInterface(linkedAppManagerImpl$listenToDeviceConnectionState$1$1$1);
                        iAppLinkServiceV2$Stub$Proxy.A00.transact(5, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        C0DX.A09(-1486621262, iA03);
                    } catch (Throwable th2) {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        C0DX.A09(2143561562, iA03);
                        throw th2;
                    }
                }
                return C0Es.A00;
            case 14:
                C53914QiW c53914QiW = (C53914QiW) this.A00;
                AbstractC51209Omj.A00("lam:LinkedDevice", "handleLinkSetup: linkManager disposed");
                C53914QiW.A01(c53914QiW, new C51055OjH(7));
                c53914QiW.A01 = null;
                return C0Es.A00;
            case 15:
                C53914QiW c53914QiW2 = (C53914QiW) this.A00;
                boolean zA1Y = AbstractC44812L6r.A1Y(c53914QiW2.A0E);
                C54038Qmm c54038Qmm2 = c53914QiW2.A02;
                if (zA1Y) {
                    if (c54038Qmm2 != null) {
                        uuidRandomUUID = UUID.randomUUID();
                        C24750yX.A0C(uuidRandomUUID);
                        enumC52261PjT = EnumC52261PjT.MAIN;
                        c54038Qmm2.A06(enumC52261PjT, uuidRandomUUID);
                    }
                } else if (c54038Qmm2 != null) {
                    uuidRandomUUID = UUID.randomUUID();
                    C24750yX.A0C(uuidRandomUUID);
                    enumC52261PjT = EnumC52261PjT.READY;
                    c54038Qmm2.A06(enumC52261PjT, uuidRandomUUID);
                }
                return C0Es.A00;
            case 16:
                Socket socket = (Socket) this.A00;
                C24750yX.A0G(socket, 0);
                try {
                    socket.close();
                } catch (Throwable unused) {
                }
                str = "lam:LinkedDeviceManager";
                str2 = "TCP socket closed safely";
                AbstractC51209Omj.A00(str, str2);
                return C0Es.A00;
            case 17:
            case 20:
                C53914QiW c53914QiW3 = ((C52722PsF) this.A00).A03;
                if (c53914QiW3 != null) {
                    C53914QiW.A01(c53914QiW3, new C51055OjH(7));
                }
                return C0Es.A00;
            case 18:
                Function0 function0 = (Function0) this.A00;
                C18960nH.A0H("lam:LinkedDeviceManager", "Failed to switch link. Establish link again.", null);
                function0.invoke();
                return C0Es.A00;
            case 19:
                BluetoothSocket bluetoothSocket = (BluetoothSocket) this.A00;
                C24750yX.A0G(bluetoothSocket, 0);
                try {
                    bluetoothSocket.close();
                } catch (Throwable unused2) {
                }
                str = "lam:LinkedDeviceManager";
                str2 = "Bluetooth socket closed safely";
                AbstractC51209Omj.A00(str, str2);
                return C0Es.A00;
            case 21:
                C53562QOe c53562QOe = (C53562QOe) this.A00;
                AbstractC51209Omj.A00("lam:LinkAuthentication", "Enabled trust");
                atomicBoolean = c53562QOe.A07.A01;
                atomicBoolean.set(true);
                return C0Es.A00;
            case 22:
                C53562QOe c53562QOe2 = (C53562QOe) this.A00;
                AbstractC51209Omj.A00("lam:LinkAuthentication", "Authenticated");
                atomicBoolean = c53562QOe2.A07.A00;
                atomicBoolean.set(true);
                return C0Es.A00;
            case 23:
            case 24:
            default:
                List list = (List) this.A00;
                InterfaceC55774RpA interfaceC55774RpA = QDX.A00;
                return ((InterfaceC24730yV) C18N.A0p(list)).Aek();
            case 25:
                return ((InterfaceC24730yV) C18N.A0p((List) this.A00)).Aek();
            case 26:
                C51139Okn c51139Okn = (C51139Okn) this.A00;
                return Integer.valueOf(QB0.A00(c51139Okn, c51139Okn.A05));
        }
    }
}
