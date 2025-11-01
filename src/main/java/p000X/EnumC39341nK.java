package p000X;

/* renamed from: X.1nK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC39341nK implements C49C {
    DUPLICATE_PROPERTIES,
    /* JADX INFO: Fake field, exist only in values array */
    SCALARS_AS_OBJECTS,
    UNTYPED_SCALARS,
    EXACT_FLOATS;

    public final boolean _defaultState = false;
    public final int _mask = 1 << ordinal();

    EnumC39341nK() {
    }

    @Override // p000X.C49C
    public boolean AQm() {
        return this._defaultState;
    }

    @Override // p000X.C49C
    public boolean AQn(int i) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C49C
    public int Axv() {
        return this._mask;
    }
}
