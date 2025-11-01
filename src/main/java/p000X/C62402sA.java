package p000X;

/* renamed from: X.2sA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62402sA extends EnumC31401Sp {

    /* renamed from: $t */
    public final int f160$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C62402sA(int i) {
        String str;
        int i2;
        this.f160$t = i;
        switch (i) {
            case 0:
                str = "PRE_INIT";
                i2 = 0;
                break;
            case 1:
                str = "START_INIT";
                i2 = 1;
                break;
            case 2:
                str = "INITIALIZING";
                i2 = 2;
                break;
            case 3:
                str = "READY";
                i2 = 3;
                break;
            case 4:
                str = "INITIALIZING_WITH_CLEAN_PENDING";
                i2 = 4;
                break;
            case 5:
                str = "START_CLEAN_UP";
                i2 = 5;
                break;
            case 6:
                str = "CLEANING";
                i2 = 6;
                break;
            case 7:
                str = "MAILBOX_ERROR";
                i2 = 7;
                break;
            default:
                str = "DESTROYED";
                i2 = 8;
                break;
        }
        super(str, i2);
    }

    public static IllegalStateException A00(Integer num, Object obj) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(" can't accept: ");
        switch (num.intValue()) {
            case 1:
                str = "MAILBOX_READY";
                break;
            case 2:
                str = "MAILBOX_HIT_ERROR";
                break;
            case 3:
                str = "CLEAN_UP";
                break;
            case 4:
                str = "CLEAN_UP_READY";
                break;
            default:
                str = "RUN_WITH_MAILBOX";
                break;
        }
        sb.append(str);
        return new IllegalStateException(sb.toString());
    }
}
