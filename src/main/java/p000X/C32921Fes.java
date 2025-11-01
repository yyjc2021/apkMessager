package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fes */
/* loaded from: classes7.dex */
public final class C32921Fes {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    /* JADX WARN: Finally extract failed */
    public final C34800GfX A00(InterfaceC36289HMp interfaceC36289HMp, long j) {
        FbUserSession fbUserSessionA0A = ECJ.A0A(this.A00);
        AbstractC272018e.A0F((C4MP) C273418w.A0D(this.A01));
        try {
            C24750yX.A0J(fbUserSessionA0A, interfaceC36289HMp);
            EXz eXz = new EXz((C1BC) C272118f.A01(16458));
            eXz.A00 = j;
            eXz.A01 = fbUserSessionA0A;
            eXz.A02 = interfaceC36289HMp;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            ImmutableList immutableListA14 = ECF.A14(ImmutableList.builder(), new G1t(eXz, GIK.A02, true));
            FSE fse = new FSE();
            fse.A00 = immutableListA14;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C34800GfX(C273418w.A06(this.A02), (C17980lP) C273418w.A0D(this.A04), fse, AbstractC93754aD.A0z(this.A03));
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
