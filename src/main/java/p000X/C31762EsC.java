package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.EsC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31762EsC extends C0JW {
    public final EnumC32520FNw A00;
    public final ThreadKey A01;
    public final FNA A02;
    public final EnumC32502FMu A03;
    public final Long A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    public C31762EsC(EnumC32520FNw enumC32520FNw, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, Long l, String str, String str2, String str3, boolean z) {
        C18O.A1P(fna, 4, str3);
        this.A08 = z;
        this.A07 = str;
        this.A01 = threadKey;
        this.A02 = fna;
        this.A03 = enumC32502FMu;
        this.A06 = str2;
        this.A05 = str3;
        this.A00 = enumC32520FNw;
        this.A04 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31762EsC) {
                C31762EsC c31762EsC = (C31762EsC) obj;
                if (this.A08 != c31762EsC.A08 || !C24750yX.areEqual(this.A07, c31762EsC.A07) || !C24750yX.areEqual(this.A01, c31762EsC.A01) || this.A02 != c31762EsC.A02 || this.A03 != c31762EsC.A03 || !C24750yX.areEqual(this.A06, c31762EsC.A06) || !C24750yX.areEqual(this.A05, c31762EsC.A05) || this.A00 != c31762EsC.A00 || !C24750yX.areEqual(this.A04, c31762EsC.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A05, (((AnonymousClass002.A03(this.A02, (AnonymousClass001.A04(this.A07, AbstractC93734aB.A06(this.A08)) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A06)) * 31)) + AbstractC93734aB.A02(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BlockParams(isBlockOp=");
        sbA0k.append(this.A08);
        sbA0k.append(", userId=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC165597oP.A00(30));
        sbA0k.append(this.A01);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A02);
        sbA0k.append(", source=");
        sbA0k.append(this.A03);
        sbA0k.append(", userDisplayOrFullName=");
        sbA0k.append(this.A06);
        sbA0k.append(", requestId=");
        sbA0k.append(this.A05);
        sbA0k.append(", sourceType=");
        sbA0k.append(this.A00);
        sbA0k.append(", consistentThreadFbId=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
