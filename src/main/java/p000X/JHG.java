package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public abstract class JHG {
    public static final boolean A00(C112665Pu c112665Pu, Function1 function1, Function1 function12, float f, float f2) {
        boolean zA0g;
        int action = c112665Pu.A00().getAction();
        if (action == 0) {
            zA0g = true;
        } else {
            if (action != 1) {
                if (action != 2) {
                    C18960nH.A0F("ImagineTrimmerControl", AnonymousClass001.A0Z(c112665Pu, "Unexpected MotionEvent: ", AnonymousClass001.A0k()));
                    return true;
                }
                function12.invoke(Float.valueOf(AbstractC066207a.A01(c112665Pu.A00().getRawX(), f, f2)));
                return true;
            }
            zA0g = C18N.A0g();
        }
        function1.invoke(zA0g);
        return true;
    }
}
