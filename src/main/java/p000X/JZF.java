package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZF {
    public InterfaceC44171KsF A00;
    public String A01;
    public String A02;
    public boolean A03;

    @NeverInline
    public static final JZF A00(InterfaceC44171KsF interfaceC44171KsF, String str, String str2, boolean z) {
        C24750yX.A0G(str2, 3);
        JZF jzf = new JZF();
        jzf.A00 = interfaceC44171KsF;
        jzf.A01 = str;
        jzf.A02 = str2;
        jzf.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jzf;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZF) {
                JZF jzf = (JZF) obj;
                if (!C24750yX.areEqual(this.A00, jzf.A00) || !C24750yX.areEqual(this.A01, jzf.A01) || !C24750yX.areEqual(this.A02, jzf.A02) || this.A03 != jzf.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A02, AbstractC36435HSq.A0C(C18N.A06(this.A00), C18P.A05(this.A01))), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineNullStateUiState(typeaheadContent=");
        sbA0k.append(this.A00);
        sbA0k.append(", eyebrowText=");
        sbA0k.append(this.A01);
        AbstractC36440HSv.A1S(sbA0k, ", emphasizedText=");
        sbA0k.append(", promptBarPlaceholder=");
        sbA0k.append(this.A02);
        sbA0k.append(", alwaysShowPromptBarGenerateButton=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
