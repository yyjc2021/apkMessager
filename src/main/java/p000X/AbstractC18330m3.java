package p000X;

/* renamed from: X.0m3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18330m3 {
    public static final C03L A00;

    static {
        String strA0Z = AbstractC10760Rg.A0Z("[eE][+-]?", "(\\p{Digit}+)");
        String strA14 = AbstractC10760Rg.A14("(0[xX]", "(\\p{XDigit}+)", "(\\.)?)|(0[xX]", "(\\p{XDigit}+)", "?(\\.)", "(\\p{XDigit}+)", ')');
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        sbA0k.append("(\\p{Digit}+)");
        sbA0k.append("(\\.)?(");
        sbA0k.append("(\\p{Digit}+)");
        sbA0k.append("?)(");
        sbA0k.append(strA0Z);
        sbA0k.append(")?)|(\\.(");
        sbA0k.append("(\\p{Digit}+)");
        sbA0k.append(")(");
        sbA0k.append(strA0Z);
        sbA0k.append(")?)|((");
        sbA0k.append(strA14);
        sbA0k.append(")[pP][+-]?");
        sbA0k.append("(\\p{Digit}+)");
        A00 = new C03L(AbstractC10760Rg.A0k("[\\x00-\\x20]*[+-]?(NaN|Infinity|((", AnonymousClass001.A0g(sbA0k, ')'), ")[fFdD]?))[\\x00-\\x20]*"));
    }
}
