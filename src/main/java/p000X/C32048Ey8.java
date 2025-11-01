package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* renamed from: X.Ey8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32048Ey8 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FMK A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FSo A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187018r0 A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public C32048Ey8() {
        super("MontageXmaComponent");
    }

    public static C28u A05(C127185yz c127185yz, C31831Eu6 c31831Eu6, BitSet bitSet, int i) {
        bitSet.set(1);
        c31831Eu6.A1K(C01882._name_removed__res_0x7f19002a);
        c31831Eu6.A1A(C01882._name_removed__res_0x7f190032);
        c31831Eu6.A1z(AnonymousClass277.TOP, 2132344832);
        c31831Eu6.A1M(C01882._name_removed__res_0x7f190008);
        c31831Eu6.A01.A01 = c127185yz;
        return i != 0 ? C28u.FLEX_END : C28u.FLEX_START;
    }

    public static void A06(C45761zk c45761zk, C26u c26u, C41681s6 c41681s6) {
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A0R();
        c49312FhA05.A1A(C01882._name_removed__res_0x7f190002);
        c49312FhA05.A1z(AnonymousClass277.START, 2132344832);
        c49312FhA05.A2S(c45761zk.A09(EnumC34131dQ.A0N));
        c26u.A2P(c49312FhA05.A2N());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        String strA0t;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Message message;
        ThreadKey threadKey;
        String string;
        Attachment attachmentA0j;
        UserKey userKey;
        String str6;
        switch (c89744Gn.A01) {
            case -1351902487:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                View view = ((C4b5) obj).A00;
                C32048Ey8 c32048Ey8 = (C32048Ey8) c4aq;
                C32069EyT c32069EyT = (C32069EyT) AbstractC165617oR.A0K(c41681s6);
                FbUserSession fbUserSession = c32048Ey8.A01;
                Message message2 = c32048Ey8.A02;
                FSo fSo = c32048Ey8.A04;
                ThreadKey threadKey2 = c32048Ey8.A03;
                InterfaceC187018r0 interfaceC187018r0 = c32048Ey8.A05;
                FMK fmk = c32048Ey8.A00;
                boolean z = c32048Ey8.A07;
                C4BT c4bt = c32069EyT.A00;
                C18Q.A0W(fbUserSession, message2, fSo);
                AbstractC165637oT.A1O(c4bt, view);
                C271918d c271918dA00 = C271918d.A00(100823);
                Context contextA00 = C41681s6.A00(c41681s6);
                C27801Bb c27801BbA0U = ECF.A0U(contextA00, 65901);
                C27801Bb c27801BbA0U2 = ECF.A0U(contextA00, 68269);
                C27801Bb c27801BbA0U3 = ECF.A0U(contextA00, 68048);
                C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 82787);
                if (interfaceC187018r0 != null && fSo.A00 != null && !AbstractC32589FQn.A00) {
                    c271918dA00.get();
                    C51S c51s = (C51S) c27801BbA0U.get();
                    C1289265n c1289265n = (C1289265n) c27801BbA0U2.get();
                    C145666r4 c145666r4 = (C145666r4) c271918dA0J.get();
                    c27801BbA0U3.get();
                    MontageCard montageCard = fSo.A00;
                    if (montageCard == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String str7 = montageCard.A0G;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String str8 = montageCard.A0K;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = montageCard.A0J;
                    if (str9 == null) {
                        str9 = "";
                    }
                    String str10 = ConstantsKt.CAMERA_ID_FRONT;
                    String str11 = ConstantsKt.CAMERA_ID_FRONT;
                    MontageUser montageUser = montageCard.A08;
                    if (montageUser != null && (userKey = montageUser.A01) != null && (str6 = userKey.f3830id) != null) {
                        str10 = str6;
                    }
                    ImmutableList immutableListA01 = montageCard.A01();
                    if (immutableListA01 == null || immutableListA01.isEmpty() || (attachmentA0j = ECF.A0j(immutableListA01, 0)) == null || (str3 = attachmentA0j.A0N) == null) {
                        str3 = "";
                    }
                    String str12 = "undefined";
                    MontageCard montageCard2 = fSo.A00;
                    if (montageCard2 != null && (message = montageCard2.A06) != null && (threadKey = message.A0V) != null && (string = threadKey.toString()) != null) {
                        str12 = string;
                    }
                    EnumC143056mU enumC143056mU = (fmk == null || fmk != FMK.TAG) ? EnumC143056mU.A0R : EnumC143056mU.A0S;
                    MontageBucketPreview montageBucketPreviewA01 = MontageBucketPreview.A0H.A01(montageCard, null, 1, false, z);
                    AbstractC32589FQn.A00 = true;
                    ParticipantInfo participantInfo = message2.A0L;
                    C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession, enumC143056mU);
                    c34365GKbA02.A0L = ImmutableList.m411of((Object) montageBucketPreviewA01);
                    c34365GKbA02.A0J = str7;
                    c34365GKbA02.A0F = str8;
                    if (participantInfo == null || (str4 = participantInfo.A0G.f3830id) == null) {
                        str4 = str11;
                    }
                    c34365GKbA02.A0H = str4;
                    C24750yX.A0J(c51s, c1289265n);
                    c34365GKbA02.A09 = EnumC143056mU.A0S == enumC143056mU ? new F1W(threadKey2, c51s, c1289265n) : new F1T();
                    Object parent = view.getParent();
                    C24750yX.A0K(parent, C18M.A00(0));
                    View view2 = (View) parent;
                    MontageViewerFragment montageViewerFragmentA00 = C34365GKb.A00(null, c34365GKbA02);
                    if (montageViewerFragmentA00 == null) {
                        c34365GKbA02.A07.A03(c34365GKbA02.A02, c34365GKbA02.A08, c34365GKbA02.A0I, "Fragment is null for openFromXma");
                    } else {
                        String str13 = c34365GKbA02.A0I;
                        if (str13 == null) {
                            c34365GKbA02.A07.A03(c34365GKbA02.A02, c34365GKbA02.A08, null, "Bucket ID is null for openFromXma");
                        } else {
                            C145666r4.A01(c34365GKbA02.A02, c34365GKbA02.A08, str13);
                            interfaceC187018r0.CfV(view2, montageViewerFragmentA00);
                        }
                    }
                    if (EIF.A00(str9)) {
                        long j = Long.parseLong(str10);
                        String str14 = message2.A1f;
                        if (str14 == null) {
                            str14 = str11;
                        }
                        if (participantInfo != null && (str5 = participantInfo.A0G.f3830id) != null) {
                            str11 = str5;
                        }
                        GFA.A00(str14, str3, str12, j, Long.parseLong(str11), c4bt.A02(CallerContext.A0B("MontageXmaComponentSpec"), "fx_cal_android_montage"));
                        return null;
                    }
                    if (fmk != null) {
                        C24750yX.A0C(fmk.toString());
                        return null;
                    }
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 868418327:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C32048Ey8 c32048Ey82 = (C32048Ey8) c4aq2;
                C32069EyT c32069EyT2 = (C32069EyT) AbstractC165617oR.A0K(c41681s62);
                FbUserSession fbUserSession2 = c32048Ey82.A01;
                Message message3 = c32048Ey82.A02;
                C4BT c4bt2 = c32069EyT2.A00;
                C18Q.A0W(fbUserSession2, message3, c4bt2);
                C271918d c271918dA002 = C271918d.A00(100823);
                InterfaceC22304AjR interfaceC22304AjR = message3.A09;
                if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (i8vBHs = c118265hNBG0.BHs()) != null && (strA0t = i8vBHs.A0t(-1121157087)) != null) {
                    try {
                        Uri uriA04 = C0C4.A04(strA0t);
                        if (uriA04 != null) {
                            ParticipantInfo participantInfo2 = message3.A0L;
                            c271918dA002.get();
                            String str15 = "-1";
                            if (participantInfo2 == null || (str = participantInfo2.A0G.f3830id) == null) {
                                str = "-1";
                            }
                            long j2 = Long.parseLong(str);
                            String str16 = message3.A1f;
                            if (str16 == null) {
                                str16 = "";
                            }
                            if (participantInfo2 != null && (str2 = participantInfo2.A0G.f3830id) != null) {
                                str15 = str2;
                            }
                            GFA.A00(str16, "", "", j2, Long.parseLong(str15), c4bt2.A02(CallerContext.A0B("MontageXmaComponentSpec"), "fx_cal_android_montage"));
                            ((C140926iV) C272118f.A01(100027)).A0M(C41681s6.A00(c41681s62), uriA04, fbUserSession2, "MontageXmaComponentSpec.onUnlinkedClick");
                            return null;
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                return null;
            case 1803022739:
                C32048Ey8 c32048Ey83 = (C32048Ey8) c89744Gn.A00.A01;
                FbUserSession fbUserSession3 = c32048Ey83.A01;
                FMK fmk2 = c32048Ey83.A00;
                FSo fSo2 = c32048Ey83.A04;
                C18P.A1J(fbUserSession3, fSo2);
                C271918d c271918dA003 = C271918d.A00(100823);
                if (fSo2.A00 != null) {
                    c271918dA003.get();
                    if (fmk2 != null) {
                        C24750yX.A0C(fmk2.toString());
                        return null;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A06;
        boolean z2 = this.A07;
        FSo fSo = this.A04;
        C18O.A1K(c41681s6, 0, fbUserSession);
        C24750yX.A0G(fSo, 5);
        Context context = c41681s6.A0C;
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165607oQ.A13(context, 66203);
        C271918d c271918dA00 = C271918d.A00(67193);
        if (fSo.A00 == null) {
            return null;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(2132344832);
        C127185yz c127185yz = new C127185yz();
        if (z) {
            float f = dimensionPixelSize;
            float f2 = dimensionPixelSize2;
            if (z2) {
                c127185yz.A01(f, f, f2, f);
            } else {
                c127185yz.A01(f, f, f, f2);
            }
        } else {
            c127185yz.A00(dimensionPixelSize);
        }
        MontageCard montageCard = fSo.A00;
        if (!EIF.A00(montageCard != null ? montageCard.A0J : null)) {
            C31831Eu6 c31831Eu6A05 = C32040Ey0.A05(c41681s6);
            C32040Ey0 c32040Ey0 = c31831Eu6A05.A01;
            c32040Ey0.A00 = fbUserSession;
            BitSet bitSet = c31831Eu6A05.A02;
            bitSet.set(0);
            MontageCard montageCard2 = fSo.A00;
            FV3 fv3 = new FV3();
            fv3.A01 = montageCard2;
            c32040Ey0.A02 = fv3;
            c31831Eu6A05.A1o(A05(c127185yz, c31831Eu6A05, bitSet, z2 ? 1 : 0));
            AbstractC165607oQ.A1N(c31831Eu6A05, c41681s6, C32048Ey8.class, "MontageXmaComponent");
            c31831Eu6A05.A1l(c41681s6.A0C(C32048Ey8.class, "MontageXmaComponent"));
            AbstractC88894Cm.A00(c31831Eu6A05.A02, c31831Eu6A05.A03);
            c31831Eu6A05.A0D();
            return c31831Eu6A05.A01;
        }
        C272118f.A01(98437);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        boolean zA02 = ((C4BT) c271918dA00.get()).A02(CallerContext.A0B("MontageXmaComponentSpec"), "fx_cal_android_montage");
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C31831Eu6 c31831Eu6A052 = C32040Ey0.A05(c41681s6);
        C32040Ey0 c32040Ey02 = c31831Eu6A052.A01;
        c32040Ey02.A00 = fbUserSession;
        BitSet bitSet2 = c31831Eu6A052.A02;
        if (zA02) {
            bitSet2.set(0);
            MontageCard montageCard3 = fSo.A00;
            FV3 fv32 = new FV3();
            fv32.A01 = montageCard3;
            c32040Ey02.A02 = fv32;
            c31831Eu6A052.A1o(A05(c127185yz, c31831Eu6A052, bitSet2, z2 ? 1 : 0));
            c31831Eu6A052.A17(2132027014);
            c31831Eu6A052.A28("android.widget.Button");
            AbstractC165607oQ.A1N(c31831Eu6A052, c41681s6, C32048Ey8.class, "MontageXmaComponent");
            c31831Eu6A052.A1l(c41681s6.A0C(C32048Ey8.class, "MontageXmaComponent"));
            c26uA012.A2O(c31831Eu6A052);
            A06(c45761zk, c26uA012, c41681s6);
        } else {
            bitSet2.set(0);
            FV3 fv33 = new FV3();
            fv33.A00 = null;
            c32040Ey02.A02 = fv33;
            c31831Eu6A052.A1o(A05(c127185yz, c31831Eu6A052, bitSet2, z2 ? 1 : 0));
            c31831Eu6A052.A17(2132027014);
            c31831Eu6A052.A28("android.widget.Button");
            c26uA012.A2O(c31831Eu6A052);
            A06(c45761zk, c26uA012, c41681s6);
            AbstractC22354AkF.A1H(c26uA012, c41681s6, C32048Ey8.class, "MontageXmaComponent", 868418327);
        }
        c26uA01.A2O(c26uA012);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2V();
        c2heA0n.A2h(2132027011);
        c2heA0n.A2Z();
        c2heA0n.A1K(C01882._name_removed__res_0x7f19009c);
        AbstractC165607oQ.A1L(c26uA01, c2heA0n);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32069EyT();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32069EyT c32069EyT = (C32069EyT) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(67193);
        if (objA05 != null) {
            c32069EyT.A00 = (C4BT) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), this.A04, this.A02, this.A00, this.A03, this.A05};
    }
}
