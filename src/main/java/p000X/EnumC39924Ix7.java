package p000X;

/* renamed from: X.Ix7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39924Ix7 {
    A01("AT_TIME_OF_EVENT", 0),
    A02("FIVE_MINS_BEFORE", 300),
    A04("THIRTY_MINS_BEFORE", 1800),
    A03("ONE_HOUR_BEFORE", 3600),
    A05("TWO_HOUR_BEFORE", 7200),
    /* JADX INFO: Fake field, exist only in values array */
    EF86("ONE_DAY_BEFORE", 86400);

    public final int optionStringId;
    public final long timeInSecond;

    EnumC39924Ix7(String str, long j) {
        this.optionStringId = i;
        this.timeInSecond = j;
    }
}
