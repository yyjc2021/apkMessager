package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.51K */
/* loaded from: classes4.dex */
public final class C51K implements Callable {
    public final C0Js A00;
    public final InterfaceC93454Zf A01;
    public final C106014yb A02;
    public final C106024yc A03;
    public final boolean A04;

    public C51K(C0Js c0Js, InterfaceC93454Zf interfaceC93454Zf, C106014yb c106014yb, C106024yc c106024yc, boolean z) {
        this.A01 = interfaceC93454Zf;
        this.A03 = c106024yc;
        this.A00 = c0Js;
        this.A02 = c106014yb;
        this.A04 = z;
    }

    public FbUserSession A00() {
        return ((C19p) C272118f.A01(66011)).A02();
    }

    public boolean A01() {
        C106024yc c106024yc = this.A03;
        C106104yk c106104yk = new C106104yk();
        EnumC106114yl enumC106114yl = c106024yc.A01.A0J() ? EnumC106114yl.FOREGROUND : EnumC106114yl.BACKGROUND;
        Set set = c106104yk.A01;
        set.add(enumC106114yl);
        set.add(EnumC106114yl.FOREGROUND_OR_BACKGROUND);
        EnumC106214yv enumC106214yvA00 = C105944yT.A00(c106024yc.A04);
        if (enumC106214yvA00 != null) {
            set.add(EnumC106214yv.CONNECTED);
            set.add(enumC106214yvA00);
        }
        C4BJ c4bj = c106024yc.A00;
        if (c4bj.BYw() && !c4bj.BZ1()) {
            set.add(EnumC106204yu.A01);
        }
        if (!c106024yc.A02.A04(15)) {
            set.add(EnumC106124ym.A01);
        }
        C106024yc.A00(c106024yc, c106104yk);
        C106024yc.A02(c106024yc, c106104yk);
        C106024yc.A01(c106024yc, c106104yk);
        return set.containsAll(this.A01.BAc(A00()).A00.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x006c  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        boolean zCtB;
        boolean z = this.A04;
        if (z) {
            C106014yb c106014yb = this.A02;
            Class<?> cls = this.A01.getClass();
            synchronized (c106014yb) {
                ConcurrentHashMap concurrentHashMap = c106014yb.A01;
                if (!concurrentHashMap.containsKey(cls)) {
                    concurrentHashMap.put(cls, Long.valueOf(c106014yb.A00.now()));
                }
            }
        }
        try {
            InterfaceC93454Zf interfaceC93454Zf = this.A01;
            A00();
            InterfaceC162087iA interfaceC162087iA = (InterfaceC162087iA) interfaceC93454Zf.Afg().get();
            C0Js c0Js = this.A00;
            long jNow = c0Js.now();
            if (interfaceC162087iA != null) {
                C02M.A07("ConditionalWorker[%s].runOnRequiredStates", interfaceC93454Zf.getFriendlyName(), 657833378);
                C53582a8 c53582a8B7b = interfaceC93454Zf.B7b();
                long j = 0;
                if (c53582a8B7b != null) {
                    try {
                        j = Long.parseLong(c53582a8B7b.A00);
                    } catch (NumberFormatException unused) {
                    }
                    ReqContext reqContextA04 = j != 0 ? C03H.A04("ConditionalWorkerRunner", ReqContextTypeResolver.resolveName("conditional_worker")) : null;
                    try {
                        zCtB = interfaceC162087iA.CtB(this);
                        C02M.A00(-1293729447);
                        if (reqContextA04 != null) {
                            reqContextA04.close();
                        }
                    } catch (Throwable th) {
                        C02M.A00(-584575003);
                        if (reqContextA04 != null) {
                            reqContextA04.close();
                        }
                        throw th;
                    }
                }
            } else {
                zCtB = false;
            }
            C4AM c4am = new C4AM(interfaceC93454Zf, c0Js.now() - jNow, zCtB);
            if (z) {
                C106014yb c106014yb2 = this.A02;
                Class<?> cls2 = interfaceC93454Zf.getClass();
                synchronized (c106014yb2) {
                    c106014yb2.A01.remove(cls2);
                }
            }
            return c4am;
        } catch (Throwable th2) {
            if (z) {
                C106014yb c106014yb3 = this.A02;
                Class<?> cls3 = this.A01.getClass();
                synchronized (c106014yb3) {
                    c106014yb3.A01.remove(cls3);
                }
            }
            throw th2;
        }
    }
}
