package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;

/* renamed from: X.1m0 */
/* loaded from: classes2.dex */
public final class C38791m0 extends C48W implements Serializable {
    public static final int A00;
    public static final C4MU A01 = new C38851m6();
    public static final long serialVersionUID = 1;
    public final C78103k0 _ctorDetector;
    public final C4MU _defaultPrettyPrinter;
    public final AbstractC78093jz _filterProvider;
    public final int _formatWriteFeatures;
    public final int _formatWriteFeaturesToChange;
    public final int _generatorFeatures;
    public final int _generatorFeaturesToChange;
    public final int _serFeatures;

    static {
        int iAxv = 0;
        for (Object obj : (Enum[]) EnumC38901mB.class.getEnumConstants()) {
            if (((C4Hu) obj).AQm()) {
                iAxv |= ((C4Hu) obj).Axv();
            }
        }
        A00 = iAxv;
    }

    public C38791m0(C38791m0 c38791m0, C38361lJ c38361lJ) {
        super(c38361lJ, c38791m0);
        this._serFeatures = c38791m0._serFeatures;
        this._filterProvider = null;
        this._defaultPrettyPrinter = c38791m0._defaultPrettyPrinter;
        this._ctorDetector = c38791m0._ctorDetector;
        this._generatorFeatures = c38791m0._generatorFeatures;
        this._generatorFeaturesToChange = c38791m0._generatorFeaturesToChange;
        this._formatWriteFeatures = c38791m0._formatWriteFeatures;
        this._formatWriteFeaturesToChange = c38791m0._formatWriteFeaturesToChange;
    }

    @Override // p000X.AbstractC63372to
    public C78103k0 A04() {
        C78103k0 c78103k0 = this._ctorDetector;
        return c78103k0 == null ? C78103k0.A00 : c78103k0;
    }

    @Override // p000X.C48W
    public /* bridge */ /* synthetic */ C48W A0C(C38361lJ c38361lJ) {
        return this._base == c38361lJ ? this : new C38791m0(this, c38361lJ);
    }

    public C38791m0 A0F(EnumC38901mB enumC38901mB) {
        int i = this._serFeatures;
        int i2 = i & (enumC38901mB._mask ^ (-1));
        if (i2 == i) {
            return this;
        }
        return new C38791m0(this, i2, this._generatorFeatures, this._generatorFeaturesToChange, this._formatWriteFeatures, this._formatWriteFeaturesToChange, this._mapperFeatures);
    }

    @NeverInline
    public /* bridge */ /* synthetic */ C48W A0G(long j) {
        return new C38791m0(this, this._serFeatures, this._generatorFeatures, this._generatorFeaturesToChange, this._formatWriteFeatures, this._formatWriteFeaturesToChange, j);
    }

    public void A0H(C4MK c4mk) {
        EnumC38901mB enumC38901mB = EnumC38901mB.INDENT_OUTPUT;
        int i = this._serFeatures;
        if ((enumC38901mB._mask & i) != 0 && c4mk.A00 == null) {
            C4MU c4muAKc = this._defaultPrettyPrinter;
            if (c4muAKc instanceof InterfaceC875345o) {
                c4muAKc = ((InterfaceC875345o) c4muAKc).AKc();
            }
            if (c4muAKc != null) {
                c4mk.A0x(c4muAKc);
            }
        }
        boolean z = (i & EnumC38901mB.WRITE_BIGDECIMAL_AS_PLAIN._mask) != 0;
        int i2 = this._generatorFeaturesToChange;
        if (i2 != 0 || z) {
            int i3 = this._generatorFeatures;
            if (z) {
                int i4 = EnumC38481lV.WRITE_BIGDECIMAL_AS_PLAIN._mask;
                i3 |= i4;
                i2 |= i4;
            }
            c4mk.A0s(i3, i2);
        }
        int i5 = this._formatWriteFeaturesToChange;
        if (i5 != 0) {
            c4mk.A0r(this._formatWriteFeatures, i5);
        }
    }

    public final boolean A0I(EnumC38901mB enumC38901mB) {
        return (enumC38901mB._mask & this._serFeatures) != 0;
    }

    public C38791m0(C38791m0 c38791m0, int i, int i2, int i3, int i4, int i5, long j) {
        super(c38791m0, j);
        this._serFeatures = i;
        this._filterProvider = null;
        this._defaultPrettyPrinter = c38791m0._defaultPrettyPrinter;
        this._ctorDetector = c38791m0._ctorDetector;
        this._generatorFeatures = i2;
        this._generatorFeaturesToChange = i3;
        this._formatWriteFeatures = i4;
        this._formatWriteFeaturesToChange = i5;
    }

    public C38791m0(C38361lJ c38361lJ, C38651lm c38651lm, C38781lz c38781lz, C38641ll c38641ll, C4Ud c4Ud, C38631lk c38631lk) {
        super(c38361lJ, c38651lm, c38781lz, c38641ll, c4Ud, c38631lk);
        this._serFeatures = A00;
        this._filterProvider = null;
        this._defaultPrettyPrinter = A01;
        this._ctorDetector = null;
        this._generatorFeatures = 0;
        this._generatorFeaturesToChange = 0;
        this._formatWriteFeatures = 0;
        this._formatWriteFeaturesToChange = 0;
    }
}
