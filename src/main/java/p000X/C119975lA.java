package p000X;

/* renamed from: X.5lA */
/* loaded from: classes4.dex */
public final class C119975lA {
    public String A00;
    public String A01;
    public String A02;

    public static final String A00(C119975lA c119975lA, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_");
        sb.append(c119975lA.A01);
        String str2 = c119975lA.A00;
        if (str2 != null && str2.length() != 0) {
            sb.append("_sec:");
            sb.append(str2);
        }
        String str3 = c119975lA.A02;
        if (str3 != null && str3.length() != 0) {
            sb.append("_ter:");
            sb.append(str3);
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }
}
