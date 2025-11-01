package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IYE extends IYG {
    public final EnumC34131dQ A00;
    public final InterfaceC162337iZ A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final ImmutableList A05;

    public IYE(EnumC34131dQ enumC34131dQ, InterfaceC162337iZ interfaceC162337iZ, ImmutableList immutableList, Integer num, String str, String str2) {
        C24750yX.A0G(num, 3);
        this.A04 = str;
        this.A03 = str2;
        this.A02 = num;
        this.A00 = enumC34131dQ;
        this.A05 = immutableList;
        this.A01 = interfaceC162337iZ;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IYE) {
                IYE iye = (IYE) obj;
                if (!C24750yX.areEqual(this.A04, iye.A04) || !C24750yX.areEqual(this.A03, iye.A03) || this.A02 != iye.A02 || this.A00 != iye.A00 || !C24750yX.areEqual(this.A05, iye.A05) || !C24750yX.areEqual(this.A01, iye.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A00, (((AbstractC93734aB.A03(this.A04) + C18P.A05(this.A03)) * 31) + AbstractC157317Zn.A00(this.A02)) * 31)));
    }
}
