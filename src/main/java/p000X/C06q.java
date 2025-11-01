package p000X;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;

/* renamed from: X.06q */
/* loaded from: classes.dex */
public final class C06q extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C06q[] A01;
    public static final C06q A02;
    public static final C06q A03;
    public static final C06q A04;
    public static final C06q A05;
    public static final C06q A06;
    public static final C06q A07;
    public static final C06q A08;
    public final TimeUnit timeUnit;

    static {
        C06q c06q = new C06q("NANOSECONDS", TimeUnit.NANOSECONDS, 0);
        A07 = c06q;
        C06q c06q2 = new C06q("MICROSECONDS", TimeUnit.MICROSECONDS, 1);
        A04 = c06q2;
        C06q c06q3 = new C06q("MILLISECONDS", TimeUnit.MILLISECONDS, 2);
        A05 = c06q3;
        C06q c06q4 = new C06q("SECONDS", TimeUnit.SECONDS, 3);
        A08 = c06q4;
        C06q c06q5 = new C06q("MINUTES", TimeUnit.MINUTES, 4);
        A06 = c06q5;
        C06q c06q6 = new C06q("HOURS", TimeUnit.HOURS, 5);
        A03 = c06q6;
        C06q c06q7 = new C06q("DAYS", TimeUnit.DAYS, 6);
        A02 = c06q7;
        C06q[] c06qArr = {c06q, c06q2, c06q3, c06q4, c06q5, c06q6, c06q7};
        A01 = c06qArr;
        A00 = AbstractC269016z.A00(c06qArr);
    }

    public static C06q valueOf(String str) {
        return (C06q) Enum.valueOf(C06q.class, str);
    }

    public static C06q[] values() {
        return (C06q[]) A01.clone();
    }

    public C06q(String str, TimeUnit timeUnit, int i) {
        super(str, i);
        this.timeUnit = timeUnit;
    }
}
