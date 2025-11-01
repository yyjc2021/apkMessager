package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OCN implements Runnable {
    public static final String __redex_internal_original_name = "PlaybackBufferPredictor$preparePlaybackSetting$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48185MvW A01;

    public OCN(FbUserSession fbUserSession, C48185MvW c48185MvW) {
        this.A01 = c48185MvW;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayListA0t;
        C48185MvW c48185MvW = this.A01;
        synchronized (c48185MvW) {
            if (c48185MvW.A00.isEmpty()) {
                C0M4 c0m4 = c48185MvW.A03.A00;
                if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36315799619774746L)) {
                    Mv7 mv7 = (Mv7) C273418w.A0D(c48185MvW.A04);
                    ArrayList arrayListA0v = AnonymousClass001.A0v(mv7.A01);
                    ArrayList arrayListA0v2 = AnonymousClass001.A0v(mv7.A02);
                    Collections.shuffle(arrayListA0v);
                    Collections.shuffle(arrayListA0v2);
                    arrayListA0t = AnonymousClass001.A0t();
                    int iMin = Math.min(arrayListA0v.size(), arrayListA0v2.size());
                    for (int i = 0; i < iMin; i++) {
                        int iA01 = AnonymousClass001.A01(arrayListA0v.get(i));
                        int iA012 = AnonymousClass001.A01(arrayListA0v2.get(i));
                        C48385N1x c48385N1x = new C48385N1x();
                        c48385N1x.A00 = iA01;
                        c48385N1x.A01 = iA012;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c48385N1x);
                    }
                } else {
                    boolean zA1X = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36315799619905819L);
                    Mv7 mv72 = (Mv7) C273418w.A0D(c48185MvW.A04);
                    arrayListA0t = AnonymousClass001.A0t();
                    if (zA1X) {
                        List list = mv72.A01;
                        int size = list.size();
                        List list2 = mv72.A02;
                        int iMin2 = Math.min(size, list2.size());
                        for (int i2 = 0; i2 < iMin2; i2++) {
                            int iA06 = AbstractC93754aD.A06(list, i2);
                            int iA062 = AbstractC93754aD.A06(list2, i2);
                            C48385N1x c48385N1x2 = new C48385N1x();
                            c48385N1x2.A00 = iA06;
                            c48385N1x2.A01 = iA062;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(c48385N1x2);
                        }
                    } else {
                        List list3 = mv72.A01;
                        int size2 = list3.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            List list4 = mv72.A02;
                            int size3 = list4.size();
                            for (int i4 = 0; i4 < size3; i4++) {
                                int iA063 = AbstractC93754aD.A06(list3, i3);
                                int iA064 = AbstractC93754aD.A06(list4, i4);
                                C48385N1x c48385N1x3 = new C48385N1x();
                                c48385N1x3.A00 = iA063;
                                c48385N1x3.A01 = iA064;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c48385N1x3);
                            }
                        }
                    }
                }
                c48185MvW.A00 = arrayListA0t;
            }
            Iterator it = c48185MvW.A00.iterator();
            if (it.hasNext()) {
                C48385N1x c48385N1x4 = (C48385N1x) it.next();
                Map map = c48185MvW.A05;
                if (map.containsKey(c48385N1x4)) {
                    map.get(c48385N1x4);
                }
                SystemClock.elapsedRealtime();
                C0M4 c0m42 = c48185MvW.A03.A00;
                AbstractC44810L6p.A1K((InterfaceC90164Io) c0m42.get(), 2342158808832289048L);
                C24750yX.A0C(C18N.A0v((InterfaceC90164Io) c0m42.get(), 36878749573776281L));
                AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 82026);
                throw AnonymousClass001.A0T("Using looper stub");
            }
            c48185MvW.A07 = C48385N1x.A02;
            C115785cW c115785cW = C115785cW.A02;
            synchronized (c115785cW) {
                try {
                    z = C115785cW.A01;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                c115785cW.A00(c48185MvW.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            }
            if (((String) AbstractC93754aD.A0l(66274)) != null) {
                AbstractC066106z.A00();
            }
            c48185MvW.A05.get(c48185MvW.A07);
        }
    }
}
