package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.636 */
/* loaded from: classes4.dex */
public final class AnonymousClass636 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ AnonymousClass636[] A01;
    public static final AnonymousClass636 A02;
    public static final AnonymousClass636 A03;
    public static final AnonymousClass636 A04;
    public static final AnonymousClass636 A05;
    public static final AnonymousClass636 A06;
    public static final AnonymousClass636 A07;
    public static final AnonymousClass636 A08;
    public static final AnonymousClass636 A09;
    public static final AnonymousClass636 A0A;
    public String momentTypeString = "";

    static {
        AnonymousClass636 anonymousClass636 = new AnonymousClass636("NONE", 0);
        A09 = anonymousClass636;
        AnonymousClass636 anonymousClass6362 = new AnonymousClass636("MOTHERS_DAY", 1);
        A07 = anonymousClass6362;
        AnonymousClass636 anonymousClass6363 = new AnonymousClass636("FATHERS_DAY", 2);
        A02 = anonymousClass6363;
        AnonymousClass636 anonymousClass6364 = new AnonymousClass636("GRADUATION", 3);
        A06 = anonymousClass6364;
        AnonymousClass636 anonymousClass6365 = new AnonymousClass636("NATIONAL_SELFIE", 4);
        A08 = anonymousClass6365;
        AnonymousClass636 anonymousClass6366 = new AnonymousClass636("PH_INDEPENDENCE_DAY", 5);
        A0A = anonymousClass6366;
        AnonymousClass636 anonymousClass6367 = new AnonymousClass636("FOURTH_OF_JULY", 6);
        A03 = anonymousClass6367;
        AnonymousClass636 anonymousClass6368 = new AnonymousClass636("FRIENDSHIP_DAY", 7);
        A04 = anonymousClass6368;
        AnonymousClass636 anonymousClass6369 = new AnonymousClass636("FROM_SERVER", 8);
        A05 = anonymousClass6369;
        AnonymousClass636[] anonymousClass636Arr = {anonymousClass636, anonymousClass6362, anonymousClass6363, anonymousClass6364, anonymousClass6365, anonymousClass6366, anonymousClass6367, anonymousClass6368, anonymousClass6369};
        A01 = anonymousClass636Arr;
        A00 = AbstractC269016z.A00(anonymousClass636Arr);
    }

    public AnonymousClass636(String str, int i) {
        super(str, i);
        this.momentTypeString = "";
    }

    public static AnonymousClass636 valueOf(String str) {
        return (AnonymousClass636) Enum.valueOf(AnonymousClass636.class, str);
    }

    public static AnonymousClass636[] values() {
        return (AnonymousClass636[]) A01.clone();
    }

    public final Integer A00() {
        String str = this.momentTypeString;
        for (Integer num : C0RG.A00(2)) {
            if (C24750yX.areEqual(AbstractC156457Vf.A00(num), str)) {
                return num;
            }
        }
        return C0RG.A00;
    }
}
