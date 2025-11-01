package p000X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cvz */
/* loaded from: classes6.dex */
public final class C27490Cvz {
    public CPF A00;
    public ConcurrentHashMap A01;

    public C27490Cvz() {
        C25650C0f c25650C0f = C25650C0f.A00;
        C24750yX.A0G(c25650C0f, 1);
        this.A00 = c25650C0f;
        this.A01 = new ConcurrentHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Object A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        Function2 c22938AuA;
        CPF cpf = this.A00;
        if (C24750yX.areEqual(cpf, C25650C0f.A00)) {
            c22938AuA = C22561Ang.A00(new C29011Dl1(function1, null, 2), this, obj, null, 32);
        } else {
            if (!C24750yX.areEqual(cpf, C25649C0e.A00)) {
                throw C18N.A16();
            }
            c22938AuA = new C22938AuA(this, new C29011Dl1(function1, null, 2), obj, (InterfaceC09350Kg) null, 31);
        }
        return AbstractC42831uN.A00(interfaceC09350Kg, c22938AuA);
    }
}
