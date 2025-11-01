package p000X;

/* renamed from: X.5Rl, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5Rl {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void A00(InterfaceC163647kn interfaceC163647kn) {
        String str;
        String strBFa = interfaceC163647kn.BFa();
        switch (strBFa.hashCode()) {
            case -1149187101:
                str = "SUCCESS";
                break;
            case -1031784143:
                str = "CANCELLED";
                break;
            case -960575498:
                str = "DATA_NOT_EXIST";
                break;
            case 66247144:
                if (strBFa.equals("ERROR")) {
                    C06D.A02(interfaceC163647kn.Ans());
                    return;
                }
                throw AnonymousClass001.A0T("Unknown status");
            case 1054633244:
                str = "LOADING";
                break;
            default:
                throw AnonymousClass001.A0T("Unknown status");
        }
        if (strBFa.equals(str)) {
            return;
        }
        throw AnonymousClass001.A0T("Unknown status");
    }
}
