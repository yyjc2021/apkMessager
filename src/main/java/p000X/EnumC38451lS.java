package p000X;

/* renamed from: X.1lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC38451lS implements C49C {
    INTERN_FIELD_NAMES,
    CANONICALIZE_FIELD_NAMES,
    FAIL_ON_SYMBOL_HASH_OVERFLOW,
    USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING,
    CHARSET_DETECTION;

    public final boolean _defaultState = true;

    EnumC38451lS() {
    }

    @Override // p000X.C49C
    public boolean AQm() {
        return this._defaultState;
    }

    @Override // p000X.C49C
    public boolean AQn(int i) {
        return (i & (1 << ordinal())) != 0;
    }

    @Override // p000X.C49C
    public int Axv() {
        return 1 << ordinal();
    }
}
