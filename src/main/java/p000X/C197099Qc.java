package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.9Qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197099Qc extends AbstractC64162vT {

    @Comparable(type = 13)
    public C188988vP A00;

    @Comparable(type = 13)
    public C82N A01;

    @Comparable(type = 13)
    public C88b A02;

    @Comparable(type = 13)
    public Integer A03;

    @Comparable(type = 5)
    public Set A04;

    @Comparable(type = 13)
    public AtomicBoolean A05;

    @Comparable(type = 13)
    public InterfaceC12750aj A06;

    @Comparable(type = 13)
    public final View.OnLayoutChangeListener A07;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            this.A03 = (Integer) objArr[0];
        } else if (i == -2147483647) {
            this.A05 = (AtomicBoolean) objArr[0];
        }
    }
}
