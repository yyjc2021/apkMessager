package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4U9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4U9 {
    public Class A00;
    public List A01 = AnonymousClass001.A0t();
    public Map A02;

    @NeverInline
    public C4U9(Class cls, Map map) {
        this.A00 = cls;
        this.A02 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
