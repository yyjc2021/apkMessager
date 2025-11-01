package p000X;

/* renamed from: X.4MR, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4MR extends C89744Gn implements C44F, C4AQ {
    /* JADX WARN: Illegal instructions before constructor call */
    public C4MR() {
        int i = C1GB.ERROR_EVENT_HANDLER_ID;
        super(new C1GF(null, null), C1GE.A02, null, i);
        this.A00.A01 = this;
    }

    @Override // p000X.C89744Gn
    public /* bridge */ /* synthetic */ Object A00(Object obj) {
        C24750yX.A0G(obj, 0);
        return AOy(this, obj);
    }

    public void A02(C41681s6 c41681s6, Exception exc) throws Exception {
        String str;
        String strA0Z = AbstractC10760Rg.A0Z("DefaultErrorEventHandler:", c41681s6.A03.A01.A09);
        if (exc instanceof C868242e) {
            exc = ((C868242e) exc).original;
        }
        if ((exc instanceof C79313mN) && (str = (String) AbstractC12100Xa.A0V(((C79313mN) exc).componentNameLayoutStack)) != null) {
            strA0Z = AbstractC10760Rg.A0b(strA0Z, str, ':');
        }
        String message = exc.getMessage();
        if (message == null) {
            message = "";
        }
        C2Nt.A01(C0RG.A01, strA0Z, message);
        C82753sd.A04(exc);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C44F
    public Object AOy(C89744Gn c89744Gn, Object obj) throws Exception {
        C24750yX.A0I(c89744Gn, obj);
        if (c89744Gn.A01 != C1GB.ERROR_EVENT_HANDLER_ID) {
            return null;
        }
        C92444Ty c92444Ty = (C92444Ty) obj;
        Exception exc = c92444Ty.A01;
        if (exc == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C41681s6 c41681s6 = c92444Ty.A00;
        if (c41681s6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A02(c41681s6, exc);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AQ
    public C44F Amq() {
        return this;
    }
}
