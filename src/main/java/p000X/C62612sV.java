package p000X;

import android.content.Context;
import com.facebook.analytics2.logger.interfaces.DefaultFFDBProvider;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.2sV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62612sV implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f181$t;

    public C62612sV(int i) {
        this.f181$t = i;
    }

    @Override // p000X.InterfaceC12750aj
    public final Object get() {
        InterfaceC89034De interfaceC89034De;
        EnumC275319x enumC275319x;
        String str;
        switch (this.f181$t) {
            case 0:
                return new DefaultFFDBProvider();
            case 1:
                interfaceC89034De = (InterfaceC89034De) C272118f.A01(16386);
                enumC275319x = EnumC275319x.A07;
                str = "PersistentCaches";
                break;
            case 2:
                interfaceC89034De = (InterfaceC89034De) C272118f.A01(16386);
                enumC275319x = EnumC275319x.A06;
                str = "DnsResolver";
                break;
            case 3:
                Context contextA01 = AppContext.A01;
                if (contextA01 == null) {
                    contextA01 = AppContext.A01();
                }
                return contextA01.getSystemService("power");
            default:
                return null;
        }
        return interfaceC89034De.AKJ(enumC275319x, str, 4);
    }
}
