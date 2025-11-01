package p000X;

import android.util.SparseArray;

/* renamed from: X.5mV */
/* loaded from: classes4.dex */
public final class C120675mV implements InterfaceC75743dY {
    public final C45441zC A00;
    public final Integer A01;

    public C120675mV(C45441zC c45441zC, Integer num) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(c45441zC, 2);
        this.A01 = num;
        this.A00 = c45441zC;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "ALPHA";
            case 1:
                return "BACKGROUND_COLOR";
            case 2:
                return "BACKGROUND_DRAWABLE";
            case 3:
                return "ELEVATION";
            case 4:
                return "FOREGROUND";
            case 5:
                return "ROTATION";
            case 6:
                return "ROTATION_X";
            case 7:
                return "ROTATION_Y";
            case 8:
                return "SCALE_X";
            case 9:
                return "SCALE_Y";
            case 10:
                return "TRANSLATION_X";
            default:
                return "TRANSLATION_Y";
        }
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        int i = 1;
        C24750yX.A0G(anonymousClass205, 1);
        SparseArray sparseArray = anonymousClass205.A05;
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            anonymousClass205.A05 = sparseArray;
        }
        switch (this.A01.intValue()) {
            case 0:
                break;
            case 1:
                i = 8;
                break;
            case 2:
                i = 12;
                break;
            case 3:
                i = 7;
                break;
            case 4:
                i = 13;
                break;
            case 5:
                i = 9;
                break;
            case 6:
                i = 10;
                break;
            case 7:
                i = 11;
                break;
            case 8:
                i = 5;
                break;
            case 9:
                i = 6;
                break;
            case 10:
                i = 2;
                break;
            default:
                i = 3;
                break;
        }
        sparseArray.put(i, this.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C120675mV) {
                C120675mV c120675mV = (C120675mV) obj;
                if (this.A01 != c120675mV.A01 || !C24750yX.areEqual(this.A00, c120675mV.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return C18N.A07(this.A00, C18Q.A03(num, A00(num)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DynamicStyleItem(field=");
        sbA0k.append(A00(this.A01));
        sbA0k.append(", value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
