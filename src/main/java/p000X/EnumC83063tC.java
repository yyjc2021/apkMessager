package p000X;

/* renamed from: X.3tC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public enum EnumC83063tC implements C49C {
    CAN_WRITE_BINARY_NATIVELY,
    CAN_WRITE_FORMATTED_NUMBERS;

    public final boolean _defaultState = false;
    public final int _mask = 1 << ordinal();

    EnumC83063tC() {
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
