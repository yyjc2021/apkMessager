package p000X;

import com.facebook.common.util.TriState;
import com.facebook.endtoend.EndToEnd;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3oV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80533oV {
    public TriState A00 = TriState.UNSET;

    @NeverInline
    public C80533oV() {
    }

    public boolean A00() {
        if (EndToEnd.A05()) {
            TriState triStateValueOf = this.A00;
            if (triStateValueOf == TriState.UNSET) {
                try {
                    triStateValueOf = TriState.valueOf("true".equals(AbstractC12590aM.A02("fb.running_leak_detection")));
                    this.A00 = triStateValueOf;
                } catch (Throwable th) {
                    AbstractC19000nL.A04("MemorySystemPropertiesInternal", "Failed to get system property for Sapienz leak detection test", th);
                    triStateValueOf = TriState.NO;
                    this.A00 = triStateValueOf;
                }
            }
            if (triStateValueOf.isSet() && triStateValueOf.asBoolean()) {
                return true;
            }
        }
        return false;
    }
}
