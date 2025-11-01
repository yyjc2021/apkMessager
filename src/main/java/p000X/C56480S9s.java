package p000X;

/* renamed from: X.S9s, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56480S9s extends EnumC56720STd {

    /* renamed from: $t */
    public final int f3315$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C56480S9s(AbstractC57226SjD abstractC57226SjD, int i) {
        String str;
        int i2;
        this.f3315$t = i;
        switch (i) {
            case 0:
                str = "LIST";
                i2 = 9;
                break;
            case 1:
                str = "NULL";
                i2 = 0;
                break;
            case 2:
                str = "STRUCT";
                i2 = 1;
                break;
            case 3:
                str = "INT";
                i2 = 2;
                break;
            case 4:
                str = "BIGINT";
                i2 = 3;
                break;
            case 5:
                str = "FLOAT4";
                i2 = 4;
                break;
            case 6:
                str = "FLOAT8";
                i2 = 5;
                break;
            case 7:
                str = "BIT";
                i2 = 6;
                break;
            case 8:
                str = "VARCHAR";
                i2 = 7;
                break;
            default:
                str = "VARBINARY";
                i2 = 8;
                break;
        }
        super(abstractC57226SjD, str, i2);
    }
}
