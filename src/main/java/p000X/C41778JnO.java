package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JnO */
/* loaded from: classes8.dex */
public final class C41778JnO {
    public final int A00;
    public final EnumC40032Iyw A01;
    public final EnumC40032Iyw A02;
    public final EnumC40033Iyx A03;
    public final EnumC40033Iyx A04;
    public final EnumC40029Iyt A05;
    public final EnumC40030Iyu A06;
    public final EnumC40028Iys A07;
    public final CharSequence A08;
    public final Integer A09;
    public final Function1 A0A;

    @NeverInline
    public C41778JnO(EnumC40032Iyw enumC40032Iyw, EnumC40032Iyw enumC40032Iyw2, EnumC40033Iyx enumC40033Iyx, EnumC40033Iyx enumC40033Iyx2, EnumC40029Iyt enumC40029Iyt, EnumC40030Iyu enumC40030Iyu, EnumC40028Iys enumC40028Iys, CharSequence charSequence, Integer num, Function1 function1, int i) {
        C24750yX.A0J(enumC40032Iyw, enumC40033Iyx);
        C24750yX.A0G(num, 5);
        this.A00 = i;
        this.A01 = enumC40032Iyw;
        this.A04 = enumC40033Iyx;
        this.A03 = enumC40033Iyx2;
        this.A09 = num;
        this.A07 = enumC40028Iys;
        this.A08 = charSequence;
        this.A0A = function1;
        this.A02 = enumC40032Iyw2;
        this.A05 = enumC40029Iyt;
        this.A06 = enumC40030Iyu;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41778JnO) {
                C41778JnO c41778JnO = (C41778JnO) obj;
                if (this.A00 != c41778JnO.A00 || this.A01 != c41778JnO.A01 || this.A04 != c41778JnO.A04 || this.A03 != c41778JnO.A03 || this.A09 != c41778JnO.A09 || !C24750yX.areEqual(this.A08, c41778JnO.A08) || !C24750yX.areEqual(this.A0A, c41778JnO.A0A) || this.A02 != c41778JnO.A02 || this.A05 != c41778JnO.A05 || this.A06 != c41778JnO.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A0A, (AnonymousClass002.A03(this.A07, (((AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A01, this.A00 * 31)) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC41148Jcx.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A02(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiNavigationButtonConfig(buttonAccessAbilityLabelResId=");
        sbA0k.append(this.A00);
        sbA0k.append(", buttonIconName=");
        sbA0k.append(this.A01);
        sbA0k.append(", iconTintColor=");
        sbA0k.append(this.A04);
        sbA0k.append(", iconButtonBackgroundColor=");
        sbA0k.append(this.A03);
        sbA0k.append(", buttonType=");
        sbA0k.append(AbstractC41148Jcx.A01(this.A09));
        sbA0k.append(", textType=");
        sbA0k.append(this.A07);
        sbA0k.append(", buttonText=");
        sbA0k.append((Object) this.A08);
        sbA0k.append(", onClick=");
        sbA0k.append(this.A0A);
        sbA0k.append(", rtlButtonIconName=");
        sbA0k.append(this.A02);
        sbA0k.append(", navigationButtonSize=");
        sbA0k.append(this.A05);
        sbA0k.append(", navigationButtonPadding=");
        return AnonymousClass001.A0a(this.A06, sbA0k);
    }

    public C41778JnO() {
        this(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026375);
    }
}
