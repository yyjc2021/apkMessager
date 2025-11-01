package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.EGj */
/* loaded from: classes7.dex */
public final class C30281EGj {
    public C34090G4h A00;
    public final C273418w A02 = C273318u.A00(101138);
    public final C273418w A03 = C273318u.A00(101156);
    public final C273418w A01 = C273318u.A00(131900);
    public final HashMap A04 = AnonymousClass001.A0w();

    @NeverInline
    public static C30317EHx A00(C30281EGj c30281EGj) {
        return (C30317EHx) c30281EGj.A01(C30317EHx.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(Class cls) {
        Object objA0D;
        boolean zIsInstance;
        Object obj = this.A04.get(cls);
        if (obj != null) {
            return obj;
        }
        if (cls.equals(C30317EHx.class)) {
            objA0D = C273418w.A0D(this.A02);
        } else {
            if (!cls.equals(C33818FwF.class)) {
                if (cls.equals(C34090G4h.class)) {
                    C34090G4h c34090G4h = this.A00;
                    objA0D = c34090G4h;
                    if (c34090G4h == null) {
                        C273418w.A0G(this.A01);
                        C34090G4h c34090G4h2 = new C34090G4h((C30317EHx) C273418w.A0D(this.A02));
                        this.A00 = c34090G4h2;
                        objA0D = c34090G4h2;
                    }
                }
                objA0D = null;
                zIsInstance = cls.isInstance(objA0D);
                if (zIsInstance) {
                    Preconditions.checkState(zIsInstance, "%s cannot be cast to %s", objA0D, cls);
                    throw C0RU.createAndThrow();
                }
                if (objA0D == null) {
                    throw AnonymousClass001.A0O();
                }
                A02(cls, objA0D);
                return objA0D;
            }
            objA0D = C273418w.A0D(this.A03);
        }
        if (objA0D == null) {
            objA0D = null;
        }
        zIsInstance = cls.isInstance(objA0D);
        if (zIsInstance) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(Class cls, Object obj) {
        boolean z;
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        Object objPut = this.A04.put(cls, obj);
        if (objPut != null) {
            z = objPut == obj;
        }
        if (z) {
            return;
        }
        Preconditions.checkState(z, "Service for %s already registered", cls);
        throw C0RU.createAndThrow();
    }
}
