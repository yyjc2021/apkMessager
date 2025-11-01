package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.plugins.suggestedchatrequestlist.suggestedchatrequestemptystate.SuggestedChatRequestEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.plugins.suggestedchatrequestlist.suggestedchatrequestlist.SuggestedChatRequestListImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.systrace.Systrace;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4G extends C62082rd {
    public static final String __redex_internal_original_name = "SuggestedChatRequestsFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public EnumC28011By A03;
    public C93814aK A04;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C27440Cv9 A0A;
    public final C273418w A06 = C273318u.A00(82400);
    public final C273418w A05 = AbstractC22354AkF.A0V(this);

    public B4G() {
        Integer num = C0RG.A0C;
        this.A07 = AnonymousClass016.A00(num, C22592AoB.A00(this, 44));
        this.A09 = AnonymousClass016.A00(num, C22592AoB.A00(this, 46));
        this.A08 = AnonymousClass016.A00(num, C22592AoB.A00(this, 45));
        this.A0A = new C27440Cv9(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00a2 A[Catch: Exception -> 0x00a7, all -> 0x00ad, TRY_LEAVE, TryCatch #2 {Exception -> 0x00a7, blocks: (B:114:0x0054, B:116:0x0058, B:118:0x005e, B:126:0x0078, B:128:0x0084, B:129:0x00a2, B:119:0x0063, B:121:0x0069, B:123:0x006d, B:124:0x0072), top: B:196:0x0054, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00c1 A[Catch: all -> 0x024c, TRY_LEAVE, TryCatch #4 {all -> 0x024c, blocks: (B:111:0x0043, B:113:0x0048, B:137:0x00b8, B:134:0x00ae, B:185:0x0244, B:186:0x0247, B:138:0x00bb, B:140:0x00c1, B:176:0x0227, B:178:0x022f, B:182:0x0239, B:142:0x017a, B:144:0x017e, B:168:0x01f2, B:165:0x01e6, B:169:0x01f5, B:171:0x01f9, B:173:0x021e, B:145:0x018a, B:147:0x018e, B:149:0x0194, B:157:0x01ae, B:159:0x01ba, B:160:0x01de, B:150:0x0199, B:152:0x019f, B:154:0x01a3, B:155:0x01a8, B:162:0x01e2, B:163:0x01e4, B:141:0x00c9, B:180:0x0237, B:172:0x0201, B:114:0x0054, B:116:0x0058, B:118:0x005e, B:126:0x0078, B:128:0x0084, B:129:0x00a2, B:119:0x0063, B:121:0x0069, B:123:0x006d, B:124:0x0072, B:131:0x00a8, B:132:0x00ac), top: B:199:0x0043, inners: #0, #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x017a A[Catch: all -> 0x024c, TRY_ENTER, TryCatch #4 {all -> 0x024c, blocks: (B:111:0x0043, B:113:0x0048, B:137:0x00b8, B:134:0x00ae, B:185:0x0244, B:186:0x0247, B:138:0x00bb, B:140:0x00c1, B:176:0x0227, B:178:0x022f, B:182:0x0239, B:142:0x017a, B:144:0x017e, B:168:0x01f2, B:165:0x01e6, B:169:0x01f5, B:171:0x01f9, B:173:0x021e, B:145:0x018a, B:147:0x018e, B:149:0x0194, B:157:0x01ae, B:159:0x01ba, B:160:0x01de, B:150:0x0199, B:152:0x019f, B:154:0x01a3, B:155:0x01a8, B:162:0x01e2, B:163:0x01e4, B:141:0x00c9, B:180:0x0237, B:172:0x0201, B:114:0x0054, B:116:0x0058, B:118:0x005e, B:126:0x0078, B:128:0x0084, B:129:0x00a2, B:119:0x0063, B:121:0x0069, B:123:0x006d, B:124:0x0072, B:131:0x00a8, B:132:0x00ac), top: B:199:0x0043, inners: #0, #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01de A[Catch: Exception -> 0x01e1, all -> 0x01e5, TRY_LEAVE, TryCatch #6 {Exception -> 0x01e1, blocks: (B:145:0x018a, B:147:0x018e, B:149:0x0194, B:157:0x01ae, B:159:0x01ba, B:160:0x01de, B:150:0x0199, B:152:0x019f, B:154:0x01a3, B:155:0x01a8), top: B:194:0x018a, outer: #0 }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.1YE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A01(B4G b4g, List list) {
        long j;
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        int i;
        Object obj;
        Object obj2;
        long j2;
        boolean zA0F;
        boolean zA002;
        Boolean bool2;
        Boolean boolBZU2;
        C1GB c1gb;
        LithoView lithoView = b4g.A02;
        if (lithoView == null) {
            throw AnonymousClass001.A0O();
        }
        C1GB c1gb2 = null;
        C1YE c1ye = b4g.A00;
        if (c1ye == 0) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        CW4 cw4 = ((C26716CiP) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_suggestchatrequestlist_SuggestedChatRequestListInterfaceSpec", "All", new Object[]{c1ye, lithoView.A0A, C273418w.A0D(b4g.A05), list, b4g.A0A, Long.valueOf(AbstractC22358AkJ.A0C(b4g.A09))})).A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = cw4.A07;
        c1ye2.A05("messaging.communitymessaging.suggestchatrequestlist.SuggestedChatRequestListInterfaceSpec", "getComponent");
        try {
            if (cw4.A09 != null) {
                obj = cw4.A09;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                return c1gb2;
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye = cw4.A07;
                c1ye.A02("messaging.communitymessaging.suggestedchatrequestlist.suggestedchatrequestemptystate.SuggestedChatRequestEmptyStateImplementation");
                try {
                    C4H2 c4h2 = cw4.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.suggestedchatrequestlist.CommunitymessagingSuggestedchatrequestlistKillSwitch")) == null) {
                        int i2 = C1Y5.A00;
                        zA00 = (AbstractC26687Chv.A00 != i2 || (bool = AbstractC26687Chv.A01) == null) ? AbstractC26687Chv.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        List list2 = cw4.A0B;
                        C24750yX.A0G(list2, 0);
                        if (list2.isEmpty()) {
                            C41681s6 c41681s6 = cw4.A03;
                            MigColorScheme migColorScheme = cw4.A08;
                            FbUserSession fbUserSession = cw4.A01;
                            AbstractC93764aE.A0j(1, c41681s6, migColorScheme, fbUserSession);
                            SuggestedChatRequestEmptyStateImplementation suggestedChatRequestEmptyStateImplementation = new SuggestedChatRequestEmptyStateImplementation();
                            suggestedChatRequestEmptyStateImplementation.A01 = c41681s6;
                            suggestedChatRequestEmptyStateImplementation.A02 = migColorScheme;
                            suggestedChatRequestEmptyStateImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            cw4.A04 = suggestedChatRequestEmptyStateImplementation;
                            cw4.A09 = C1Y5.A02;
                        } else {
                            cw4.A09 = C1Y5.A03;
                        }
                        C18P.A17(c1ye);
                        obj = cw4.A09;
                        obj2 = C1Y5.A03;
                        try {
                            try {
                                if (obj == obj2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2.A04("messaging.communitymessaging.suggestedchatrequestlist.suggestedchatrequestemptystate.SuggestedChatRequestEmptyStateImplementation", "getComponent");
                                    SuggestedChatRequestEmptyStateImplementation suggestedChatRequestEmptyStateImplementation2 = cw4.A04;
                                    C41681s6 c41681s62 = suggestedChatRequestEmptyStateImplementation2.A01;
                                    C26u c26uA01 = C26D.A01(c41681s62, null, 0);
                                    C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
                                    AbstractC22353AkE.A1O(c33291beA0Z, C01925.member_requests_empty_state_decor_image_placeholder_light);
                                    C33331bj c33331bjA0S = AbstractC22359AkK.A0S(c33291beA0Z, C01925.member_requests_empty_state_decor_image_placeholder_dark);
                                    C33291be c33291beA0Z2 = AbstractC22352AkD.A0Z();
                                    AbstractC22353AkE.A1O(c33291beA0Z2, C01892.member_requests_empty_state_decor_image_light);
                                    C33331bj c33331bjA0S2 = AbstractC22359AkK.A0S(c33291beA0Z2, C01892.member_requests_empty_state_decor_image_dark);
                                    C26u c26uA012 = C26D.A01(suggestedChatRequestEmptyStateImplementation2.A01, null, 0);
                                    MigColorScheme migColorScheme2 = suggestedChatRequestEmptyStateImplementation2.A02;
                                    int iA02 = AbstractC22359AkK.A02(c33331bjA0S2, migColorScheme2);
                                    int iA022 = AbstractC22359AkK.A02(c33331bjA0S, migColorScheme2);
                                    C29Y c29y = C29X.A02;
                                    c26uA012.A2P(new C24935Bno(AbstractC165637oT.A0J(AbstractC22361AkM.A0J(null, 180.0d, 0), 120.0d, 0), 0.0f, iA02, iA022));
                                    EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                                    AbstractC165617oR.A1B(c26uA012, enumC45451zD);
                                    AbstractC22352AkD.A1G(c26uA012, c26uA01);
                                    C2HE c2heA05 = C2H9.A05(c41681s62, 0);
                                    AbstractC165607oQ.A1P(c41681s62, c2heA05, 2132020021);
                                    MigColorScheme migColorScheme3 = suggestedChatRequestEmptyStateImplementation2.A02;
                                    c2heA05.A2p(migColorScheme3);
                                    c2heA05.A2U();
                                    c2heA05.A2Y();
                                    AbstractC165617oR.A1B(c2heA05, EnumC45451zD.A05);
                                    AbstractC165607oQ.A1L(c26uA01, c2heA05);
                                    C2HE c2heA052 = C2H9.A05(c41681s62, 0);
                                    AbstractC165607oQ.A1P(c41681s62, c2heA052, 2132020020);
                                    c2heA052.A2p(migColorScheme3);
                                    c2heA052.A2V();
                                    c2heA052.A2b();
                                    c2heA052.A2Q();
                                    c2heA052.A01.A06 = 1.2f;
                                    c2heA052.A0p(262.0f);
                                    AbstractC165607oQ.A1L(c26uA01, c2heA052);
                                    c26uA01.A2U();
                                    c26uA01.A2V();
                                    C18O.A13(c26uA01, enumC45451zD, AnonymousClass277.LEFT);
                                    c26uA01.A0K();
                                    C26T c26t = c26uA01.A00;
                                    j2 = c1ye2.A00;
                                    c1gb = c26t;
                                    c1gb2 = c26t;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                        c1gb2 = c1gb;
                                    }
                                } else {
                                    if (cw4.A0A == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        C1YE c1ye3 = cw4.A07;
                                        c1ye3.A02("messaging.communitymessaging.suggestedchatrequestlist.suggestedchatrequestlist.SuggestedChatRequestListImplementation");
                                        try {
                                            try {
                                                C4H2 c4h22 = cw4.A02;
                                                if (c4h22 == null || (boolBZU2 = c4h22.BZU("com.facebook.messaging.communitymessaging.plugins.suggestedchatrequestlist.CommunitymessagingSuggestedchatrequestlistKillSwitch")) == null) {
                                                    int i3 = C1Y5.A00;
                                                    zA002 = (AbstractC26687Chv.A00 != i3 || (bool2 = AbstractC26687Chv.A01) == null) ? AbstractC26687Chv.A00(c1ye3, atomicIntegerA15, i3) : bool2.booleanValue();
                                                } else {
                                                    zA002 = boolBZU2.booleanValue();
                                                }
                                                if (zA002) {
                                                    List list3 = cw4.A0B;
                                                    C24750yX.A0G(list3, 0);
                                                    if (AbstractC165607oQ.A1b(list3)) {
                                                        FbUserSession fbUserSession2 = cw4.A01;
                                                        MigColorScheme migColorScheme4 = cw4.A08;
                                                        C27440Cv9 c27440Cv9 = cw4.A06;
                                                        long j3 = cw4.A00;
                                                        AbstractC93764aE.A0k(1, fbUserSession2, migColorScheme4, c27440Cv9);
                                                        SuggestedChatRequestListImplementation suggestedChatRequestListImplementation = new SuggestedChatRequestListImplementation();
                                                        suggestedChatRequestListImplementation.A01 = fbUserSession2;
                                                        suggestedChatRequestListImplementation.A04 = list3;
                                                        suggestedChatRequestListImplementation.A03 = migColorScheme4;
                                                        suggestedChatRequestListImplementation.A02 = c27440Cv9;
                                                        suggestedChatRequestListImplementation.A00 = j3;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        cw4.A05 = suggestedChatRequestListImplementation;
                                                        cw4.A0A = C1Y5.A02;
                                                    } else {
                                                        cw4.A0A = obj2;
                                                    }
                                                    C18P.A17(c1ye3);
                                                }
                                            } catch (Exception e) {
                                                cw4.A0A = obj2;
                                                throw e;
                                            }
                                        } finally {
                                            th = th;
                                            j = c1ye3.A00;
                                            if (!Systrace.A0F(j)) {
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (cw4.A0A != obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye2.A04("messaging.communitymessaging.suggestedchatrequestlist.suggestedchatrequestlist.SuggestedChatRequestListImplementation", "getComponent");
                                        SuggestedChatRequestListImplementation suggestedChatRequestListImplementation2 = cw4.A05;
                                        FbUserSession fbUserSession3 = suggestedChatRequestListImplementation2.A01;
                                        List list4 = suggestedChatRequestListImplementation2.A04;
                                        MigColorScheme migColorScheme5 = suggestedChatRequestListImplementation2.A03;
                                        C27440Cv9 c27440Cv92 = suggestedChatRequestListImplementation2.A02;
                                        AbstractC22363AkO.A1U(fbUserSession3, list4, migColorScheme5, c27440Cv92);
                                        C24345BeI c24345BeI = new C24345BeI();
                                        c24345BeI.A00 = fbUserSession3;
                                        c24345BeI.A03 = list4;
                                        c24345BeI.A02 = migColorScheme5;
                                        c24345BeI.A01 = c27440Cv92;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        if (zA0F) {
                                            c1gb = c24345BeI;
                                            C0CT.A00(j2, 820237276);
                                            c1gb2 = c1gb;
                                        }
                                    }
                                }
                                return c1gb2;
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye2.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                } catch (Exception e3) {
                    cw4.A09 = C1Y5.A03;
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye2.A00();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2054943032);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A02 = lithoViewA0Q;
        C0DX.A08(2126353254, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(-805577924);
        super.onDestroyView();
        this.A02 = null;
        C93814aK c93814aK = this.A04;
        if (c93814aK == null) {
            str = "viewOrientationLockHelper";
        } else {
            c93814aK.A05(-1);
            C27619Cyk c27619Cyk = (C27619Cyk) C273418w.A0D(this.A06);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                c27619Cyk.A00(fbUserSession);
                C0DX.A08(-2143253226, iA02);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LithoView lithoView;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C93814aK c93814aKA00 = AbstractC22359AkK.A0K().A00(requireContext());
        this.A04 = c93814aKA00;
        c93814aKA00.A02();
        this.A01 = AbstractC44921yC.A00(view);
        Serializable serializable = requireArguments().getSerializable("folder_name");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.model.folders.FolderName");
        this.A03 = (EnumC28011By) serializable;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A05);
            C1GB c1gbA01 = A01(this, C17700kr.A00);
            C28261DSh c28261DShA00 = C28261DSh.A00(this, 70);
            C24750yX.A0G(migColorSchemeA0o, 2);
            C24487Bga c24487Bga = new C24487Bga();
            c24487Bga.A00 = fbUserSession;
            c24487Bga.A02 = migColorSchemeA0o;
            c24487Bga.A01 = c1gbA01;
            c24487Bga.A04 = false;
            c24487Bga.A03 = c28261DShA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (getContext() != null && isAdded() && (lithoView = this.A02) != null) {
                lithoView.A11(c24487Bga);
            }
            boolean zA1Z = C18P.A1Z(this.A08);
            C27619Cyk c27619Cyk = (C27619Cyk) C273418w.A0D(this.A06);
            if (zA1Z) {
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    c27619Cyk.A02(fbUserSession2, C22592AoB.A00(this, 47));
                }
                C24750yX.A0O("fbUserSession");
            } else {
                FbUserSession fbUserSession3 = this.A00;
                if (fbUserSession3 == null) {
                    C18N.A1A();
                } else {
                    c27619Cyk.A01(fbUserSession3, AbstractC22358AkJ.A0C(this.A07));
                }
            }
            DGL.A00(getViewLifecycleOwner(), ((D3L) C273418w.A0D(((C27619Cyk) C273418w.A0D(this.A06)).A00)).A02, C29963E3e.A00(this, 0), 49);
            return;
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
