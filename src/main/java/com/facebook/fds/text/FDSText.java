package com.facebook.fds.text;

import java.util.Map;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass277;
import p000X.C03G;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1GB;
import p000X.C1H4;
import p000X.C2H6;
import p000X.C40608JKz;
import p000X.C40802JTd;
import p000X.C41797Jnk;
import p000X.C479229a;
import p000X.EnumC39824IvV;
import p000X.EnumC39850Ivv;
import p000X.EnumC41571rt;
import p000X.HTO;
import p000X.IF1;
import p000X.RunnableC43085KXh;

/* loaded from: classes8.dex */
public final class FDSText extends C1H4 {
    public final EnumC41571rt A00;
    public final HTO A01;
    public final EnumC39850Ivv A02;
    public final C40608JKz A03;
    public final EnumC39824IvV A04;
    public final IF1 A05;
    public final CharSequence A06;

    public FDSText(EnumC41571rt enumC41571rt, HTO hto, EnumC39850Ivv enumC39850Ivv, C40608JKz c40608JKz, EnumC39824IvV enumC39824IvV, IF1 if1, CharSequence charSequence) {
        C18P.A1J(charSequence, enumC41571rt);
        this.A06 = charSequence;
        this.A02 = enumC39850Ivv;
        this.A00 = enumC41571rt;
        this.A04 = enumC39824IvV;
        this.A05 = if1;
        this.A03 = c40608JKz;
        this.A01 = hto;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x003b, code lost:
    
        if (r2.get(r1) != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0044, code lost:
    
        if (r2.get(r3) != null) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A05(FDSText fDSText, AnonymousClass277 anonymousClass277) {
        C40802JTd c40802JTd;
        Map map;
        Object obj;
        C2H6 c2h6;
        HTO hto = fDSText.A01;
        if (hto != null && (c40802JTd = hto.A00) != null && (map = c40802JTd.A04) != null) {
            if (map.get(anonymousClass277) != null) {
                obj = map.get(anonymousClass277);
                c2h6 = (C2H6) obj;
                if (c2h6 != null) {
                    return c2h6.A00;
                }
            } else if (anonymousClass277 == AnonymousClass277.TOP || anonymousClass277 == AnonymousClass277.BOTTOM) {
                AnonymousClass277 anonymousClass2772 = AnonymousClass277.VERTICAL;
                if (map.get(anonymousClass2772) == null) {
                    if (anonymousClass277 == AnonymousClass277.START || anonymousClass277 == AnonymousClass277.END) {
                        anonymousClass2772 = AnonymousClass277.HORIZONTAL;
                    }
                    anonymousClass277 = AnonymousClass277.ALL;
                }
                obj = map.get(anonymousClass2772);
                c2h6 = (C2H6) obj;
                if (c2h6 != null) {
                }
            }
        }
        return AbstractC165617oR.A04();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c479229a);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43085KXh(c41797JnkA0d, this, c479229a, c03gA0x), "FDSTextKComponent", c03gA0x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FDSText(EnumC41571rt enumC41571rt, HTO hto, EnumC39850Ivv enumC39850Ivv, EnumC39824IvV enumC39824IvV, IF1 if1, CharSequence charSequence) {
        EnumC39824IvV enumC39824IvV2 = enumC39824IvV;
        C18Q.A0W(charSequence, enumC39850Ivv, enumC41571rt);
        this(enumC41571rt, hto, enumC39850Ivv, null, enumC39824IvV == null ? EnumC39824IvV.A07 : enumC39824IvV2, if1, charSequence);
    }
}
