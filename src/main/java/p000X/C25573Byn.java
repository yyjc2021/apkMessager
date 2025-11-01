package p000X;

import com.facebook.litho.annotations.Comparable;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Byn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25573Byn extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public EnumC46569MFw A01;

    @Comparable(type = 5)
    public ImmutableList A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A00 = AnonymousClass001.A01(objArr[0]);
            return;
        }
        if (i == 1) {
            EnumC46569MFw enumC46569MFw = (EnumC46569MFw) objArr[0];
            ImmutableList immutableList = (ImmutableList) objArr[1];
            C24750yX.A0G(enumC46569MFw, 2);
            this.A01 = enumC46569MFw;
            this.A02 = immutableList;
        }
    }
}
