package p000X;

import java.io.Serializable;

/* renamed from: X.1mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39131mx implements Serializable {
    public static final long serialVersionUID = 1;
    public final InterfaceC39141my[] _additionalKeySerializers;
    public final InterfaceC39141my[] _additionalSerializers;
    public final AbstractC39151mz[] _modifiers;
    public static final InterfaceC39141my[] A01 = new InterfaceC39141my[0];
    public static final AbstractC39151mz[] A00 = new AbstractC39151mz[0];

    public C39131mx(AbstractC39151mz[] abstractC39151mzArr, InterfaceC39141my[] interfaceC39141myArr, InterfaceC39141my[] interfaceC39141myArr2) {
        this._additionalSerializers = interfaceC39141myArr == null ? A01 : interfaceC39141myArr;
        this._additionalKeySerializers = interfaceC39141myArr2 == null ? A01 : interfaceC39141myArr2;
        this._modifiers = abstractC39151mzArr == null ? A00 : abstractC39151mzArr;
    }

    public C39131mx() {
        this(null, null, null);
    }
}
