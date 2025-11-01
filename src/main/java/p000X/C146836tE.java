package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.6tE */
/* loaded from: classes4.dex */
public final class C146836tE {
    public ThreadKey A00;
    public C137236bs A01;
    public InterfaceC164487mG A02;
    public C143526nJ A03;
    public boolean A04;

    public final InterfaceC146816tC A00(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        final C146846tF c146846tF = new C146846tF(this);
        C24750yX.A0G(fbUserSessionA06, 0);
        C02M.A05("ComposerController.init", 1622836725);
        try {
            C02M.A05("ComposerController.initPlugins", -874161583);
            try {
                Capabilities capabilities = c146846tF.A0I;
                Iterator it = c146846tF.A0B.iterator();
                while (it.hasNext()) {
                    ((InterfaceC164527mK) it.next()).BU1(capabilities, c146846tF.A06, c146846tF.A07, c146846tF.A0F);
                }
                C02M.A00(1748593285);
                c146846tF.A08.A02 = c146846tF;
                C137236bs c137236bs = c146846tF.A07;
                EBH ebh = c146846tF.A09;
                C24750yX.A0G(ebh, 1);
                Map map = c137236bs.A01;
                map.put(EBH.class, ebh);
                map.put(C1512671y.class, new C1512671y());
                map.put(C1512771z.class, new C1512771z(fbUserSessionA06, context));
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (((Boolean) c146846tF.A0D.getValue()).booleanValue()) {
                    Runnable runnable = new Runnable() { // from class: X.720
                        public static final String __redex_internal_original_name = "ComposerController$init$task$1";

                        /* JADX WARN: Removed duplicated region for block: B:33:0x00cc A[Catch: all -> 0x0225, TryCatch #0 {all -> 0x0225, blocks: (B:4:0x0022, B:6:0x002f, B:8:0x003b, B:10:0x0042, B:12:0x0056, B:13:0x0059, B:14:0x0062, B:16:0x0068, B:17:0x0074, B:18:0x007c, B:20:0x0082, B:22:0x008e, B:23:0x009d, B:25:0x00a3, B:27:0x00ad, B:29:0x00b9, B:86:0x0224, B:28:0x00b1, B:30:0x00c1, B:33:0x00cc, B:34:0x00d5, B:36:0x00db, B:37:0x00e9, B:39:0x00ef, B:41:0x00fd, B:42:0x0102, B:43:0x0109, B:66:0x019b, B:68:0x01a3, B:69:0x01b0, B:71:0x01b8, B:72:0x01d5, B:74:0x01db, B:75:0x01e7, B:76:0x01ef, B:77:0x01fc, B:79:0x0202, B:80:0x020e, B:85:0x021e, B:44:0x0111, B:45:0x011e, B:47:0x0124, B:48:0x012e, B:50:0x0134, B:52:0x0140, B:54:0x0146, B:55:0x014f, B:56:0x0153, B:58:0x0159, B:61:0x0173, B:63:0x017d, B:64:0x0184, B:65:0x0185), top: B:90:0x0022, inners: #1 }] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            LinkedHashMap linkedHashMap;
                            int i;
                            C146846tF c146846tF2 = c146846tF;
                            C72D c72dA00 = C146846tF.A00(c146846tF2);
                            List<InterfaceC164527mK> list = c146846tF2.A0B;
                            boolean zBooleanValue = ((Boolean) c146846tF2.A0C.getValue()).booleanValue();
                            C24750yX.A0G(list, 0);
                            C02M.A05("EventPluginMapCreator.buildEventMap", 1889463268);
                            if (zBooleanValue) {
                                try {
                                    linkedHashMap = new LinkedHashMap();
                                    Map map2 = c72dA00.A01;
                                    if (!map2.isEmpty() && c72dA00.A00.size() == list.size()) {
                                        int size = list.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                for (Object obj : list) {
                                                    linkedHashMap2.put(obj.getClass(), obj);
                                                }
                                                for (Object obj2 : map2.keySet()) {
                                                    Set set = (Set) map2.get(obj2);
                                                    if (set != null) {
                                                        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(set, 10));
                                                        Iterator it2 = set.iterator();
                                                        while (it2.hasNext()) {
                                                            Object obj3 = linkedHashMap2.get(it2.next());
                                                            if (obj3 == null) {
                                                                throw AnonymousClass001.A0P("Plugin not found in composerPlugins");
                                                            }
                                                            arrayList.add(obj3);
                                                        }
                                                        linkedHashMap.put(obj2, AbstractC12100Xa.A0w(arrayList));
                                                    }
                                                }
                                            } else if (!C24750yX.areEqual(c72dA00.A00.get(i2), list.get(i2).getClass())) {
                                                break;
                                            } else {
                                                i2++;
                                            }
                                        }
                                    }
                                    if (linkedHashMap.isEmpty()) {
                                        linkedHashMap = new LinkedHashMap();
                                        for (InterfaceC164527mK interfaceC164527mK : list) {
                                            for (Class cls : interfaceC164527mK.Aqu()) {
                                                Set linkedHashSet = (Set) linkedHashMap.get(cls);
                                                if (linkedHashSet == null) {
                                                    linkedHashSet = new LinkedHashSet();
                                                }
                                                linkedHashSet.add(interfaceC164527mK);
                                                linkedHashMap.put(cls, linkedHashSet);
                                            }
                                        }
                                        C02M.A05("EventPluginMapCreator.combineSubclassEvents", 1277908915);
                                        try {
                                            Set<Class<?>> setKeySet = linkedHashMap.keySet();
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Class<?> cls2 : setKeySet) {
                                                Iterator it3 = setKeySet.iterator();
                                                while (it3.hasNext()) {
                                                    Class cls3 = (Class) it3.next();
                                                    if (!C24750yX.areEqual(cls3, cls2) && cls3.isAssignableFrom(cls2)) {
                                                        arrayList2.add(new C03R(cls3, cls2));
                                                    }
                                                }
                                            }
                                            Iterator it4 = arrayList2.iterator();
                                            while (it4.hasNext()) {
                                                C03R c03r = (C03R) it4.next();
                                                Set set2 = (Set) linkedHashMap.get(c03r.first);
                                                Set set3 = (Set) linkedHashMap.get(c03r.second);
                                                if (set2 == null || set3 == null) {
                                                    break;
                                                }
                                                set3.addAll(set2);
                                                Object obj4 = c03r.second;
                                                if (obj4 == null) {
                                                    C24750yX.A0K(obj4, "null cannot be cast to non-null type java.lang.Class<out com.facebook.xapp.messaging.composer.event.ComposerEvent>");
                                                    throw C0RU.createAndThrow();
                                                }
                                                linkedHashMap.put((Class) obj4, new LinkedHashSet(AbstractC12100Xa.A0s(set3, new C187428rm(list, 15))));
                                            }
                                            C02M.A00(1057153511);
                                            if (zBooleanValue) {
                                                Map map3 = c72dA00.A01;
                                                map3.clear();
                                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                    Object key = entry.getKey();
                                                    Set set4 = (Set) entry.getValue();
                                                    ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(set4, 10));
                                                    Iterator it5 = set4.iterator();
                                                    while (it5.hasNext()) {
                                                        arrayList3.add(it5.next().getClass());
                                                    }
                                                    map3.put(key, AbstractC12100Xa.A0w(arrayList3));
                                                }
                                                ArrayList arrayList4 = new ArrayList(AnonymousClass177.A1Q(list, 10));
                                                Iterator it6 = list.iterator();
                                                while (it6.hasNext()) {
                                                    arrayList4.add(it6.next().getClass());
                                                }
                                                c72dA00.A00 = AbstractC12100Xa.A0m(arrayList4);
                                            }
                                            i = -1151983929;
                                        } catch (Throwable th) {
                                            C02M.A00(-751922442);
                                            throw th;
                                        }
                                    } else {
                                        i = 1238715351;
                                    }
                                } catch (Throwable th2) {
                                    C02M.A00(1971319988);
                                    throw th2;
                                }
                            }
                            C02M.A00(i);
                            c146846tF2.A00 = linkedHashMap;
                        }
                    };
                    if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36323758193005165L)) {
                        ((ExecutorService) c146846tF.A04.A00.get()).execute(runnable);
                    } else {
                        runnable.run();
                    }
                }
                C146846tF.A02(c146846tF.A0I, c146846tF.A06.BEV(), c146846tF, true);
                C02M.A00(-1921543044);
                return c146846tF;
            } catch (Throwable th) {
                C02M.A00(1940769125);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(492824462);
            throw th2;
        }
    }
}
