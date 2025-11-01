package p000X;

import java.io.Serializable;
import java.util.Map;

/* renamed from: X.1lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38721lt implements Serializable {
    public static final long serialVersionUID = 1;
    public EnumC38731lu _defaultAction;
    public final C38741lv _defaultCoercions;
    public Map _perClassCoercions;
    public C38741lv[] _perTypeCoercions;

    public C38721lt() {
        EnumC38731lu enumC38731lu = EnumC38731lu.TryConvert;
        this._defaultCoercions = new C38741lv();
        this._defaultAction = enumC38731lu;
        this._perTypeCoercions = null;
        this._perClassCoercions = null;
    }
}
