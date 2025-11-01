package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.omnistore.Cursor;
import com.facebook.omnistore.IndexQuery;
import com.facebook.omnistore.OmnistoreIOException;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.GIn */
/* loaded from: classes7.dex */
public final class C34331GIn {
    public static final String A04;
    public C273418w A00;
    public C34675GdT A01;
    public C64N A02;
    public boolean A03;

    static {
        String name = C34331GIn.class.getName();
        C24750yX.A0C(name);
        A04 = name;
    }

    /* JADX WARN: Code restructure failed: missing block: B:210:0x00b1, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x00c3, code lost:
    
        r11 = r2.A05;
        r9 = (p000X.GPc) r11.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x00d1, code lost:
    
        if (p000X.GPc.A01(r9) == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x00d3, code lost:
    
        p000X.C273418w.A0C(r9.A01).markerPoint(5505217, "omni_db_load_start");
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x00dc, code lost:
    
        r10 = r2.A09;
        r12 = r2.A0E;
        r9 = p000X.C0RG.A00;
        p000X.C24750yX.A0G(r12, 0);
        r0 = p000X.ECG.A0j(r9, 1);
        r15 = r12.iterator();
     */
    /* JADX WARN: Removed duplicated region for block: B:283:0x028a A[Catch: all -> 0x029e, TryCatch #8 {all -> 0x029e, blocks: (B:176:0x0002, B:178:0x001d, B:180:0x0029, B:182:0x003d, B:183:0x0046, B:186:0x004a, B:187:0x004b, B:188:0x004d, B:280:0x027b, B:281:0x027c, B:283:0x028a, B:290:0x029d, B:289:0x029c, B:181:0x003a, B:185:0x0048), top: B:311:0x0002, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C34331GIn c34331GIn) {
        C0SN c0sn;
        Iterator it;
        C0M4 c0m4;
        G9Z g9z;
        Integer num;
        ImmutableList.Builder builderA0j;
        Iterator it2;
        C0NH c0nhA06;
        String str;
        Cursor cursorQueryWithIndexSorted;
        String str2 = A04;
        try {
            GPc gPc = (GPc) C273418w.A0D(c34331GIn.A00);
            C0M4 c0m42 = gPc.A01.A00;
            if (C18N.A0W(c0m42).isMarkerOn(5505217)) {
                String strA00 = AbstractC93724aA.A00(434);
                if (GPc.A01(gPc)) {
                    C18N.A0W(c0m42).markerAnnotate(5505217, "failure_reason", strA00);
                    C18N.A0W(c0m42).markerEnd(5505217, (short) 4);
                    GPc.A00(gPc);
                }
            } else {
                GPc.A00(gPc);
            }
            C18N.A0W(c0m42).markerStart(5505217);
            synchronized (gPc.A02) {
                try {
                    gPc.A00 = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            C34675GdT c34675GdT = c34331GIn.A01;
            synchronized (c34675GdT) {
                try {
                    c0sn = new C0SN(0);
                    it = c34675GdT.A0C.iterator();
                } catch (Throwable th2) {
                    throw th2;
                }
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String strA0h = AnonymousClass001.A0h(it);
                    C64N c64n = c34675GdT.A0A;
                    Message messageA03 = c64n.A03(strA0h);
                    if (messageA03 != null) {
                        Set set = c34675GdT.A0E;
                        ThreadKey threadKey = messageA03.A0V;
                        if (threadKey == null) {
                            throw AnonymousClass001.A0O();
                        }
                        set.add(C18O.A0g(threadKey));
                        long j = threadKey.A04;
                        if (Long.valueOf(j) == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C32746Faj c32746FajA05 = c64n.A05(j);
                        if (c32746FajA05 != null) {
                            c0sn.add(c32746FajA05.A03);
                        }
                    }
                    C24750yX.A0G(strA0h, 0);
                    H99 h99A01 = C64N.A01(c64n);
                    try {
                        Message messageA032 = c64n.A03(strA0h);
                        c64n.A06.remove(strA0h);
                        if (messageA032 != null) {
                            ThreadKey threadKey2 = messageA032.A0V;
                            if (threadKey2 == null) {
                                break;
                            } else {
                                c64n.A07(threadKey2.A04);
                            }
                        }
                        if (h99A01 != null) {
                            h99A01.close();
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            C0GM.A00(h99A01, th3);
                            throw th4;
                        }
                    }
                    throw th2;
                }
            }
            GPc gPc2 = (GPc) C273418w.A0D(c34331GIn.A00);
            if (GPc.A01(gPc2)) {
                return;
            }
            C273418w.A0C(gPc2.A01).markerEnd(5505217, (short) 2);
            GPc.A00(gPc2);
            return;
            while (it2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(it2);
                try {
                    C24750yX.A0G(strA0h2, 0);
                    IndexQuery indexQueryPredicate = IndexQuery.predicate("thread_key", 3, strA0h2);
                    C24750yX.A0C(indexQueryPredicate);
                    cursorQueryWithIndexSorted = indexQueryPredicate.queryWithIndexSorted(g9z.A01.A00(num), "timestamp_precise", 1, 1, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    C24750yX.A0C(cursorQueryWithIndexSorted);
                } catch (OmnistoreIOException e) {
                    e = e;
                    c0nhA06 = C273418w.A06(g9z.A00);
                    str = "IO error loading montage thread %s";
                    c0nhA06.softReport("MontageLoader", str, e);
                } catch (Exception e2) {
                    e = e2;
                    c0nhA06 = C273418w.A06(g9z.A00);
                    str = "loadFBMMontageThreadInfo";
                    c0nhA06.softReport("MontageLoader", str, e);
                }
                try {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    while (cursorQueryWithIndexSorted.step()) {
                        builder.add((Object) C32423FJq.A00(cursorQueryWithIndexSorted.getBlob()));
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    if (!immutableListA01.isEmpty()) {
                        builderA0j.add((Object) GFD.A00(immutableListA01));
                    }
                    cursorQueryWithIndexSorted.close();
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        C0GM.A00(cursorQueryWithIndexSorted, th5);
                        throw th6;
                    }
                }
            }
            ImmutableList immutableListA012 = C1C4.A01(builderA0j);
            GPc gPc3 = (GPc) c0m4.get();
            if (GPc.A01(gPc3)) {
                C273418w.A0C(gPc3.A01).markerPoint(5505217, "omni_db_load_end");
            }
            C4GG c4ggA0e = C18N.A0e(immutableListA012);
            while (c4ggA0e.hasNext()) {
                C32982Fgf c32982Fgf = (C32982Fgf) c4ggA0e.next();
                C24750yX.A0F(c32982Fgf);
                C34675GdT.A00(c34675GdT, c32982Fgf);
            }
            if (!c34675GdT.A0E.isEmpty()) {
                ((C476427v) C273418w.A0D(c34675GdT.A07)).A03(new C56Q());
            }
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) c34675GdT.A00;
            if (!fbUserSessionImpl.A04) {
                String str3 = fbUserSessionImpl.A00;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C4GG c4ggA0e2 = C18N.A0e(immutableListA012);
                while (c4ggA0e2.hasNext()) {
                    C32982Fgf c32982Fgf2 = (C32982Fgf) c4ggA0e2.next();
                    C24750yX.A0F(c32982Fgf2);
                    ThreadKey threadKeyA0A = AbstractC76803hP.A0A(GFD.A01(c32982Fgf2), str3);
                    if (ECF.A0p(threadKeyA0A, c34675GdT.A01.get()) != null) {
                        hashSetA0x.add(threadKeyA0A);
                    }
                }
                Iterator it3 = c0sn.iterator();
                while (it3.hasNext()) {
                    String str4 = ((UserKey) it3.next()).f3830id;
                    C24750yX.A0C(str4);
                    ThreadKey threadKeyA0A2 = AbstractC76803hP.A0A(str4, str3);
                    if (ECF.A0p(threadKeyA0A2, c34675GdT.A01.get()) != null) {
                        hashSetA0x.add(threadKeyA0A2);
                    }
                }
                if (!hashSetA0x.isEmpty()) {
                    c34675GdT.A08.A0M(null, AnonymousClass001.A0Y(c34675GdT), AnonymousClass001.A0v(hashSetA0x));
                }
            }
            Iterator it4 = c34675GdT.A0D.iterator();
            while (it4.hasNext()) {
                ((C34636Gcm) c34675GdT.A06.get()).A00((C32423FJq) it4.next());
            }
            Iterator it5 = c34675GdT.A0C.iterator();
            while (it5.hasNext()) {
                ((C34161G9y) C273418w.A0D(((C34636Gcm) c34675GdT.A06.get()).A05)).A00(AnonymousClass001.A0h(it5));
            }
            c34675GdT.A0E = new C0SN(0);
            c34675GdT.A0C = new C0SN(0);
            c34675GdT.A0D = new C0SN(0);
            GPc gPc22 = (GPc) C273418w.A0D(c34331GIn.A00);
            if (GPc.A01(gPc22)) {
            }
        } catch (Throwable th7) {
            GPc gPc4 = (GPc) C273418w.A0D(c34331GIn.A00);
            String message = th7.getMessage();
            if (GPc.A01(gPc4)) {
                if (message != null) {
                    C273418w.A0C(gPc4.A01).markerAnnotate(5505217, "failure_reason", message);
                }
                C273418w.A0C(gPc4.A01).markerEnd(5505217, (short) 3);
                GPc.A00(gPc4);
            }
            C18960nH.A0J(str2, "Exception while pending montage updates", th7);
        }
    }
}
