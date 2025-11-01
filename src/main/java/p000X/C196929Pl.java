package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196929Pl extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageAttachmentData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22170Agy A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A04;

    public C196929Pl() {
        super("MediaWrapper");
    }

    public static C9JY A05(C41681s6 c41681s6) {
        C196929Pl c196929Pl = new C196929Pl();
        C9JY c9jy = new C9JY(c196929Pl, c41681s6, 0, 0);
        c9jy.A03 = new String[]{"contentBuilder", "fbUserSession", "item", "theme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c9jy.A02 = bitSetA1D;
        c9jy.A01 = c196929Pl;
        c9jy.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jy;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Integer num;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C196929Pl c196929Pl = (C196929Pl) c1gf.A01;
            C9QR c9qr = (C9QR) AbstractC165617oR.A0K(c1gf.A00);
            FbUserSession fbUserSession = c196929Pl.A00;
            C181488gO c181488gO = c196929Pl.A04;
            ImageAttachmentData imageAttachmentData = c196929Pl.A01;
            C8W1 c8w1 = c9qr.A01;
            C8W2 c8w2 = c9qr.A00;
            AbstractC165637oT.A1P(fbUserSession, c181488gO, c8w1);
            C24750yX.A0G(c8w2, 5);
            if (c8w1 == C8W1.PREVIEW) {
                C272118f.A01(68361);
                String str = null;
                if (imageAttachmentData != null) {
                    num = imageAttachmentData.A00;
                    str = imageAttachmentData.A01;
                } else {
                    VideoAttachmentData videoAttachmentData = c181488gO.A02;
                    if (videoAttachmentData != null) {
                        num = videoAttachmentData.A00;
                        str = videoAttachmentData.A01;
                    } else {
                        num = null;
                    }
                }
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "mwb_cm_inform_treatment_event");
                int iA01 = A5Y.A01(c181488gO);
                String str2 = c181488gO.A0M;
                ThreadKey threadKey = c181488gO.A03.A0V;
                Long lA12 = threadKey != null ? AbstractC165607oQ.A12(threadKey) : null;
                if (c62112rgA0A.isSampled()) {
                    int iA00 = A5Y.A00(C9ZP.TAP_TO_REVEAL, c62112rgA0A, c181488gO, str2, lA12);
                    if (iA00 != Integer.MIN_VALUE) {
                        C62112rg.A07(c62112rgA0A, "thread_subtype", iA00);
                    } else {
                        c62112rgA0A.A7f("thread_subtype", null);
                    }
                    C62112rg.A07(c62112rgA0A, "message_type", iA01);
                    C9BU c9bu = new C9BU();
                    c9bu.A07("name", String.valueOf(str));
                    c9bu.A07("type", String.valueOf(A0D.A00(num, str)));
                    c62112rgA0A.A7h(c9bu, "inform_treatment");
                    c62112rgA0A.Beo();
                }
                c8w2.A01(C8W1.REVEALED);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fe  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        Integer num;
        Integer num2;
        String str;
        EnumC78663l7 enumC78663l7A01;
        EnumC34131dQ enumC34131dQ;
        Set set;
        Integer numValueOf;
        C9NG c9ng;
        C9QR c9qr = (C9QR) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A04;
        InterfaceC22170Agy interfaceC22170Agy = this.A03;
        ImageAttachmentData imageAttachmentData = this.A01;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        C8W1 c8w1 = c9qr.A01;
        C8W2 c8w2 = c9qr.A00;
        AbstractC93764aE.A0j(1, fbUserSession, c181488gO, interfaceC22170Agy);
        AbstractC93764aE.A14(interfaceC187048r6, c8w1, c8w2);
        c8w2.A00(c41681s6);
        C1GB c1gbACn = interfaceC22170Agy.ACn(c8w2, c8w1, new C8W3[]{null}, new boolean[]{false}, false, false);
        C24750yX.A0C(c1gbACn);
        if (c8w1 != C8W1.REVEALED) {
            if (c181488gO.A03() && imageAttachmentData != null) {
                num = C0RG.A00;
            } else if (c181488gO.A02 != null) {
                num = C0RG.A01;
            }
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                VideoAttachmentData videoAttachmentData = c181488gO.A02;
                if (videoAttachmentData != null) {
                    num2 = videoAttachmentData.A00;
                    str = videoAttachmentData.A01;
                    if (num2 != null && str != null) {
                        C208789w1 c208789w1 = (C208789w1) AbstractC272018e.A05(67538);
                        EnumC179158bX enumC179158bX = AbstractC203389kh.A00(EnumC179148bW.A06, str).category;
                        String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(c208789w1.A00), enumC179158bX.xappInformTreatmentCategory.A00(iIntValue == 0 ? C0RG.A01 : C0RG.A00));
                        enumC78663l7A01 = enumC179158bX.xappInformTreatmentCategory.A01();
                        if (enumC78663l7A01 != null) {
                            int iOrdinal = enumC78663l7A01.ordinal();
                            if (iOrdinal == 27) {
                                enumC34131dQ = EnumC34131dQ.A31;
                            } else if (iOrdinal == 42) {
                                enumC34131dQ = EnumC34131dQ.A4U;
                            }
                            C200279dr c200279dr = new C200279dr();
                            c200279dr.A00 = enumC34131dQ;
                            c200279dr.A02 = strA0k;
                            c200279dr.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            int iIntValue2 = num2.intValue();
                            set = A0D.A01;
                            numValueOf = Integer.valueOf(iIntValue2);
                            if (!set.contains(numValueOf)) {
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ((A5Y) C272118f.A01(68361)).A04(fbUserSession, c181488gO, str, iIntValue2);
                            C26u c26uA0W = AbstractC165607oQ.A0W(c9ng, c41681s6);
                            AbstractC165607oQ.A1N(c26uA0W, c41681s6, C196929Pl.class, "MediaWrapper");
                            return c26uA0W.A00;
                        }
                        enumC34131dQ = null;
                        C200279dr c200279dr2 = new C200279dr();
                        c200279dr2.A00 = enumC34131dQ;
                        c200279dr2.A02 = strA0k;
                        c200279dr2.A01 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        int iIntValue22 = num2.intValue();
                        set = A0D.A01;
                        numValueOf = Integer.valueOf(iIntValue22);
                        if (!set.contains(numValueOf)) {
                            long j = C9OD.A05;
                            MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
                            C9OD c9od = new C9OD();
                            c9od.A00 = fbUserSession;
                            c9od.A04 = migColorSchemeA0m;
                            c9od.A02 = c1gbACn;
                            c9od.A03 = c200279dr2;
                            c9od.A01 = AbstractC165607oQ.A0M();
                            c9ng = c9od;
                        } else if (A0D.A00.contains(numValueOf)) {
                            C9NG c9ng2 = new C9NG();
                            c9ng2.A02 = c1gbACn;
                            c9ng2.A03 = c200279dr2;
                            c9ng2.A00 = fbUserSession;
                            c9ng2.A04 = false;
                            c9ng2.A01 = AbstractC165607oQ.A0M();
                            c9ng = c9ng2;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ((A5Y) C272118f.A01(68361)).A04(fbUserSession, c181488gO, str, iIntValue22);
                        C26u c26uA0W2 = AbstractC165607oQ.A0W(c9ng, c41681s6);
                        AbstractC165607oQ.A1N(c26uA0W2, c41681s6, C196929Pl.class, "MediaWrapper");
                        return c26uA0W2.A00;
                    }
                }
            } else if (imageAttachmentData != null) {
                num2 = imageAttachmentData.A00;
                str = imageAttachmentData.A01;
                if (num2 != null) {
                    C208789w1 c208789w12 = (C208789w1) AbstractC272018e.A05(67538);
                    EnumC179158bX enumC179158bX2 = AbstractC203389kh.A00(EnumC179148bW.A06, str).category;
                    String strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A06(c208789w12.A00), enumC179158bX2.xappInformTreatmentCategory.A00(iIntValue == 0 ? C0RG.A01 : C0RG.A00));
                    enumC78663l7A01 = enumC179158bX2.xappInformTreatmentCategory.A01();
                    if (enumC78663l7A01 != null) {
                    }
                }
            }
        }
        return c1gbACn;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QR();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QR c9qr = (C9QR) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        C8W1 c8w1 = C8W1.PREVIEW;
        C8W2 c8w2 = new C8W2();
        c8w2.A00 = c41681s6;
        c9qr.A01 = c8w1;
        c9qr.A00 = c8w2;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A04, this.A01, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
