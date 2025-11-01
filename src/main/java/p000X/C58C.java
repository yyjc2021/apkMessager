package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.58C, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58C extends C58A {
    public static final long serialVersionUID = 1;
    public final AnonymousClass581 _backProperty;
    public final boolean _isContainer;
    public final String _referenceName;

    public C58C(AnonymousClass581 anonymousClass581, AnonymousClass581 anonymousClass5812, String str, boolean z) {
        super(anonymousClass581);
        this.delegate = anonymousClass581;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this._referenceName = str;
        this._backProperty = anonymousClass5812;
        this._isContainer = z;
    }
}
