package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.0kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17750kw extends C17740kv {
    public Class A00;
    public String A01;

    @Override // p000X.C17740kv
    public String A04(Object obj) {
        String name = this.A01;
        Class cls = this.A00;
        if (name == null) {
            name = cls != null ? cls.getName() : obj != null ? AnonymousClass001.A0Y(obj) : "<Unknown Class>";
            this.A01 = name;
        }
        return AbstractC10760Rg.A0x(name, ": ", AnonymousClass001.A1S(obj) ? "" : "NOT ", StrictModeDI.empty);
    }

    public C17750kw(String str, Class cls) {
        this.A00 = cls;
        this.A01 = str;
    }

    public /* synthetic */ C17750kw(AbstractC17690kq abstractC17690kq) {
    }

    public C17750kw() {
    }
}
