package p000X;

/* renamed from: X.1lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC38761lx implements C4FX {
    READ_ENUM_KEYS_USING_INDEX,
    WRITE_ENUMS_TO_LOWERCASE;

    public final boolean _enabledByDefault = false;
    public final int _mask = 1 << ordinal();

    EnumC38761lx() {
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
        return 0;
    }

    @Override // p000X.C49C
    public int Axv() {
        return this._mask;
    }
}
