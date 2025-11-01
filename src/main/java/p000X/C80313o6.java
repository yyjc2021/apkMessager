package p000X;

import android.os.Handler;
import android.util.Printer;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: X.3o6 */
/* loaded from: classes3.dex */
public final class C80313o6 {
    public static final C80323o7 A04 = new C80323o7();
    public static final WeakHashMap A05 = new WeakHashMap();
    public final Handler A00;
    public final Printer A01 = new Printer() { // from class: X.3o8
        @Override // android.util.Printer
        public final void println(String str) {
            List list = this.A00.A02;
            synchronized (list) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C4GS c4gs = (C4GS) list.get(i);
                    if (str == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    c4gs.CEv(str);
                }
            }
        }
    };
    public final Runnable A03 = new Runnable() { // from class: X.3o9
        public static final String __redex_internal_original_name = "LooperLogMessagesDispatcher$checkPrinterRunnable$1";

        @Override // java.lang.Runnable
        public final void run() {
            boolean zIsEmpty;
            C80313o6 c80313o6 = this.A00;
            List list = c80313o6.A02;
            synchronized (list) {
                zIsEmpty = list.isEmpty();
            }
            c80313o6.A00.getLooper().setMessageLogging(zIsEmpty ? null : c80313o6.A01);
        }
    };
    public final List A02 = new ArrayList();

    public C80313o6(Handler handler) {
        this.A00 = handler;
    }

    @NeverInline
    public final void A00(C4GS c4gs) {
        boolean zIsEmpty;
        if (c4gs != null) {
            List list = this.A02;
            synchronized (list) {
                zIsEmpty = list.isEmpty();
                list.add(c4gs);
            }
            if (zIsEmpty) {
                this.A00.post(this.A03);
            }
        }
    }

    @NeverInline
    public final void A01(C4GS c4gs) {
        boolean zIsEmpty;
        if (c4gs != null) {
            List list = this.A02;
            synchronized (list) {
                list.remove(c4gs);
                zIsEmpty = list.isEmpty();
            }
            if (zIsEmpty) {
                this.A00.post(this.A03);
            }
        }
    }
}
