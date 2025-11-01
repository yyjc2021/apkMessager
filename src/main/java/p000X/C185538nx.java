package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8nx */
/* loaded from: classes5.dex */
public final class C185538nx extends C0JW {
    public final Function0 A00;
    public final Function0 A01;
    public final Function0 A02;
    public final Function0 A03;
    public final Function0 A04;
    public final Function0 A05;
    public final Function1 A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C185538nx(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function1 function1, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.A09 = z;
        this.A08 = z2;
        this.A0A = z3;
        this.A0D = z4;
        this.A01 = function0;
        this.A0B = z5;
        this.A07 = z6;
        this.A05 = function02;
        this.A00 = function03;
        this.A0E = true;
        this.A03 = function04;
        this.A06 = function1;
        this.A02 = function05;
        this.A04 = function06;
        this.A0F = z7;
        this.A0C = z8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C185538nx) {
                C185538nx c185538nx = (C185538nx) obj;
                if (this.A09 != c185538nx.A09 || this.A08 != c185538nx.A08 || this.A0A != c185538nx.A0A || this.A0D != c185538nx.A0D || !C24750yX.areEqual(this.A01, c185538nx.A01) || this.A0B != c185538nx.A0B || this.A07 != c185538nx.A07 || !C24750yX.areEqual(this.A05, c185538nx.A05) || !C24750yX.areEqual(this.A00, c185538nx.A00) || this.A0E != c185538nx.A0E || !C24750yX.areEqual(this.A03, c185538nx.A03) || !C24750yX.areEqual(this.A06, c185538nx.A06) || !C24750yX.areEqual(this.A02, c185538nx.A02) || !C24750yX.areEqual(this.A04, c185538nx.A04) || this.A0F != c185538nx.A0F || this.A0C != c185538nx.A0C) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A05, AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A09), this.A08), this.A0A), this.A0D)) + AbstractC56782gY.A00()) * 31 * 31, this.A0B), this.A07))), this.A0E))))), this.A0F) * 31, this.A0C);
    }

    public C185538nx() {
        this(C21718AYf.A00, C21719AYg.A00, C21720AYh.A00, C21721AYi.A00, C21722AYj.A00, C21723AYk.A00, C21812Aan.A00, true, false, false, true, true, false, false, false);
    }
}
