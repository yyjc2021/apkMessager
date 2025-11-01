package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Byc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25562Byc extends AbstractC64162vT {

    @Comparable(type = 13)
    public InterfaceC76573fZ A00;

    @Comparable(type = 13)
    public Boolean A01;

    @Comparable(type = 13)
    public Boolean A02;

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
            obj = (Boolean) objArr[0];
        }
        this.A01 = (Boolean) obj;
    }
}
