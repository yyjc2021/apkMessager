package p000X;

/* renamed from: X.2Qp */
/* loaded from: classes2.dex */
public final class C51672Qp {
    public String A00;
    public String A01;

    public static boolean A00(C51672Qp c51672Qp) {
        String str = EEG.A0A.sourceName;
        String str2 = c51672Qp.A01;
        return str.equals(str2) || EEG.A0C.sourceName.equals(str2) || EEG.A0K.sourceName.equals(str2) || EEG.A0I.sourceName.equals(str2) || EEG.A0F.sourceName.equals(str2) || EEG.A0G.sourceName.equals(str2);
    }

    public static boolean A01(C51672Qp c51672Qp) {
        String str = EEG.A0B.sourceName;
        String str2 = c51672Qp.A01;
        return str.equals(str2) || EEG.A0J.sourceName.equals(str2) || EEG.A08.sourceName.equals(str2) || EEG.A0H.sourceName.equals(str2);
    }
}
