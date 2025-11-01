package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class JAF {
    public EnumC40032Iyw A00;
    public EnumC40033Iyx A01;
    public EnumC40033Iyx A02;
    public Function0 A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAF) {
                JAF jaf = (JAF) obj;
                if (this.A00 != jaf.A00 || this.A01 != jaf.A01 || this.A02 != jaf.A02 || !C24750yX.areEqual(this.A03, jaf.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A00))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiTextInputEndAddOnConfig(iconName=");
        sbA0k.append(this.A00);
        sbA0k.append(", backgroundColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", iconTintColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", onClick=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
