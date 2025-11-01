package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.IGCrossPostEligibleContent;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageSelfPogIGCrossPostBucketPreview;
import com.facebook.messaging.montage.model.MontageViewerContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.api.model.Reaction;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;

/* renamed from: X.2Su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52152Su extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44791xx A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC881948z A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35801gd A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC90114Ij A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2QP A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    public C52152Su() {
        super("InboxStatusComposeComponent");
    }

    public static final C26T A05(C41681s6 c41681s6, C81473qL c81473qL, C81443qI c81443qI) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A25(C2GD.ABSOLUTE);
        c26uA01.A22(AnonymousClass277.BOTTOM, 0);
        c26uA01.A0b(50.0f);
        c26uA01.A0q(100.0f);
        c26uA01.A1a(c41681s6.A06(C1GE.A03, C52152Su.class, "InboxStatusComposeComponent", new Object[]{c81443qI, c81473qL}, -164054742));
        c26uA01.A17(2132033575);
        return c26uA01.A00;
    }

    public static final C26T A06(C41681s6 c41681s6, C81443qI c81443qI) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A25(C2GD.ABSOLUTE);
        c26uA01.A0b(50.0f);
        c26uA01.A0q(100.0f);
        c26uA01.A1a(c41681s6.A06(C1GE.A03, C52152Su.class, "InboxStatusComposeComponent", new Object[]{c81443qI}, 1192570782));
        c26uA01.A17(2132029286);
        return c26uA01.A00;
    }

    public static final void A07(FbUserSession fbUserSession, C35801gd c35801gd, C2QP c2qp, Integer num) {
        Note note;
        Long lA0g = AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession).A00);
        MontageBucketPreview montageBucketPreview = c35801gd.A01;
        C123755sA c123755sA = null;
        C125025uX c125025uX = montageBucketPreview != null ? new C125025uX(montageBucketPreview) : null;
        NoteWithUserInfo noteWithUserInfo = c35801gd.A02;
        if (noteWithUserInfo != null && (note = noteWithUserInfo.A00) != null) {
            c123755sA = new C123755sA(note.A05);
        }
        C2QP.A05(fbUserSession, null, null, null, c123755sA, null, c125025uX, c2qp, num, 0, lA0g, true, ((C31951Xi) C272118f.A01(83206)).A07(), false, false);
    }

    public static final void A08(FbUserSession fbUserSession, C35801gd c35801gd, C81443qI c81443qI) {
        Long lValueOf;
        Long lA0c;
        if (c35801gd.A02 == null) {
            C2KN c2kn = C2KN.A0C;
            C2KO c2ko = C2KO.A0Z;
            EnumC131656Hr enumC131656Hr = EnumC131656Hr.A0C;
            MontageBucketPreview montageBucketPreview = c35801gd.A01;
            C2KS c2ks = montageBucketPreview != null ? C2KS.A16 : C2KS.A12;
            EnumC81693qi enumC81693qi = EnumC81693qi.A0X;
            Long lA0c2 = C18O.A0c(((FbUserSessionImpl) fbUserSession).A00);
            if (montageBucketPreview != null) {
                lValueOf = Long.valueOf(montageBucketPreview.A03.A00);
                String str = montageBucketPreview.A04.A0G;
                if (str != null) {
                    lA0c = C18O.A0c(str);
                }
                C81443qI.A01(null, enumC81693qi, null, null, enumC131656Hr, c2kn, c2ko, c2ks, c81443qI, lA0c2, null, null, null, lValueOf, lA0c, null, null);
            }
            lValueOf = null;
            lA0c = null;
            C81443qI.A01(null, enumC81693qi, null, null, enumC131656Hr, c2kn, c2ko, c2ks, c81443qI, lA0c2, null, null, null, lValueOf, lA0c, null, null);
        }
    }

    public static final boolean A09() {
        try {
            return ((C2WI) AbstractC272018e.A05(65882)).A02(CallerContext.A0B("InboxStatusComposeComponentSpec"), "fx_cal_android_montage");
        } catch (Exception e) {
            C18960nH.A0H("InboxStatusComposeComponentSpec", "Failed to check for linked IG account", e);
            return false;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fd  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        Long lValueOf;
        Long lValueOf2;
        C62112rg c62112rgA00;
        switch (c89744Gn.A01) {
            case -1932591986:
                C52152Su c52152Su = (C52152Su) c89744Gn.A00.A01;
                FbUserSession fbUserSession = c52152Su.A00;
                C35801gd c35801gd = c52152Su.A03;
                C44791xx c44791xx = c52152Su.A01;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0J(c35801gd, c44791xx);
                c44791xx.A02(fbUserSession, c35801gd);
                return null;
            case -1522999865:
                C52152Su c52152Su2 = (C52152Su) c89744Gn.A00.A01;
                C35801gd c35801gd2 = c52152Su2.A03;
                InterfaceC881948z interfaceC881948z = c52152Su2.A02;
                C2QP c2qp = c52152Su2.A05;
                FbUserSession fbUserSession2 = c52152Su2.A00;
                C18Q.A0J(1, c35801gd2, interfaceC881948z, c2qp, fbUserSession2);
                A07(fbUserSession2, c35801gd2, c2qp, C0RG.A0j);
                interfaceC881948z.CWR(c35801gd2);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -164054742:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                Object[] objArr = c89744Gn.A03;
                C81443qI c81443qI = (C81443qI) objArr[0];
                C81473qL c81473qL = (C81473qL) objArr[1];
                C52152Su c52152Su3 = (C52152Su) c4aq;
                C81323q6 c81323q6 = (C81323q6) C1GB.A01(c41681s6).A00();
                C35801gd c35801gd3 = c52152Su3.A03;
                InterfaceC90114Ij interfaceC90114Ij = c52152Su3.A04;
                InterfaceC881948z interfaceC881948z2 = c52152Su3.A02;
                C2QP c2qp2 = c52152Su3.A05;
                FbUserSession fbUserSession3 = c52152Su3.A00;
                C81393qD c81393qD = c81323q6.A01;
                C81413qF c81413qF = c81323q6.A02;
                C81403qE c81403qE = c81323q6.A03;
                int i = c81323q6.A00;
                C24750yX.A0G(c41681s6, 0);
                C18O.A1L(c35801gd3, 1, interfaceC881948z2);
                C18P.A1K(c2qp2, fbUserSession3);
                C24750yX.A0G(c81393qD, 6);
                C24750yX.A0G(c81443qI, 10);
                C24750yX.A0G(c81473qL, 11);
                C36251hR c36251hR = (C36251hR) C272118f.A01(98436);
                AbstractC272018e.A05(68418);
                MontageBucketPreview montageBucketPreview = c35801gd3.A01;
                C81483qM c81483qM = (C81483qM) AbstractC272018e.A05(101269);
                if (montageBucketPreview != null) {
                    if (interfaceC90114Ij != null && c36251hR.A00()) {
                        if (C18N.A1X(c36251hR.A00, 36322959329742382L)) {
                            String str = montageBucketPreview.A05.A17;
                            C24750yX.A0C(str);
                            interfaceC90114Ij.C96(c35801gd3, C0RG.A00, str);
                        } else {
                            interfaceC90114Ij.CFk(c35801gd3, montageBucketPreview.A03.A00);
                        }
                        A07(fbUserSession3, c35801gd3, c2qp2, C0RG.A0C);
                        String str2 = montageBucketPreview.A06.f3830id;
                        C24750yX.A0C(str2);
                        c81393qD.A05(fbUserSession3, null, Long.parseLong(str2));
                        return null;
                    }
                } else if (interfaceC90114Ij != null && A09() && c81413qF != null && C18N.A1X(C1CO.A03(), 72343686104492173L) && c81403qE != null && c81403qE.A01 != null && C34671GdP.A00() && c81483qM.A00()) {
                    int i2 = i + 1;
                    if (c41681s6.A02 != null) {
                        c41681s6.A0S(new C52122Sr(AnonymousClass001.A1Z(i2), 0), "updateState:InboxStatusComposeComponent.updateIgCrossPostContentUpdateTrigger");
                    }
                    IGCrossPostEligibleContent iGCrossPostEligibleContentA00 = c81403qE.A00();
                    try {
                        C2SH c2sh = (C2SH) C1C7.A01(null, null, fbUserSession3, 67426);
                        MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = new MontageSelfPogIGCrossPostBucketPreview(iGCrossPostEligibleContentA00, C18P.A0Y());
                        Lock lockWriteLock = c2sh.A0C.writeLock();
                        C24750yX.A0F(lockWriteLock);
                        lockWriteLock.lock();
                        try {
                            List list = c2sh.A0B;
                            AbstractC11850Vz.A08(list, C75113cV.A00);
                            list.add(0, new MontageViewerContent(null, null, null, montageSelfPogIGCrossPostBucketPreview));
                            lockWriteLock.unlock();
                        } catch (Throwable th) {
                            lockWriteLock.unlock();
                            throw th;
                        }
                    } catch (Exception e) {
                        C18960nH.A0H("InboxStatusComposeComponentSpec", "Failed to update montage viewer content items for IG cross-post", e);
                    }
                    String str3 = ((FbUserSessionImpl) fbUserSession3).A00;
                    interfaceC90114Ij.C96(c35801gd3, C0RG.A0N, str3);
                    long j = Long.parseLong(str3);
                    EnumC143056mU enumC143056mU = EnumC143056mU.A0C;
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c81473qL.A00), "messenger_meta_ig_cross_posting_self_pog_ring_click_event");
                    if (c62112rgA0A.isSampled()) {
                        AnonymousClass307 anonymousClass307 = new AnonymousClass307();
                        anonymousClass307.A01(C2KS.A0R, "type");
                        C18O.A10(new AnonymousClass308(), anonymousClass307, Long.valueOf(j));
                        AnonymousClass306 anonymousClass306 = new AnonymousClass306();
                        anonymousClass306.A01(C2KN.A0C, "major_surface");
                        anonymousClass306.A01(C2KO.A0f, "minor_surface");
                        anonymousClass306.A01(enumC143056mU.A00(), "entry_point");
                        c62112rgA0A.A0C();
                        C62112rg.A01(anonymousClass306, anonymousClass307, c62112rgA0A);
                        c62112rgA0A.Beo();
                        return null;
                    }
                    return null;
                }
                if (C18N.A1X(c36251hR.A00, 36322959329218092L) && !C18N.A1X(C1CO.A03(), 72340576557274678L)) {
                    interfaceC881948z2.CWR(c35801gd3);
                    A07(fbUserSession3, c35801gd3, c2qp2, C0RG.A0j);
                    return null;
                }
                interfaceC881948z2.CWQ(null, c35801gd3);
                A07(fbUserSession3, c35801gd3, c2qp2, C0RG.A0u);
                A08(fbUserSession3, c35801gd3, c81443qI);
                return null;
            case 71235917:
                InterfaceC881948z interfaceC881948z3 = ((C52152Su) c89744Gn.A00.A01).A02;
                C24750yX.A0G(interfaceC881948z3, 1);
                return Boolean.valueOf(interfaceC881948z3.CWS());
            case 1192570782:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                C81443qI c81443qI2 = (C81443qI) c89744Gn.A03[0];
                C52152Su c52152Su4 = (C52152Su) c4aq2;
                C35801gd c35801gd4 = c52152Su4.A03;
                InterfaceC881948z interfaceC881948z4 = c52152Su4.A02;
                C2QP c2qp3 = c52152Su4.A05;
                FbUserSession fbUserSession4 = c52152Su4.A00;
                C18Q.A0J(1, c35801gd4, interfaceC881948z4, c2qp3, fbUserSession4);
                C24750yX.A0G(c81443qI2, 5);
                interfaceC881948z4.CWQ(null, c35801gd4);
                A07(fbUserSession4, c35801gd4, c2qp3, C0RG.A0u);
                A08(fbUserSession4, c35801gd4, c81443qI2);
                return null;
            case 1803022739:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                Object[] objArr2 = c89744Gn.A03;
                C81433qH c81433qH = (C81433qH) objArr2[0];
                C81443qI c81443qI3 = (C81443qI) objArr2[1];
                C81473qL c81473qL2 = (C81473qL) objArr2[2];
                C52152Su c52152Su5 = (C52152Su) c4aq3;
                AnonymousClass260 anonymousClass260A0I = c41681s62.A05;
                if (anonymousClass260A0I == null) {
                    anonymousClass260A0I = c41681s62.A0I();
                }
                C81323q6 c81323q62 = (C81323q6) anonymousClass260A0I.A00();
                C35801gd c35801gd5 = c52152Su5.A03;
                C44791xx c44791xx2 = c52152Su5.A01;
                FbUserSession fbUserSession5 = c52152Su5.A00;
                C2QP c2qp4 = c52152Su5.A05;
                C81413qF c81413qF2 = c81323q62.A02;
                C81403qE c81403qE2 = c81323q62.A03;
                C24750yX.A0G(c35801gd5, 1);
                C24750yX.A0G(c44791xx2, 2);
                C24750yX.A0G(fbUserSession5, 3);
                C24750yX.A0G(c2qp4, 4);
                C24750yX.A0G(c81433qH, 7);
                C24750yX.A0G(c81443qI3, 8);
                C24750yX.A0G(c81473qL2, 9);
                C81433qH.A03(EnumC81683qh.AN_TRAY, null, c81433qH, null, 3, false, false);
                C2KN c2kn = C2KN.A0C;
                C2KO c2ko = C2KO.A0Z;
                C2KS c2ks = C2KS.A06;
                EnumC81693qi enumC81693qi = EnumC81693qi.A0X;
                String str4 = ((FbUserSessionImpl) fbUserSession5).A00;
                Long lValueOf3 = Long.valueOf(Long.parseLong(str4));
                MontageBucketPreview montageBucketPreview2 = c35801gd5.A01;
                if (montageBucketPreview2 != null) {
                    lValueOf = Long.valueOf(montageBucketPreview2.A03.A00);
                    String str5 = montageBucketPreview2.A04.A0G;
                    if (str5 != null) {
                        lValueOf2 = Long.valueOf(Long.parseLong(str5));
                    }
                    C81443qI.A02(null, enumC81693qi, null, null, null, c2kn, c2ko, c2ks, c81443qI3, lValueOf3, null, null, lValueOf, lValueOf2, null, null);
                    c44791xx2.A01(fbUserSession5, c35801gd5);
                    A07(fbUserSession5, c35801gd5, c2qp4, C0RG.A00);
                    if (montageBucketPreview2 == null && A09() && c81413qF2 != null && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343686104492173L) && c81403qE2 != null && c81403qE2.A01 != null && C34671GdP.A00()) {
                        long j2 = Long.parseLong(str4);
                        EnumC143056mU enumC143056mU2 = EnumC143056mU.A0C;
                        c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c81473qL2.A00.A00.get()), C1OD.A02, "messenger_meta_ig_cross_posting_self_pog_ring_impression_event");
                        if (c62112rgA00.isSampled()) {
                            C30A c30a = new C30A();
                            c30a.A01(C2KS.A0R, "type");
                            C30B c30b = new C30B();
                            c30b.A06("id", Long.valueOf(j2));
                            c30a.A02(c30b, "user");
                            AnonymousClass309 anonymousClass309 = new AnonymousClass309();
                            anonymousClass309.A01(c2kn, "major_surface");
                            anonymousClass309.A01(C2KO.A0f, "minor_surface");
                            anonymousClass309.A01(enumC143056mU2.A00(), "entry_point");
                            c62112rgA00.A5q(C2KL.ONE_PX_IMPRESSION, "event_type");
                            c62112rgA00.A7h(anonymousClass309, "surface");
                            c62112rgA00.A7h(c30a, "target");
                            c62112rgA00.Beo();
                            return null;
                        }
                    }
                    return null;
                }
                lValueOf = null;
                lValueOf2 = null;
                C81443qI.A02(null, enumC81693qi, null, null, null, c2kn, c2ko, c2ks, c81443qI3, lValueOf3, null, null, lValueOf, lValueOf2, null, null);
                c44791xx2.A01(fbUserSession5, c35801gd5);
                A07(fbUserSession5, c35801gd5, c2qp4, C0RG.A00);
                if (montageBucketPreview2 == null) {
                    long j22 = Long.parseLong(str4);
                    EnumC143056mU enumC143056mU22 = EnumC143056mU.A0C;
                    c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c81473qL2.A00.A00.get()), C1OD.A02, "messenger_meta_ig_cross_posting_self_pog_ring_impression_event");
                    if (c62112rgA00.isSampled()) {
                    }
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0561  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C26u c26uA01;
        ArrayList arrayListA0e;
        C81543qS c81543qS;
        String str;
        Note note;
        C95214d3 c95214d3;
        String strA00;
        C84793wt c84793wtA00;
        EG3 eg3;
        InterfaceC50456OTm interfaceC50456OTm;
        int iBBA;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C81323q6 c81323q6 = (C81323q6) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A06;
        C35801gd c35801gd = this.A03;
        String str2 = c81323q6.A04;
        C81403qE c81403qE = c81323q6.A03;
        C81413qF c81413qF = c81323q6.A02;
        int i = c81323q6.A00;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(c35801gd, 3);
        C24750yX.A0G(str2, 4);
        C24750yX.A0G(c81403qE, 5);
        C24750yX.A0G(c81413qF, 6);
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340576554325532L);
        C36251hR c36251hR = (C36251hR) C272118f.A01(98436);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c36251hR.A00;
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36322959329218092L);
        C272118f.A01(98438);
        Object objA01 = C1C7.A01(null, null, fbUserSession, 83211);
        C81443qI c81443qI = (C81443qI) C1C7.A01(null, null, fbUserSession, 83213);
        C81453qJ c81453qJ = (C81453qJ) C1C7.A01(null, null, fbUserSession, 83222);
        AbstractC272018e.A05(83179);
        C81473qL c81473qL = (C81473qL) AbstractC272018e.A05(101271);
        String strA0P = (c81453qJ.A00 == null || C18N.A08(C1CO.A03(), 72622051530441657L) != 1) ? str2 : c41681s6.A0P(2132029199);
        C26T c26tA05 = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0Z(0.0f);
        anonymousClass273A01.A2Q(C28u.FLEX_START);
        anonymousClass273A01.A2F(false);
        if (zAc42 && zAc4) {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0N();
            c26uA01.A0p(AbstractC480629q.A00(C41681s6.A00(c41681s6), fbUserSession, c35791gc));
            c26uA01.A0R();
            c26uA01.A2P(A06(c41681s6, c81443qI));
            c26uA01.A2P(A05(c41681s6, c81473qL, c81443qI));
        } else {
            c26uA01 = null;
        }
        anonymousClass273A01.A2O(c26uA01);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0Z(0.0f);
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        c26uA012.A2Q(c28u);
        c26uA012.A2F(false);
        c26uA012.A2P((!zAc42 || zAc4) ? null : A06(c41681s6, c81443qI));
        if (zAc42 && !zAc4) {
            c26tA05 = A05(c41681s6, c81473qL, c81443qI);
        }
        c26uA012.A2P(c26tA05);
        NoteWithUserInfo noteWithUserInfo = c35801gd.A02;
        Note note2 = noteWithUserInfo != null ? noteWithUserInfo.A00 : null;
        UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, ((FbUserSessionImpl) fbUserSession).A00);
        C81483qM c81483qM = (C81483qM) AbstractC272018e.A05(101269);
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(36322959329218092L);
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6);
        c53402ZqA05.A2P(fbUserSession);
        c53402ZqA05.A2S(userKey);
        c53402ZqA05.A2R(migColorScheme);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        c53402ZqA05.A2Q(AbstractC480629q.A03(context, fbUserSession, c35791gc));
        c53402ZqA05.A1o(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c53402ZqA05.A1s(anonymousClass277, AbstractC480629q.A01(context, fbUserSession, c35791gc));
        MontageBucketPreview montageBucketPreview = c35801gd.A01;
        if (montageBucketPreview != null) {
            if (c36251hR.A00()) {
                c53402ZqA05.A2Q(AbstractC480629q.A04(context, fbUserSession, c35791gc));
                AbstractC272018e.A05(68042);
                Integer numA00 = C2QS.A00(montageBucketPreview);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341422656854918L)) {
                    iBBA = numA00.intValue() == 4 ? migColorScheme.BB8() : migColorScheme.BB9();
                    c53402ZqA05.A01.A00 = iBBA;
                } else {
                    if (C0RG.A0C == numA00) {
                        iBBA = migColorScheme.BBA();
                    }
                    c53402ZqA05.A01.A00 = iBBA;
                }
            }
        } else if (zAc43 && A09() && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343686104492173L) && c81483qM.A00() && c81403qE.A01 != null && C34671GdP.A00()) {
            c53402ZqA05.A2Q(AbstractC480629q.A04(context, fbUserSession, c35791gc));
            EnumC53392Zp enumC53392Zp = EnumC53392Zp.A03;
            C53382Zo c53382Zo = c53402ZqA05.A01;
            c53382Zo.A09 = enumC53392Zp;
            c53382Zo.A00 = 0;
        }
        if (note2 != null) {
            C62R c62r = (C62R) C272118f.A01(83214);
            String str3 = note2.A0M;
            C24750yX.A0G(str3, 0);
            if (!c62r.A03 && str3.equals(c62r.A00)) {
                c62r.A03 = true;
                ((QuickPerformanceLogger) c62r.A04.A00.get()).markerPoint(913375233, "self_note_populated");
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C62R.A00(c62r);
            }
        }
        if (zAc43 && A09() && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343686104492173L) && c81483qM.A00()) {
            G2L g2l = new G2L(c41681s6, c81403qE, i);
            C34671GdP c34671GdP = c81403qE.A01;
            if (c34671GdP == null) {
                c34671GdP = (C34671GdP) AbstractC272018e.A08(null, c81403qE.A02.A00.A00, 101267);
                c81403qE.A01 = c34671GdP;
            }
            c81403qE.A00 = g2l;
            if (c34671GdP != null) {
                C33832FwY c33832FwY = new C33832FwY(c81403qE);
                long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72625161081259774L);
                if (jAxI == 1) {
                    c95214d3 = c34671GdP.A00;
                    strA00 = ECE.A00(41);
                    if (!c95214d3.A0F(strA00)) {
                        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                        C84783ws c84783ws = new C84783ws(C670331v.class, null, "GetEligibleContentForCrossPostingOneHour", null, "fbandroid", null, 583913979, 0, 2104288914L, 2104288914L, false, true);
                        c84783ws.A00 = graphQlQueryParamSet;
                        c84793wtA00 = C84793wt.A00(c84783ws);
                        C24750yX.A0F(c84793wtA00);
                        c84793wtA00.A07 = new C53582a8(980316906752658L);
                        eg3 = new EG3(c33832FwY, c34671GdP, 1);
                        interfaceC50456OTm = C34858GgZ.A00;
                        c95214d3.A09(fbUserSession, interfaceC50456OTm, eg3, c84793wtA00, strA00, c34671GdP.A03);
                    }
                } else if (jAxI == 2) {
                    c95214d3 = c34671GdP.A00;
                    strA00 = ECE.A00(41);
                    if (!c95214d3.A0F(strA00)) {
                        GraphQlQueryParamSet graphQlQueryParamSet2 = new GraphQlQueryParamSet();
                        C84783ws c84783ws2 = new C84783ws(C670431w.class, null, "GetEligibleContentForCrossPostingOneMinute", null, "fbandroid", null, -1287719574, 0, 776402031L, 776402031L, false, true);
                        c84783ws2.A00 = graphQlQueryParamSet2;
                        c84793wtA00 = C84793wt.A00(c84783ws2);
                        C24750yX.A0F(c84793wtA00);
                        c84793wtA00.A07 = new C53582a8(980316906752658L);
                        eg3 = new EG3(c33832FwY, c34671GdP, 2);
                        interfaceC50456OTm = C34859Gga.A00;
                        c95214d3.A09(fbUserSession, interfaceC50456OTm, eg3, c84793wtA00, strA00, c34671GdP.A03);
                    }
                }
            }
        }
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A2P(c53402ZqA05.A2N());
        c26uA013.A2F(false);
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 82481);
        C29931Lm c29931Lm2 = new C29931Lm(fbUserSession, 83140);
        if (note2 == null) {
            c81543qS = new C81543qS(fbUserSession, null, null, migColorScheme, null, null, strA0P, null);
        } else {
            P1N p1nA00 = ((C81343q8) c29931Lm.get()).A00(note2);
            C122775qE c122775qE = (C122775qE) c29931Lm2.get();
            synchronized (c122775qE.A06) {
                List listSingletonList = Collections.singletonList("");
                C24750yX.A0C(listSingletonList);
                List list = c122775qE.A07;
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Reaction) it.next()).A01);
                }
                ArrayList arrayListA0e2 = AbstractC12100Xa.A0e(arrayList, listSingletonList);
                List listSingletonList2 = Collections.singletonList("");
                C24750yX.A0C(listSingletonList2);
                arrayListA0e = AbstractC12100Xa.A0e(listSingletonList2, arrayListA0e2);
            }
            c81543qS = new C81543qS(fbUserSession, p1nA00, null, migColorScheme, note2, null, null, arrayListA0e);
        }
        c26uA013.A2P(c81543qS);
        c26uA013.A2P((((C81553qT) C272118f.A01(66055)).A00(fbUserSession) && mobileConfigUnsafeContext.Ac4(36322959329218092L) && !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340576557274678L)) ? new C82473s9(fbUserSession, c41681s6.A06(C1GE.A03, C52152Su.class, "InboxStatusComposeComponent", null, -1522999865), migColorScheme) : null);
        c26uA012.A2P(c26uA013.A00);
        String strA002 = AbstractC63882uw.A00(c41681s6, c36251hR, montageBucketPreview, noteWithUserInfo);
        C29V c29v = (mobileConfigUnsafeContext.Ac4(36322959329218092L) || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340576557274678L) ? montageBucketPreview == null : noteWithUserInfo == null) ? C29V.A0B : C29V.A09;
        C29T c29t = C29T.A0A;
        C29W c29w = C29W.A02;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C2H1 c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, new C29X(new C29X(null, new C61692qy(num, c28u, 1)), new C61682qx(num, 0, Double.doubleToRawLongBits(AbstractC81563qU.A00(num)))), c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA002, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A2R(c28u);
        c26uA014.A2S(EnumC49622Gn.CENTER);
        c26uA014.A2P(c2h1);
        c26uA014.A1s(anonymousClass277, 4.0f);
        c26uA012.A2P(c26uA014.A00);
        c26uA012.A0p(AbstractC480629q.A00(context, fbUserSession, c35791gc));
        c26uA012.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190004);
        c26uA012.A1q(anonymousClass277);
        anonymousClass273A01.A2P(c26uA012.A00);
        anonymousClass273A01.A2R(C28u.FLEX_END);
        C1GE c1ge = C1GE.A03;
        anonymousClass273A01.A1l(c41681s6.A06(c1ge, C52152Su.class, "InboxStatusComposeComponent", new Object[]{objA01, c81443qI, c81473qL}, 1803022739));
        anonymousClass273A01.A1f(c41681s6.A06(c1ge, C52152Su.class, "InboxStatusComposeComponent", null, -1932591986));
        anonymousClass273A01.A1g(c41681s6.A06(c1ge, C52152Su.class, "InboxStatusComposeComponent", null, 71235917));
        anonymousClass273A01.A28("android.widget.Button");
        String strA003 = AbstractC63882uw.A00(c41681s6, c36251hR, montageBucketPreview, noteWithUserInfo);
        if (noteWithUserInfo == null || (note = noteWithUserInfo.A00) == null || (str = note.A0M) == null) {
            str = str2;
        }
        anonymousClass273A01.A2L(AbstractC10760Rg.A0k(strA003, ", ", str));
        if (!zAc42) {
            anonymousClass273A01.A1a(c41681s6.A06(c1ge, C52152Su.class, "InboxStatusComposeComponent", new Object[]{c81443qI}, 1192570782));
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A05, this.A03, this.A06, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
