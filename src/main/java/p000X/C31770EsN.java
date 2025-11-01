package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.EsN */
/* loaded from: classes7.dex */
public final class C31770EsN extends C0JW {
    public int A00;
    public String A01;
    public List A02;
    public Integer[] A03;
    public String[] A04;
    public String[] A05;

    public /* synthetic */ C31770EsN(String str, List list, DefaultConstructorMarker defaultConstructorMarker, Integer[] numArr, String[] strArr, String[] strArr2, int i, int i2) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Integer numA0r = AbstractC22354AkF.A0r();
        this.A02 = arrayListA0t;
        this.A00 = 0;
        this.A03 = new Integer[]{numA0r, numA0r, numA0r, numA0r};
        this.A04 = new String[]{"", "", "", ""};
        this.A05 = new String[]{"", "", "", ""};
        this.A01 = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C34323GIe c34323GIe, C31770EsN c31770EsN, int i, int i2) {
        String[] strArr;
        String str;
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(c31770EsN.A02);
        arrayListA0g.set(c31770EsN.A00, c34323GIe);
        c31770EsN.A02 = arrayListA0g;
        if (i != -1 || i2 < 0) {
            strArr = c31770EsN.A05;
            str = "";
        } else {
            strArr = c31770EsN.A05;
            if (i2 < strArr.length && c34323GIe.A00 == C0RG.A15) {
                str = c34323GIe.A01;
            }
        }
        strArr[i2] = str;
    }

    public final void A01() {
        Integer numA0r = AbstractC22354AkF.A0r();
        this.A03 = new Integer[]{numA0r, numA0r, numA0r, numA0r};
        this.A04 = new String[]{"", "", "", ""};
        this.A05 = new String[]{"", "", "", ""};
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31770EsN) {
                C31770EsN c31770EsN = (C31770EsN) obj;
                if (!C24750yX.areEqual(this.A02, c31770EsN.A02) || this.A00 != c31770EsN.A00 || !C24750yX.areEqual(this.A03, c31770EsN.A03) || !C24750yX.areEqual(this.A04, c31770EsN.A04) || !C24750yX.areEqual(this.A05, c31770EsN.A05) || !C24750yX.areEqual(this.A01, c31770EsN.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, (((((((C18N.A06(this.A02) + this.A00) * 31) + Arrays.hashCode(this.A03)) * 31) + Arrays.hashCode(this.A04)) * 31) + Arrays.hashCode(this.A05)) * 31);
    }

    public C31770EsN() {
        this(null, null, null, null, null, null, 0, 63);
    }
}
