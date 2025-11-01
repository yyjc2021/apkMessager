package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.BitSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.ExS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32006ExS extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Bundle A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public LifecycleOwner A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875145m A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30148EAi A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ParcelableSecondaryData A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C32006ExS() {
        super("ProfileBottomSheetHeaderUnitSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0376 A[PHI: r14
      0x0376: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v9 java.lang.String) binds: [B:149:0x0372, B:43:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0211  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C26u c26uA0Q;
        String str;
        ProfileSheet profileSheet;
        String str2;
        C25022BpD c25022BpD;
        String strA0g;
        Long lA1A;
        String strValueOf;
        String strA0g2;
        C25022BpD c25022BpD2;
        C31838EuD c31838EuDA05;
        String str3;
        ProfileSheet profileSheet2;
        Member member;
        ProfileSheet profileSheet3;
        String str4;
        ProfileSheet profileSheet4;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        Member member2;
        String strA0g3;
        Long lA1A2;
        ThreadKey threadKey3;
        ThreadKey threadKey4;
        ProfileSheet profileSheet5;
        ProfileSheet profileSheet6;
        ThreadKey threadKey5;
        Capabilities capabilities;
        C32092Eyq c32092Eyq = (C32092Eyq) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A03;
        String str5 = this.A0C;
        ThreadSummary threadSummary = this.A06;
        User user = this.A0A;
        EBN ebn = this.A08;
        MigColorScheme migColorScheme = this.A09;
        EnumC28011By enumC28011By = this.A05;
        ParcelableSecondaryData parcelableSecondaryData = this.A0B;
        C0X0 c0x0 = this.A01;
        InterfaceC875145m interfaceC875145m = this.A04;
        Bundle bundle = this.A00;
        boolean z2 = this.A0D;
        LifecycleOwner lifecycleOwner = this.A02;
        InterfaceC30148EAi interfaceC30148EAi = this.A07;
        FVO fvo = c32092Eyq.A01;
        FVN fvn = c32092Eyq.A00;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22360AkL.A1P(ebn, migColorScheme);
        AbstractC165617oR.A1X(lifecycleOwner, 14, interfaceC30148EAi);
        Member member3 = fvn != null ? fvn.A01 : null;
        String strA10 = member3 != null ? ECI.A10(member3.A0C, null) : null;
        if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) || user == null || (capabilities = user.A0r) == null) {
            z = false;
        } else {
            z = true;
            if (!capabilities.A00(107)) {
            }
        }
        if (fvo == null || fvo.A00 != 0) {
            if (threadSummary != null && (threadKey5 = threadSummary.A0i) != null && threadKey5.A17()) {
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                ThreadKey threadKey6 = threadSummary.A0g;
                c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, threadKey6 != null ? C18O.A0g(threadKey6) : null, AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadKey5), user != null ? user.A17 : null, null, AbstractC50862Ofx.A00(79), "contextual_profile_rendered", null, null, AbstractC26305CbE.A00(C41681s6.A00(c41681s6), fbUserSession, threadSummary)));
            }
            c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
            int iAeB = migColorScheme.AeB();
            Context context = c41681s6.A0C;
            c26uA0Q.A1Q(AbstractC50172Iv.A05(AbstractC165627oS.A04(context), iAeB));
            if (strA10 != null) {
                str = strA10;
            } else if (fvo == null || (profileSheet6 = fvo.A01) == null) {
                str = null;
            } else {
                str = profileSheet6.A05;
                ProfileSheet profileSheet7 = fvo.A01;
                String str6 = profileSheet7 == null ? profileSheet7.A04 : null;
                if (z2) {
                    if (fvo != null && (profileSheet = fvo.A01) != null) {
                        str2 = profileSheet.A06;
                    }
                    C31974Ewe c31974Ewe = new C31974Ewe();
                    c31974Ewe.A00 = fbUserSession;
                    c31974Ewe.A04 = str;
                    c31974Ewe.A02 = migColorScheme;
                    c31974Ewe.A03 = str6;
                    c31974Ewe.A06 = str2;
                    c31974Ewe.A05 = str5;
                    c31974Ewe.A01 = ebn;
                    c31974Ewe.A09 = true;
                    c31974Ewe.A07 = true;
                    c31974Ewe.A08 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26uA0Q.A2P(c31974Ewe);
                    if (fvn == null) {
                        c25022BpD = null;
                        c26uA0Q.A2P(c25022BpD);
                        if (fvn == null) {
                        }
                        if (threadSummary != null) {
                            strA0g = null;
                            if (threadSummary != null) {
                                lA1A = ECF.A1A(threadSummary);
                            }
                            strValueOf = String.valueOf(lA1A);
                            if (threadSummary == null) {
                            }
                        }
                    }
                } else {
                    if (fvo == null || (profileSheet5 = fvo.A01) == null) {
                        str2 = null;
                    } else {
                        str2 = profileSheet5.A03;
                        if (str2 == null) {
                            str2 = profileSheet5.A06;
                        }
                    }
                    C31974Ewe c31974Ewe2 = new C31974Ewe();
                    c31974Ewe2.A00 = fbUserSession;
                    c31974Ewe2.A04 = str;
                    c31974Ewe2.A02 = migColorScheme;
                    c31974Ewe2.A03 = str6;
                    c31974Ewe2.A06 = str2;
                    c31974Ewe2.A05 = str5;
                    c31974Ewe2.A01 = ebn;
                    c31974Ewe2.A09 = true;
                    c31974Ewe2.A07 = true;
                    c31974Ewe2.A08 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26uA0Q.A2P(c31974Ewe2);
                    if (fvn == null && (member2 = fvn.A01) != null && fvn.A00 == 1) {
                        if (threadSummary == null || (threadKey4 = threadSummary.A0g) == null) {
                            strA0g3 = null;
                            if (threadSummary == null) {
                                lA1A2 = null;
                            }
                            c25022BpD = new C25022BpD(fbUserSession, member2, migColorScheme, strA0g3, String.valueOf(lA1A2), (threadSummary != null || (threadKey3 = threadSummary.A0i) == null) ? null : C18O.A0g(threadKey3));
                        } else {
                            strA0g3 = C18O.A0g(threadKey4);
                        }
                        lA1A2 = ECF.A1A(threadSummary);
                        if (threadSummary != null) {
                            c25022BpD = new C25022BpD(fbUserSession, member2, migColorScheme, strA0g3, String.valueOf(lA1A2), (threadSummary != null || (threadKey3 = threadSummary.A0i) == null) ? null : C18O.A0g(threadKey3));
                        }
                    } else {
                        c25022BpD = null;
                    }
                    c26uA0Q.A2P(c25022BpD);
                    Member member4 = fvn == null ? fvn.A01 : null;
                    if (threadSummary != null || (threadKey2 = threadSummary.A0g) == null) {
                        strA0g = null;
                        if (threadSummary != null) {
                            lA1A = null;
                        }
                        strValueOf = String.valueOf(lA1A);
                        strA0g2 = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : C18O.A0g(threadKey);
                        c25022BpD2 = null;
                        if (member4 != null && member4.A0L && GLG.A00((GLG) C272118f.A01(101072), false)) {
                            c25022BpD2 = new C25022BpD(fbUserSession, member4, migColorScheme, strA0g, strValueOf, strA0g2);
                        }
                        c26uA0Q.A2P(c25022BpD2);
                        String str7 = (fvo != null || (profileSheet4 = fvo.A01) == null) ? null : profileSheet4.A02;
                        C29T c29t = C29T.A02;
                        C29V c29v = C29V.A0B;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                        C29Y c29y = C29X.A02;
                        c26uA0Q.A2P(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A1O, 0, Double.doubleToRawLongBits(4.0d)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str7, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
                        if (z) {
                            c31838EuDA05 = C32061EyL.A05(c41681s6);
                            C32061EyL c32061EyL = c31838EuDA05.A01;
                            c32061EyL.A01 = fbUserSession;
                            BitSet bitSet = c31838EuDA05.A02;
                            bitSet.set(3);
                            c32061EyL.A0A = str5;
                            bitSet.set(5);
                            c32061EyL.A09 = "entryPoint";
                            bitSet.set(2);
                            c32061EyL.A06 = migColorScheme;
                            bitSet.set(0);
                            c32061EyL.A03 = threadSummary;
                            bitSet.set(6);
                            c32061EyL.A07 = user;
                            bitSet.set(7);
                            c32061EyL.A02 = enumC28011By;
                            bitSet.set(4);
                            c32061EyL.A0B = true;
                            c32061EyL.A05 = ebn;
                            bitSet.set(1);
                            c32061EyL.A00 = c0x0;
                            c32061EyL.A08 = (user == null || (str4 = user.A17) == null) ? null : C18O.A0c(str4);
                            c32061EyL.A08 = (fvo == null || (profileSheet3 = fvo.A01) == null) ? null : Long.valueOf(profileSheet3.A00);
                            c32061EyL.A04 = interfaceC30148EAi;
                        } else {
                            c31838EuDA05 = null;
                        }
                        c26uA0Q.A2O(c31838EuDA05);
                        C31840EuF c31840EuFA06 = C32053EyD.A06(c41681s6);
                        C32053EyD c32053EyD = c31840EuFA06.A01;
                        c32053EyD.A03 = fbUserSession;
                        BitSet bitSet2 = c31840EuFA06.A02;
                        bitSet2.set(3);
                        c32053EyD.A06 = threadSummary;
                        bitSet2.set(9);
                        c32053EyD.A0A = null;
                        bitSet2.set(8);
                        c32053EyD.A09 = user;
                        bitSet2.set(10);
                        c32053EyD.A08 = migColorScheme;
                        bitSet2.set(0);
                        c32053EyD.A07 = ebn;
                        bitSet2.set(1);
                        c32053EyD.A05 = enumC28011By;
                        bitSet2.set(4);
                        c32053EyD.A00 = bundle;
                        bitSet2.set(7);
                        c32053EyD.A01 = c0x0;
                        bitSet2.set(5);
                        c32053EyD.A04 = interfaceC875145m;
                        c32053EyD.A0C = true;
                        c32053EyD.A0B = parcelableSecondaryData;
                        bitSet2.set(2);
                        c32053EyD.A02 = lifecycleOwner;
                        bitSet2.set(6);
                        ECH.A1L(c31840EuFA06, bitSet2, c31840EuFA06.A03);
                        c26uA0Q.A2P(c31840EuFA06.A01);
                        c26uA0Q.A2P(new C22721AqR(null, migColorScheme, 0));
                        Map map = C25058Bpn.A07;
                        if (fvn != null || (member = fvn.A01) == null || (str3 = member.A0C) == null || str3.length() == 0) {
                            str3 = (fvo != null || (profileSheet2 = fvo.A01) == null) ? null : profileSheet2.A05;
                        }
                        String strA00 = StringLocaleUtil.A00(AbstractC93744aC.A0k(context.getResources(), 2132020930), str3);
                        Member member5 = fvn == null ? fvn.A01 : null;
                        ProfileSheet profileSheet8 = fvo != null ? fvo.A01 : null;
                        C25058Bpn c25058Bpn = new C25058Bpn();
                        c25058Bpn.A00 = fbUserSession;
                        c25058Bpn.A06 = strA00;
                        c25058Bpn.A01 = member5;
                        c25058Bpn.A03 = profileSheet8;
                        c25058Bpn.A02 = threadSummary;
                        c25058Bpn.A04 = migColorScheme;
                        c25058Bpn.A05 = strA10;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c26uA0Q.A2P(c25058Bpn);
                        c26uA0Q.A0x(10.0f);
                    } else {
                        strA0g = C18O.A0g(threadKey2);
                    }
                    lA1A = ECF.A1A(threadSummary);
                    strValueOf = String.valueOf(lA1A);
                    if (threadSummary == null) {
                        c25022BpD2 = null;
                        if (member4 != null) {
                            c25022BpD2 = new C25022BpD(fbUserSession, member4, migColorScheme, strA0g, strValueOf, strA0g2);
                        }
                        c26uA0Q.A2P(c25022BpD2);
                        if (fvo != null) {
                            C29T c29t2 = C29T.A02;
                            C29V c29v2 = C29V.A0B;
                            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                            C29Y c29y2 = C29X.A02;
                            c26uA0Q.A2P(new C2H1(alignment2, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A1O, 0, Double.doubleToRawLongBits(4.0d)), null, EnumC49722Gy.A04, c29v2, null, c29t2, migColorScheme, null, str7, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
                            if (z) {
                            }
                            c26uA0Q.A2O(c31838EuDA05);
                            C31840EuF c31840EuFA062 = C32053EyD.A06(c41681s6);
                            C32053EyD c32053EyD2 = c31840EuFA062.A01;
                            c32053EyD2.A03 = fbUserSession;
                            BitSet bitSet22 = c31840EuFA062.A02;
                            bitSet22.set(3);
                            c32053EyD2.A06 = threadSummary;
                            bitSet22.set(9);
                            c32053EyD2.A0A = null;
                            bitSet22.set(8);
                            c32053EyD2.A09 = user;
                            bitSet22.set(10);
                            c32053EyD2.A08 = migColorScheme;
                            bitSet22.set(0);
                            c32053EyD2.A07 = ebn;
                            bitSet22.set(1);
                            c32053EyD2.A05 = enumC28011By;
                            bitSet22.set(4);
                            c32053EyD2.A00 = bundle;
                            bitSet22.set(7);
                            c32053EyD2.A01 = c0x0;
                            bitSet22.set(5);
                            c32053EyD2.A04 = interfaceC875145m;
                            c32053EyD2.A0C = true;
                            c32053EyD2.A0B = parcelableSecondaryData;
                            bitSet22.set(2);
                            c32053EyD2.A02 = lifecycleOwner;
                            bitSet22.set(6);
                            ECH.A1L(c31840EuFA062, bitSet22, c31840EuFA062.A03);
                            c26uA0Q.A2P(c31840EuFA062.A01);
                            c26uA0Q.A2P(new C22721AqR(null, migColorScheme, 0));
                            Map map2 = C25058Bpn.A07;
                            if (fvn != null) {
                                if (fvo != null) {
                                    String strA002 = StringLocaleUtil.A00(AbstractC93744aC.A0k(context.getResources(), 2132020930), str3);
                                    if (fvn == null) {
                                    }
                                    if (fvo != null) {
                                    }
                                    C25058Bpn c25058Bpn2 = new C25058Bpn();
                                    c25058Bpn2.A00 = fbUserSession;
                                    c25058Bpn2.A06 = strA002;
                                    c25058Bpn2.A01 = member5;
                                    c25058Bpn2.A03 = profileSheet8;
                                    c25058Bpn2.A02 = threadSummary;
                                    c25058Bpn2.A04 = migColorScheme;
                                    c25058Bpn2.A05 = strA10;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c26uA0Q.A2P(c25058Bpn2);
                                    c26uA0Q.A0x(10.0f);
                                }
                            }
                        }
                    }
                }
            }
            if (fvo != null) {
                ProfileSheet profileSheet72 = fvo.A01;
                if (profileSheet72 == null) {
                }
                if (z2) {
                }
            }
        } else {
            c26uA0Q = C26D.A01(c41681s6, null, 0);
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0K();
            AbstractC22353AkE.A1G(c26uA01, migColorScheme);
            AbstractC22355AkG.A1C(c26uA01, c26uA0Q, new C24981BoY(null, EnumC45781zm.A02, migColorScheme, EnumC49622Gn.CENTER, null));
        }
        return c26uA0Q.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32092Eyq();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        FbUserSession fbUserSession = this.A03;
        User user = this.A0A;
        ThreadSummary threadSummary = this.A06;
        EnumC28011By enumC28011By = this.A05;
        ParcelableSecondaryData parcelableSecondaryData = this.A0B;
        LifecycleOwner lifecycleOwner = this.A02;
        AbstractC93764aE.A0j(0, c41681s6, fbUserSession, user);
        C18O.A1P(enumC28011By, 5, lifecycleOwner);
        FVO fvo = new FVO();
        fvo.A00 = 0;
        fvo.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass001.A09().post(new HFO(lifecycleOwner, fbUserSession, c41681s6, enumC28011By, threadSummary, user, parcelableSecondaryData));
        ((C32092Eyq) abstractC64162vT).A01 = fvo;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A04, this.A08, this.A0B, this.A03, this.A05, this.A01, this.A07, this.A02, this.A00, this.A0C, Boolean.valueOf(this.A0D), null, this.A06, this.A0A};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
