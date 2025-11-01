package p000X;

import java.io.Serializable;

/* renamed from: X.1m6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38851m6 implements C4MU, InterfaceC875345o, Serializable {
    public static final long serialVersionUID = 1;
    public transient int A00;
    public String _arrayEmptySeparator;
    public InterfaceC76293eu _arrayIndenter;
    public String _arrayValueSeparator;
    public String _objectEmptySeparator;
    public String _objectEntrySeparator;
    public String _objectFieldValueSeparatorWithSpaces;
    public InterfaceC76293eu _objectIndenter;
    public AnonymousClass447 _rootSeparator;
    public C38861m7 _separators;

    @Deprecated
    public boolean _spacesInObjectEntries;

    static {
        C38501lX c38501lX = C38491lW.A01;
    }

    public C38851m6() {
        C38861m7 c38861m7 = C4MU.A01;
        this._arrayIndenter = C38881m9.A00;
        this._objectIndenter = C38891mA.A00;
        this._spacesInObjectEntries = true;
        this._separators = c38861m7;
        String str = c38861m7.rootSeparator;
        this._rootSeparator = str == null ? null : new C38491lW(str);
        EnumC38871m8 enumC38871m8 = c38861m7.objectFieldValueSpacing;
        this._objectFieldValueSeparatorWithSpaces = AbstractC10760Rg.A0b(enumC38871m8.spacesBefore, enumC38871m8.spacesAfter, c38861m7.objectFieldValueSeparator);
        EnumC38871m8 enumC38871m82 = c38861m7.objectEntrySpacing;
        this._objectEntrySeparator = AbstractC10760Rg.A0b(enumC38871m82.spacesBefore, enumC38871m82.spacesAfter, c38861m7.objectEntrySeparator);
        this._objectEmptySeparator = c38861m7.objectEmptySeparator;
        EnumC38871m8 enumC38871m83 = c38861m7.arrayValueSpacing;
        this._arrayValueSeparator = AbstractC10760Rg.A0b(enumC38871m83.spacesBefore, enumC38871m83.spacesAfter, c38861m7.arrayValueSeparator);
        this._arrayEmptySeparator = c38861m7.arrayEmptySeparator;
    }

    @Override // p000X.C4MU
    public void AB8(C4MK c4mk) {
        this._arrayIndenter.DMO(c4mk, this.A00);
    }

    @Override // p000X.C4MU
    public void ABE(C4MK c4mk) {
        this._objectIndenter.DMO(c4mk, this.A00);
    }

    @Override // p000X.InterfaceC875345o
    public /* bridge */ /* synthetic */ C38851m6 AKc() {
        Class<?> cls = getClass();
        if (cls != C38851m6.class) {
            throw C18O.A0X("Failed `createInstance()`: ", cls.getName(), " does not override method; it has to");
        }
        C38851m6 c38851m6 = new C38851m6();
        c38851m6._arrayIndenter = C38881m9.A00;
        c38851m6._objectIndenter = C38891mA.A00;
        c38851m6._spacesInObjectEntries = true;
        c38851m6._rootSeparator = this._rootSeparator;
        c38851m6._arrayIndenter = this._arrayIndenter;
        c38851m6._objectIndenter = this._objectIndenter;
        c38851m6._spacesInObjectEntries = this._spacesInObjectEntries;
        c38851m6.A00 = this.A00;
        c38851m6._separators = this._separators;
        c38851m6._objectFieldValueSeparatorWithSpaces = this._objectFieldValueSeparatorWithSpaces;
        c38851m6._objectEntrySeparator = this._objectEntrySeparator;
        c38851m6._objectEmptySeparator = this._objectEmptySeparator;
        c38851m6._arrayValueSeparator = this._arrayValueSeparator;
        c38851m6._arrayEmptySeparator = this._arrayEmptySeparator;
        return c38851m6;
    }

    @Override // p000X.C4MU
    public void DMA(C4MK c4mk) {
        c4mk.A18(this._arrayValueSeparator);
        this._arrayIndenter.DMO(c4mk, this.A00);
    }

    @Override // p000X.C4MU
    public void DMG(C4MK c4mk, int i) {
        InterfaceC76293eu interfaceC76293eu = this._arrayIndenter;
        if (!interfaceC76293eu.isInline()) {
            this.A00--;
        }
        if (i > 0) {
            interfaceC76293eu.DMO(c4mk, this.A00);
        } else {
            c4mk.A18(this._arrayEmptySeparator);
        }
        c4mk.A0n(']');
    }

    @Override // p000X.C4MU
    public void DMH(C4MK c4mk, int i) {
        InterfaceC76293eu interfaceC76293eu = this._objectIndenter;
        if (!interfaceC76293eu.isInline()) {
            this.A00--;
        }
        if (i > 0) {
            interfaceC76293eu.DMO(c4mk, this.A00);
        } else {
            c4mk.A18(this._objectEmptySeparator);
        }
        c4mk.A0n('}');
    }

    @Override // p000X.C4MU
    public void DMT(C4MK c4mk) {
        c4mk.A18(this._objectEntrySeparator);
        this._objectIndenter.DMO(c4mk, this.A00);
    }

    @Override // p000X.C4MU
    public void DMU(C4MK c4mk) {
        c4mk.A18(this._objectFieldValueSeparatorWithSpaces);
    }

    @Override // p000X.C4MU
    public void DMX(C4MK c4mk) {
        AnonymousClass447 anonymousClass447 = this._rootSeparator;
        if (anonymousClass447 != null) {
            c4mk.A0e(anonymousClass447);
        }
    }

    @Override // p000X.C4MU
    public void DMZ(C4MK c4mk) {
        if (!this._arrayIndenter.isInline()) {
            this.A00++;
        }
        c4mk.A0n('[');
    }

    @Override // p000X.C4MU
    public void DMa(C4MK c4mk) {
        c4mk.A0n('{');
        if (this._objectIndenter.isInline()) {
            return;
        }
        this.A00++;
    }
}
