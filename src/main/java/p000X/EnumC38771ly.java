package p000X;

/* renamed from: X.1ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC38771ly implements C4FX {
    READ_NULL_PROPERTIES(true),
    WRITE_NULL_PROPERTIES(true),
    WRITE_PROPERTIES_SORTED(false),
    STRIP_TRAILING_BIGDECIMAL_ZEROES(true),
    FAIL_ON_NAN_TO_BIG_DECIMAL_COERCION(false);

    public final boolean _enabledByDefault;
    public final int _mask = 1 << ordinal();

    EnumC38771ly(boolean z) {
        this._enabledByDefault = z;
    }

    @Override // p000X.C49C
    public boolean AQm() {
        return this._enabledByDefault;
    }

    @Override // p000X.C49C
    public boolean AQn(int i) {
        return (i & this._mask) != 0;
    }

    @Override // p000X.C4FX
    public int ATI() {
        return 1;
    }

    @Override // p000X.C49C
    public int Axv() {
        return this._mask;
    }
}
