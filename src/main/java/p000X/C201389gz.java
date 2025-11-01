package p000X;

import android.database.Cursor;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201389gz {
    public Cursor A00;
    public ImmutableList A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201389gz) {
                C201389gz c201389gz = (C201389gz) obj;
                if (!C24750yX.areEqual(this.A00, c201389gz.A00) || !C24750yX.areEqual(this.A01, c201389gz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
