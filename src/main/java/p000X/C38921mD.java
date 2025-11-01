package p000X;

import java.io.Serializable;

/* renamed from: X.1mD */
/* loaded from: classes2.dex */
public final class C38921mD extends C48W implements Serializable {
    public static final int A00;
    public static final long serialVersionUID = 2;
    public final C38721lt _coercionConfigs;
    public final C78103k0 _ctorDetector;
    public final int _deserFeatures;
    public final int _formatReadFeatures;
    public final int _formatReadFeaturesToChange;
    public final C38941mF _nodeFactory;
    public final int _parserFeatures;
    public final int _parserFeaturesToChange;
    public final C78113k1 _problemHandlers;

    static {
        int iAxv = 0;
        for (Object obj : (Enum[]) EnumC38931mE.class.getEnumConstants()) {
            if (((C4Hu) obj).AQm()) {
                iAxv |= ((C4Hu) obj).Axv();
            }
        }
        A00 = iAxv;
    }

    public C38921mD(C38921mD c38921mD, C38361lJ c38361lJ) {
        super(c38361lJ, c38921mD);
        this._deserFeatures = c38921mD._deserFeatures;
        this._problemHandlers = c38921mD._problemHandlers;
        this._nodeFactory = c38921mD._nodeFactory;
        this._coercionConfigs = c38921mD._coercionConfigs;
        this._ctorDetector = c38921mD._ctorDetector;
        this._parserFeatures = c38921mD._parserFeatures;
        this._parserFeaturesToChange = c38921mD._parserFeaturesToChange;
        this._formatReadFeatures = c38921mD._formatReadFeatures;
        this._formatReadFeaturesToChange = c38921mD._formatReadFeaturesToChange;
    }

    @Override // p000X.AbstractC63372to
    public C78103k0 A04() {
        C78103k0 c78103k0 = this._ctorDetector;
        return c78103k0 == null ? C78103k0.A00 : c78103k0;
    }

    @Override // p000X.C48W
    public /* bridge */ /* synthetic */ C48W A0C(C38361lJ c38361lJ) {
        return this._base == c38361lJ ? this : new C38921mD(this, c38361lJ);
    }

    public C38421lP A0F(AbstractC38111ku abstractC38111ku) {
        C38421lP c38421lPA01 = C63352tm.A01(abstractC38111ku, this);
        if (c38421lPA01 != null) {
            return c38421lPA01;
        }
        C38421lP c38421lPA00 = C63352tm.A00(abstractC38111ku, this);
        return c38421lPA00 == null ? new C38421lP(C63352tm.A03(abstractC38111ku, this, this, false)) : c38421lPA00;
    }

    public final boolean A0G(EnumC38931mE enumC38931mE) {
        return (enumC38931mE._mask & this._deserFeatures) != 0;
    }

    public C38921mD(C38361lJ c38361lJ, C38721lt c38721lt, C38651lm c38651lm, C38781lz c38781lz, C38641ll c38641ll, C4Ud c4Ud, C38631lk c38631lk) {
        super(c38361lJ, c38651lm, c38781lz, c38641ll, c4Ud, c38631lk);
        this._deserFeatures = A00;
        this._problemHandlers = null;
        this._nodeFactory = C38941mF.A00;
        this._ctorDetector = null;
        this._coercionConfigs = c38721lt;
        this._parserFeatures = 0;
        this._parserFeaturesToChange = 0;
        this._formatReadFeatures = 0;
        this._formatReadFeaturesToChange = 0;
    }

    public C38921mD(C38921mD c38921mD, int i, int i2, int i3, int i4, int i5, long j) {
        super(c38921mD, j);
        this._deserFeatures = i;
        this._problemHandlers = c38921mD._problemHandlers;
        this._nodeFactory = c38921mD._nodeFactory;
        this._coercionConfigs = c38921mD._coercionConfigs;
        this._ctorDetector = c38921mD._ctorDetector;
        this._parserFeatures = i2;
        this._parserFeaturesToChange = i3;
        this._formatReadFeatures = i4;
        this._formatReadFeaturesToChange = i5;
    }
}
