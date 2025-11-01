package p000X;

import com.facebook.litho.annotations.Comparable;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IWv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38732IWv extends AbstractC64162vT {

    @Comparable(type = 13)
    public EnumC46569MFw A00;

    @Comparable(type = 5)
    public ImmutableList A01;

    @Comparable(type = 13)
    public Throwable A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            EnumC46569MFw enumC46569MFw = (EnumC46569MFw) AbstractC36435HSq.A1I(objArr);
            ImmutableList immutableList = (ImmutableList) objArr[1];
            Throwable th = (Throwable) objArr[2];
            C24750yX.A0G(enumC46569MFw, 3);
            this.A00 = enumC46569MFw;
            this.A01 = immutableList;
            this.A02 = th;
        }
    }
}
