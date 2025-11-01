package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.JnL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41775JnL {
    public final EnumC40032Iyw A00;
    public final EnumC40033Iyx A01;
    public final EnumC40033Iyx A02;
    public final EnumC40028Iys A03;
    public final CharSequence A04;
    public final Integer A05;
    public final String A06;
    public final Function2 A07;
    public final boolean A08;

    public C41775JnL(EnumC40032Iyw enumC40032Iyw, EnumC40033Iyx enumC40033Iyx, EnumC40033Iyx enumC40033Iyx2, EnumC40028Iys enumC40028Iys, CharSequence charSequence, Integer num, String str, Function2 function2, boolean z) {
        C24750yX.A0G(str, 2);
        this.A05 = num;
        this.A06 = str;
        this.A00 = enumC40032Iyw;
        this.A08 = z;
        this.A02 = enumC40033Iyx;
        this.A04 = charSequence;
        this.A03 = enumC40028Iys;
        this.A01 = enumC40033Iyx2;
        this.A07 = function2;
    }

    @NeverInline
    public static C41775JnL A00(EnumC40032Iyw enumC40032Iyw, CharSequence charSequence, Integer num, String str, Function2 function2) {
        return new C41775JnL(enumC40032Iyw, EnumC40033Iyx.A2O, EnumC40033Iyx.A2G, EnumC40028Iys.A0P, charSequence, num, str, function2, true);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41775JnL) {
                C41775JnL c41775JnL = (C41775JnL) obj;
                if (this.A05 != c41775JnL.A05 || !C24750yX.areEqual(this.A06, c41775JnL.A06) || this.A00 != c41775JnL.A00 || this.A08 != c41775JnL.A08 || this.A02 != c41775JnL.A02 || !C24750yX.areEqual(this.A04, c41775JnL.A04) || this.A03 != c41775JnL.A03 || this.A01 != c41775JnL.A01 || !C24750yX.areEqual(this.A07, c41775JnL.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A03, (AnonymousClass002.A03(this.A02, AbstractC56782gY.A01((AnonymousClass001.A04(this.A06, AbstractC41148Jcx.A00(this.A05) * 31) + AnonymousClass001.A00(this.A00)) * 31, this.A08)) + AnonymousClass001.A00(this.A04)) * 31)) + AbstractC93734aB.A02(this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiActionButtonConfig(buttonType=");
        sbA0k.append(AbstractC41148Jcx.A01(this.A05));
        sbA0k.append(", buttonAccessAbilityLabel=");
        sbA0k.append(this.A06);
        sbA0k.append(", buttonIconName=");
        sbA0k.append(this.A00);
        sbA0k.append(", isEnabled=");
        sbA0k.append(this.A08);
        sbA0k.append(", iconTintColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", buttonText=");
        sbA0k.append((Object) this.A04);
        sbA0k.append(", textType=");
        sbA0k.append(this.A03);
        sbA0k.append(", buttonTextColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", onClick=");
        return AnonymousClass001.A0a(this.A07, sbA0k);
    }
}
