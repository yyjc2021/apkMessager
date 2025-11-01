package p000X;

/* loaded from: classes10.dex */
public enum PjG implements C49C {
    WRITE_MINIMAL_INTS(true),
    WRITE_TYPE_HEADER(false),
    LENIENT_UTF_ENCODING(false),
    STRINGREF(false),
    WRITE_MINIMAL_DOUBLES(false);

    public final boolean _defaultState;
    public final int _mask = 1 << ordinal();

    PjG(boolean z) {
        this._defaultState = z;
    }

    @Override // p000X.C49C
    public boolean AQm() {
        return this._defaultState;
    }

    @Override // p000X.C49C
    public boolean AQn(int i) {
        return (i & this._mask) != 0;
    }

    @Override // p000X.C49C
    public int Axv() {
        return this._mask;
    }
}
