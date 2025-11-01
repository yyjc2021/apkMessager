package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.9RT */
/* loaded from: classes5.dex */
public final class C9RT extends AbstractC34557GbU implements HPJ {
    public C9I2 A00;
    public AbstractC200789fr A01;
    public final MutableLiveData A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final InterfaceC21965AdO A07;
    public final AbstractC191298zS A08;

    public C9RT(FbUserSession fbUserSession, Context context) {
        C24750yX.A0H(fbUserSession, 1, context);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66073);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A02 = new MutableLiveData();
        BTN btn = AbstractC165627oS.A0f(this.A03).A06().A00 ? new BTN(16, (Object) Boolean.valueOf(C8I7.A05(this.A03)), true) : new BTN(16, (Object) null, false);
        C9I2 c9i2 = new C9I2();
        c9i2.A02 = false;
        c9i2.A03 = true;
        c9i2.A00 = null;
        c9i2.A01 = btn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c9i2;
        this.A08 = new C1917191o(this, 4);
        this.A07 = new AD7(this);
    }

    @Override // p000X.HPJ
    public Integer AQk(boolean z) {
        Integer num = z ? C0RG.A00 : C0RG.A01;
        AbstractC165627oS.A0v(this.A04).A0r(!z);
        return num;
    }

    @Override // p000X.HPJ
    public ListenableFuture DEO() {
        return AbstractC165627oS.A0v(this.A04).A0Z();
    }

    @Override // p000X.AbstractC34557GbU
    public void onAttach() {
        AbstractC165617oR.A0V(this.A06).A7U(this.A08);
        C175338Gh c175338Gh = (C175338Gh) C273418w.A0D(this.A05);
        InterfaceC21965AdO interfaceC21965AdO = this.A07;
        C24750yX.A0G(interfaceC21965AdO, 0);
        c175338Gh.A03.add(interfaceC21965AdO);
        C0M4 c0m4 = this.A03.A00;
        if (((C8I7) c0m4.get()).A06().A00) {
            AbstractC200789fr c9rg = this.A01;
            if (c9rg == null) {
                c9rg = new C9RG(this, 1);
                this.A01 = c9rg;
            }
            ((C8I7) c0m4.get()).A0B(c9rg);
        }
        C9I2 c9i2 = this.A00;
        boolean zA1Y = AbstractC165637oT.A1Y(this.A06);
        boolean z = c9i2.A03;
        EnumC174368Cd enumC174368Cd = c9i2.A00;
        BTN btn = c9i2.A01;
        C24750yX.A0G(btn, 3);
        C9I2.A00(enumC174368Cd, btn, this, zA1Y, z);
    }

    @Override // p000X.AbstractC34557GbU
    public void onDetach() {
        AbstractC165617oR.A0V(this.A06).CpX(this.A08);
        C175338Gh c175338Gh = (C175338Gh) C273418w.A0D(this.A05);
        InterfaceC21965AdO interfaceC21965AdO = this.A07;
        C24750yX.A0G(interfaceC21965AdO, 0);
        c175338Gh.A03.remove(interfaceC21965AdO);
        AbstractC200789fr abstractC200789fr = this.A01;
        if (abstractC200789fr != null) {
            AbstractC165627oS.A0f(this.A03).A0C(abstractC200789fr);
        }
    }
}
