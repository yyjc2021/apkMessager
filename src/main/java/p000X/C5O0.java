package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.5O0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5O0 {
    public C4CM A00;
    public HOW A01;
    public InterfaceC163977lN A02;
    public InterfaceC17500kW A03;
    public InterfaceC12030Wt A04;

    public static final void A00(C5O0 c5o0, String str, final Function0 function0) {
        C4CM c4cm = c5o0.A00;
        if (c4cm.BZf()) {
            function0.invoke();
        } else {
            c4cm.Chr(new Runnable() { // from class: X.5O1
                public static final String __redex_internal_original_name = "AdaptableFlow$runOnReceiveOrPostAtTail$1";

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            }, str);
        }
    }
}
