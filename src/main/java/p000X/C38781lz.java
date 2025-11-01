package p000X;

import java.io.Serializable;

/* renamed from: X.1lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38781lz implements Serializable {
    public static final long serialVersionUID = 1;
    public final int _enabledFor1;
    public final int _enabledFor2;
    public final int _explicitFor1 = 0;
    public final int _explicitFor2 = 0;

    public C38781lz(int i, int i2) {
        this._enabledFor1 = i;
        this._enabledFor2 = i2;
    }

    public boolean A00(C4FX c4fx) {
        return c4fx.AQn(c4fx.ATI() != 0 ? this._enabledFor2 : this._enabledFor1);
    }
}
