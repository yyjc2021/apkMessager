package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: X.BlT */
/* loaded from: classes6.dex */
public final class C24790BlT extends C1H4 {
    public View A00;
    public Fragment A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public C26940Cm3 A04;
    public MigColorScheme A05;
    public UserKey A06;
    public ImmutableList A07;
    public String A08;
    public String A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        Float fValueOf;
        C24750yX.A0G(c479229a, 0);
        C46M c46m = (C46M) C272118f.A01(65608);
        FbUserSession fbUserSession = this.A02;
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670);
        Object objA00 = C2J4.A00(c479229a, C22398Aky.A04(c479229a, this, 1), new Object[]{this.A03});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C26T c26tA0E = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014);
        long jA01 = AbstractC480029j.A01(c2h4A0V);
        long jA012 = AbstractC480029j.A01(c2h4A0V);
        Integer num2 = C0RG.A1G;
        C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(num2, 0, jA01), 0, jA05), C0RG.A02, 0, jA012);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C53292Zf c53292Zf = AbstractC26692Ci0.A00;
        MigColorScheme migColorScheme = this.A05;
        UserKey userKey = this.A06;
        C51332Ox c51332OxA0L = c36571hz.A0L(userKey, EnumC51172Oe.A0T);
        DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) c46m;
        Long lAvK = defaultPresenceManager.AvK(userKey);
        String strAvL = lAvK != null ? defaultPresenceManager.AvL(lAvK) : null;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        c2h4A0V2.A00(new C53312Zh(fbUserSession, null, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, c51332OxA0L, null, strAvL, null));
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
        long jA013 = AbstractC480029j.A01(c2h4A0V2);
        Integer num3 = C0RG.A0A;
        AbstractC49322Fi.A00(c2heA0p, C61682qx.A00(null, num3, 0, jA013));
        String str = this.A08;
        c2heA0p.A2q((str == null || AbstractC18130li.A0Q(str)) ? AbstractC480029j.A09(c2h4A0V2, this.A09, 2132019107) : AbstractC22356AkH.A0t(c2h4A0V2, this.A09, str, 2132019106));
        c2heA0p.A2p(migColorScheme);
        c2heA0p.A2Q();
        c2heA0p.A2T();
        c2heA0p.A2a();
        c2heA0p.A2D(true);
        c2heA0p.A2g(3);
        AbstractC22359AkK.A1K(c2heA0p.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        ImmutableList immutableList = this.A07;
        if (immutableList != null && !immutableList.isEmpty()) {
            C24750yX.A0G(num, 0);
            C178458aD c178458aD = new C178458aD(null, num, 3, false, true, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false);
            Object objA05 = AbstractC272018e.A05(32913);
            C866641o c866641o = (C866641o) objA05;
            c866641o.CxP(c866641o.A00.A06);
            InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) objA05;
            ArrayList arrayListA0c = AbstractC12100Xa.A0c(immutableList, 3);
            C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num3, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190083)), num, 100.0f, 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            Iterator it = arrayListA0c.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 >= 0) {
                    List list = (List) next;
                    int i4 = i2 * 3;
                    int i5 = 0;
                    C29X c29xA002 = C61682qx.A00(C61672qw.A00(null, num, 100.0f, 0), num3, 0, i2 > 0 ? AbstractC480029j.A04(c2h4A0V3) : AbstractC165617oR.A04());
                    EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_EVENLY;
                    C41681s6 c41681s63 = c2h4A0V3.A00;
                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
                    for (Object obj : list) {
                        int i6 = i5 + 1;
                        if (i5 >= 0) {
                            int i7 = i4 + i5;
                            C1GB c1gbA0a = null;
                            C29X c29xA0N = AbstractC22361AkM.A0N(C61682qx.A00(null, C0RG.A15, 0, AbstractC480029j.A05(c2h4A0V4, C01882._name_removed__res_0x7f190123)), c2h4A0V4, num, C01882._name_removed__res_0x7f190123, 0);
                            C41681s6 c41681s64 = c2h4A0V4.A00;
                            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
                            if (obj instanceof InterfaceC30059E6w) {
                                InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) obj;
                                float fA01 = AbstractC22358AkJ.A01(c2h4A0V5, AbstractC480029j.A05(c2h4A0V5, C01882._name_removed__res_0x7f190123));
                                Float fValueOf2 = Float.valueOf(fA01);
                                C03R c03r = new C03R(fValueOf2, fValueOf2);
                                if (interfaceC30059E6w instanceof MessengerExternalMediaResource) {
                                    MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w;
                                    MediaResource mediaResource = messengerExternalMediaResource.A02;
                                    if (mediaResource == null) {
                                        Iterator<E> it2 = messengerExternalMediaResource.A03.iterator();
                                        while (it2.hasNext()) {
                                            MediaResource mediaResource2 = (MediaResource) it2.next();
                                            int i8 = mediaResource2.A04;
                                            if (i8 != 0 && (i = mediaResource2.A00) != 0) {
                                                fValueOf = Float.valueOf(i8);
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                    fValueOf = Float.valueOf(mediaResource.A04);
                                    i = mediaResource.A00;
                                    c03r = C18N.A17(fValueOf, Float.valueOf(i));
                                }
                                float fA00 = C18N.A00(c03r.first);
                                float fA002 = C18N.A00(c03r.second);
                                float fA003 = C18N.A00(c03r.first) / C18N.A00(c03r.second);
                                C03R c03rA17 = fA00 > fA002 ? C18N.A17(fValueOf2, Float.valueOf(fA01 / fA003)) : C18N.A17(Float.valueOf(fA003 * fA01), fValueOf2);
                                C29X c29xA0d2 = AbstractC22362AkN.A0d(AbstractC22363AkO.A0Q(C61682qx.A00(C61672qw.A00(null, C0RG.A0Y, (C18N.A00(c03rA17.first) <= 0.0f || C18N.A00(c03rA17.second) <= 0.0f) ? 1.0f : C18N.A00(c03rA17.first) / C18N.A00(c03rA17.second), 1), C0RG.A0j, 0, AbstractC480029j.A05(c2h4A0V5, C01882._name_removed__res_0x7f190123)), num, 100.0f, 0), c2h4A0V5, 2132019108, 0);
                                C41681s6 c41681s65 = c2h4A0V5.A00;
                                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
                                float fA012 = AbstractC22358AkJ.A01(c2h4A0V6, AbstractC480029j.A03(c2h4A0V6));
                                c1gbA0a = AbstractC165607oQ.A0a(new C38554IPv(this.A02, C53U.A01(fA012, fA012, fA012, fA012), AbstractC165637oT.A0T(null, num2, new C22829AsN(i7, 6, objA00, this, interfaceC30059E6w)), interfaceC30059E6w, (int) C18N.A00(c03rA17.second), -1, false), c41681s65, c2h4A0V6, c29xA0d2);
                            } else if (obj instanceof String) {
                                String str2 = (String) obj;
                                C41681s6 c41681s66 = c2h4A0V5.A00;
                                C2GO c2goA00 = C2GL.A00(c41681s66);
                                c2goA00.A1o(c28u);
                                C29X c29xA0U = c29y;
                                if (str2 != null) {
                                    c29xA0U = AbstractC165637oT.A0U(null, str2, 0);
                                }
                                C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num2, new C43778Kl0(this, objA00, str2, i7, 2), 2);
                                if (c29xA0U == c29y) {
                                    c29xA0U = null;
                                }
                                AbstractC49322Fi.A00(c2goA00, C61682qx.A00(AbstractC22361AkM.A0M(c29xA0U, c61692qyA0t, num, 100.0f, 0), C0RG.A08, 0, AbstractC480029j.A04(c2h4A0V5)));
                                FbUserSession fbUserSession2 = this.A02;
                                C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s66, str2, 0);
                                c2heA0f.A2c();
                                c2heA0f.A2n(C29V.A04);
                                MigColorScheme migColorScheme2 = this.A05;
                                c2goA00.A2P(new C196379Ng(fbUserSession2, AbstractC22353AkE.A0g(migColorScheme2, c2heA0f), interfaceC187048r6, c178458aD, migColorScheme2, false));
                                c1gbA0a = c2goA00.A2N();
                            } else if (obj instanceof Sticker) {
                                Sticker sticker = (Sticker) obj;
                                C29X c29xA0d3 = AbstractC22362AkN.A0d(AbstractC22363AkO.A0Q(C61682qx.A00(AbstractC22361AkM.A0O(null, C0RG.A0Y, 1), C0RG.A0j, 0, AbstractC480029j.A05(c2h4A0V5, C01882._name_removed__res_0x7f190123)), num, 100.0f, 0), c2h4A0V5, 2132019109, 0);
                                C41681s6 c41681s67 = c2h4A0V5.A00;
                                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s67);
                                BZS bzsA05 = C25482BxK.A05(c2h4A0V7.A00);
                                bzsA05.A2Q(this.A02);
                                bzsA05.A2R(sticker);
                                bzsA05.A27(sticker);
                                C25482BxK c25482BxK = bzsA05.A01;
                                c25482BxK.A0H = false;
                                c25482BxK.A0G = false;
                                c25482BxK.A0C = COR.A04;
                                c25482BxK.A05 = null;
                                c25482BxK.A04 = null;
                                c25482BxK.A0E = null;
                                c25482BxK.A09 = null;
                                c25482BxK.A0B = null;
                                bzsA05.A2P(i7);
                                c25482BxK.A0D = null;
                                c25482BxK.A08 = null;
                                AbstractC22361AkM.A1D(bzsA05, null, num2, new C22829AsN(i7, 7, objA00, this, sticker), 2);
                                c1gbA0a = AbstractC165607oQ.A0a(bzsA05.A2N(), c41681s67, c2h4A0V7, c29xA0d3);
                            }
                            AbstractC22358AkJ.A1C(c1gbA0a, c41681s64, c2h4A0V5, c2h4A0V4, c29xA0N);
                            i5 = i6;
                        }
                    }
                    c2h4A0V3.A00(C2H5.A0n(c41681s63, c2h4A0V4, c29xA002, enumC49622Gn));
                    i2 = i3;
                }
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            c26tA0E = C2H5.A0E(c41681s62, c2h4A0V3, c29xA0M);
        }
        return AbstractC165607oQ.A0Z(c26tA0E, c41681s6, c2h4A0V, c29xA0d);
    }
}
