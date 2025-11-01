package p000X;

/* loaded from: classes9.dex */
public enum MLL implements OVO {
    /* JADX INFO: Fake field, exist only in values array */
    RS256(-257),
    /* JADX INFO: Fake field, exist only in values array */
    RS384(-258),
    /* JADX INFO: Fake field, exist only in values array */
    RS512(-259),
    LEGACY_RS1(-262),
    /* JADX INFO: Fake field, exist only in values array */
    PS256(-37),
    /* JADX INFO: Fake field, exist only in values array */
    PS384(-38),
    /* JADX INFO: Fake field, exist only in values array */
    PS512(-39),
    RS1(-65535);

    public final int zzb;

    MLL(int i) {
        this.zzb = i;
    }

    @Override // p000X.OVO
    public int AYW() {
        return this.zzb;
    }
}
