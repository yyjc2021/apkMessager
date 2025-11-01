package p000X;

import java.lang.reflect.Method;

/* loaded from: classes10.dex */
public final class RF2 implements InterfaceC55757Ro1 {
    public final /* synthetic */ QPd A00;
    public final /* synthetic */ Class A01;

    public RF2(QPd qPd, Class cls) {
        this.A00 = qPd;
        this.A01 = cls;
    }

    @Override // p000X.InterfaceC55757Ro1
    public Object AHq() {
        Method method;
        Object[] objArrA1a;
        try {
            AbstractC53648QUs abstractC53648QUs = AbstractC53648QUs.A00;
            Class cls = this.A01;
            if (abstractC53648QUs instanceof PRE) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Cannot allocate ");
                sbA0k.append(cls);
                throw AnonymousClass001.A0q(AnonymousClass001.A0e(". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.", sbA0k));
            }
            if (abstractC53648QUs instanceof PRF) {
                AbstractC53648QUs.A00(cls);
                method = ((PRF) abstractC53648QUs).A00;
                objArrA1a = new Object[]{cls, Object.class};
            } else {
                if (!(abstractC53648QUs instanceof PRH)) {
                    PRG prg = (PRG) abstractC53648QUs;
                    AbstractC53648QUs.A00(cls);
                    return prg.A01.invoke(prg.A00, cls);
                }
                PRH prh = (PRH) abstractC53648QUs;
                AbstractC53648QUs.A00(cls);
                method = prh.A01;
                objArrA1a = AnonymousClass001.A1a(cls, prh.A00);
            }
            return method.invoke(null, objArrA1a);
        } catch (Exception e) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Unable to create instance of ");
            sbA0k2.append(this.A01);
            throw C18N.A0r(AnonymousClass001.A0e(". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", sbA0k2), e);
        }
    }
}
