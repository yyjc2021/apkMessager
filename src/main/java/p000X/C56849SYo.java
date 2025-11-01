package p000X;

/* renamed from: X.SYo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56849SYo extends Exception {
    public final Integer attemptsRemaining;
    public final Integer loginTimeoutRemainingSecs;
    public final Integer vestaErrorCode;

    public C56849SYo(Integer num, Integer num2, Integer num3, String str) {
        super(str);
        this.vestaErrorCode = num;
        this.attemptsRemaining = num2;
        this.loginTimeoutRemainingSecs = num3;
    }
}
