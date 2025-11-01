package p000X;

import com.facebook.litho.ComponentsSystrace;

/* renamed from: X.8l6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC183948l6 implements Runnable {
    public static final String __redex_internal_original_name = "MessageListSectionsHelper$18$1";
    public final /* synthetic */ C6Z9 A00;

    public RunnableC183948l6(C6Z9 c6z9) {
        this.A00 = c6z9;
    }

    @Override // java.lang.Runnable
    public void run() {
        C134476Sv c134476Sv = this.A00.A01;
        ComponentsSystrace.A01("MessageListSectionsHelper.forceUpdateAdapter");
        if (c134476Sv.A0v.isEmpty()) {
            c134476Sv.A00++;
            c134476Sv.A08(c134476Sv.A0E, c134476Sv.A0P, c134476Sv.A0R, null, true, false);
        }
        ComponentsSystrace.A00();
    }
}
