package p000X;

import android.os.Build;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.6HL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6HL {
    public static final Set A01;
    public static final C6HL A00 = new C6HL();
    public static final ConcurrentMap A02 = new ConcurrentHashMap();

    static {
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        C24750yX.A0C(setNewSetFromMap);
        A01 = setNewSetFromMap;
    }

    public static final void A00(View view) {
        C24750yX.A0G(view, 1);
        ConcurrentMap concurrentMap = A02;
        InterfaceC30082E7t interfaceC30082E7t = (InterfaceC30082E7t) concurrentMap.get(view);
        if (interfaceC30082E7t != null) {
            interfaceC30082E7t.destroy();
        }
        concurrentMap.remove(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(View view, boolean z) {
        C28173DOx c28173DOx;
        ConcurrentMap concurrentMap = A02;
        if (concurrentMap.get(view) != null) {
            if (concurrentMap.get(view) == null) {
                throw AnonymousClass001.A0O();
            }
            return;
        }
        int i = Build.VERSION.SDK_INT;
        C6HL c6hl = A00;
        if (i >= 30) {
            C55251Re1 c55251Re1 = new C55251Re1(c6hl, 0);
            C55251Re1 c55251Re12 = new C55251Re1(c6hl, 1);
            C55260ReC c55260ReC = new C55260ReC(c6hl, 0);
            C28172DOw c28172DOw = new C28172DOw();
            c28172DOw.A05 = c55251Re1;
            c28172DOw.A04 = c55251Re12;
            c28172DOw.A06 = c55260ReC;
            c28172DOw.A03 = AbstractC93734aB.A1C(view);
            C26954CmI c26954CmI = new C26954CmI(c28172DOw);
            c28172DOw.A02 = c26954CmI;
            C0VV.A01(view, new C23063AwT(c28172DOw));
            C0B9.A00(view, new C27946DFu(c28172DOw));
            if (z) {
                C22948AuL c22948AuL = (C22948AuL) C28231Dh.A01(AbstractC93734aB.A0B(view), 83198);
                c28172DOw.A01 = c22948AuL;
                if (c22948AuL != null) {
                    c22948AuL.A00.add(c26954CmI);
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c28173DOx = c28172DOw;
        } else {
            c28173DOx = new C28173DOx(view, new C55251Re1(c6hl, 2), new C55260ReC(c6hl, 1));
        }
        concurrentMap.put(view, c28173DOx);
    }

    @NeverInline
    public static final void A02(InterfaceC55863RrH interfaceC55863RrH) {
        C24750yX.A0G(interfaceC55863RrH, 0);
        A01.add(interfaceC55863RrH);
    }

    public static final void A03(InterfaceC55863RrH interfaceC55863RrH) {
        C24750yX.A0G(interfaceC55863RrH, 0);
        A01.remove(interfaceC55863RrH);
    }
}
