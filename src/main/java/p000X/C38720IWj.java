package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.IWj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38720IWj extends AbstractC64162vT {

    @Comparable(type = 13)
    public CharSequence A00;

    @Comparable(type = 13)
    public AtomicBoolean A01;

    @Comparable(type = 13)
    public AtomicReference A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object obj;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            obj = objArr[0];
        } else if (i != 0) {
            return;
        } else {
            obj = (CharSequence) objArr[0];
        }
        this.A00 = (CharSequence) obj;
    }
}
