package p000X;

/* renamed from: X.39S, reason: invalid class name */
/* loaded from: classes2.dex */
public enum C39S implements C49C {
    /* JADX INFO: Fake field, exist only in values array */
    EF3(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(1),
    /* JADX INFO: Fake field, exist only in values array */
    EF5(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF6(3),
    /* JADX INFO: Fake field, exist only in values array */
    EF7(4),
    /* JADX INFO: Fake field, exist only in values array */
    EF8(5),
    /* JADX INFO: Fake field, exist only in values array */
    EF9(6),
    A02(7),
    A01(8),
    A03(9),
    /* JADX INFO: Fake field, exist only in values array */
    EF116(10),
    /* JADX INFO: Fake field, exist only in values array */
    EF127(11),
    /* JADX INFO: Fake field, exist only in values array */
    EF138(12);

    public final EnumC38461lT _mappedFeature;
    public final boolean _defaultState = false;
    public final int _mask = 1 << ordinal();

    C39S(int i) {
        this._mappedFeature = enumC38461lT;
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
