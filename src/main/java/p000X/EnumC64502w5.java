package p000X;

/* renamed from: X.2w5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC64502w5 implements C49C {
    A01(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(1),
    /* JADX INFO: Fake field, exist only in values array */
    EF5(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF6(3),
    A03(4),
    A02(5);

    public final boolean _defaultState;
    public final EnumC38461lT _mappedFeature;
    public final int _mask;

    EnumC64502w5(int i) {
        this._mappedFeature = enumC38461lT;
        this._mask = enumC38461lT._mask;
        this._defaultState = enumC38461lT._defaultState;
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
