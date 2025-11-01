package p000X;

/* renamed from: X.P7i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51867P7i extends C4XP {
    public Class _scope;

    @Override // p000X.C4XP
    public boolean A02(C4XP c4xp) {
        if (this instanceof C51864P7f) {
            C51864P7f c51864P7f = (C51864P7f) this;
            if (c4xp.getClass() != c51864P7f.getClass()) {
                return false;
            }
            C51864P7f c51864P7f2 = (C51864P7f) c4xp;
            if (c51864P7f2._scope != c51864P7f._scope || c51864P7f2._property != c51864P7f._property) {
                return false;
            }
        } else if (c4xp.getClass() != getClass() || ((AbstractC51867P7i) c4xp)._scope != this._scope) {
            return false;
        }
        return true;
    }
}
