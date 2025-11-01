package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.8bY */
/* loaded from: classes5.dex */
public abstract class EnumC179168bY extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC179168bY[] A01;
    public static final EnumC179168bY A02;
    public static final EnumC179168bY A03;
    public static final EnumC179168bY A04;
    public static final EnumC179168bY A05;
    public static final EnumC179168bY A06;
    public static final EnumC179168bY A07;
    public static final EnumC179168bY A08;

    static {
        C179178bZ c179178bZ = new EnumC179168bY() { // from class: X.8bZ
        };
        A07 = c179178bZ;
        C179188ba c179188ba = new EnumC179168bY() { // from class: X.8ba
        };
        A06 = c179188ba;
        C179198bb c179198bb = new EnumC179168bY() { // from class: X.8bb
        };
        A03 = c179198bb;
        C179208bc c179208bc = new EnumC179168bY() { // from class: X.8bc
        };
        A05 = c179208bc;
        C179218bd c179218bd = new EnumC179168bY() { // from class: X.8bd
        };
        A08 = c179218bd;
        C179228be c179228be = new EnumC179168bY() { // from class: X.8be
        };
        A02 = c179228be;
        C179238bf c179238bf = new EnumC179168bY() { // from class: X.8bf
        };
        A04 = c179238bf;
        EnumC179168bY[] enumC179168bYArr = {c179178bZ, c179188ba, c179198bb, c179208bc, c179218bd, c179228be, c179238bf};
        A01 = enumC179168bYArr;
        A00 = AbstractC269016z.A00(enumC179168bYArr);
    }

    public EnumC179168bY(String str, int i) {
        super(str, i);
    }

    public int A00(Integer num) {
        int iIntValue;
        if (this instanceof C179228be) {
            return 2132018276;
        }
        if (this instanceof C179218bd) {
            return 2132032891;
        }
        if (this instanceof C179178bZ) {
            return 2132030078;
        }
        if (this instanceof C179188ba) {
            return 2132026889;
        }
        if (this instanceof C179208bc) {
            return 2132022519;
        }
        if (this instanceof C179238bf) {
            return 2132022516;
        }
        if (num == null || (iIntValue = num.intValue()) == -1) {
            return 2132018576;
        }
        if (iIntValue == 0) {
            return 2132018577;
        }
        if (iIntValue == 1) {
            return 2132018578;
        }
        throw C18N.A16();
    }

    public EnumC78663l7 A01() {
        if (!(this instanceof C179228be)) {
            if (!(this instanceof C179218bd)) {
                if (!(this instanceof C179178bZ) && !(this instanceof C179188ba) && !(this instanceof C179208bc)) {
                    if (this instanceof C179238bf) {
                        return null;
                    }
                }
            }
            return EnumC78663l7.A0T;
        }
        return EnumC78663l7.A0i;
    }

    public Integer A02() {
        if (!(this instanceof C179218bd)) {
            if ((this instanceof C179178bZ) || (this instanceof C179188ba)) {
                return null;
            }
            if (!(this instanceof C179208bc) && ((this instanceof C179238bf) || !(this instanceof C179198bb))) {
                return null;
            }
        }
        return 2132035407;
    }
}
