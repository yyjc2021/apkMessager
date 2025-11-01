package p000X;

import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class P10 extends C0JW {
    public AudioStateManagerProxy A00;
    public MetaAiVoiceStateProxy A01;
    public C177288Ry A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public List A0A;
    public List A0B;
    public List A0C;
    public Function0 A0D;
    public Function0 A0E;
    public Function1 A0F;
    public boolean A0G;
    public boolean A0H;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P10) {
                P10 p10 = (P10) obj;
                if (!C24750yX.areEqual(this.A07, p10.A07) || !C24750yX.areEqual(this.A08, p10.A08) || !C24750yX.areEqual(this.A09, p10.A09) || !C24750yX.areEqual(this.A01, p10.A01) || !C24750yX.areEqual(this.A0D, p10.A0D) || !C24750yX.areEqual(this.A02, p10.A02) || !C24750yX.areEqual(this.A03, p10.A03) || !C24750yX.areEqual(this.A04, p10.A04) || !C24750yX.areEqual(this.A06, p10.A06) || !C24750yX.areEqual(this.A05, p10.A05) || !C24750yX.areEqual(this.A0A, p10.A0A) || !C24750yX.areEqual(this.A0C, p10.A0C) || !C24750yX.areEqual(this.A0F, p10.A0F) || this.A0H != p10.A0H || this.A0G != p10.A0G || !C24750yX.areEqual(this.A0E, p10.A0E) || !C24750yX.areEqual(this.A0B, p10.A0B) || !C24750yX.areEqual(this.A00, p10.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A0F, (((((((((((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A0D, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A09, AnonymousClass001.A04(this.A08, AbstractC93734aB.A03(this.A07)))))) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A0C)) * 31), this.A0H), this.A0G) + AnonymousClass001.A00(this.A0E)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A00)) * 31;
    }
}
