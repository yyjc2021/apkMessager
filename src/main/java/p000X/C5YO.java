package p000X;

import android.content.Context;
import com.google.common.base.Optional;
import java.util.Arrays;

/* renamed from: X.5YO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5YO {
    public int A00;
    public Context A01;
    public Optional A02;
    public Optional A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C5YO c5yo = (C5YO) obj;
                if (this.A00 != c5yo.A00 || !C24750yX.areEqual(this.A03, c5yo.A03) || !C24750yX.areEqual(this.A01, c5yo.A01) || !C24750yX.areEqual(this.A04, c5yo.A04) || !C24750yX.areEqual(this.A05, c5yo.A05) || !C24750yX.areEqual(this.A02, c5yo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, Integer.valueOf(this.A00), this.A03, this.A04, this.A05, this.A02});
    }
}
