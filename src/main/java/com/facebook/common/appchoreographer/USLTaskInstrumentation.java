package com.facebook.common.appchoreographer;

import android.os.Looper;
import com.facebook.common.appchoreographer.USLTaskInstrumentation;
import com.google.common.base.Preconditions;
import java.util.Set;
import java.util.concurrent.Callable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C08390Fa;
import p000X.C0M4;
import p000X.C18O;
import p000X.C18P;
import p000X.C271818c;
import p000X.C4B0;
import p000X.C51714Oyi;
import p000X.C62112rg;
import p000X.InterfaceC12540aG;

/* loaded from: classes10.dex */
public final class USLTaskInstrumentation implements C4B0 {
    public final C0M4 A06 = C271818c.A00(16518);
    public final C0M4 A01 = C271818c.A00(65725);
    public final C0M4 A03 = C271818c.A00(65750);
    public final C0M4 A02 = C271818c.A00(16475);
    public boolean A00 = true;
    public final Set A05 = AnonymousClass001.A0x();
    public final Object A04 = AnonymousClass001.A0S();

    public static void A00(USLTaskInstrumentation uSLTaskInstrumentation, Integer num, Object obj, String str, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) uSLTaskInstrumentation.A06.get(), "android_app_choreographer");
        if (c62112rgA0A.isSampled()) {
            C02M.A05("USLTaskInstrumentation.logExecutedEventNow.isSampled", 855159072);
            try {
                c62112rgA0A.A7f("event_type", "task_executed");
                c62112rgA0A.A7f("task_description", str);
                c62112rgA0A.A7f("task_name", C08390Fa.A01(obj));
                c62112rgA0A.A6X("task_priority", C18O.A0b(num));
                c62112rgA0A.A5N("is_scheduled_on_ui_thread", Boolean.valueOf(z));
                c62112rgA0A.A5N("is_scheduled_when_app_backgrounded", Boolean.valueOf(z2));
                c62112rgA0A.A5N("is_executed_on_ui_thread", Boolean.valueOf(z3));
                c62112rgA0A.A5N("is_executed_when_app_backgrounded", Boolean.valueOf(z4));
                c62112rgA0A.A6X("wait_duration", Long.valueOf(j2 - j));
                c62112rgA0A.A6X("execute_duration", Long.valueOf(j3 - j2));
                c62112rgA0A.Beo();
                C02M.A00(-1005453887);
            } catch (Throwable th) {
                C02M.A00(-672262348);
                throw th;
            }
        }
    }

    public static void A01(USLTaskInstrumentation uSLTaskInstrumentation, Integer num, Object obj, String str, boolean z, boolean z2) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) uSLTaskInstrumentation.A06.get(), "android_app_choreographer");
        if (c62112rgA0A.isSampled()) {
            C02M.A05("USLTaskInstrumentation.logScheduledEventNow.isSampled", 875492745);
            try {
                c62112rgA0A.A7f("event_type", "task_scheduled");
                c62112rgA0A.A7f("task_description", str);
                c62112rgA0A.A7f("task_name", C08390Fa.A01(obj));
                c62112rgA0A.A6X("task_priority", C18O.A0b(num));
                c62112rgA0A.A5N("is_scheduled_on_ui_thread", Boolean.valueOf(z));
                c62112rgA0A.A5N("is_scheduled_when_app_backgrounded", Boolean.valueOf(z2));
                c62112rgA0A.Beo();
                C02M.A00(-674904932);
            } catch (Throwable th) {
                C02M.A00(-1048140785);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4B0
    public Callable AKd(final Integer num, Runnable runnable, final String str, String str2, Callable callable) {
        long jA0E = C18P.A0E(this.A03);
        final boolean zA1W = C18O.A1W(Looper.myLooper(), Looper.getMainLooper());
        final boolean zA0I = AbstractC93734aB.A0O(this.A01).A0I();
        Runnable runnable2 = callable;
        if (runnable != null) {
            runnable2 = runnable;
        }
        Preconditions.checkNotNull(runnable2, "Must set exactly one of a runnable and a callable!");
        synchronized (this.A04) {
            if (this.A00) {
                final Runnable runnable3 = runnable2;
                this.A05.add(new Runnable() { // from class: X.RVa
                    public static final String __redex_internal_original_name = "USLTaskInstrumentation$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        USLTaskInstrumentation.A01(this.A00, num, runnable3, str, zA1W, zA0I);
                    }
                });
            } else {
                A01(this, num, runnable2, str, zA1W, zA0I);
            }
        }
        return new C51714Oyi(this, num, runnable2, runnable, str2, str, callable, jA0E, zA1W, zA0I);
    }
}
