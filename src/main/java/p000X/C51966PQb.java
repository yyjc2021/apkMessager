package p000X;

/* renamed from: X.PQb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51966PQb extends PPK implements InterfaceC55582Rkp {
    public static final C51966PQb DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 1;
    public static volatile InterfaceC55583Rkq PARSER = null;
    public static final int TAG_SIZE_FIELD_NUMBER = 2;
    public int hash_;
    public int tagSize_;

    static {
        C51966PQb c51966PQb = new C51966PQb();
        DEFAULT_INSTANCE = c51966PQb;
        PPK.A08(c51966PQb, C51966PQb.class);
    }

    public PjJ A0H() {
        int i = this.hash_;
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? PjJ.UNRECOGNIZED : PjJ.SHA224 : PjJ.SHA512 : PjJ.SHA256 : PjJ.SHA384 : PjJ.SHA1 : PjJ.UNKNOWN_HASH;
    }
}
