package p000X;

/* loaded from: classes10.dex */
public final class QLN {
    public final EnumC52241Phl A00(String str) {
        EnumC52241Phl enumC52241Phl;
        InterfaceC09250Jq interfaceC09250JqA01;
        EnumC52241Phl[] enumC52241PhlArrValues = EnumC52241Phl.values();
        int length = enumC52241PhlArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC52241Phl = EnumC52241Phl.A1D;
                break;
            }
            enumC52241Phl = enumC52241PhlArrValues[i];
            if (C24750yX.areEqual(enumC52241Phl.analyticsName, str)) {
                break;
            }
            i++;
        }
        if (enumC52241Phl == EnumC52241Phl.A1D) {
            C1BN.A0A();
            if (C18N.A1X(C1CO.A03(), 72343415521617850L) && (interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("invalid_composer_source_screen", "ComposerSourceScreen")) != null) {
                interfaceC09250JqA01.A8c("composer_source_screen_value", str);
                interfaceC09250JqA01.report();
            }
        }
        return enumC52241Phl;
    }
}
