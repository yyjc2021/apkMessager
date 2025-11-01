package p000X;

/* renamed from: X.3tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public enum EnumC83083tE implements C49C {
    /* JADX INFO: Fake field, exist only in values array */
    EF5(0, true),
    /* JADX INFO: Fake field, exist only in values array */
    EF6(1, true),
    /* JADX INFO: Fake field, exist only in values array */
    EF7(2, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF8(3, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF9(4, true),
    A01(5, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF69(6, false);

    public final boolean _defaultState;
    public final EnumC38481lV _mappedFeature;
    public final int _mask = 1 << ordinal();

    EnumC83083tE(int i, boolean z) {
        this._defaultState = z;
        this._mappedFeature = enumC38481lV;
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
