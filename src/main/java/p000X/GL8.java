package p000X;

import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GL8 {
    public EnumC34141dR A00;
    public FLF A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;
    public boolean A08;
    public boolean A09;

    public GL8(AdditionalAction additionalAction) {
        this.A07 = AnonymousClass001.A0x();
        this.A01 = additionalAction.A01;
        this.A02 = additionalAction.A02;
        this.A03 = additionalAction.A03;
        this.A08 = additionalAction.A08;
        this.A09 = additionalAction.A09;
        this.A00 = additionalAction.A00;
        this.A04 = additionalAction.A04;
        this.A05 = additionalAction.A05;
        this.A06 = additionalAction.A06;
        this.A07 = C18N.A0y(additionalAction.A07);
    }

    public void A00(EnumC34141dR enumC34141dR) {
        this.A00 = enumC34141dR;
        C2N6.A07(enumC34141dR, "m4MIGIconName");
        if (this.A07.contains("m4MIGIconName")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A07);
        this.A07 = hashSetA0y;
        hashSetA0y.add("m4MIGIconName");
    }

    public void A01(FLF flf) {
        this.A01 = flf;
        C2N6.A07(flf, "actionType");
        if (this.A07.contains("actionType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A07);
        this.A07 = hashSetA0y;
        hashSetA0y.add("actionType");
    }

    public GL8() {
        this.A07 = AnonymousClass001.A0x();
        this.A03 = "";
        this.A05 = "";
    }
}
