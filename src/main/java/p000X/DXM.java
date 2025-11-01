package p000X;

import android.content.res.ColorStateList;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* loaded from: classes6.dex */
public final class DXM implements InterfaceC163917lH {
    public int A00;
    public ColorStateList A01;
    public ColorStateList A02;
    public FbUserSession A03;
    public EnumC25882CIc A04;
    public LithoView A05;
    public InterfaceC118555i8 A06;
    public C147436uE A07;
    public C146606sq A08;
    public InterfaceC22548AnS A09;
    public EBO A0A;
    public InterfaceC30112E8y A0B;
    public InterfaceC30112E8y A0C;
    public InterfaceC30112E8y A0D;
    public C71W A0E;
    public Integer A0F;
    public String A0G;
    public String A0H;
    public List A0I;
    public boolean A0J;

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        boolean zA1a = AbstractC22361AkM.A1a(c137236bs, interfaceC1518978u, capabilities);
        C1509770r c1509770r = (C1509770r) interfaceC1518978u.AW9(C1509770r.class);
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
        String strA0r = AbstractC93744aC.A0r(EBO.A01(this.A0A));
        FbUserSession fbUserSession = this.A03;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36326279338810388L);
        LithoView lithoView = this.A05;
        int i = this.A00;
        ColorStateList colorStateList = this.A02;
        ColorStateList colorStateList2 = this.A01;
        InterfaceC22548AnS interfaceC22548AnS = this.A09;
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0e);
        int i2 = c147186tn.A00;
        InterfaceC30112E8y interfaceC30112E8y = this.A0D;
        InterfaceC30112E8y interfaceC30112E8y2 = this.A0B;
        InterfaceC30112E8y interfaceC30112E8y3 = this.A0C;
        C146606sq c146606sq = this.A08;
        DXV dxv = new DXV(c137236bs);
        C71W c71w = this.A0E;
        ThreadKey threadKey = c1509770r.A00;
        String str = this.A0G;
        Integer num = this.A0F;
        String str2 = this.A0H;
        boolean z = this.A0J;
        List list = this.A0I;
        InterfaceC118555i8 interfaceC118555i8 = this.A06;
        lithoView.A11(new C25237Bso(colorStateList2, colorStateList, null, null, null, fbUserSession, this.A04, null, interfaceC118555i8, null, threadKey, c146606sq, null, null, interfaceC22548AnS, capabilities, dxv, null, new DYY(), null, interfaceC30112E8y, interfaceC30112E8y2, interfaceC30112E8y3, null, null, null, c71w, null, false, num, strA0r, str, str2, list, C29953E2u.A00, null, i, iCsH, i2, R.attr._name_removed__res_0x7f040bc9, zA1a, zA1a, false, false, zA1a, false, false, false, false, false, zA1a, z, false, false, false, false, false, false, false, false, false, zA1X));
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
