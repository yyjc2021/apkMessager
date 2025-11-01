package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MH */
/* loaded from: classes5.dex */
public final class C9MH extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C33783Fve A02;
    public InterfaceC22325Ajm A03;
    public C6T9 A04;
    public C181628gl A05;
    public InterfaceC22329Ajq A06;
    public MigColorScheme A07;
    public boolean A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102 A[PHI: r1
      0x0102: PHI (r1v5 java.lang.String) = (r1v2 java.lang.String), (r1v6 java.lang.String) binds: [B:113:0x0166, B:88:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String strA13;
        int i;
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(68234);
        C6T9 c6t9 = this.A04;
        FbUserSession fbUserSession = this.A00;
        InterfaceC22329Ajq interfaceC22329Ajq = this.A06;
        C1GB c1gbA02 = c6t9.A02(fbUserSession, this.A01, this.A03, this.A05, interfaceC22329Ajq, C5TE.A06);
        if (c1gbA02 != null) {
            C6TM c6tm = (C6TM) c271918dA00.get();
            C24750yX.A0G(c6tm, 1);
            boolean z = false;
            if (interfaceC22329Ajq instanceof C181488gO) {
                C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
                if (!c181488gO.A0a) {
                    switch (c6tm.A00(interfaceC22329Ajq).ordinal()) {
                        case 14:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 21:
                            z = true;
                            break;
                    }
                }
                String str = c181488gO.A03.A1f;
                if (z && str != null && str.length() != 0) {
                    C41681s6 c41681s6 = c479229a.A06;
                    BZV bzvA05 = C25398Bvy.A05(c41681s6);
                    bzvA05.A2P(fbUserSession);
                    bzvA05.A0L();
                    bzvA05.A01.A05 = this.A08;
                    AbstractC165617oR.A1L(bzvA05, new HK8(c479229a, this, str, 7));
                    bzvA05.A2Q(this.A07);
                    ((AbstractC88894Cm) bzvA05).A00.A0J().A0g(true);
                    C25398Bvy c25398BvyA2N = bzvA05.A2N();
                    C24750yX.A0C(c25398BvyA2N);
                    C28u c28u = C28u.BASELINE;
                    C29Y c29y = C29X.A02;
                    EnumC45451zD enumC45451zD = EnumC45451zD.A09;
                    C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, C18O.A05(enumC45451zD)), 0, C18O.A05(enumC45451zD));
                    C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                    c2h4A0V.A00(c25398BvyA2N);
                    C29X c29xA01 = C61692qy.A01(null, C0RG.A0u, true, 1);
                    C41681s6 c41681s62 = c2h4A0V.A00;
                    AbstractC165627oS.A1H(c1gbA02, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA01);
                    return C2H5.A0j(c41681s6, c2h4A0V, c29xA0L, c28u);
                }
            }
            return c1gbA02;
        }
        if (interfaceC22329Ajq instanceof C181488gO) {
            C41681s6 c41681s63 = c479229a.A06;
            C24750yX.A0K(interfaceC22329Ajq, AbstractC93724aA.A00(430));
            C181488gO c181488gO2 = (C181488gO) interfaceC22329Ajq;
            C24750yX.A0G(c181488gO2, 1);
            Context context = c41681s63.A0C;
            Resources resourcesA0F = C18N.A0F(context);
            Message message = c181488gO2.A03;
            ImmutableList immutableList = message.A10;
            if (!immutableList.isEmpty()) {
                Attachment attachment = (Attachment) immutableList.get(0);
                if (attachment.A07 != null) {
                    i = R.plurals._name_removed__res_0x7f1200ff;
                } else if (attachment.A08 != null) {
                    i = R.plurals._name_removed__res_0x7f120100;
                } else if (attachment.A05 != null) {
                    i = R.plurals._name_removed__res_0x7f120101;
                } else if (attachment.A0I != null) {
                    i = R.plurals._name_removed__res_0x7f1200fe;
                }
                int size = immutableList.size();
                strA13 = resourcesA0F.getQuantityString(i, size, AnonymousClass001.A1a(c181488gO2.A0a ? context.getString(2132034196) : c181488gO2.A0Q, size));
                if (strA13 != null) {
                    if (strA13.length() != 0) {
                        MigColorScheme migColorScheme = this.A07;
                        C24750yX.A0G(fbUserSession, 1);
                        C9KH c9kh = new C9KH();
                        c9kh.A00 = fbUserSession;
                        c9kh.A02 = strA13;
                        c9kh.A01 = migColorScheme;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c9kh;
                    }
                }
            } else if (message.A19.isEmpty()) {
                strA13 = AbstractC93734aB.A13(message);
                if (strA13 == null || strA13.length() == 0) {
                    return null;
                }
                if (strA13.length() != 0) {
                }
            } else {
                strA13 = AbstractC165617oR.A0t(resourcesA0F, c181488gO2.A0a ? context.getString(2132034196) : c181488gO2.A0Q, resourcesA0F.getString(2132022450), 2132032791);
                if (strA13 != null) {
                }
            }
        }
        return null;
    }
}
