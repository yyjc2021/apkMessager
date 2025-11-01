package p000X;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.4Qt */
/* loaded from: classes3.dex */
public abstract class AbstractC91914Qt extends C4KK {
    public C38441lR A09() {
        return this instanceof C47P ? ((C47P) this)._jsonFactory : ((C83013t6) this)._parserFactory;
    }

    public AbstractC38141kx A0A(AbstractC78133k5 abstractC78133k5) {
        if (this instanceof C47P) {
            C47P c47p = (C47P) this;
            C38921mD c38921mD = c47p._deserializationConfig;
            if (abstractC78133k5.A2C() == null && abstractC78133k5.A22() == null) {
                return null;
            }
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c47p.A0J(abstractC78133k5, c38921mD, c47p._typeFactory.A0A(AbstractC38141kx.class));
            return abstractC38141kx == null ? C105504xM.A00 : abstractC38141kx;
        }
        C83013t6 c83013t6 = (C83013t6) this;
        Object obj = c83013t6._valueToUpdate;
        if (obj != null) {
            return (AbstractC38141kx) C83013t6.A07(abstractC78133k5, c83013t6, obj);
        }
        C38921mD c38921mD2 = c83013t6._config;
        int i = c38921mD2._parserFeaturesToChange;
        if (i != 0) {
            abstractC78133k5.A1M(c38921mD2._parserFeatures, i);
        }
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == null && (enumC39391nPA2C = abstractC78133k5.A22()) == null) {
            return null;
        }
        C39081mW c39081mW = new C39081mW(abstractC78133k5, c83013t6._config, c83013t6._context);
        AbstractC38141kx abstractC38141kx2 = enumC39391nPA2C == EnumC39391nP.A09 ? C105504xM.A00 : (AbstractC38141kx) c39081mW.A0s(abstractC78133k5, C83013t6.A02(c83013t6), C83013t6.A04(c39081mW, c83013t6), null);
        abstractC78133k5.A1J();
        if (!c83013t6._config.A0G(EnumC38931mE.A0E)) {
            return abstractC38141kx2;
        }
        C83013t6.A08(abstractC78133k5, C83013t6.A02(c83013t6), c83013t6);
        return abstractC38141kx2;
    }

    public Object A0B(AbstractC78133k5 abstractC78133k5, Class cls) {
        if (this instanceof C47P) {
            C47P c47p = (C47P) this;
            return c47p.A0J(abstractC78133k5, c47p._deserializationConfig, c47p._typeFactory.A0A(cls));
        }
        C83013t6 c83013t6 = (C83013t6) this;
        C83013t6 c83013t6A06 = C83013t6.A06(AbstractC76803hP.A0D(c83013t6._config, cls), c83013t6);
        return C83013t6.A07(abstractC78133k5, c83013t6A06, c83013t6A06._valueToUpdate);
    }

    public void A0C(C4MK c4mk, Object obj) throws IOException {
        if (!(this instanceof C47P)) {
            throw AnonymousClass001.A0q("Not implemented for ObjectReader");
        }
        C47P c47p = (C47P) this;
        C38791m0 c38791m0 = c47p._serializationConfig;
        if (c38791m0.A0I(EnumC38901mB.INDENT_OUTPUT) && c4mk.A00 == null) {
            C4MU c4muAKc = c38791m0._defaultPrettyPrinter;
            if (c4muAKc instanceof InterfaceC875345o) {
                c4muAKc = ((InterfaceC875345o) c4muAKc).AKc();
            }
            c4mk.A0x(c4muAKc);
        }
        if (!c38791m0.A0I(EnumC38901mB.CLOSE_CLOSEABLE) || !(obj instanceof Closeable)) {
            c47p.A0I(c38791m0).A0d(c4mk, obj);
            if (c38791m0.A0I(EnumC38901mB.FLUSH_AFTER_WRITE_VALUE)) {
                c4mk.flush();
                return;
            }
            return;
        }
        Closeable closeable = (Closeable) obj;
        try {
            c47p.A0I(c38791m0).A0d(c4mk, obj);
            if (c38791m0.A0I(EnumC38901mB.FLUSH_AFTER_WRITE_VALUE)) {
                c4mk.flush();
            }
            closeable.close();
        } catch (Exception e) {
            C38991mN.A0C(null, closeable, e);
            throw C0RU.createAndThrow();
        }
    }
}
