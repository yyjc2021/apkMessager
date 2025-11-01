package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Jss, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41974Jss {
    public final EnumC39956Ixd A00;
    public final C41908JrX A01;
    public final EnumC56818SXa A02;
    public final String A03;
    public final String A04;
    public final InterfaceC60216UDy A05;
    public final InterfaceC60216UDy A06;

    /* JADX WARN: Illegal instructions before constructor call */
    @NeverInline
    public /* synthetic */ C41974Jss(EnumC39956Ixd enumC39956Ixd, String str) {
        U5H u5h = U5H.A01;
        this(enumC39956Ixd, new C41908JrX(null, null, false, false, null, null), null, str, null, u5h, u5h);
    }

    @NeverInline
    public static final C41974Jss A00(EnumC39956Ixd enumC39956Ixd, C41908JrX c41908JrX, EnumC56818SXa enumC56818SXa, String str, String str2, InterfaceC60216UDy interfaceC60216UDy, InterfaceC60216UDy interfaceC60216UDy2) {
        C18P.A1K(interfaceC60216UDy, interfaceC60216UDy2);
        return new C41974Jss(enumC39956Ixd, c41908JrX, enumC56818SXa, str, str2, interfaceC60216UDy, interfaceC60216UDy2);
    }

    public static C41974Jss A01(C41974Jss c41974Jss) {
        EnumC39956Ixd enumC39956Ixd = EnumC39956Ixd.A06;
        String str = c41974Jss.A04;
        return A00(enumC39956Ixd, c41974Jss.A01, c41974Jss.A02, str, c41974Jss.A03, c41974Jss.A06, c41974Jss.A05);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41974Jss) {
                C41974Jss c41974Jss = (C41974Jss) obj;
                if (this.A00 != c41974Jss.A00 || !C24750yX.areEqual(this.A04, c41974Jss.A04) || this.A02 != c41974Jss.A02 || !C24750yX.areEqual(this.A03, c41974Jss.A03) || !C24750yX.areEqual(this.A06, c41974Jss.A06) || !C24750yX.areEqual(this.A05, c41974Jss.A05) || !C24750yX.areEqual(this.A01, c41974Jss.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A06, (((AnonymousClass001.A04(this.A04, C18N.A06(this.A00)) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A04(this.A03)) * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SectionData(loadingState=");
        sbA0k.append(this.A00);
        sbA0k.append(", sectionId=");
        sbA0k.append(this.A04);
        sbA0k.append(", sectionTitle=");
        sbA0k.append(this.A02);
        sbA0k.append(", name=");
        sbA0k.append(this.A03);
        sbA0k.append(", personas=");
        sbA0k.append(this.A06);
        sbA0k.append(", aiScenes=");
        sbA0k.append(this.A05);
        sbA0k.append(", pageInfo=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C41974Jss(EnumC39956Ixd enumC39956Ixd, C41908JrX c41908JrX, EnumC56818SXa enumC56818SXa, String str, String str2, InterfaceC60216UDy interfaceC60216UDy, InterfaceC60216UDy interfaceC60216UDy2) {
        C24750yX.A0G(str, 2);
        this.A00 = enumC39956Ixd;
        this.A04 = str;
        this.A02 = enumC56818SXa;
        this.A03 = str2;
        this.A06 = interfaceC60216UDy;
        this.A05 = interfaceC60216UDy2;
        this.A01 = c41908JrX;
    }
}
