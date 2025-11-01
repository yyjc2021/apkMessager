package p000X;

/* renamed from: X.TrW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59514TrW implements InterfaceC60205UDk {
    public static final C59514TrW A00 = new C59514TrW();
    public static final C58543TMy A01;
    public static final C58543TMy A02;
    public static final C58543TMy A03;
    public static final C58543TMy A04;
    public static final C58543TMy A05;
    public static final C58543TMy A06;
    public static final C58543TMy A07;
    public static final C58543TMy A08;
    public static final C58543TMy A09;
    public static final C58543TMy A0A;

    static {
        TWH twhA03 = TWH.A03("durationMs");
        EnumC56722STf enumC56722STf = EnumC56722STf.DEFAULT;
        A01 = TWH.A0C(enumC56722STf, twhA03);
        A02 = TWH.A0E(enumC56722STf, "errorCode");
        A03 = TWH.A0F(enumC56722STf, "isColdCall");
        A04 = TWH.A0G(enumC56722STf, "autoManageModelOnBackground");
        A05 = TWH.A0H(enumC56722STf, "autoManageModelOnLowMemory");
        A06 = TWH.A0I(enumC56722STf, "isNnApiEnabled");
        A07 = TWH.A0J(enumC56722STf, "eventsCount");
        A08 = TWH.A0D(enumC56722STf, TWH.A03("otherErrors"), 8);
        A09 = TWH.A0D(enumC56722STf, TWH.A03("remoteConfigValueForAcceleration"), 9);
        A0A = TWH.A0D(enumC56722STf, TWH.A03("isAccelerated"), 10);
    }

    @Override // p000X.InterfaceC60119U8w
    public final /* bridge */ /* synthetic */ void AQp(Object obj, Object obj2) {
        C57174Shw c57174Shw = (C57174Shw) obj;
        InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
        interfaceC60135U9z.A5B(A01, c57174Shw.A04);
        interfaceC60135U9z.A5B(A02, c57174Shw.A00);
        interfaceC60135U9z.A5B(A03, c57174Shw.A01);
        interfaceC60135U9z.A5B(A04, c57174Shw.A02);
        interfaceC60135U9z.A5B(A05, c57174Shw.A03);
        interfaceC60135U9z.A5B(A06, null);
        interfaceC60135U9z.A5B(A07, null);
        interfaceC60135U9z.A5B(A08, null);
        interfaceC60135U9z.A5B(A09, null);
        interfaceC60135U9z.A5B(A0A, null);
    }
}
