package p000X;

import java.io.Serializable;

/* renamed from: X.1mP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39011mP implements Serializable {
    public static final long serialVersionUID = 1;
    public final AbstractC39041mS[] _abstractTypeResolvers;
    public final InterfaceC39021mQ[] _additionalDeserializers;
    public final C4GF[] _additionalKeyDeserializers;
    public final AbstractC39031mR[] _modifiers;
    public final InterfaceC39051mT[] _valueInstantiators;
    public static final InterfaceC39021mQ[] A02 = new InterfaceC39021mQ[0];
    public static final AbstractC39031mR[] A01 = new AbstractC39031mR[0];
    public static final AbstractC39041mS[] A00 = new AbstractC39041mS[0];
    public static final InterfaceC39051mT[] A04 = new InterfaceC39051mT[0];
    public static final C4GF[] A03 = {new C39061mU()};

    public C39011mP(AbstractC39041mS[] abstractC39041mSArr, AbstractC39031mR[] abstractC39031mRArr, InterfaceC39021mQ[] interfaceC39021mQArr, C4GF[] c4gfArr, InterfaceC39051mT[] interfaceC39051mTArr) {
        this._additionalDeserializers = interfaceC39021mQArr == null ? A02 : interfaceC39021mQArr;
        this._additionalKeyDeserializers = c4gfArr == null ? A03 : c4gfArr;
        this._modifiers = abstractC39031mRArr == null ? A01 : abstractC39031mRArr;
        this._abstractTypeResolvers = abstractC39041mSArr == null ? A00 : abstractC39041mSArr;
        this._valueInstantiators = interfaceC39051mTArr == null ? A04 : interfaceC39051mTArr;
    }

    public C39011mP() {
        this(null, null, null, null, null);
    }
}
