package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.4uf */
/* loaded from: classes4.dex */
public final class C4uf implements C4H3 {
    public final C104334ui A01;
    public final C104434us A02;
    public final ImmutableSet A03;
    public final Map A06;
    public final Map A07;
    public final FbUserSession A08;
    public final C104324uh A09;
    public final Map A0A;
    public final Class A04 = getClass();
    public final ClassLoader A05 = AbstractC104314ug.class.getClassLoader();
    public final C0M4 A00 = new C271818c(65727);

    /* JADX WARN: Code restructure failed: missing block: B:90:0x017c, code lost:
    
        if (r12 == 0) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4uf(FbUserSession fbUserSession) {
        Uri uri;
        C79S c79sA00;
        C104324uh c104324uh = new C104324uh(this);
        this.A09 = c104324uh;
        this.A08 = fbUserSession;
        C104334ui c104334ui = (C104334ui) C272118f.A01(49197);
        this.A01 = c104334ui;
        Number number = (Number) AbstractC272018e.A07(FbInjector.A00(), 66190);
        Object objA01 = C272118f.A01(49200);
        C272118f.A01(131140);
        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65621);
        int i = 0;
        ((C29561Jx) C272118f.A01(67657)).A02.add(this);
        C1F6 c1f6 = new C1F6();
        int iIntValue = number.intValue();
        if (iIntValue == 4) {
            uri = AbstractC104354uk.A09;
            c79sA00 = c104334ui.A00(uri, i);
            if (c79sA00 != null) {
                c1f6.A08(c79sA00);
            }
        } else if (iIntValue == 1) {
            C79S c79sA002 = c104334ui.A00(AbstractC104354uk.A03, 499);
            if (c79sA002 != null) {
                c1f6.A08(c79sA002);
            }
            C79S c79sA003 = c104334ui.A00(AbstractC104354uk.A09, 0);
            if (c79sA003 != null) {
                c1f6.A08(c79sA003);
            }
            C79S c79sA004 = c104334ui.A00(AbstractC104354uk.A07, 0);
            if (c79sA004 != null) {
                c1f6.A08(c79sA004);
            }
            uri = AbstractC104354uk.A04;
            c79sA00 = c104334ui.A00(uri, i);
            if (c79sA00 != null) {
            }
        } else {
            i = 2;
            if (iIntValue == 2) {
                C79S c79sA005 = c104334ui.A00(AbstractC104354uk.A09, 1);
                if (c79sA005 != null) {
                    c1f6.A08(c79sA005);
                }
                c79sA00 = c104334ui.A00(AbstractC104354uk.A07, 1);
            } else {
                if (iIntValue == 3) {
                    C79S c79sA006 = c104334ui.A00(AbstractC104354uk.A07, 1);
                    if (c79sA006 != null) {
                        c1f6.A08(c79sA006);
                    }
                } else {
                    i = 5;
                    if (iIntValue == 5) {
                        c79sA00 = c104334ui.A00(AbstractC104354uk.A09, 3);
                    } else if (iIntValue == 6) {
                        c79sA00 = c104334ui.A00(AbstractC104354uk.A09, 4);
                    }
                }
                uri = AbstractC104354uk.A09;
                c79sA00 = c104334ui.A00(uri, i);
            }
            if (c79sA00 != null) {
            }
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        this.A03 = immutableSetBuild;
        this.A07 = new HashMap();
        this.A06 = new HashMap();
        this.A0A = new HashMap();
        String strA0Z = AbstractC10760Rg.A0Z("com.facebook.messaging.ipc.peers", "PROD");
        C44825L7h c44825L7h = new C44825L7h(objA01, 11);
        L8E l8e = new L8E(fbUserSession, objA01, 3);
        C1BZ c1bz = (C1BZ) C272118f.A01(66298);
        C271818c c271818c = new C271818c(65727);
        new C271818c(132368);
        C104434us c104434us = new C104434us(c49y, c1bz, c271818c, new C271818c(16400), new C271818c(16661), strA0Z, c44825L7h, l8e);
        this.A02 = c104434us;
        c104434us.A0C.put(c104324uh, true);
        ConcurrentMap concurrentMap = c104434us.A0A;
        if (concurrentMap.containsKey(1000000000)) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("The listener for message type ", " has already registered", 1000000000));
        }
        concurrentMap.put(1000000000, c104324uh);
        if (concurrentMap.containsKey(1000000001)) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("The listener for message type ", " has already registered", 1000000001));
        }
        concurrentMap.put(1000000001, c104324uh);
        A01(this, c104434us.A07, immutableSetBuild);
        c104434us.init();
    }

    public static void A00(Uri uri, C4uf c4uf, boolean z) {
        ArrayList arrayList = new ArrayList();
        synchronized (c4uf) {
            for (Map.Entry entry : c4uf.A0A.entrySet()) {
                if (A02(uri, (Uri) entry.getKey())) {
                    arrayList.addAll(((WeakHashMap) entry.getValue()).keySet());
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC162667j8) it.next()).Btw(z, uri);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.4uf) */
    public static synchronized void A01(C4uf c4uf, C104454uu c104454uu, Set set) {
        synchronized (c4uf) {
            c4uf.A07.put(c104454uu, set);
            Iterator it = set.iterator();
            while (it.hasNext()) {
                C79S c79s = (C79S) it.next();
                Map map = c4uf.A06;
                Uri uri = c79s.A01;
                Collection treeSet = (SortedSet) map.get(uri);
                if (treeSet == null) {
                    treeSet = new TreeSet(C79S.A02);
                }
                treeSet.add(c79s);
                map.put(uri, treeSet);
            }
        }
    }

