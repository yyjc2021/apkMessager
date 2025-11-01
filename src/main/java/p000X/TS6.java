package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class TS6 {
    public boolean A00;
    public final String A01;
    public final Function2 A02;

    public TS6(String str) {
        this(str, C60018U4e.A00);
        this.A00 = true;
    }

    public static TS6 A00(String str, Function2 function2, boolean z) {
        TS6 ts6 = new TS6(str, function2);
        ts6.A00 = z;
        return ts6;
    }

    public String toString() {
        return AbstractC10760Rg.A0Z("AccessibilityKey: ", this.A01);
    }

    public TS6(String str, Function2 function2) {
        this.A01 = str;
        this.A02 = function2;
    }
}
