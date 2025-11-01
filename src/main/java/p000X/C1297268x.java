package p000X;

/* renamed from: X.68x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1297268x implements C68G {
    public static final C1297268x A00 = new C1297268x();
    public static final InterfaceC21907AcR A01 = C1297368y.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    @Override // p000X.C68G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        boolean z;
        InterfaceC114275Yq interfaceC114275YqBPU;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        AbstractC187648sH abstractC187648sHA02;
        String strA19;
        C139056fG c139056fGAgD2;
        C139066fH c139066fHA0E2;
        AbstractC187648sH abstractC187648sHA022;
        EnumC32493FMl enumC32493FMl;
        Integer num;
        C24750yX.A0G(c6d4, 6);
        if (c6dj != 0 && ((ECS) c6dj).mResultSet.getCount() != 0 && c6dj.AZp(0) == 7) {
            int i2 = c6d4.A01;
            if (C5OR.A05(i2) || C5OR.A02(i2)) {
                z = true;
                interfaceC114275YqBPU = c6dj.BPU();
                if (interfaceC114275YqBPU != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E = c139056fGAgD.A0E()) != null && (abstractC187648sHA02 = c139066fHA0E.A02(C139176fS.class, "youtube_preview")) != null) {
                    strA19 = AbstractC93734aB.A19("youtube_media_hash", abstractC187648sHA02.A00);
                    if (strA19.length() > 0 && (c139056fGAgD2 = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E2 = c139056fGAgD2.A0E()) != null && (abstractC187648sHA022 = c139066fHA0E2.A02(C139176fS.class, "youtube_preview")) != null) {
                        enumC32493FMl = (EnumC32493FMl) AbstractC93764aE.A0U(EnumC32493FMl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "youtube_media_type", abstractC187648sHA022.A00);
                        if (enumC32493FMl != null) {
                            int iOrdinal = enumC32493FMl.ordinal();
                            if (iOrdinal == 2) {
                                num = C0RG.A00;
                            } else if (iOrdinal == 3) {
                                num = C0RG.A01;
                            }
                            C1BN.A0A();
                            C4A5 c4a5A03 = C1CO.A03();
                            if (!z ? C18N.A1X(c4a5A03, 72339756209867581L) : C18N.A1X(c4a5A03, 72339756209933118L)) {
                                return new C9IS(num, strA19, 3);
                            }
                        }
                    }
                }
            } else {
                z = false;
                if (i2 == 26) {
                }
                interfaceC114275YqBPU = c6dj.BPU();
                if (interfaceC114275YqBPU != null) {
                    strA19 = AbstractC93734aB.A19("youtube_media_hash", abstractC187648sHA02.A00);
                    if (strA19.length() > 0) {
                        enumC32493FMl = (EnumC32493FMl) AbstractC93764aE.A0U(EnumC32493FMl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "youtube_media_type", abstractC187648sHA022.A00);
                        if (enumC32493FMl != null) {
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
