package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;

/* renamed from: X.6zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150756zr {
    public Fragment A01;
    public ThreadKey A02;
    public C149666y5 A04;
    public C113775Vj A03 = null;
    public int A00 = 0;

    public final void A00(int i) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null) {
            this.A00 = numValueOf.intValue();
        } else {
            Preconditions.checkNotNull(numValueOf);
            throw C0RU.createAndThrow();
        }
    }
}
