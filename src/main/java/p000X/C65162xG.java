package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.2xG */
/* loaded from: classes2.dex */
public final class C65162xG implements InterfaceC89104Dm, InterfaceC88844Cg {
    public final C42811uK A00;
    public final /* synthetic */ C42911uX A01;

    @NeverInline
    public C65162xG(C42811uK c42811uK, C42911uX c42911uX) {
        this.A01 = c42911uX;
        this.A00 = c42811uK;
    }

    @Override // p000X.InterfaceC89104Dm
    public boolean ADx(Throwable th) {
        return this.A00.ADx(th);
    }

    @Override // p000X.InterfaceC89104Dm
    public void AHA() {
        C42811uK c42811uK = this.A00;
        C42811uK.A06(c42811uK, ((C4GW) c42811uK).A00);
    }

    @Override // p000X.InterfaceC89104Dm
    public void BUr(Function1 function1) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC88844Cg
    public void BUs(AbstractC878247c abstractC878247c, int i) {
        this.A00.BUs(abstractC878247c, i);
    }

    @Override // p000X.InterfaceC89104Dm
    public boolean BV1() {
        return this.A00.BV1();
    }

    @Override // p000X.InterfaceC89104Dm
    public boolean BVw() {
        return this.A00.BVw();
    }

    @Override // p000X.InterfaceC89104Dm
    public /* bridge */ /* synthetic */ void CsY(Object obj, Function3 function3) {
        C42911uX c42911uX = this.A01;
        C42911uX.A01.set(c42911uX, null);
        this.A00.CsZ(new C59830TyM(c42911uX, this, 22), obj);
    }

    @Override // p000X.InterfaceC89104Dm
    public /* bridge */ /* synthetic */ void CsZ(Function1 function1, Object obj) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC89104Dm
    public /* bridge */ /* synthetic */ void Csd(Object obj, AbstractC63382tr abstractC63382tr) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC89104Dm
    public /* bridge */ /* synthetic */ Object DG9(Object obj, Function3 function3) {
        C42911uX c42911uX = this.A01;
        C0AO c0aoA02 = C42811uK.A02(obj, new C59841TyX(c42911uX, this, 3), this.A00);
        if (c0aoA02 != null) {
            C42911uX.A01.set(c42911uX, null);
        }
        return c0aoA02;
    }

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return this.A00.A01;
    }

    @Override // p000X.InterfaceC09350Kg
    public void resumeWith(Object obj) {
        this.A00.resumeWith(obj);
    }
}
