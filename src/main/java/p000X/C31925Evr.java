package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Evr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31925Evr extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public InterfaceC21998Adv A02;
    public C1927196v A03;
    public Capabilities A04;

    /* JADX WARN: Removed duplicated region for block: B:20:0x009f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        EnumC25927CJz enumC25927CJz;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context context = c41681s6A0N.A0C;
        Resources resourcesA0F = C18N.A0F(context);
        C1927196v c1927196v = this.A03;
        if (c1927196v != null) {
            boolean z = c1927196v.A02;
            boolean z2 = c1927196v.A01;
            enumC25927CJz = z ? z2 ? EnumC25927CJz.A05 : EnumC25927CJz.A04 : z2 ? EnumC25927CJz.A03 : EnumC25927CJz.A02;
        }
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        SpannableString spannableStringA00 = AbstractC204049mP.A00(resourcesA0F, enumC25927CJz, interfaceC187048r6.BOV());
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A00, 0);
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA0p);
        c2heA0p.A0I();
        c2heA0p.A2W();
        c2heA0p.A0z(4.0f);
        c2heA0p.A2q(spannableStringA00);
        c2heA0p.A2U();
        c2heA0p.A1a(new C49332Fj(new ED7(19, c2h4A00, this)));
        AbstractC93744aC.A1H(c2h4A00, c2heA0p);
        C26T c26tA01 = C2H5.A01(c41681s6A0N, c2h4A00);
        Capabilities capabilities = this.A04;
        C24750yX.A0J(c1927196v, capabilities);
        C33685Ftn c33685Ftn = (C33685Ftn) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_expandableadminmessage_ExpandableAdminMessageWrapperDecorationInterfaceSpec", "All", new Object[]{context, c1927196v, capabilities, interfaceC187048r6});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C32803FcH c32803FcH = c33685Ftn.A00;
        int[] iArr = c32803FcH.A07;
        if (iArr == null) {
            int i = c32803FcH.A00;
            if (i == -1) {
                i = 0;
                c32803FcH.A00 = 0;
            }
            iArr = new int[i];
            c32803FcH.A07 = iArr;
        }
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            C18N.A19();
            C1YE c1ye = c32803FcH.A04;
            c1ye.A05("messaging.threadview.message.decorations.expandableadminmessage.ExpandableAdminMessageWrapperDecorationInterfaceSpec", AbstractC165597oP.A00(767));
            c1ye.A00();
        }
        return c26tA01;
    }
}
