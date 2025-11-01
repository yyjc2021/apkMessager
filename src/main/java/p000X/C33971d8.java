package p000X;

import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.memory.leaklistener.MemoryLeakListener$4;
import com.facebook.common.memory.leaklistener.core.KeyedWeakReference;
import com.facebook.inject.FbInjector;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.lang.ref.Reference;
import java.lang.reflect.Field;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1d8 */
/* loaded from: classes2.dex */
public final class C33971d8 implements C4GK, C4HL, C4HX {
    public C3J5 A00;
    public C55402dl A01;
    public Map A02;
    public Set A03;
    public C118545i7 A04;
    public C55422dn A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;

    public C33971d8(int i) {
        this.A03 = new HashSet();
    }

    private synchronized C118545i7 A00() {
        if (C80473oP.A0a != null && this.A04 == null) {
            if ((C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00()).A01() != null) {
                C118545i7 c118545i7A01 = (C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00()).A01();
                this.A04 = c118545i7A01;
                ((C33981d9) this.A06.get()).A0C.get();
                int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350450997998L);
                if (iAxI > 1) {
                    c118545i7A01.A00 = iAxI;
                } else {
                    c118545i7A01.A00 = 1;
                }
            }
        }
        return this.A04;
    }

    private synchronized String A01(Object obj) {
        String str;
        str = XplatRemoteAsset.UNKNOWN;
        if (obj != null) {
            Map map = this.A02;
            if (map != null && map.containsKey(obj)) {
                str = (String) map.get(obj);
                map.remove(obj);
            }
        }
        return str;
    }

    public static void A02(Activity activity, FbUserSession fbUserSession, C33971d8 c33971d8) {
        C55402dl c55402dl;
        c33971d8.A07.get();
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(activity, 1);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36319570599886283L)) {
            AbstractC84173vg.A01.A00(activity);
        }
        mobileConfigUnsafeContext.Ac4(36319570599951820L);
        WeakHashMap weakHashMap = new WeakHashMap();
        C0M4 c0m4 = c33971d8.A06;
        if (((C33981d9) c0m4.get()).A04()) {
            weakHashMap.put("endpoint", c33971d8.A01(activity));
        }
        weakHashMap.put("type", "activity");
        if (A07(c33971d8) && (c55402dl = c33971d8.A01) != null) {
            C55402dl.A00(c55402dl, activity, weakHashMap);
        }
        A07(c33971d8);
        if (!((C33981d9) c0m4.get()).A02() || c33971d8.A00() == null) {
            return;
        }
        C118545i7 c118545i7A00 = c33971d8.A00();
        if (C118545i7.A02.nextInt(c118545i7A00.A00) == 0) {
            C118545i7.A00(c118545i7A00, AnonymousClass001.A0Y(activity), "activity", weakHashMap, false);
        }
    }

    public static void A03(Activity activity, C33971d8 c33971d8) {
        if (((C33981d9) c33971d8.A06.get()).A04()) {
            synchronized (c33971d8) {
                Map map = c33971d8.A02;
                if (map != null) {
                    map.put(activity, C19510oB.A01());
                }
            }
        }
    }

    public static void A04(Fragment fragment, C33971d8 c33971d8) {
        C55402dl c55402dl;
        WeakHashMap weakHashMap = new WeakHashMap();
        C0M4 c0m4 = c33971d8.A06;
        if (((C33981d9) c0m4.get()).A04()) {
            weakHashMap.put("endpoint", c33971d8.A01(fragment));
        }
        weakHashMap.put("type", "fragment");
        if (A07(c33971d8) && (c55402dl = c33971d8.A01) != null) {
            C55402dl.A00(c55402dl, fragment, weakHashMap);
        }
        A07(c33971d8);
        if (!((C33981d9) c0m4.get()).A02() || c33971d8.A00() == null) {
            return;
        }
        C118545i7 c118545i7A00 = c33971d8.A00();
        if (C118545i7.A02.nextInt(c118545i7A00.A00) == 0) {
            C118545i7.A00(c118545i7A00, AnonymousClass001.A0Y(fragment), "fragment", weakHashMap, false);
        }
    }

    public static void A05(Fragment fragment, C33971d8 c33971d8) {
        if (((C33981d9) c33971d8.A06.get()).A04()) {
            synchronized (c33971d8) {
                Map map = c33971d8.A02;
                if (map != null) {
                    map.put(fragment, C19510oB.A01());
                }
            }
        }
    }

    public static void A06(Fragment fragment, C33971d8 c33971d8) {
        if (A07(c33971d8)) {
            if (fragment instanceof C62082rd) {
                ((C62082rd) fragment).A1T(c33971d8);
            } else if (fragment instanceof AbstractC48312Ay) {
                ((AbstractC48312Ay) fragment).A1L(c33971d8);
            } else {
                C18960nH.A0B(C33971d8.class, "Fragment %s is not a tracked. Please check its type", fragment);
            }
        }
    }

    public static boolean A07(C33971d8 c33971d8) {
        return ((C33981d9) c33971d8.A06.get()).A05();
    }

    public synchronized void A08(Object obj, String str) {
        C55402dl c55402dl;
        if (A07(this) && (c55402dl = this.A01) != null) {
            WeakHashMap weakHashMap = new WeakHashMap();
            weakHashMap.put("type", str);
            C55402dl.A00(c55402dl, obj, weakHashMap);
        }
        A07(this);
    }

    @Override // p000X.C4GK
    public void Bo3(Intent intent, Fragment fragment, int i, int i2) {
    }

    @Override // p000X.C4GK
    public void BoR(Bundle bundle, Fragment fragment) {
    }

    @Override // p000X.C4GK
    public void BoT(Context context, Fragment fragment) {
    }

    @Override // p000X.C4GK
    public void BoU(Fragment fragment) {
    }

    @Override // p000X.C4GK
    public void Boc(Bundle bundle, Fragment fragment) {
    }

    @Override // p000X.C4GK
    public void Bod(Fragment fragment, boolean z) {
    }

    @Override // p000X.C4GK
    public void Bom(Bundle bundle, View view, Fragment fragment) {
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void Bon(Fragment fragment) {
    }

    @Override // p000X.C4GK
    public void Bpi(Fragment fragment, Fragment fragment2) {
        if (((C33981d9) this.A06.get()).A01()) {
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A06(fragment2, this);
    }

    @Override // p000X.C4GK
    public void BrK(Fragment fragment) {
    }

    @Override // p000X.C4GK
    public void BrS(Fragment fragment) {
    }

    @Override // p000X.C4GK
    public void BrU(Bundle bundle) {
    }

    @Override // p000X.C4GK
    public void BxA(Configuration configuration, Fragment fragment) {
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void C05(Fragment fragment) {
        if (((C33981d9) this.A06.get()).A01()) {
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A04(fragment, this);
    }

    @Override // p000X.C4HX
    public void CBW(Collection collection) {
        C55422dn c55422dn;
        if (collection.isEmpty()) {
            return;
        }
        C1BN.A0B();
        Iterator it = this.A03.iterator();
        if (it.hasNext()) {
            it.next();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                Object obj = ((Reference) it2.next()).get();
                if (obj != null) {
                    obj.toString();
                }
            }
            throw AnonymousClass001.A0R("handleLeak");
        }
        C0M4 c0m4 = this.A06;
        if (((C33981d9) c0m4.get()).A03()) {
            C3LN c3ln = (C3LN) this.A08.get();
            if (!c3ln.A03.get()) {
                c3ln.mReferenceHolder.addAll(collection);
                c3ln.mLeakTypeMap.clear();
                Iterator it3 = collection.iterator();
                while (it3.hasNext()) {
                    Reference reference = (Reference) it3.next();
                    Object obj2 = reference.get();
                    if (obj2 != null && (reference instanceof KeyedWeakReference)) {
                        c3ln.mLeakTypeMap.put(AnonymousClass001.A0Y(obj2), Collections.unmodifiableMap(((KeyedWeakReference) reference).mMetadata).get("type"));
                    }
                }
                c3ln.A00 = true;
            }
        }
        ((C3LN) this.A08.get()).A00();
        C3J5 c3j5 = this.A00;
        if (c3j5 != null) {
            c0m4.get();
            if (C33981d9.A00()) {
                c3j5.A00(collection);
            }
        }
        if (((C33981d9) c0m4.get()).A06() && (c55422dn = this.A05) != null) {
            c55422dn.CBV(collection);
        }
        if (!((C33981d9) c0m4.get()).A02() || A00() == null) {
            return;
        }
        A00().CBV(collection);
    }

    @Override // p000X.C4HX
    public void CHf() {
        C3J5 c3j5 = this.A00;
        if (c3j5 != null) {
            this.A06.get();
            if (C33981d9.A00()) {
                c3j5.A00(Collections.emptyList());
            }
        }
    }

    @Override // p000X.C4GK
    public void CJL(Fragment fragment) {
    }

    @Override // p000X.C4GK
    public void CQa(Fragment fragment) {
        if (((C33981d9) this.A06.get()).A01()) {
            return;
        }
        A05(fragment, this);
    }

    @Override // p000X.C4GK
    public void CRM(Bundle bundle, Fragment fragment) {
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void CU0(Fragment fragment, boolean z, boolean z2) {
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [X.0kr] */
    public C33971d8() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ?? arrayList;
        Context contextA00;
        String str;
        this(0);
        this.A08 = new C271818c(131418);
        C271818c c271818c = new C271818c(16654);
        this.A06 = c271818c;
        this.A07 = new C271818c(68650);
        C271818c c271818c2 = new C271818c(16494);
        C18960nH.A0C(C33971d8.class, "MemoryLeakListener Enabled=%s", Boolean.valueOf(A07(this)));
        if (A07(this)) {
            if (((C33981d9) c271818c.get()).A03()) {
                ((FBMemoryManager) AbstractC272018e.A05(32838)).A01();
            }
            C55402dl c55402dl = new C55402dl(this, (ScheduledExecutorService) C272118f.A01(16427));
            this.A01 = c55402dl;
            c271818c.get();
            c55402dl.A04 = C33981d9.A00();
            C21660s1 c21660s1 = C19510oB.A04;
            if (c21660s1 != null) {
                str = c21660s1.A05;
                if (str == null) {
                    str = XplatRemoteAsset.UNKNOWN;
                }
            } else {
                str = null;
            }
            this.A05 = new C55422dn(str);
            c271818c.get();
            if (C33981d9.A00()) {
                this.A00 = new C3J5(c271818c2);
            }
            C33981d9 c33981d9 = (C33981d9) c271818c.get();
            if (c33981d9.A01 == null) {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                c33981d9.A0C.get();
                c33981d9.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875474423691L));
            }
            if (C33981d9.A00() || c33981d9.A01.booleanValue()) {
                AbstractC058102y.A00.add(new InterfaceC09750Ml() { // from class: X.2h5
                    public C57112h5() {
                    }

                    @Override // p000X.InterfaceC09750Ml
                    public void ByV(Service service) {
                    }

                    @Override // p000X.InterfaceC09750Ml
                    public void C04(Service service) {
                        C55402dl c55402dl2;
                        int iIntValue;
                        C33971d8 c33971d8 = this.A00;
                        C33981d9 c33981d92 = (C33981d9) c33971d8.A06.get();
                        if (c33981d92.A04 == null) {
                            c33981d92.A0C.get();
                            InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                            FbUserSession fbUserSession2 = C19p.A07;
                            C1BN.A06(interfaceC90234Iy2);
                            c33981d92.A04 = Integer.valueOf((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350451194607L));
                        }
                        boolean z = true;
                        if (!C33981d9.A00() && ((iIntValue = c33981d92.A04.intValue()) < 1 || new Random().nextInt(iIntValue) != 0)) {
                            z = false;
                        }
                        if (z && C33971d8.A07(c33971d8) && (c55402dl2 = c33971d8.A01) != null) {
                            C55402dl.A00(c55402dl2, service, new WeakHashMap(C5YT.A00(new Map.Entry[]{new AbstractMap.SimpleEntry("type", "service")})));
                        }
                        C33971d8.A07(c33971d8);
                    }

                    @Override // p000X.InterfaceC09750Ml
                    public void CVs(Service service) {
                    }

                    @Override // p000X.InterfaceC09750Ml
                    public void DCB(Service service) {
                    }

                    @Override // p000X.InterfaceC09750Ml
                    public void DCD(ComponentName componentName, Intent intent) {
                    }
                });
            }
        }
        if (((C33981d9) c271818c.get()).A04()) {
            this.A02 = new WeakHashMap();
        }
        C19510oB.A04(new C63252tb(this, 0), false);
        if (((C33981d9) c271818c.get()).A01()) {
            InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession2 = C19p.A07;
            final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy2);
            AbstractC12040Wu abstractC12040Wu = new AbstractC12040Wu() { // from class: X.3hW
                @Override // p000X.AbstractC12040Wu
                public void A08(Fragment fragment) {
                    C33971d8.A05(fragment, this);
                }

                @Override // p000X.AbstractC12040Wu
                public void A0C(Fragment fragment, C0X0 c0x0) {
                    C33971d8.A04(fragment, this);
                }
            };
            Field declaredField = null;
            ActivityThread activityThreadA00 = AbstractC17070ja.A00();
            if (activityThreadA00 == null) {
                arrayList = C17700kr.A00;
            } else {
                try {
                    Field declaredField2 = ActivityThread.class.getDeclaredField("mActivities");
                    declaredField2.setAccessible(true);
                    Object obj = declaredField2.get(activityThreadA00);
                    String str2 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>";
                    if (obj != null) {
                        Map map = (Map) obj;
                        if (map.isEmpty()) {
                            arrayList = C17700kr.A00;
                        } else {
                            arrayList = new ArrayList();
                            boolean z = false;
                            for (Object obj2 : map.values()) {
                                if (!z) {
                                    z = true;
                                    C24750yX.A0G(obj2, 1);
                                    Class<?> cls = obj2.getClass();
                                    Field declaredField3 = cls.getDeclaredField("paused");
                                    C24750yX.A0C(declaredField3);
                                    declaredField3.setAccessible(true);
                                    declaredField = cls.getDeclaredField("activity");
                                    declaredField.setAccessible(true);
                                }
                                obj = declaredField.get(obj2);
                                str2 = "null cannot be cast to non-null type android.app.Activity";
                                if (obj != null) {
                                    Activity activity = (Activity) obj;
                                    if (activity != null) {
                                        arrayList.add(activity);
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0K(obj, str2);
                    throw C0RU.createAndThrow();
                } catch (Error | Exception unused) {
                    arrayList = C17700kr.A00;
                }
            }
            for (?? r2 : arrayList) {
                if (r2 instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) r2;
                    for (Fragment fragment : fragmentActivity.BH4().A0U.A0B()) {
                        Lifecycle.State currentState = fragment.getLifecycle().getCurrentState();
                        if (currentState == Lifecycle.State.RESUMED) {
                            A05(fragment, this);
                        } else if (currentState == Lifecycle.State.DESTROYED) {
                            A04(fragment, this);
                        }
                    }
                    fragmentActivity.BH4().A1I(abstractC12040Wu, true);
                }
                if ((r2 instanceof LifecycleOwner) && ((LifecycleOwner) r2).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                    A03(r2, this);
                }
                if (r2.isDestroyed()) {
                    A02(r2, fbUserSessionA06, this);
                }
            }
            if (FbInjector.A02 == null) {
                contextA00 = FbInjector.A00();
            } else {
                contextA00 = FbInjector.A02;
            }
            ((Application) contextA00).registerActivityLifecycleCallbacks(new MemoryLeakListener$4(abstractC12040Wu, fbUserSessionA06, this));
        }
    }
}
