package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* renamed from: X.QPu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53586QPu {
    public boolean A00;
    public final Object A01;
    public final Function0 A02;
    public final Runnable A03;
    public final List A04;
    public final Executor A05;

    public C53586QPu(Executor executor, Function0 function0) {
        C24750yX.A0G(executor, 1);
        this.A05 = executor;
        this.A02 = function0;
        this.A01 = AnonymousClass001.A0S();
        this.A04 = AnonymousClass001.A0t();
        this.A03 = new Runnable() { // from class: X.RLA
            public static final String __redex_internal_original_name = "FullyDrawnReporter$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C53586QPu c53586QPu = this.A00;
                synchronized (c53586QPu.A01) {
                    if (!c53586QPu.A00) {
                        c53586QPu.A02.invoke();
                        c53586QPu.A00();
                    }
                }
            }
        };
    }

    public final void A00() {
        synchronized (this.A01) {
            this.A00 = true;
            List list = this.A04;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            list.clear();
        }
    }

    @NeverInline
    public final boolean A01() {
        boolean z;
        synchronized (this.A01) {
            z = this.A00;
        }
        return z;
    }
}
