package p000X;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;

@JacksonStdImpl
/* renamed from: X.4Rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91964Rd extends C90954Ml {
    public static final long serialVersionUID = 1;
    public final C4XS _byEnumNamingResolver;
    public volatile C4XS _byIndexResolver;
    public final C4XS _byNameResolver;
    public volatile C4XS _byToStringResolver;
    public final Enum _enumDefaultValue;
    public final C1084557k _factory;

    public C91964Rd(C1084557k c1084557k, C4XS c4xs, C4XS c4xs2, C4XS c4xs3) {
        super(null, c4xs._enumClass, -1);
        this._byNameResolver = c4xs;
        this._factory = c1084557k;
        this._enumDefaultValue = c4xs._defaultValue;
        this._byEnumNamingResolver = null;
        this._byToStringResolver = c4xs2;
        this._byIndexResolver = c4xs3;
    }
}
