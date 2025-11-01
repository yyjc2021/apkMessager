package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityprofileimage.CommunityProfileImageClickHandlerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Are */
/* loaded from: classes6.dex */
public final class C22787Are extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44791xx A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44941yE A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C4KC A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22794Arm A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C3HH A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C3GZ A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A0C;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0G;

    public C22787Are() {
        super("FoldersSection");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        boolean z;
        switch (c89744Gn.A01) {
            case 824748507:
                C44101wk c44101wk = (C44101wk) c89744Gn.A00.A00;
                if (c44101wk.A0V() != null && (c89744Gn2 = ((C22787Are) c44101wk.A0V()).A04) != null) {
                    z = true;
                    break;
                }
                return null;
            case 825077181:
                ((C22724AqU) AbstractC272018e.A05(83048)).A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_home_profile_image_rendered", "ia_inbox", null, null));
                return null;
            case 956730912:
                C44101wk c44101wk2 = (C44101wk) c89744Gn.A00.A00;
                if (c44101wk2.A0V() != null && (c89744Gn2 = ((C22787Are) c44101wk2.A0V()).A04) != null) {
                    z = false;
                    break;
                }
                return null;
            case 1154961974:
                C34491e2 c34491e2 = ((C22787Are) c89744Gn.A00.A01).A08.A00;
                Context context = c34491e2.A08.getContext();
                ParcelableSecondaryData parcelableSecondaryData = c34491e2.A0W;
                if (parcelableSecondaryData == null) {
                    parcelableSecondaryData = ParcelableSecondaryData.A01;
                }
                InterfaceC875145m interfaceC875145m = c34491e2.A05;
                ThreadKey threadKey = c34491e2.A0P;
                FbUserSession fbUserSession = c34491e2.A01;
                if (fbUserSession == null) {
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                C22792Ark c22792Ark = ((C22793Arl) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_profilepicture_FoldersFragmentProfileImageClickHandlerInterfaceSpec", "All", new Object[]{context, parcelableSecondaryData, interfaceC875145m, threadKey, fbUserSession})).A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c22792Ark.A02;
                c1ye.A05("messaging.inboxfolders.profilepicture.FoldersFragmentProfileImageClickHandlerInterfaceSpec", "profileImageClick");
                try {
                    if (C22792Ark.A00(c22792Ark)) {
                        try {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channellist.communityprofileimage.CommunityProfileImageClickHandlerImplementation", "profileImageClick");
                            try {
                                CommunityProfileImageClickHandlerImplementation communityProfileImageClickHandlerImplementation = c22792Ark.A00;
                                AbstractC22357AkI.A0S(communityProfileImageClickHandlerImplementation.A03).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_home_profile_image_tap", "ia_inbox", null, null));
                                ThreadKey threadKey2 = communityProfileImageClickHandlerImplementation.A06;
                                C0M4 c0m4 = communityProfileImageClickHandlerImplementation.A04.A00;
                                C52712Wn c52712Wn = (C52712Wn) c0m4.get();
                                long jA0w = threadKey2.A0w();
                                if (c52712Wn.A00(97, jA0w)) {
                                    if (((C52712Wn) c0m4.get()).A00(9, jA0w)) {
                                        C27389CuC c27389CuC = C23334B4e.A0P;
                                        InterfaceC875145m interfaceC875145m2 = communityProfileImageClickHandlerImplementation.A02;
                                        Long lValueOf = Long.valueOf(jA0w);
                                        String strA01 = AbstractC34254GEx.A01(communityProfileImageClickHandlerImplementation.A07);
                                        c27389CuC.A00(interfaceC875145m2, threadKey2, lValueOf, strA01 != null ? C18O.A0c(strA01) : null);
                                    } else {
                                        ((HTL) C273418w.A0D(communityProfileImageClickHandlerImplementation.A05)).A14(communityProfileImageClickHandlerImplementation.A00, communityProfileImageClickHandlerImplementation.A01, new DR1(communityProfileImageClickHandlerImplementation, 2)).DAf(threadKey2, 0, true);
                                    }
                                }
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                    return null;
                } finally {
                    c1ye.A00();
                }
            default:
                return null;
        }
        C26913Clc c26913Clc = new C26913Clc();
        c26913Clc.A00 = z;
        c89744Gn2.A00(c26913Clc);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x003a  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        boolean z;
        C26T c26t;
        AnonymousClass271 anonymousClass271;
        FbUserSession fbUserSession = this.A01;
        C44941yE c44941yE = this.A06;
        ImmutableList immutableList = this.A0D;
        MigColorScheme migColorScheme = this.A0B;
        C44791xx c44791xx = this.A05;
        C4KC c4kc = this.A07;
        InterfaceC875945w interfaceC875945w = this.A0C;
        C1GB c1gb = this.A02;
        C1GB c1gb2 = this.A03;
        String str = this.A0E;
        Uri uri = this.A00;
        boolean z2 = this.A0F;
        boolean z3 = this.A0G;
        C3HH c3hh = this.A09;
        C3GZ c3gz = this.A0A;
        if (immutableList.isEmpty()) {
            z = c1gb == null;
        }
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, z);
        boolean zA1S = AnonymousClass001.A1S(uri);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (!immutableList.isEmpty()) {
            c45131yYA0W.A00.A00.add(new C51492Pt());
        }
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
        if (uri == null) {
            c26t = null;
        } else {
            C26u c26uA01 = C26D.A01(c44101wk, null, 0);
            c26uA01.A1l(AbstractC90174Ip.A0D(c44101wk, C22787Are.class, "FoldersSection", 825077181));
            c26uA01.A2E(z3);
            C57392hg c57392hgA05 = C56852gf.A05(c44101wk);
            c57392hgA05.A2Q(AbstractC53282Ze.A0C);
            c57392hgA05.A2R(migColorScheme);
            c57392hgA05.A2P(uri);
            c57392hgA05.A01.A04 = EnumC53302Zg.ROUND_RECT;
            c57392hgA05.A0G();
            c26uA01.A2P(c57392hgA05.A2N());
            c26uA01.A0L();
            c26uA01.A1a(AbstractC90174Ip.A0D(c44101wk, C22787Are.class, "FoldersSection", 1154961974));
            c26t = c26uA01.A00;
        }
        anonymousClass273A01.A2P(c26t);
        C26u c26uA012 = C26D.A01(c44101wk, null, 0);
        if (str == null || z2) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
            C2HE c2heA0f = AbstractC22353AkE.A0f(c44101wk, str, 0);
            c2heA0f.A2p(migColorScheme);
            c2heA0f.A2U();
            c2heA0f.A2o(zA1S ? C29T.A08 : C29T.A06);
            c2heA0f.A2D(true);
            c2heA0f.A2H(true);
            AbstractC22355AkG.A1O(anonymousClass273A012, c2heA0f);
            anonymousClass273A012.A2S(EnumC49622Gn.FLEX_START);
            anonymousClass273A012.A2U();
            anonymousClass273A012.A1t(AnonymousClass277.START, 17.0f);
            anonymousClass273A012.A0x(8.0f);
            anonymousClass271 = anonymousClass273A012.A00;
        }
        c26uA012.A2P(anonymousClass271);
        c26uA012.A2P(c1gb2);
        c26uA012.A0G();
        AbstractC22352AkD.A1H(c26uA012, anonymousClass273A01);
        anonymousClass273A01.A1l(AbstractC90174Ip.A0D(c44101wk, C22787Are.class, "FoldersSection", 956730912));
        anonymousClass273A01.A1f(AbstractC90174Ip.A0D(c44101wk, C22787Are.class, "FoldersSection", 824748507));
        anonymousClass273A01.A11(zA1S ? AbstractC22353AkE.A02() : 0.0f);
        anonymousClass273A01.A10(zA1S ? AbstractC22353AkE.A01() : 0.0f);
        c51502PvA00.A05(anonymousClass273A01.A00);
        c45131yYA0W.A00(c51502PvA00);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        c51502PvA002.A05(AbstractC165607oQ.A0W(c1gb, c44101wk).A00);
        c45131yYA0W.A00(c51502PvA002);
        C45151ya c45151ya = new C45151ya();
        c45151ya.A00 = fbUserSession;
        c45151ya.A02 = c44941yE;
        c45151ya.A09 = immutableList;
        c45151ya.A03 = c4kc;
        c45151ya.A04 = c3hh;
        c45151ya.A01 = c44791xx;
        c45151ya.A05 = c3gz;
        c45151ya.A06 = migColorScheme;
        c45151ya.A07 = interfaceC875945w;
        c45131yYA0W.A01(c45151ya);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C22787Are c22787Are = (C22787Are) super.A0k(z);
        c22787Are.A02 = AbstractC22356AkH.A0L(c22787Are.A02);
        C1GB c1gb = c22787Are.A03;
        c22787Are.A03 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c22787Are;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C22787Are c22787Are = (C22787Are) abstractC874845h;
                C22794Arm c22794Arm = this.A08;
                C22794Arm c22794Arm2 = c22787Are.A08;
                if (c22794Arm != null) {
                    if (c22794Arm.equals(c22794Arm2)) {
                    }
                } else if (c22794Arm2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A0B;
                MigColorScheme migColorScheme2 = c22787Are.A0B;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C3HH c3hh = this.A09;
                C3HH c3hh2 = c22787Are.A09;
                if (c3hh != null) {
                    if (!c3hh.equals(c3hh2)) {
                        return false;
                    }
                } else if (c3hh2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c22787Are.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A0F == c22787Are.A0F) {
                    C44791xx c44791xx = this.A05;
                    C44791xx c44791xx2 = c22787Are.A05;
                    if (c44791xx != null) {
                        if (!c44791xx.equals(c44791xx2)) {
                            return false;
                        }
                    } else if (c44791xx2 != null) {
                        return false;
                    }
                    C44941yE c44941yE = this.A06;
                    C44941yE c44941yE2 = c22787Are.A06;
                    if (c44941yE != null) {
                        if (!c44941yE.equals(c44941yE2)) {
                            return false;
                        }
                    } else if (c44941yE2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A0D;
                    ImmutableList immutableList2 = c22787Are.A0D;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    if (this.A0G == c22787Are.A0G) {
                        C4KC c4kc = this.A07;
                        C4KC c4kc2 = c22787Are.A07;
                        if (c4kc != null) {
                            if (!c4kc.equals(c4kc2)) {
                                return false;
                            }
                        } else if (c4kc2 != null) {
                            return false;
                        }
                        Uri uri = this.A00;
                        Uri uri2 = c22787Are.A00;
                        if (uri != null) {
                            if (!uri.equals(uri2)) {
                                return false;
                            }
                        } else if (uri2 != null) {
                            return false;
                        }
                        C1GB c1gb = this.A02;
                        C1GB c1gb2 = c22787Are.A02;
                        if (c1gb != null) {
                            if (!C82753sd.A05(c1gb, c1gb2, z)) {
                                return false;
                            }
                        } else if (c1gb2 != null) {
                            return false;
                        }
                        InterfaceC875945w interfaceC875945w = this.A0C;
                        InterfaceC875945w interfaceC875945w2 = c22787Are.A0C;
                        if (interfaceC875945w != null) {
                            if (!interfaceC875945w.equals(interfaceC875945w2)) {
                                return false;
                            }
                        } else if (interfaceC875945w2 != null) {
                            return false;
                        }
                        C1GB c1gb3 = this.A03;
                        C1GB c1gb4 = c22787Are.A03;
                        if (c1gb3 != null) {
                            if (!C82753sd.A05(c1gb3, c1gb4, z)) {
                                return false;
                            }
                        } else if (c1gb4 != null) {
                            return false;
                        }
                        String str = this.A0E;
                        String str2 = c22787Are.A0E;
                        if (str != null) {
                            if (!str.equals(str2)) {
                                return false;
                            }
                        } else if (str2 != null) {
                            return false;
                        }
                        C3GZ c3gz = this.A0A;
                        C3GZ c3gz2 = c22787Are.A0A;
                        if (c3gz != null) {
                            if (!c3gz.equals(c3gz2)) {
                                return false;
                            }
                        } else if (c3gz2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
