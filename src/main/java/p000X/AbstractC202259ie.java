package p000X;

import android.content.Context;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;

/* renamed from: X.9ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202259ie {
    public static final void A00(Context context, C0X0 c0x0, String str) {
        AbstractC93754aD.A1K(context, str);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC22351AkC.A00(454));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_type", "click");
            c62112rgA0A.A7f("ui_component", "consumer_disclaimer");
            c62112rgA0A.A7f("ui_surface", "threadview");
            AbstractC165617oR.A12(c62112rgA0A, str);
        }
        if (c0x0 != null) {
            C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
            N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bm_genai_agent.consumer_disclaimer");
            n3iA0D.A02("page_id", str);
            c44827L7jA06.A0A(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 40, 75);
        }
    }
}
