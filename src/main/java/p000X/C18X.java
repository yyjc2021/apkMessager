package p000X;

import android.app.Application;
import android.content.Context;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.18X */
/* loaded from: classes2.dex */
public final class C18X extends C4BW implements C45U {
    public boolean A00;
    public final C271718a A01;
    public final C18Y A02 = new C18Y();
    public final ThreadLocal A03 = new ThreadLocal() { // from class: X.18Z
        public C18Z() {
        }

        public static C272318h A00() {
            return new C272318h();
        }

        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return A00();
        }
    };
    public final Map A04;

    public C18X(Context context) {
        C02M.A05("FbInjectorImpl.init", 2016050172);
        try {
            this.A01 = new C271718a(context, this);
            Preconditions.checkArgument(context == context.getApplicationContext() || (context instanceof Application));
            this.A04 = new HashMap();
            this.A00 = true;
            C02M.A00(2129765900);
        } catch (Throwable th) {
            C02M.A00(-150288968);
            throw th;
        }
    }

    public Object A00(AnonymousClass468 anonymousClass468, Class cls, Object obj) {
        Object objBdr;
        Map map = this.A02.A00;
        Object obj2 = map.get(cls);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (map) {
            objBdr = map.get(cls);
            if (objBdr == null) {
                try {
                    objBdr = anonymousClass468.Bdr(obj);
                    map.put(cls, objBdr);
                } catch (Exception e) {
                    throw new IllegalStateException(AbstractC10760Rg.A0Z("Error creating the scope ", cls.getCanonicalName()), e);
                }
            }
        }
        return objBdr;
    }

    @Override // p000X.C45U
    public C45U AZX() {
        return this.A01;
    }

    @Override // p000X.C45U
    public C272318h AtA() {
        return (C272318h) this.A03.get();
    }

    @Override // p000X.C45U
    @Deprecated
    public InterfaceC76673fl BBz() {
        if (!this.A00) {
            throw AnonymousClass001.A0T("Called injector during binding");
        }
        InterfaceC76673fl interfaceC76673flA00 = AtA().A00();
        if (interfaceC76673flA00 != null) {
            return interfaceC76673flA00;
        }
        throw AnonymousClass001.A0P("Should never call getScopeAwareInjector without an active ThreadStack");
    }

    @Override // p000X.C45U
    public C18X BC1() {
        return this;
    }
}
