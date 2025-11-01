package p000X;

import java.lang.reflect.Constructor;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PJV extends C58A {
    public static final long serialVersionUID = 1;
    public transient Constructor A00;
    public C1084857o _annotated;

    public PJV(AnonymousClass581 anonymousClass581, C1084857o c1084857o) {
        super(anonymousClass581);
        this.delegate = anonymousClass581;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this._annotated = c1084857o;
        Constructor constructor = c1084857o == null ? null : c1084857o._constructor;
        this.A00 = constructor;
        if (constructor == null) {
            throw AnonymousClass001.A0L("Missing constructor (broken JDK (de)serialization?)");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AnonymousClass581
    public Object A0G(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        return A0I(obj, A0F(abstractC78133k5, c4mv));
    }

    @Override // p000X.AnonymousClass581
    public void A0O(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        Object objNewInstance;
        if (abstractC78133k5.A2C() == EnumC39391nP.A09) {
            objNewInstance = this._valueDeserializer.B2d(c4mv);
        } else {
            AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
            if (abstractC83623uT != null) {
                objNewInstance = this._valueDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
            } else {
                try {
                    objNewInstance = this.A00.newInstance(obj);
                    this._valueDeserializer.A0R(abstractC78133k5, c4mv, objNewInstance);
                } catch (Exception e) {
                    C38991mN.A0I(e, String.format("Failed to instantiate class %s, problem: %s", this.A00.getDeclaringClass().getName(), e.getMessage()));
                    throw C0RU.createAndThrow();
                }
            }
        }
        A0P(obj, objNewInstance);
    }

    @Override // p000X.C58A
    public AnonymousClass581 A0W(AnonymousClass581 anonymousClass581) {
        if (anonymousClass581 == this.delegate) {
            return this;
        }
        Constructor constructor = this.A00;
        PJV pjv = new PJV(anonymousClass581);
        pjv.delegate = anonymousClass581;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        pjv.A00 = constructor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjv;
    }

    public Object readResolve() {
        return new PJV(this, this._annotated);
    }

    public Object writeReplace() {
        return this._annotated == null ? new PJV(this, new C1084857o(null, null, this.A00, null)) : this;
    }

    public PJV(AnonymousClass581 anonymousClass581, Constructor constructor) {
        super(anonymousClass581);
        this.delegate = anonymousClass581;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = constructor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
