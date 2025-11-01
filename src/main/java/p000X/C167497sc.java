package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.7sc */
/* loaded from: classes5.dex */
public final class C167497sc extends C0JW {
    public HeterogeneousMap A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C167497sc) {
                C167497sc c167497sc = (C167497sc) obj;
                if (!C24750yX.areEqual(this.A01, c167497sc.A01) || !C24750yX.areEqual(this.A02, c167497sc.A02) || !C24750yX.areEqual(this.A00, c167497sc.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A01)));
    }
}
