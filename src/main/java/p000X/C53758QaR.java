package p000X;

import com.facebook.inspiration.model.fonts.InspirationFont;
import com.google.common.collect.ImmutableList;

/* renamed from: X.QaR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53758QaR {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public Pg0 A04;
    public ImmutableList A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public C53758QaR(InterfaceC56040Ruo interfaceC56040Ruo) {
        InspirationFont inspirationFont;
        C2N6.A06(interfaceC56040Ruo);
        if (interfaceC56040Ruo instanceof InspirationFont) {
            inspirationFont = (InspirationFont) interfaceC56040Ruo;
            this.A06 = inspirationFont.A06;
            this.A07 = inspirationFont.A07;
            this.A08 = inspirationFont.A08;
            this.A05 = inspirationFont.A05;
            this.A09 = inspirationFont.A09;
            this.A0A = inspirationFont.A0A;
            this.A0B = inspirationFont.A0B;
            this.A0E = inspirationFont.A0E;
            this.A0F = inspirationFont.A0F;
            this.A0G = inspirationFont.A0G;
            this.A01 = inspirationFont.A01;
            this.A02 = inspirationFont.A02;
            this.A00 = inspirationFont.A00;
            this.A0C = inspirationFont.A0C;
            this.A0D = inspirationFont.A0D;
        } else {
            inspirationFont = (InspirationFont) interfaceC56040Ruo;
            A01(inspirationFont.A06);
            String str = inspirationFont.A07;
            this.A07 = str;
            C2N6.A07(str, "assetUrl");
            String str2 = inspirationFont.A08;
            this.A08 = str2;
            C2N6.A07(str2, "displayName");
            A00(inspirationFont.A05);
            this.A09 = inspirationFont.A09;
            String str3 = inspirationFont.A0A;
            this.A0A = str3;
            C2N6.A07(str3, "iconUrl");
            String str4 = inspirationFont.A0B;
            this.A0B = str4;
            ECF.A1W(str4);
            this.A0E = inspirationFont.A0E;
            this.A0F = inspirationFont.A0F;
            this.A0G = inspirationFont.A0G;
            this.A01 = inspirationFont.A01;
            this.A02 = inspirationFont.A02;
            this.A00 = inspirationFont.A00;
            String str5 = inspirationFont.A0C;
            this.A0C = str5;
            C2N6.A07(str5, "postScriptName");
            A02(inspirationFont.A0D);
        }
        this.A03 = inspirationFont.A03;
        this.A04 = inspirationFont.A04;
    }

    public void A00(ImmutableList immutableList) {
        this.A05 = immutableList;
        C2N6.A07(immutableList, "expressiveTextDecorations");
    }

    public void A01(String str) {
        this.A06 = str;
        C2N6.A07(str, "assetName");
    }

    public void A02(String str) {
        this.A0D = str;
        C2N6.A07(str, "styleDisplayName");
    }

    public C53758QaR() {
        this.A06 = "";
        this.A07 = "";
        this.A08 = "";
        this.A05 = ImmutableList.m410of();
        this.A0A = "";
        this.A0B = "";
        this.A00 = 1.65f;
        this.A0C = "";
        this.A0D = "";
        this.A03 = 32;
    }
}