    public static boolean A02(Uri uri, Uri uri2) {
        String authority = uri.getAuthority();
        if (authority == null) {
            Preconditions.checkNotNull(authority);
            throw C0RU.createAndThrow();
        }
        if (!authority.equals(uri2.getAuthority())) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        List<String> pathSegments2 = uri2.getPathSegments();
        if (pathSegments.size() < pathSegments2.size()) {
            return false;
        }
        for (int i = 0; i < pathSegments2.size(); i++) {
            if (!pathSegments.get(i).equals(pathSegments2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[LOOP:1: B:79:0x0032->B:139:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Object A03(Uri uri) {
        Object obj;
        boolean zEquals;
        for (Map.Entry entry : this.A06.entrySet()) {
            if (A02(uri, (Uri) entry.getKey())) {
                C126685xo c126685xo = new C126685xo();
                Iterator it = ((SortedSet) entry.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = c126685xo.A00;
                        break;
                    }
                    C79S c79s = (C79S) it.next();
                    if (c79s instanceof C104364ul) {
                        C104364ul c104364ul = (C104364ul) c79s;
                        C104374um c104374um = c104364ul.A01;
                        if (c104374um.A00.equals(uri) || C104374um.A00(uri, c104374um).isPresent()) {
                            Optional optionalA00 = C104374um.A00(uri, c104374um);
                            if (optionalA00.isPresent()) {
                                Boolean boolValueOf = Boolean.valueOf(c104374um.A02.contains(optionalA00.get()));
                                c126685xo.A00 = boolValueOf;
                                zEquals = Boolean.TRUE.equals(boolValueOf);
                                if (zEquals) {
                                    c126685xo.A01 = true;
                                }
                            }
                        } else if (AbstractC104354uk.A00.equals(uri)) {
                            zEquals = c104364ul.A00;
                            c126685xo.A00 = Boolean.valueOf(zEquals);
                            if (zEquals) {
                            }
                        }
                        if (!c126685xo.A01) {
                            obj = c126685xo.A00;
                            break;
                        }
                    } else {
                        if (c79s instanceof C104404up) {
                            C104404up c104404up = (C104404up) c79s;
                            if (AbstractC104354uk.A08.equals(uri)) {
                                zEquals = c104404up.A00;
                                c126685xo.A00 = Boolean.valueOf(zEquals);
                                if (zEquals) {
                                }
                            }
                        } else if (c79s instanceof C104414uq) {
                            C104414uq c104414uq = (C104414uq) c79s;
                            try {
                                AnonymousClass536 anonymousClass536A02 = c104414uq.A00.A02(uri.toString());
                                if (anonymousClass536A02 != null && 1 == AnonymousClass001.A01(anonymousClass536A02.A01)) {
                                    Collection collection = (Collection) c104414uq.A01.get(anonymousClass536A02.A00.getString("thread_id"));
                                    if (collection != null) {
                                        Object objA0x = c126685xo.A00;
                                        if (objA0x == null) {
                                            objA0x = AnonymousClass001.A0x();
                                            c126685xo.A00 = objA0x;
                                        }
                                        ((Set) objA0x).addAll(collection);
                                    }
                                }
                            } catch (FQD unused) {
                            }
                        } else {
                            C104424ur c104424ur = (C104424ur) c79s;
                            if (AbstractC104354uk.A05.equals(uri)) {
                                c126685xo.A00 = Boolean.valueOf(c104424ur.A00);
                                c126685xo.A01 = true;
                            }
                        }
                        if (!c126685xo.A01) {
                        }
                    }
                }
                return obj;
            }
        }
        return null;
    }

    public synchronized void A04(Uri uri, InterfaceC162667j8 interfaceC162667j8) {
        Map map = this.A0A;
        WeakHashMap weakHashMap = (WeakHashMap) map.get(uri);
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
        }
        weakHashMap.put(interfaceC162667j8, true);
        map.put(uri, weakHashMap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0133, code lost:
    
        if (r1 != r0) goto L160;
     */
    /* JADX WARN: Removed duplicated region for block: B:163:0x014a A[Catch: all -> 0x014f, PHI: r4
      0x014a: PHI (r4v10 boolean) = (r4v6 boolean), (r4v7 boolean), (r4v11 boolean) binds: [B:152:0x0115, B:162:0x0148, B:160:0x0135] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:104:0x002d, B:106:0x0031, B:108:0x003d, B:110:0x0045, B:163:0x014a, B:164:0x014d, B:111:0x004a, B:113:0x0056, B:117:0x0063, B:119:0x0067, B:121:0x007b, B:122:0x0082, B:123:0x0088, B:125:0x008c, B:126:0x0099, B:130:0x00ac, B:132:0x00b0, B:134:0x00bb, B:135:0x00bf, B:137:0x00c9, B:139:0x00d3, B:141:0x00db, B:142:0x00e6, B:144:0x00ec, B:145:0x00f2, B:147:0x00fc, B:149:0x010a, B:150:0x010f, B:154:0x0119, B:156:0x011d, B:158:0x0129, B:161:0x0137), top: B:179:0x002d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Uri uri, Object obj) {
        boolean zA1U;
        AnonymousClass536 anonymousClass536A02;
        ImmutableSet immutableSet = this.A03;
        if (immutableSet.isEmpty()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Current process ");
            sbA0k.append(this.A02.A07.A02);
            throw AnonymousClass001.A0Q(" is not a stateful peer.", sbA0k);
        }
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            C79S c79s = (C79S) it.next();
            if (A02(uri, c79s.A01)) {
                Message messageObtain = Message.obtain((Handler) null, 1000000001);
                Bundle data = messageObtain.getData();
                synchronized (this) {
                    if (c79s instanceof C104414uq) {
                        C104414uq c104414uq = (C104414uq) c79s;
                        if (AbstractC104354uk.A06.equals(uri)) {
                            Map map = c104414uq.A01;
                            if (!map.isEmpty()) {
                                map.clear();
                                zA1U = true;
                                c79s.A02(data);
                            }
                            zA1U = false;
                        } else {
                            try {
                                anonymousClass536A02 = c104414uq.A00.A02(uri.toString());
                            } catch (FQD unused) {
                            }
                            if (anonymousClass536A02 != null) {
                                int iA01 = AnonymousClass001.A01(anonymousClass536A02.A01);
                                if (iA01 == 0) {
                                    if (c104414uq.A01.remove(anonymousClass536A02.A00.getString("thread_id")) != null) {
                                        zA1U = true;
                                        c79s.A02(data);
                                    }
                                } else if (iA01 == 1) {
                                    if (obj instanceof String) {
                                        String string = anonymousClass536A02.A00.getString("thread_id");
                                        String strValueOf = String.valueOf(obj);
                                        Map map2 = c104414uq.A01;
                                        Set setA0x = (Set) map2.get(string);
                                        if (setA0x == null) {
                                            setA0x = AnonymousClass001.A0x();
                                            map2.put(string, setA0x);
                                        }
                                        zA1U = setA0x.add(strValueOf);
                                        if (zA1U) {
                                            c79s.A02(data);
                                        }
                                    } else {
                                        if (obj instanceof Set) {
                                            c104414uq.A01.put(anonymousClass536A02.A00.getString("thread_id"), obj);
                                            zA1U = true;
                                            c79s.A02(data);
                                        }
                                        zA1U = false;
                                    }
                                }
                            }
                            zA1U = false;
                        }
                    } else if (c79s instanceof C104364ul) {
                        C104364ul c104364ul = (C104364ul) c79s;
                        if (AbstractC104354uk.A02.equals(uri)) {
                            c104364ul.A00();
                        } else {
                            C104374um c104374um = c104364ul.A01;
                            Uri uri2 = c104374um.A00;
                            if (uri2.equals(uri) || C104374um.A00(uri, c104374um).isPresent()) {
                                if (uri2.equals(uri)) {
                                    c104374um.A02.clear();
                                } else {
                                    Optional optionalA00 = C104374um.A00(uri, c104374um);
                                    if (optionalA00.isPresent()) {
                                        boolean zEquals = Boolean.TRUE.equals(obj);
                                        Set set = c104374um.A02;
                                        Object obj2 = optionalA00.get();
                                        zA1U = zEquals ? set.add(obj2) : set.remove(obj2);
                                        if (zA1U) {
                                        }
                                    }
                                }
                            } else if (AbstractC104354uk.A00.equals(uri)) {
                                boolean z = c104364ul.A00;
                                boolean zEquals2 = Boolean.TRUE.equals(obj);
                                c104364ul.A00 = zEquals2;
                                zA1U = true;
                                if (z == zEquals2) {
                                }
                            }
                            zA1U = false;
                        }
                        zA1U = true;
                        c79s.A02(data);
                    } else if (c79s instanceof C104404up) {
                        C104404up c104404up = (C104404up) c79s;
                        zA1U = false;
                        if (AbstractC104354uk.A08.equals(uri)) {
                            boolean z2 = c104404up.A00;
                            boolean zEquals3 = Boolean.TRUE.equals(obj);
                            c104404up.A00 = zEquals3;
                        }
                    } else {
                        C104424ur c104424ur = (C104424ur) c79s;
                        boolean zEquals4 = Boolean.TRUE.equals(obj);
                        zA1U = AbstractC93754aD.A1U(c104424ur.A00 ? 1 : 0, zEquals4 ? 1 : 0);
                        c104424ur.A00 = zEquals4;
                        if (zA1U) {
                        }
                    }
                }
                if (zA1U) {
                    data.putParcelable("__STATE_URI__", uri);
                    C104434us c104434us = this.A02;
                    if (!c104434us.A0B.isEmpty()) {
                        messageObtain.arg1 = c104434us.A07.A01;
                        c104434us.A01.post(new RunnableC123585rl(messageObtain, c104434us));
                    }
                    A00(uri, this, true);
                    return;
                }
                return;
            }
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        C104434us c104434us;
        C104454uu c104454uu;
        synchronized (this) {
            this.A07.clear();
            this.A06.clear();
            ImmutableSet immutableSet = this.A03;
            C4GG it = immutableSet.iterator();
            while (it.hasNext()) {
                ((C79S) it.next()).A00();
            }
            c104434us = this.A02;
            c104454uu = c104434us.A07;
            A01(this, c104454uu, immutableSet);
        }
        if (C1CO.A06().Ac4(18311842174622725L)) {
            C104324uh c104324uh = this.A09;
            Preconditions.checkNotNull(c104324uh);
            c104434us.A0C.remove(c104324uh);
            ConcurrentMap concurrentMap = c104434us.A0A;
            concurrentMap.remove(1000000000);
            concurrentMap.remove(1000000001);
        }
        if (c104434us.A0E) {
            Message messageObtain = Message.obtain((Handler) null, 1);
            ConcurrentMap concurrentMap2 = c104434us.A0B;
            if (!concurrentMap2.isEmpty()) {
                messageObtain.arg1 = c104454uu.A01;
                c104434us.A01.post(new RunnableC123585rl(messageObtain, c104434us));
            }
            concurrentMap2.clear();
            c104434us.A01.post(new RunnableC104474uw(c104434us));
        }
    }
}
