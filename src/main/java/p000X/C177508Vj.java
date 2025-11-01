package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.8Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177508Vj extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22170Agy A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A03;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean[] A04;

    public C177508Vj() {
        super("DownloadButtonWrapper");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            ((C177618Vz) C1GB.A01(c89744Gn.A00.A00).A00()).A00.A01(C8W1.GRANTED);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String strA0l;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C177618Vz c177618Vz = (C177618Vz) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A03;
        InterfaceC22170Agy interfaceC22170Agy = this.A02;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C8W1 c8w1 = c177618Vz.A01;
        C8W2 c8w2 = c177618Vz.A00;
        boolean[] zArr = c177618Vz.A03;
        C8W3[] c8w3Arr = c177618Vz.A02;
        C138526eC c138526eC = (C138526eC) C272118f.A01(49496);
        C178388a4 c178388a4 = (C178388a4) C1C7.A04(fbUserSession, 68317);
        c8w2.A00(c41681s6);
        if (c8w3Arr != null) {
            for (C8W3 c8w3 : c8w3Arr) {
                c8w3.A01 = c41681s6;
            }
        }
        C1GB c1gbACi = interfaceC22170Agy.ACi();
        C1GB c1gbACX = interfaceC22170Agy.ACX();
        C1GB c1gbACn = interfaceC22170Agy.ACn(c8w2, c8w1, c8w3Arr, zArr, c1gbACi != null, c1gbACX != null);
        C26T c26t = null;
        if (c8w1 == C8W1.REQUESTED && c178388a4.A04(c181488gO)) {
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
            if (c181488gO.A03()) {
                strA0l = resourcesA09.getQuantityString(R.plurals._name_removed__res_0x7f120032, c181488gO.A0R.size());
            } else {
                VideoAttachmentData videoAttachmentData = c181488gO.A02;
                if (videoAttachmentData != null) {
                    strA0l = AbstractC93744aC.A0l(resourcesA09, c138526eC.A01(videoAttachmentData.A06), 2132021813);
                }
            }
            C26u c26uA0N = AbstractC165647oU.A0N(c41681s6);
            AbstractC165607oQ.A1N(c26uA0N, c41681s6, C177508Vj.class, "DownloadButtonWrapper");
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
            c2heA05.A2q(strA0l);
            c2heA05.A2W();
            c2heA05.A2S();
            c2heA05.A0u(18.0f);
            c2heA05.A16(C01892.data_saver_button);
            c2heA05.A2T();
            c26uA0N.A2O(c2heA05);
            c26t = c26uA0N.A00;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(c1gbACn);
        c26uA01.A2P(c26t);
        C26T c26t2 = c26uA01.A00;
        return (c1gbACi == null && c1gbACX == null) ? c26t2 : AbstractC165607oQ.A0X(AbstractC165627oS.A0T(c1gbACi, c26t2, c41681s6), c1gbACX);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C177618Vz();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        int length;
        C177618Vz c177618Vz = (C177618Vz) abstractC64162vT;
        boolean[] zArr = null;
        C8W3[] c8w3Arr = null;
        boolean[] zArr2 = this.A04;
        AbstractC272018e.A05(66527);
        C8W1 c8w1 = C8W1.CLEARED;
        C8W2 c8w2 = new C8W2();
        c8w2.A00 = c41681s6;
        if (zArr2 != null && (length = zArr2.length) > 0) {
            zArr = zArr2;
            c8w3Arr = new C8W3[length];
            int i = 0;
            do {
                C8W3 c8w3 = new C8W3();
                c8w3.A01 = c41681s6;
                c8w3.A00 = i;
                c8w3Arr[i] = c8w3;
                i++;
            } while (i < length);
        }
        c177618Vz.A01 = c8w1;
        c177618Vz.A00 = c8w2;
        c177618Vz.A03 = zArr;
        c177618Vz.A02 = c8w3Arr;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A04, this.A03, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
