package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.OqE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51313OqE {
    public long A00;
    public OqL A01;
    public EnumC44931LCz A02;
    public InterfaceC55795Rpp A03;
    public OqK A04;
    public C51317OqI A05;
    public C53461QIk A06;
    public OqJ A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public Map A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    public C51313OqE(C51316OqH c51316OqH) {
        C24750yX.A0G(c51316OqH, 1);
        A00(this);
        this.A0J = true;
        this.A0F = true;
        this.A02 = c51316OqH.A03;
        this.A08 = c51316OqH.A09;
        this.A0E.putAll(c51316OqH.A0F);
        OqK oqK = c51316OqH.A05;
        this.A04 = oqK;
        this.A07 = new OqJ(oqK);
        OqL oqL = c51316OqH.A02;
        this.A01 = oqL;
        this.A05 = new C51317OqI(oqL);
        this.A0A = c51316OqH.A0B;
        this.A0C = c51316OqH.A0D;
        this.A0H = c51316OqH.A00;
        this.A03 = c51316OqH.A04;
        this.A0I = c51316OqH.A0J;
        this.A0G = c51316OqH.A0I;
        this.A0J = c51316OqH.A0G;
        this.A06 = c51316OqH.A07;
        this.A00 = c51316OqH.A01;
        this.A09 = c51316OqH.A0A;
        this.A0F = c51316OqH.A0H;
        this.A0B = c51316OqH.A0C;
    }

    public static void A00(C51313OqE c51313OqE) {
        c51313OqE.A02 = EnumC44931LCz.A0Q;
        c51313OqE.A0E = new HashMap();
        OqK oqK = new OqK();
        c51313OqE.A04 = oqK;
        c51313OqE.A07 = new OqJ(oqK);
        OqL oqL = new OqL(0, false);
        c51313OqE.A01 = oqL;
        c51313OqE.A05 = new C51317OqI(oqL);
    }

    public final C51316OqH A01() {
        return new C51316OqH(this);
    }

    public final void A02(OqL oqL) {
        this.A01 = oqL;
        this.A05 = new C51317OqI(oqL);
    }

    public final void A03(EnumC44931LCz enumC44931LCz) {
        C24750yX.A0G(enumC44931LCz, 0);
        this.A02 = enumC44931LCz;
    }

    public final void A04(OqK oqK) {
        this.A04 = oqK;
        this.A07 = new OqJ(oqK);
    }

    public final void A05(Map map) {
        this.A0E = map;
    }

    public C51313OqE(EnumC44931LCz enumC44931LCz) {
        C24750yX.A0G(enumC44931LCz, 1);
        A00(this);
        this.A0J = true;
        this.A0F = true;
        this.A02 = enumC44931LCz;
    }

    public C51313OqE() {
        A00(this);
        this.A0J = true;
        this.A0F = true;
    }
}
