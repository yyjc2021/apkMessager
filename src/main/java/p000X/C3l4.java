package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3l4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C3l4 implements U9Q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C3l4[] A01;
    public static final C3l4 A02;
    public static final C3l4 A03;

    @Deprecated(level = EnumC12680ac.A04, message = "This token is not compliant with Accessibility and color contrast standards, and has been deprecated. Please select a different token using our migration guide here: https://www.internalfb.com/intern/wiki/?fbid=1044767683665601")
    public static final C3l4 A04;
    public static final C3l4 A05;
    public static final C3l4 A06;
    public static final C3l4 A07;
    public static final C3l4 A08;
    public static final C3l4 A09;
    public final EnumC41031qn dspUsageColor;

    static {
        C3l4 c3l4 = new C3l4(EnumC41031qn.A0M, "ACCENT", 0);
        A02 = c3l4;
        C3l4 c3l42 = new C3l4(EnumC41031qn.A0N, "ACTIVE", 1);
        A03 = c3l42;
        C3l4 c3l43 = new C3l4(EnumC41031qn.A0P, "DELIVERY_STATE", 2);
        A04 = c3l43;
        C3l4 c3l44 = new C3l4(EnumC41031qn.A0R, "RED", 3);
        A05 = c3l44;
        C3l4 c3l45 = new C3l4(EnumC41031qn.A1r, "RING_ERROR", 4);
        A06 = c3l45;
        C3l4 c3l46 = new C3l4(EnumC41031qn.A0S, "RING_READ", 5);
        A07 = c3l46;
        C3l4 c3l47 = new C3l4(EnumC41031qn.A0T, "RING_UNREAD", 6);
        A08 = c3l47;
        C3l4 c3l48 = new C3l4(EnumC41031qn.A20, "VERIFIED", 7);
        A09 = c3l48;
        C3l4[] c3l4Arr = {c3l4, c3l42, c3l43, c3l44, c3l45, c3l46, c3l47, c3l48};
        A01 = c3l4Arr;
        A00 = AbstractC269016z.A00(c3l4Arr);
    }

    public C3l4(EnumC41031qn enumC41031qn, String str, int i) {
        this.dspUsageColor = enumC41031qn;
    }

    public static C3l4 valueOf(String str) {
        return (C3l4) Enum.valueOf(C3l4.class, str);
    }

    public static C3l4[] values() {
        return (C3l4[]) A01.clone();
    }

    @Override // p000X.U9Q
    public int AiN() {
        return C41041qo.A00.A01(this.dspUsageColor, true);
    }

    @Override // p000X.U9Q
    public int Aw8() {
        return C41041qo.A00.A01(this.dspUsageColor, false);
    }
}
