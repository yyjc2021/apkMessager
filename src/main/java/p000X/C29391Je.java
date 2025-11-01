package p000X;

import android.os.Looper;
import android.os.Message;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1Je */
/* loaded from: classes2.dex */
public final class C29391Je extends C4I6 implements C0LE {
    public final Map A00 = new HashMap();

    @Override // p000X.C0LE
    public void A3d(Message message, C09970Np c09970Np, String str) {
    }

    @Override // p000X.C0LE
    public C03V AdB(C03F c03f, String str, Method method, Object[] objArr) {
        return null;
    }

    @Override // p000X.C0LE
    public void C3t(Object obj, String str, Method method, Object[] objArr) {
        String name = method.getName();
        Map map = this.A00;
        C29751Kq c29751Kq = (C29751Kq) map.get(name);
        if (c29751Kq == null) {
            synchronized (C29391Je.class) {
                c29751Kq = (C29751Kq) map.get(name);
                if (c29751Kq == null) {
                    c29751Kq = new C29751Kq();
                    map.put(name, c29751Kq);
                }
            }
        }
        (Looper.getMainLooper().getThread() == Thread.currentThread() ? c29751Kq.A01 : c29751Kq.A00).incrementAndGet();
    }

    @Override // p000X.C0LE
    public boolean CEw(Message message, C09970Np c09970Np, String str) {
        return false;
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        return new AnonymousClass055(new int[]{3997703, 3997704, 3997705}, null);
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "system_service_binder_logger";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
        AbstractC057302p.A00.remove(this);
        synchronized (C29391Je.class) {
            this.A00.clear();
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        AbstractC057302p.A01(this);
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        ArrayList arrayListA0u;
        ArrayList arrayListA0u2;
        AbstractC057302p.A00.remove(this);
        synchronized (C29391Je.class) {
            Map map = this.A00;
            int size = map.size();
            arrayListA0u = AnonymousClass001.A0u(size);
            arrayListA0u2 = AnonymousClass001.A0u(size);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                C29751Kq c29751Kq = (C29751Kq) entryA13.getValue();
                int i = c29751Kq.A01.get();
                if (i > 0) {
                    arrayListA0u.add(AbstractC10760Rg.A0h(strA0j, ":", i));
                }
                int i2 = c29751Kq.A00.get();
                if (i2 > 0) {
                    arrayListA0u2.add(AbstractC10760Rg.A0h(strA0j, ":", i2));
                }
            }
            map.clear();
        }
        String[] strArr = new String[0];
        interfaceC09780Mr.A8X("IPC_execution_UI_thread", (String[]) arrayListA0u.toArray(strArr));
        interfaceC09780Mr.A8X("IPC_execution_Background_thread", (String[]) arrayListA0u2.toArray(strArr));
    }
}
