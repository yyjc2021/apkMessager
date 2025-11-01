package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41011ql extends Thread {
    public static final String __redex_internal_original_name = "SimpleBackgroundInflater$PreinflateThread";
    public final C35261ff A00;
    public final View[] A01;
    public final Context A02;
    public final C41001qk A03;
    public final AtomicInteger A04;
    public volatile int A05;
    public volatile int A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C41011ql(Context context, C35261ff c35261ff, C41001qk c41001qk, AtomicInteger atomicInteger) {
        super(AbstractC10760Rg.A0Z("Preinflate ", c41001qk.A04));
        C24750yX.A0G(c35261ff, 1);
        C24750yX.A0G(atomicInteger, 5);
        this.A00 = c35261ff;
        this.A02 = context;
        this.A03 = c41001qk;
        this.A04 = atomicInteger;
        this.A01 = new View[1];
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int i;
        int i2;
        try {
            AbstractC13400bm.A00(EnumC275419y.A04.androidThreadPriority, -1197756535);
        } catch (Throwable unused) {
            this.A00.A01("android.messenger.preinflater.failed_to_set_thread_priority");
        }
        C41001qk c41001qk = this.A03;
        Context context = this.A02;
        C24750yX.A0G(context, 0);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, c41001qk.A01);
        InterfaceC882249c interfaceC882249c = c41001qk.A03;
        if (interfaceC882249c != null) {
            contextThemeWrapper = interfaceC882249c.DM0(contextThemeWrapper);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextThemeWrapper);
        while (true) {
            int i3 = this.A05;
            View[] viewArr = this.A01;
            if (i3 >= viewArr.length) {
                return;
            }
            if (isInterrupted()) {
                this.A00.A01("android.messenger.preinflater.interrupted");
                return;
            }
            AtomicInteger atomicInteger = this.A04;
            if (atomicInteger.get() > 2) {
                C18960nH.A0G("SimpleBackgroundInflater", "many crashes in preinflation");
                return;
            }
            String str = c41001qk.A04;
            C02M.A07("preinflate %s", str, 366023954);
            try {
                try {
                    i2 = this.A05;
                    this.A05 = i2 + 1;
                } catch (Exception e) {
                    C18960nH.A0H("SimpleBackgroundInflater", "exception preinflating view", e);
                    this.A00.A01(AbstractC10760Rg.A0Z("android.messenger.preinflater.inflation_crashed.", str));
                    atomicInteger.incrementAndGet();
                    i = 82618242;
                }
                if (layoutInflaterFrom == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                View viewInflate = layoutInflaterFrom.inflate(c41001qk.A00, (ViewGroup) null, false);
                C24750yX.A0C(viewInflate);
                viewArr[i2] = viewInflate;
                this.A00.A01("android.messenger.preinflater.view_inflated");
                i = 113222235;
                C02M.A00(i);
            } catch (Throwable th) {
                C02M.A00(-590896387);
                throw th;
            }
        }
    }
}
