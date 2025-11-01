package p000X;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SIN extends C7TS {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public AbstractC90674Kz A04;
    public C136706ay A05;
    public C137026bV A06;
    public InterfaceC161447h8 A07;
    public InterfaceC161457h9 A08;
    public EBB A09;

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        FbUserSession fbUserSession = this.A03;
        EBB ebb = this.A09;
        InterfaceC161457h9 interfaceC161457h9 = this.A08;
        C136706ay c136706ay = this.A05;
        AbstractC90674Kz abstractC90674Kz = this.A04;
        C0X0 c0x0 = this.A01;
        LifecycleOwner lifecycleOwner = this.A02;
        AbstractC93764aE.A0k(1, fbUserSession, ebb, interfaceC161457h9);
        C24750yX.A0G(c136706ay, 5);
        AbstractC22360AkL.A1P(abstractC90674Kz, c0x0);
        C24750yX.A0G(lifecycleOwner, 8);
        SIW siw = new SIW();
        siw.A02 = fbUserSession;
        siw.A0A = ebb;
        siw.A09 = interfaceC161457h9;
        siw.A06 = c136706ay;
        siw.A03 = abstractC90674Kz;
        siw.A00 = c0x0;
        siw.A01 = lifecycleOwner;
        siw.A05 = C273318u.A00(493);
        siw.A04 = C273318u.A00(492);
        siw.A0B = AnonymousClass016.A00(C0RG.A0C, new C22386Akm(siw, 14));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return siw;
    }

    @Override // p000X.C7TS
    public String A01() {
        return "SUGGESTED";
    }

    @Override // p000X.C7TS
    public String A02() {
        return "suggested_popup";
    }

    @Override // p000X.C7TS
    public String A03() {
        return AbstractC76793hO.A00(68);
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
        C24750yX.A0G(abstractC42536KBi, 0);
        C42534KBg c42534KBg = new C42534KBg(this, 2);
        View view = abstractC42536KBi.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        SIP sip = (SIP) view;
        EditText editText = sip.A01;
        if (editText != null) {
            sip.A0a(editText, sip.A0C, c42534KBg);
        }
        TEZ tez = new TEZ(this);
        View view2 = abstractC42536KBi.A00;
        if (view2 == null) {
            throw AnonymousClass001.A0O();
        }
        ((SIP) view2).A0D = tez;
    }
}
