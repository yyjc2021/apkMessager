package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.IWu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38731IWu extends AbstractC64162vT {

    @Comparable(type = 13)
    public C6IX A00;

    @Comparable(type = 13)
    public JSA A01;

    @Comparable(type = 13)
    public AtomicInteger A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object obj;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            obj = objArr[0];
        } else {
            if (i != 0) {
                return;
            }
            obj = (C6IX) objArr[0];
            C24750yX.A0G(obj, 1);
        }
        this.A00 = (C6IX) obj;
    }
}
