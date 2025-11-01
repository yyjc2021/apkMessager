package p000X;

import java.util.Arrays;
import java.util.UUID;

/* renamed from: X.CFr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25827CFr extends CQ0 {
    public UUID A00;
    public byte[] A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C25827CFr) {
                C25827CFr c25827CFr = (C25827CFr) obj;
                if (!C24750yX.areEqual(this.A00, c25827CFr.A00) || !C24750yX.areEqual(this.A01, c25827CFr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + Arrays.hashCode(this.A01);
    }
}
