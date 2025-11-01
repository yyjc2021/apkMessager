package p000X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p002ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiAppliedEvent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AmG */
/* loaded from: classes6.dex */
public final class C22476AmG extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f941$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22476AmG(int i, Object obj, Object obj2) {
        super(2);
        this.f941$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static UserFlowLogger A00(Object obj, C22476AmG c22476AmG) {
        C24750yX.A0G(obj, 0);
        return EbOneTimeCodeGenerateFlowViewData.A00((EbOneTimeCodeGenerateFlowViewData) c22476AmG.A01);
    }

    public static void A01(BXP bxp, C24609BiY c24609BiY, ImmutableList immutableList, Object obj) {
        C24750yX.A0G(immutableList, 0);
        int iIndexOf = immutableList.indexOf(obj);
        C25461Bwz c25461Bwz = bxp.A01;
        c25461Bwz.A00 = iIndexOf;
        BitSet bitSet = bxp.A02;
        bitSet.set(2);
        c25461Bwz.A03 = c24609BiY.A03;
        bitSet.set(4);
        c25461Bwz.A04 = c24609BiY.A05;
        bitSet.set(3);
        AbstractC88894Cm.A04(bitSet, bxp.A03);
        bxp.A0D();
    }

    public static void A02(C49412Fr c49412Fr, Object obj, Object obj2, Object[] objArr, int i) {
        c49412Fr.A02(new C22476AmG(i, obj, obj2), objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0405  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C26T A03(C81583qW c81583qW) {
        AnonymousClass271 anonymousClass271A0Y;
        C26T c26tA0Y;
        AnonymousClass271 anonymousClass271A0b;
        int i;
        CS6 cs6;
        AnonymousClass271 anonymousClass271A0b2;
        BTP btp;
        BTP btp2;
        C1H4 c1h4;
        C1H4 c1h42;
        C24750yX.A0G(c81583qW, 0);
        C25210BsN c25210BsN = (C25210BsN) this.A01;
        CVD cvd = c25210BsN.A01;
        EnumC25883CId enumC25883CId = cvd.A00;
        C2JG c2jgA00 = C2JB.A00(c81583qW, new C22450Alq(enumC25883CId, 12));
        C2JG c2jgA002 = C2JB.A00(c81583qW, C29142Dnp.A00);
        C7Y0 c7y0 = enumC25883CId == null ? new C7Y0(c2jgA00, c2jgA002) : null;
        C37860Hyz c37860Hyz = new C37860Hyz(c2jgA002, 2);
        C1726584m c1726584m = new C1726584m();
        C29Y c29y = C29X.A02;
        Object objA00 = c2jgA002.A00();
        CJG cjg = CJG.A04;
        C2GD c2gd = objA00 == cjg ? C2GD.ABSOLUTE : C2GD.RELATIVE;
        Integer num = C0RG.A0Y;
        final boolean z = true;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, num, c2gd, 1), C0RG.A03, 0, AbstractC165627oS.A0E());
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        final FbUserSession fbUserSession = (FbUserSession) this.A00;
        C41681s6 c41681s6AgU = c81583qW.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        EnumC25883CId enumC25883CId2 = (EnumC25883CId) c2jgA00.A00();
        boolean zA1X = AbstractC93744aC.A1X(c2jgA002.A00(), cjg);
        if (cvd instanceof C06) {
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V2.A00(C25210BsN.A05(c2h4A0V2, c25210BsN, enumC25883CId2, zA1X));
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
            c2heA0p.A2q(cvd.A02);
            c2heA0p.A2Z();
            c2heA0p.A2n(Ca9.A00(enumC25883CId2, C0RG.A0C, zA1X));
            c2heA0p.A2S();
            c2heA0p.A2g(2);
            AbstractC93744aC.A1E(c2heA0p, EnumC45451zD.A07);
            AbstractC93744aC.A1D(c2heA0p, EnumC45451zD.A08);
            MigColorScheme migColorScheme = c25210BsN.A02;
            c2heA0p.A2p(migColorScheme);
            if (!zA1X) {
                c2heA0p.A2f(20.0f);
                C24750yX.A0G(enumC25883CId2, 0);
                c2heA0p.A01.A0B = migColorScheme.CsG(enumC25883CId2 == EnumC25883CId.A03 ? C29V.A04 : C29V.A0G);
            }
            AbstractC93744aC.A1H(c2h4A0V2, c2heA0p);
            c26tA0Y = C2H5.A01(c41681s6, c2h4A0V2);
        } else if (cvd instanceof C05) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V3.A00(C25210BsN.A05(c2h4A0V3, c25210BsN, enumC25883CId2, zA1X));
            List<BTB> list = cvd.A06;
            if (list == null) {
                anonymousClass271A0b = null;
            } else {
                final Integer num3 = enumC25883CId2.ordinal() == 1 ? num2 : C0RG.A01;
                C29X c29xA0K = AbstractC22363AkO.A0K(null, EnumC45451zD.A05, 0);
                C41681s6 c41681s63 = c2h4A0V3.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
                for (BTB btb : list) {
                    final boolean z2 = !btb.A05;
                    final MigColorScheme migColorScheme2 = c25210BsN.A02;
                    final EnumC34141dR enumC34141dR = (EnumC34141dR) btb.A02;
                    final String str = btb.A03;
                    C1H4 c1h43 = new C1H4(fbUserSession, enumC34141dR, migColorScheme2, num3, str, z2) { // from class: X.4QO
                        public static final C2JK A06 = C2JK.SIZE_36;
                        public final EnumC34141dR A00;
                        public final Integer A01;
                        public final FbUserSession A02;
                        public final MigColorScheme A03;
                        public final String A04;
                        public final boolean A05;

                        {
                            C18Q.A0W(migColorScheme2, enumC34141dR, num3);
                            C18P.A1K(str, fbUserSession);
                            this.A03 = migColorScheme2;
                            this.A00 = enumC34141dR;
                            this.A01 = num3;
                            this.A04 = str;
                            this.A02 = fbUserSession;
                            this.A05 = z2;
                        }

                        @Override // p000X.C1H4
                        public C1GB render(C479229a c479229a) {
                            EnumC84673wg enumC84673wg;
                            C24750yX.A0G(c479229a, 0);
                            C79083lw c79083lwA05 = C79073lv.A05(c479229a.A06);
                            c79083lwA05.A2T(this.A03);
                            c79083lwA05.A2S(((C45761zk) C272118f.A01(16710)).A07(this.A00, A06));
                            int iIntValue = this.A01.intValue();
                            if (iIntValue == 0) {
                                enumC84673wg = EnumC84673wg.A02;
                            } else {
                                if (iIntValue != 1) {
                                    throw new C0zg();
                                }
                                enumC84673wg = EnumC84673wg.A0C;
                            }
                            C79073lv c79073lv = c79083lwA05.A01;
                            c79073lv.A04 = enumC84673wg;
                            c79073lv.A05 = iIntValue != 0 ? new C2O6(1023410176, 1023410176) : EnumC44601xd.A09;
                            c79083lwA05.A2P(36.0f);
                            c79083lwA05.A2U(this.A04);
                            c79083lwA05.A28("android.widget.Button");
                            c79083lwA05.A2M(this.A05);
                            return c79083lwA05.A2O();
                        }
                    };
                    C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22362AkN.A0Q(null, AbstractC22354AkF.A00(), 0), new C22399Akz(btb, 12), 2);
                    C41681s6 c41681s64 = c2h4A0V4.A00;
                    C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1h43, c41681s64);
                    String str2 = btb.A04;
                    C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0O, 0);
                    c2heA0p2.A2q(str2);
                    c2heA0p2.A2W();
                    c2heA0p2.A2n(Ca9.A00(enumC25883CId2, C0RG.A0N, zA1X));
                    c2heA0p2.A2S();
                    c2heA0p2.A2g(1);
                    AbstractC93744aC.A1E(c2heA0p2, EnumC45451zD.A07);
                    AbstractC22358AkJ.A1H(c2h4A0O, migColorScheme2, c2heA0p2);
                    AbstractC22354AkF.A1K(c41681s64, c2h4A0O, c2h4A0V4, c29xA0W);
                }
                anonymousClass271A0b = C2H5.A0b(c41681s63, c2h4A0V4, c29xA0K);
            }
            c26tA0Y = AbstractC22354AkF.A0Y(anonymousClass271A0b, c41681s62, c2h4A0V3);
        } else {
            if (!(cvd instanceof C04)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(cvd, AnonymousClass000.A00(55), sbA0k);
                throw AnonymousClass001.A0P(sbA0k.toString());
            }
            C41681s6 c41681s65 = c2h4A0V.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            c2h4A0V5.A00(C25210BsN.A05(c2h4A0V5, c25210BsN, enumC25883CId2, zA1X));
            List<BTB> list2 = cvd.A06;
            if (list2 == null) {
                anonymousClass271A0Y = null;
            } else {
                C29X c29xA003 = C61672qw.A00(AbstractC22363AkO.A0K(null, EnumC45451zD.A04, 0), num2, 94.0f, 0);
                C41681s6 c41681s66 = c2h4A0V5.A00;
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s66);
                for (BTB btb2 : list2) {
                    EnumC94054aj enumC94054aj = btb2.A05 ? EnumC94054aj.A03 : EnumC94054aj.A02;
                    MigColorScheme migColorScheme3 = c25210BsN.A02;
                    String str3 = btb2.A04;
                    Integer num4 = (Integer) btb2.A00;
                    if (num4 == null) {
                        num4 = C0RG.A0C;
                    }
                    View.OnClickListener onClickListener = (View.OnClickListener) btb2.A01;
                    C24750yX.A0G(fbUserSession, 1);
                    AbstractC93764aE.A0k(2, migColorScheme3, str3, num4);
                    C24571Bhw c24571Bhw = new C24571Bhw();
                    c24571Bhw.A01 = fbUserSession;
                    c24571Bhw.A03 = migColorScheme3;
                    c24571Bhw.A04 = str3;
                    c24571Bhw.A05 = num4;
                    c24571Bhw.A02 = enumC94054aj;
                    c24571Bhw.A00 = onClickListener;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C29X c29xA0W2 = AbstractC22360AkL.A0W(AbstractC22362AkN.A0L(null, AbstractC22352AkD.A00(EnumC45451zD.A07), 0), new C22399Akz(btb2, 15), 2);
                    C41681s6 c41681s67 = c2h4A0V6.A00;
                    AbstractC22354AkF.A1K(c41681s67, AbstractC22360AkL.A0O(c24571Bhw, c41681s67), c2h4A0V6, c29xA0W2);
                }
                anonymousClass271A0Y = C2H5.A0Y(c41681s66, c2h4A0V6, c29xA003);
            }
            c26tA0Y = AbstractC22354AkF.A0Y(anonymousClass271A0Y, c41681s65, c2h4A0V5);
        }
        C26T c26tA0Y2 = AbstractC165607oQ.A0Y(c26tA0Y, c41681s6AgU, c2h4A0V, c29xA002);
        C44301x5 c44301x5 = new C44301x5();
        C41681s6 c41681s68 = c81583qW.A06;
        c26tA0Y2.measure(c41681s68, 0, 0, c44301x5, true);
        int i2 = c44301x5.A00;
        String str4 = cvd.A02;
        if (str4 != null) {
            i = str4.length() <= 0 ? 0 : 50;
        }
        int i3 = AbstractC22358AkJ.A0J(c41681s68).widthPixels;
        C1GB c1gbA0E = (C1GB) C2J4.A00(c81583qW, new C29119DnS(fbUserSession, c37860Hyz, c81583qW, c7y0, c25210BsN, c1726584m, (i2 + i) / i3), new Object[0]);
        int iOrdinal = ((CJG) c2jgA002.A00()).ordinal();
        if (iOrdinal == 0) {
            C2GG c2ggA05 = C2GF.A05(c81583qW.AgU());
            AbstractC22354AkF.A1D(c2ggA05, c25210BsN.A02);
            c2ggA05.A2T(AbstractC93754aD.A0O().A0A(EnumC34131dQ.A02, EnumC84673wg.A02.AiN()));
            c2ggA05.A0p(180.0f);
            c2ggA05.A0a(180.0f);
            c2ggA05.A0s(62.0f);
            c1gbA0E = AbstractC22352AkD.A0E(c2ggA05);
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                EnumC25883CId enumC25883CId3 = (EnumC25883CId) c2jgA00.A00();
                c2jgA002.A00();
                cs6 = c25210BsN.A00;
                if (cs6 instanceof C03) {
                    anonymousClass271A0b2 = null;
                } else {
                    if (cs6 != null) {
                        btp = cs6.A01;
                        btp2 = cs6.A00;
                    } else {
                        btp = null;
                        btp2 = null;
                    }
                    final Integer num5 = enumC25883CId3.ordinal() == 1 ? num2 : C0RG.A01;
                    C29X c29xA004 = C61672qw.A00(AbstractC22363AkO.A0K(C61692qy.A01(C61682qx.A00(null, C0RG.A0N, 1, AbstractC165617oR.A04()), num, C2GD.ABSOLUTE, 1), EnumC45451zD.A04, 0), num2, 94.0f, 0);
                    C41681s6 c41681s6AgU2 = c81583qW.AgU();
                    C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s6AgU2);
                    if (btp != null) {
                        final MigColorScheme migColorScheme4 = c25210BsN.A02;
                        final EnumC34141dR enumC34141dR2 = (EnumC34141dR) btp.A01;
                        final String str5 = btp.A02;
                        c1h4 = new C1H4(fbUserSession, enumC34141dR2, migColorScheme4, num5, str5, z) { // from class: X.4QO
                            public static final C2JK A06 = C2JK.SIZE_36;
                            public final EnumC34141dR A00;
                            public final Integer A01;
                            public final FbUserSession A02;
                            public final MigColorScheme A03;
                            public final String A04;
                            public final boolean A05;

                            {
                                C18Q.A0W(migColorScheme4, enumC34141dR2, num5);
                                C18P.A1K(str5, fbUserSession);
                                this.A03 = migColorScheme4;
                                this.A00 = enumC34141dR2;
                                this.A01 = num5;
                                this.A04 = str5;
                                this.A02 = fbUserSession;
                                this.A05 = z;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                EnumC84673wg enumC84673wg;
                                C24750yX.A0G(c479229a, 0);
                                C79083lw c79083lwA05 = C79073lv.A05(c479229a.A06);
                                c79083lwA05.A2T(this.A03);
                                c79083lwA05.A2S(((C45761zk) C272118f.A01(16710)).A07(this.A00, A06));
                                int iIntValue = this.A01.intValue();
                                if (iIntValue == 0) {
                                    enumC84673wg = EnumC84673wg.A02;
                                } else {
                                    if (iIntValue != 1) {
                                        throw new C0zg();
                                    }
                                    enumC84673wg = EnumC84673wg.A0C;
                                }
                                C79073lv c79073lv = c79083lwA05.A01;
                                c79073lv.A04 = enumC84673wg;
                                c79073lv.A05 = iIntValue != 0 ? new C2O6(1023410176, 1023410176) : EnumC44601xd.A09;
                                c79083lwA05.A2P(36.0f);
                                c79083lwA05.A2U(this.A04);
                                c79083lwA05.A28("android.widget.Button");
                                c79083lwA05.A2M(this.A05);
                                return c79083lwA05.A2O();
                            }
                        };
                    } else {
                        c1h4 = null;
                    }
                    C22399Akz c22399Akz = new C22399Akz(btp, 13);
                    Integer num6 = C0RG.A1G;
                    C29X c29xA01 = C61692qy.A01(null, num6, c22399Akz, 2);
                    C41681s6 c41681s69 = c2h4A0V7.A00;
                    AbstractC22354AkF.A1K(c41681s69, AbstractC22360AkL.A0O(c1h4, c41681s69), c2h4A0V7, c29xA01);
                    if (btp2 != null) {
                        final MigColorScheme migColorScheme5 = c25210BsN.A02;
                        final EnumC34141dR enumC34141dR3 = (EnumC34141dR) btp2.A01;
                        final String str6 = btp2.A02;
                        c1h42 = new C1H4(fbUserSession, enumC34141dR3, migColorScheme5, num5, str6, z) { // from class: X.4QO
                            public static final C2JK A06 = C2JK.SIZE_36;
                            public final EnumC34141dR A00;
                            public final Integer A01;
                            public final FbUserSession A02;
                            public final MigColorScheme A03;
                            public final String A04;
                            public final boolean A05;

                            {
                                C18Q.A0W(migColorScheme5, enumC34141dR3, num5);
                                C18P.A1K(str6, fbUserSession);
                                this.A03 = migColorScheme5;
                                this.A00 = enumC34141dR3;
                                this.A01 = num5;
                                this.A04 = str6;
                                this.A02 = fbUserSession;
                                this.A05 = z;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                EnumC84673wg enumC84673wg;
                                C24750yX.A0G(c479229a, 0);
                                C79083lw c79083lwA05 = C79073lv.A05(c479229a.A06);
                                c79083lwA05.A2T(this.A03);
                                c79083lwA05.A2S(((C45761zk) C272118f.A01(16710)).A07(this.A00, A06));
                                int iIntValue = this.A01.intValue();
                                if (iIntValue == 0) {
                                    enumC84673wg = EnumC84673wg.A02;
                                } else {
                                    if (iIntValue != 1) {
                                        throw new C0zg();
                                    }
                                    enumC84673wg = EnumC84673wg.A0C;
                                }
                                C79073lv c79073lv = c79083lwA05.A01;
                                c79073lv.A04 = enumC84673wg;
                                c79073lv.A05 = iIntValue != 0 ? new C2O6(1023410176, 1023410176) : EnumC44601xd.A09;
                                c79083lwA05.A2P(36.0f);
                                c79083lwA05.A2U(this.A04);
                                c79083lwA05.A28("android.widget.Button");
                                c79083lwA05.A2M(this.A05);
                                return c79083lwA05.A2O();
                            }
                        };
                    } else {
                        c1h42 = null;
                    }
                    AbstractC22354AkF.A1K(c41681s69, AbstractC22360AkL.A0O(c1h42, c41681s69), c2h4A0V7, C61692qy.A01(null, num6, new C22399Akz(btp2, 14), 2));
                    anonymousClass271A0b2 = C2H5.A0b(c41681s6AgU2, c2h4A0V7, c29xA004);
                }
                EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
                long jA07 = AbstractC165617oR.A07(i3);
                Integer num7 = C0RG.A0C;
                C29X c29xA0U = AbstractC22360AkL.A0U(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num7, 0, jA07), num2, 100.0f, 0), num7, 1);
                C2H4 c2h4A0O2 = AbstractC22360AkL.A0O(c1gbA0E, c41681s6AgU);
                c2h4A0O2.A00(anonymousClass271A0b2);
                return AbstractC22354AkF.A0Z(c26tA0Y2, c41681s6AgU, c2h4A0O2, c29xA0U, enumC49622Gn);
            }
            C53E c53eA06 = C53C.A06(c81583qW.AgU());
            c53eA06.A2T(C25210BsN.A03);
            AbstractC22354AkF.A1E(c53eA06, cvd.A03);
            c53eA06.A2Q(new AnonymousClass547(c37860Hyz));
            c53eA06.A0a(120.0f);
            c53eA06.A0p(120.0f);
            c53eA06.A0s(92.0f);
            c53eA06.A0r(32.0f);
            C53G c53gA0P = AbstractC165627oS.A0P();
            C63H c63h = new C63H();
            c63h.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((HTF) c53gA0P).A0A = c63h;
            AbstractC165617oR.A18(c53eA06, c53gA0P);
            c1gbA0E = AbstractC22352AkD.A0F(c53eA06);
        }
        C24750yX.A0C(c1gbA0E);
        EnumC25883CId enumC25883CId32 = (EnumC25883CId) c2jgA00.A00();
        c2jgA002.A00();
        cs6 = c25210BsN.A00;
        if (cs6 instanceof C03) {
        }
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_END;
        long jA072 = AbstractC165617oR.A07(i3);
        Integer num72 = C0RG.A0C;
        C29X c29xA0U2 = AbstractC22360AkL.A0U(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num72, 0, jA072), num2, 100.0f, 0), num72, 1);
        C2H4 c2h4A0O22 = AbstractC22360AkL.A0O(c1gbA0E, c41681s6AgU);
        c2h4A0O22.A00(anonymousClass271A0b2);
        return AbstractC22354AkF.A0Z(c26tA0Y2, c41681s6AgU, c2h4A0O22, c29xA0U2, enumC49622Gn2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:398:0x02db A[PHI: r6
      0x02db: PHI (r6v30 java.util.Set) = (r6v27 java.util.Set), (r6v31 java.util.Set) binds: [B:397:0x02d9, B:384:0x02b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0415 A[PHI: r9
      0x0415: PHI (r9v27 X.0Sg) = (r9v34 X.0Sg), (r9v35 X.0Sg), (r9v36 X.0Sg), (r9v37 X.0Sg), (r9v38 X.0Sg) binds: [B:422:0x03bf, B:414:0x036d, B:373:0x0295, B:344:0x0174, B:332:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 htr;
        C2TT c2ttA0X;
        int i;
        List list;
        String str;
        Object c3l;
        C27583Cy1 c27583Cy1;
        PointEditor pointEditorAddPointData;
        boolean z;
        Set set;
        View view;
        InterfaceC10960Sg interfaceC10960Sg;
        Object value;
        switch (this.f941$t) {
            case 0:
                int iA01 = AnonymousClass001.A01(obj);
                C58572TUr c58572TUr = (C58572TUr) obj2;
                if (!((C58348TBa) this.A00).A00.A04(c58572TUr.A02)) {
                    AndroidContentCaptureManager androidContentCaptureManager = (AndroidContentCaptureManager) this.A01;
                    AndroidContentCaptureManager.A03(androidContentCaptureManager, c58572TUr, iA01);
                    androidContentCaptureManager.A0B.DGA(C0Es.A00);
                }
                return C0Es.A00;
            case 1:
                InterfaceC10960Sg interfaceC10960Sg2 = (InterfaceC10960Sg) obj;
                int iA012 = AnonymousClass001.A01(obj2);
                boolean zD7k = interfaceC10960Sg2.D7k(iA012 & 1, AbstractC93754aD.A1U(iA012 & 3, 2));
                interfaceC10960Sg = interfaceC10960Sg2;
                if (zD7k) {
                    Boolean bool = (Boolean) ((C57182SiC) this.A01).A00.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    Function2 function2 = (Function2) this.A00;
                    interfaceC10960Sg2.DCh(bool);
                    boolean zAEh = interfaceC10960Sg2.AEh(zBooleanValue);
                    if (zBooleanValue) {
                        function2.invoke(interfaceC10960Sg2, AbstractC93734aB.A10());
                    } else {
                        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg2;
                        if (c11000Sk.A01 != 0) {
                            AbstractC11020Sm.A0H("No nodes can be emitted before calling dactivateToEndGroup");
                            throw C0RU.createAndThrow();
                        }
                        if (!c11000Sk.A0W) {
                            if (zAEh) {
                                THU thu = c11000Sk.A0G;
                                int iA02 = thu.A02();
                                int iA013 = thu.A01();
                                c11000Sk.A0N.A07();
                                AbstractC11020Sm.A0J(c11000Sk.A0S, iA02, iA013);
                                c11000Sk.A0G.A0S();
                            } else {
                                C11000Sk.A0m(c11000Sk);
                            }
                        }
                    }
                    interfaceC10960Sg2.ARS();
                } else {
                    interfaceC10960Sg.DB8();
                }
                return C0Es.A00;
            case 2:
                UB7 ub7 = (UB7) obj;
                GraphicsLayer graphicsLayer = (GraphicsLayer) obj2;
                S7C s7c = (S7C) this.A01;
                C58734Tbl c58734Tbl = s7c.A0K;
                if (c58734Tbl.A0Y.A06.A0L) {
                    s7c.A03 = ub7;
                    s7c.A04 = graphicsLayer;
                    ((AndroidComposeView) TIq.A00(c58734Tbl)).A0j.A00(s7c, (Function0) this.A00, S7C.A0P);
                    z = false;
                } else {
                    z = true;
                }
                s7c.A0E = z;
                return C0Es.A00;
            case 3:
                InterfaceC10960Sg interfaceC10960Sg3 = (InterfaceC10960Sg) obj;
                int iA014 = AnonymousClass001.A01(obj2);
                boolean zD7k2 = interfaceC10960Sg3.D7k(iA014 & 1, AbstractC93754aD.A1U(iA014 & 3, 2));
                interfaceC10960Sg = interfaceC10960Sg3;
                if (zD7k2) {
                    AndroidCompositionLocals_androidKt.A00(interfaceC10960Sg3, ((C58603TZb) this.A01).A01, (Function2) this.A00, 0);
                }
                return C0Es.A00;
            case 4:
                InterfaceC10960Sg interfaceC10960Sg4 = (InterfaceC10960Sg) obj;
                int iA015 = AnonymousClass001.A01(obj2);
                boolean zD7k3 = interfaceC10960Sg4.D7k(iA015 & 1, AbstractC93754aD.A1U(iA015 & 3, 2));
                interfaceC10960Sg = interfaceC10960Sg4;
                if (zD7k3) {
                    C58603TZb c58603TZb = (C58603TZb) this.A01;
                    AndroidComposeView androidComposeView = c58603TZb.A01;
                    Object tag = androidComposeView.getTag(R.id._name_removed__res_0x7f0b0a7f);
                    if (!((tag instanceof Set) && (!(tag instanceof C0SI) || (tag instanceof C0SM))) || (set = (Set) tag) == null) {
                        Object parent = androidComposeView.getParent();
                        Object tag2 = (!(parent instanceof View) || (view = (View) parent) == null) ? null : view.getTag(R.id._name_removed__res_0x7f0b0a7f);
                        if (!(tag2 instanceof Set) || ((tag2 instanceof C0SI) && !(tag2 instanceof C0SM))) {
                            set = null;
                        } else {
                            set = (Set) tag2;
                            if (set != null) {
                                set.add(interfaceC10960Sg4.Afd());
                                C11000Sk c11000Sk2 = (C11000Sk) interfaceC10960Sg4;
                                c11000Sk2.A0V = true;
                                c11000Sk2.A0b = true;
                                c11000Sk2.A0I.A03();
                                c11000Sk2.A0H.A03();
                                c11000Sk2.A0J.A0Z();
                            }
                        }
                        boolean zAEi = interfaceC10960Sg4.AEi(c58603TZb);
                        C11000Sk c11000Sk3 = (C11000Sk) interfaceC10960Sg4;
                        Object objA0G = C11000Sk.A0G(c11000Sk3);
                        if (zAEi || objA0G == C10950Sf.A00) {
                            objA0G = new C44832L7p(c58603TZb, null, 23);
                            C11000Sk.A0n(c11000Sk3, objA0G);
                        }
                        TUE.A02(interfaceC10960Sg4, androidComposeView, (Function2) objA0G);
                        boolean zAEi2 = interfaceC10960Sg4.AEi(c58603TZb);
                        Object objA0G2 = C11000Sk.A0G(c11000Sk3);
                        if (zAEi2 || objA0G2 == C10950Sf.A00) {
                            objA0G2 = new C44832L7p(c58603TZb, null, 24);
                            C11000Sk.A0n(c11000Sk3, objA0G2);
                        }
                        TUE.A02(interfaceC10960Sg4, androidComposeView, (Function2) objA0G2);
                        AbstractC58457THa.A00(interfaceC10960Sg4, AbstractC58480TIk.A00.A02(set), AbstractC58461THe.A00(interfaceC10960Sg4, new C22476AmG(3, c58603TZb, this.A00), -280240369), 56);
                    }
                }
                return C0Es.A00;
            case 5:
                boolean zA0Q = C24750yX.A0Q(0, obj, obj2);
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A04(obj, 0);
                c36443HSz.A04(obj2, zA0Q ? 1 : 0);
                C44871L9k c44871L9kA01 = c36443HSz.A01();
                HTZ htz = (HTZ) this.A01;
                C24750yX.A0G(htz, 0);
                return Boolean.valueOf(AbstractC36841HeB.A01(AbstractC36766Hcw.A01(htz, (C118825ig) this.A00, c44871L9kA01, htz.AnO(62))));
            case 6:
                C24750yX.A0G(obj2, 1);
                if (obj != null) {
                    ((AbstractMap) ((C118825ig) this.A00).A00(R.id._name_removed__res_0x7f0b0253)).remove(obj);
                }
                ((AbstractMap) ((C118825ig) this.A00).A00(R.id._name_removed__res_0x7f0b0253)).put(obj2, this.A01);
                return C0Es.A00;
            case 7:
                String str2 = (String) obj;
                C24750yX.A0I(str2, obj2);
                Map map = (Map) this.A00;
                NP9 np9 = (NP9) this.A01;
                map.put(((AnonymousClass469) C273418w.A0D(np9.A0G)).submit(new CallableC44966LEp(obj2, np9, str2, 0)), str2);
                return C0Es.A00;
            case 8:
                C37131Hj2 c37131Hj2 = (C37131Hj2) obj2;
                C24750yX.A0G(c37131Hj2, 1);
                C25258BtE c25258BtE = (C25258BtE) this.A01;
                int i2 = c25258BtE.A00;
                int i3 = c25258BtE.A01;
                C479229a c479229a = (C479229a) this.A00;
                float fA02 = AbstractC22356AkH.A02(c479229a, c25258BtE.A06);
                float fA022 = AbstractC22356AkH.A02(c479229a, c25258BtE.A04);
                int i4 = c25258BtE.A03;
                int i5 = c25258BtE.A02;
                c37131Hj2.A05.setColor(i2);
                c37131Hj2.A06.setColor(i3);
                c37131Hj2.A02 = fA02;
                c37131Hj2.A00 = fA022;
                c37131Hj2.A04 = i4;
                c37131Hj2.A01 = 0.0f;
                c37131Hj2.A03 = i5;
                C40256J6t c40256J6t = c25258BtE.A07;
                if (c40256J6t != null) {
                    c40256J6t.A00 = c37131Hj2;
                }
                htr = new HTR(20, c37131Hj2, c25258BtE);
                return new C2K7(htr);
            case 9:
                C24750yX.A0G(obj2, 1);
                JAW jaw = (JAW) this.A01;
                jaw.A02.A00 = (View) ((Function1) this.A00).invoke(obj2);
                htr = new C36442HSy(jaw, 3);
                return new C2K7(htr);
            case 10:
                C24750yX.A0G(obj2, 1);
                htr = new L8D(11, obj2, this.A00, this.A01);
                return new C2K7(htr);
            case 11:
                C45251ym c45251ym = (C45251ym) obj2;
                C24750yX.A0G(c45251ym, 1);
                C2TT c2ttA00 = C2TZ.A00(c45251ym);
                C52202Sz c52202Sz = (C52202Sz) this.A01;
                List<C4CK> list2 = c52202Sz.A0F;
                if (list2 != null) {
                    Function1 function1 = (Function1) this.A00;
                    for (C4CK c4ck : list2) {
                        if (c4ck instanceof AbstractC52212Ta) {
                            C2IO.A02(null);
                            ((AbstractC52212Ta) c4ck).A00 = function1;
                        }
                        c2ttA00.A1E(c4ck);
                    }
                }
                htr = new C22532AnB(1, c2ttA00, c52202Sz);
                return new C2K7(htr);
            case 12:
                C45251ym c45251ym2 = (C45251ym) obj2;
                C24750yX.A0I(obj, c45251ym2);
                C479229a c479229a2 = (C479229a) this.A00;
                C52202Sz c52202Sz2 = (C52202Sz) this.A01;
                C2TZ.A01(c52202Sz2.A08, c52202Sz2.A09, c479229a2, c45251ym2, null, c52202Sz2.A0E, c52202Sz2.A02, c52202Sz2.A07, c52202Sz2.A06, c52202Sz2.A00, 0, c52202Sz2.A01, c52202Sz2.A04, c52202Sz2.A03, c52202Sz2.A05, c52202Sz2.A0H, c52202Sz2.A0K, c52202Sz2.A0J, c52202Sz2.A0N, c52202Sz2.A0L, c52202Sz2.A0R, c52202Sz2.A0M, c52202Sz2.A0P, c52202Sz2.A0Q, c52202Sz2.A0I);
                htr = new C22532AnB(2, c45251ym2, c52202Sz2);
                return new C2K7(htr);
            case 13:
                int iA016 = AnonymousClass001.A01(obj);
                int iA017 = AnonymousClass001.A01(obj2);
                C27096Con c27096Con = ((C38595IRm) this.A01).A06;
                if (c27096Con == null) {
                    return null;
                }
                C1075453g c1075453g = (C1075453g) this.A00;
                int iMax = Math.max(0, (iA016 - 1) - c27096Con.A00);
                if (AbstractC22360AkL.A1X(c1075453g) && iA017 < iMax) {
                    c1075453g.A01(false);
                } else if (!AbstractC22360AkL.A1X(c1075453g) && iA017 >= iMax) {
                    c1075453g.A00();
                    c27096Con.A01.invoke();
                }
                return C0Es.A00;
            case 14:
                c2ttA0X = AbstractC22360AkL.A0X(obj2);
                C22399Akz c22399Akz = new C22399Akz(this.A00, 6);
                List<C4CK> list3 = (List) this.A01;
                if (list3 != null) {
                    for (C4CK c4ck2 : list3) {
                        if (c4ck2 instanceof AbstractC52212Ta) {
                            C2IO.A02(null);
                            ((AbstractC52212Ta) c4ck2).A00 = c22399Akz;
                        }
                        c2ttA0X.A1E(c4ck2);
                    }
                }
                i = 10;
                list = list3;
                htr = new C22532AnB(i, list, c2ttA0X);
                return new C2K7(htr);
            case 15:
                C2TT c2ttA0X2 = AbstractC22360AkL.A0X(obj2);
                AbstractC882949k abstractC882949kAvr = ((AnonymousClass476) this.A01).Avr();
                IEx iEx = (IEx) this.A00;
                abstractC882949kAvr.A12(iEx.A08);
                c2ttA0X2.A0x(iEx.A02);
                c2ttA0X2.A1G(abstractC882949kAvr);
                htr = new C22450Alq(c2ttA0X2, 2);
                return new C2K7(htr);
            case 16:
                c2ttA0X = AbstractC22360AkL.A0X(obj2);
                E4Q e4q = E4Q.A00;
                C44027KpP c44027KpP = C44027KpP.A00;
                C27557CxW c27557CxW = (C27557CxW) this.A01;
                float f = ((IEx) this.A00).A00;
                AbstractC42311tU.A00();
                c27557CxW.A02 = c2ttA0X;
                c27557CxW.A03 = Float.valueOf(f);
                c27557CxW.A04 = e4q;
                c27557CxW.A05 = c44027KpP;
                C1xM c1xM = c27557CxW.A09;
                c2ttA0X.A1J(c1xM.A06);
                c1xM.A01(c27557CxW.A08);
                i = 11;
                list = c27557CxW;
                htr = new C22532AnB(i, list, c2ttA0X);
                return new C2K7(htr);
            case 17:
                return A03((C81583qW) obj);
            case 18:
                C120955my c120955my = (C120955my) obj;
                BTS bts = (BTS) obj2;
                C24750yX.A0I(c120955my, bts);
                return C25194Brz.A06((FbUserSession) this.A00, bts, c120955my, (C25194Brz) this.A01);
            case 19:
                String strA0w = AbstractC22356AkH.A0w(obj2);
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                AbstractC26261CaW.A00(num, 400888951);
                B5Y b5y = (B5Y) this.A01;
                String strA03 = C24750yX.A03(this.A00);
                B5Y.A01(b5y);
                C34820Gfu c34820Gfu = b5y.A01;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                DA3 da3A0X = AbstractC22358AkJ.A0X(b5y.A0B);
                C0K4 c0k4 = b5y.A0E;
                String strA08 = AiBotCreationViewModel.A08(c0k4);
                C2ON c2onA01 = AiBotCreationViewModel.A01(c0k4);
                String strA07 = AiBotCreationViewModel.A07(c0k4);
                C62112rg c62112rgA02 = DA3.A02(da3A0X);
                if (c62112rgA02.isSampled()) {
                    AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "image_upload_media_upload_succeeded", strA08);
                }
                C273418w.A07(b5y.A09).A06(new RunnableC28786Dgl(b5y, strA03, strA0w));
                return C0Es.A00;
            case 20:
                ViewGroup viewGroup = (ViewGroup) obj2;
                C24750yX.A0G(viewGroup, 1);
                viewGroup.removeAllViews();
                viewGroup.addView(LithoView.A01(((C479229a) this.A00).A06.A0C, ((C25250Bt5) this.A01).A01));
                htr = C22782ArZ.A01(viewGroup, 13);
                return new C2K7(htr);
            case 21:
                BRJ brj = (BRJ) obj;
                Fragment fragment = (Fragment) obj2;
                C24750yX.A0I(brj, fragment);
                C4CP c4cp = (C4CP) this.A01;
                if (c4cp != null) {
                    c4cp.Cfa(fragment, brj, this.A00 == C2ON.A0d ? EnumC680738j.MENU_TAB : EnumC680738j.LEFT_NAV);
                }
                return C0Es.A00;
            case 22:
                C39461IpQ c39461IpQ = (C39461IpQ) obj2;
                C24750yX.A0G(c39461IpQ, 1);
                C26751Ciy c26751Ciy = (C26751Ciy) this.A00;
                C25264BtK c25264BtK = (C25264BtK) this.A01;
                long j = C25264BtK.A01;
                CQB cqb = c25264BtK.A00;
                C24750yX.A0G(cqb, 1);
                c26751Ciy.A00 = c39461IpQ;
                c39461IpQ.A04(cqb);
                htr = C29224DpB.A00;
                return new C2K7(htr);
            case 23:
                Context context = (Context) obj;
                ThreadSummary threadSummary = (ThreadSummary) obj2;
                C24750yX.A0G(context, 0);
                C24750yX.A0G(threadSummary, 1);
                C22806As0 c22806As0 = (C22806As0) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                StaticUnitConfig staticUnitConfig = C22806As0.A04;
                c22806As0.A03.A00.get();
                C37221j9 c37221j9 = new C37221j9(context, fbUserSession, EnumC35341fo.A06);
                StaticUnitConfig staticUnitConfig2 = C22806As0.A04;
                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                C35821gg c35821ggA00 = C35811gf.A00();
                boolean zA0B = C2P5.A0B(threadSummary);
                boolean zA17 = threadSummary.A0i.A17();
                if (zA17 && !zA0B && !AbstractC52392Tx.A03(threadSummary)) {
                    AbstractC22360AkL.A1B(c22806As0.A00, fbUserSession);
                    if (C18N.A1X(C1CO.A08(), 36320820435501954L) && (str = threadSummary.A1g) != null && str.length() != 0) {
                        c35821ggA00.A01(C28471DbM.A01, new C28471DbM(str));
                    }
                }
                if (zA17 && AbstractC52392Tx.A03(threadSummary) && !zA0B) {
                    long j2 = threadSummary.A04;
                    if (j2 > 0 && !C2P5.A0H(threadSummary)) {
                        c35821ggA00.A01(C28472DbN.A01, new C28472DbN(String.valueOf(j2)));
                    }
                }
                return c37221j9.A04(staticUnitConfig2, threadSummary, c35821ggA00.A00());
            case 24:
                TextureView textureView = (TextureView) obj2;
                C24750yX.A0G(textureView, 1);
                Matrix matrix = new Matrix();
                C196649Oj c196649Oj = (C196649Oj) this.A01;
                float f2 = c196649Oj.A02;
                matrix.setScale(f2, f2);
                C479229a c479229a3 = (C479229a) this.A00;
                long jA07 = AbstractC165617oR.A07((int) c196649Oj.A03);
                float f3 = -AbstractC22356AkH.A02(c479229a3, jA07);
                float f4 = c196649Oj.A04;
                matrix.postTranslate(f3 / f4, (-AbstractC22356AkH.A02(c479229a3, jA07)) / f4);
                textureView.setTransform(matrix);
                int iA022 = AbstractC22356AkH.A02(c479229a3, jA07);
                c196649Oj.A05.A00(textureView, iA022, iA022);
                htr = new C22475AmF(c196649Oj, 3);
                return new C2K7(htr);
            case 25:
                C3K c3k = (C3K) obj;
                UserFlowLogger userFlowLoggerA00 = A00(c3k, this);
                long j3 = c3k.A00;
                userFlowLoggerA00.flowMarkPoint(j3, "OTC_GENERATE_CONFIRMATION_DIALOG_CONFIRM");
                c3l = new C3L(j3);
                return new BTS(3, c3l, (Object) null);
            case 26:
                C3K c3k2 = (C3K) obj;
                UserFlowLogger userFlowLoggerA002 = A00(c3k2, this);
                long j4 = c3k2.A00;
                userFlowLoggerA002.flowMarkPoint(j4, "OTC_GENERATE_CONFIRMATION_DIALOG_REJECT");
                c3l = new C3H(j4);
                return new BTS(3, c3l, (Object) null);
            case 27:
                C3L c3l2 = (C3L) obj;
                A00(c3l2, this).flowEndFail(c3l2.A00, "OTC_GENERATE_CODE_GENERATION_FAILED", null);
                return new BTS(3, C3D.A00, (Object) null);
            case 28:
                C3L c3l3 = (C3L) obj;
                C24750yX.A0G(c3l3, 0);
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) this.A01;
                long j5 = c3l3.A00;
                AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData.A08).flowMarkPoint(j5, "OTC_GENERATE_CODE_DIALOG_DONE_CLICK");
                c3l = new C3G(j5);
                return new BTS(3, c3l, (Object) null);
            case 29:
                C3M c3m = (C3M) obj;
                C24750yX.A0G(c3m, 0);
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData2 = (EbOneTimeCodeGenerateFlowViewData) this.A01;
                long j6 = c3m.A00;
                AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData2.A08).flowMarkPoint(j6, "OTC_GENERATE_CODE_DIALOG_DONE_CLICK");
                c3l = new C3I(j6);
                return new BTS(3, c3l, (Object) null);
            case 30:
                C3M c3m2 = (C3M) obj;
                UserFlowLogger userFlowLoggerA003 = A00(c3m2, this);
                long j7 = c3m2.A00;
                userFlowLoggerA003.flowMarkPoint(j7, "OTC_GENERATE_CODE_DIALOG_SUCCESS");
                c3l = new C3I(j7);
                return new BTS(3, c3l, (Object) null);
            case 31:
                C3M c3m3 = (C3M) obj;
                A00(c3m3, this).flowEndFail(c3m3.A00, "OTC_GENERATE_CODE_DIALOG_FAILURE", null);
                return new BTS(3, C3E.A00, (Object) null);
            case 32:
                C23914BQr c23914BQr = (C23914BQr) obj2;
                C18O.A1K(obj, 0, c23914BQr);
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData3 = (EbOneTimeCodeGenerateFlowViewData) this.A01;
                long jGenerateNewFlowId = AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData3.A08).generateNewFlowId(231355929);
                C18O.A1I(AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData3.A08), C18O.A0m(c23914BQr.A00, EbOneTimeCodeGenerateFlowViewData.A0D), jGenerateNewFlowId, false);
                c3l = new C3K(jGenerateNewFlowId);
                return new BTS(3, c3l, (Object) null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((Number) obj).longValue();
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (!interfaceC89104Dm.BV1()) {
                    return null;
                }
                C27583Cy1 c27583Cy12 = (C27583Cy1) this.A01;
                if (c27583Cy12 != null) {
                    c27583Cy12.A00("BLOKS_ASSERTION_FLOW_ERROR");
                }
                interfaceC89104Dm.resumeWith(C18N.A0g());
                return null;
            case 34:
                Map map2 = (Map) obj2;
                C24750yX.A0I(obj, map2);
                InterfaceC89104Dm interfaceC89104Dm2 = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm2.BV1()) {
                    interfaceC89104Dm2.resumeWith(obj);
                }
                String strA0c = AnonymousClass001.A0c("authenticator_name", map2);
                if (strA0c == null) {
                    strA0c = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
                C27583Cy1 c27583Cy13 = (C27583Cy1) this.A01;
                if (c27583Cy13 == null) {
                    return null;
                }
                c27583Cy13.A01("authenticator_name", strA0c);
                c27583Cy13.A00("BLOKS_CREATION_FLOW_SUCCESS");
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                long jA072 = AnonymousClass001.A07(obj);
                String strA0w2 = AbstractC22356AkH.A0w(obj2);
                if (!((InterfaceC89104Dm) this.A00).BV1() || (c27583Cy1 = (C27583Cy1) this.A01) == null) {
                    return null;
                }
                String strValueOf = String.valueOf(jA072);
                c27583Cy1.A01("bloks_creation_flow_error_code", strValueOf);
                c27583Cy1.A01("bloks_creation_flow_error_mesage", strA0w2);
                c27583Cy1.A01("create_credential_error_code", strValueOf);
                c27583Cy1.A01("create_credential_error_message", strA0w2);
                PointEditor pointEditorMarkPointWithEditor = c27583Cy1.A01.markPointWithEditor(c27583Cy1.A00, "BLOKS_CREATION_FLOW_ERROR");
                C24750yX.A0C(pointEditorMarkPointWithEditor);
                PointEditor pointEditorAddPointData2 = pointEditorMarkPointWithEditor.addPointData(AbstractC93724aA.A00(245), jA072);
                if (pointEditorAddPointData2 == null || (pointEditorAddPointData = pointEditorAddPointData2.addPointData("ERROR_MESSAGE", strA0w2)) == null) {
                    return null;
                }
                pointEditorAddPointData.pointEditingCompleted();
                return null;
            case 36:
                C24750yX.A0G(obj, 0);
                C27369Ctb c27369Ctb = (C27369Ctb) this.A01;
                Map map3 = C27369Ctb.A0B;
                AbstractC93744aC.A0O(c27369Ctb.A07).flowMarkPoint(AbstractC22358AkJ.A0C(c27369Ctb.A0A), "PIN_RESET_GENERATE_CONFIRMATION_DIALOG_CONFIRM");
                c3l = C3Z.A00;
                return new BTS(3, c3l, (Object) null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(obj, 0);
                C27369Ctb c27369Ctb2 = (C27369Ctb) this.A01;
                Map map4 = C27369Ctb.A0B;
                AbstractC93744aC.A0O(c27369Ctb2.A07).flowMarkPoint(AbstractC22358AkJ.A0C(c27369Ctb2.A0A), "PIN_RESET_GENERATE_CONFIRMATION_DIALOG_REJECT");
                c3l = C25667C3a.A00;
                return new BTS(3, c3l, (Object) null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C23892BPt c23892BPt = (C23892BPt) obj2;
                C18O.A1K(obj, 0, c23892BPt);
                C27369Ctb c27369Ctb3 = (C27369Ctb) this.A01;
                Map map5 = C27369Ctb.A0B;
                C18O.A1I(AbstractC93744aC.A0O(c27369Ctb3.A07), C18O.A0m(c23892BPt.A00, C27369Ctb.A0B), AbstractC22358AkJ.A0C(c27369Ctb3.A0A), false);
                c3l = C25668C3b.A00;
                return new BTS(3, c3l, (Object) null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                InterfaceC10960Sg interfaceC10960Sg5 = (InterfaceC10960Sg) obj;
                if (AbstractC22355AkG.A02(obj2) == 2) {
                    boolean zBEM = interfaceC10960Sg5.BEM();
                    interfaceC10960Sg = interfaceC10960Sg5;
                    if (!zBEM) {
                    }
                    return C0Es.A00;
                }
                B44 b44 = (B44) this.A01;
                C0WF c0wf = AbstractC22353AkE.A0c(b44.A06).A0F;
                DN9 dn9 = (DN9) this.A00;
                boolean zAEi3 = interfaceC10960Sg5.AEi(b44);
                C11000Sk c11000Sk4 = (C11000Sk) interfaceC10960Sg5;
                Object objA0G3 = C11000Sk.A0G(c11000Sk4);
                if (zAEi3 || objA0G3 == C10950Sf.A00) {
                    objA0G3 = new C22832AsQ(b44, 23);
                    C11000Sk.A0n(c11000Sk4, objA0G3);
                }
                Function0 function0 = (Function0) objA0G3;
                C273418w.A0G(b44.A02);
                if (b44.A00 != null) {
                    SpW.A00(interfaceC10960Sg5, dn9, function0, c0wf, 0, C18N.A1X(C1CO.A03(), 72341143484308050L));
                    return C0Es.A00;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                InterfaceC10960Sg interfaceC10960Sg6 = (InterfaceC10960Sg) obj;
                if (AbstractC22355AkG.A02(obj2) == 2) {
                    boolean zBEM2 = interfaceC10960Sg6.BEM();
                    interfaceC10960Sg = interfaceC10960Sg6;
                    if (!zBEM2) {
                    }
                    return C0Es.A00;
                }
                B3b b3b = (B3b) this.A01;
                C0WF c0wf2 = AbstractC22353AkE.A0c(b3b.A07).A0H;
                DNB dnb = (DNB) this.A00;
                boolean zAEi4 = interfaceC10960Sg6.AEi(b3b);
                C11000Sk c11000Sk5 = (C11000Sk) interfaceC10960Sg6;
                Object objA0G4 = C11000Sk.A0G(c11000Sk5);
                if (zAEi4 || objA0G4 == C10950Sf.A00) {
                    objA0G4 = new C22832AsQ(b3b, 28);
                    C11000Sk.A0n(c11000Sk5, objA0G4);
                }
                Function0 function02 = (Function0) objA0G4;
                C273418w.A0G(b3b.A03);
                if (b3b.A00 != null) {
                    SpY.A00(interfaceC10960Sg6, dnb, function02, c0wf2, 0, 0, C18N.A1X(C1CO.A03(), 72341143484308050L));
                    return C0Es.A00;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C65012wz c65012wz = (C65012wz) obj;
                C24750yX.A0G(c65012wz, 0);
                C37601jo c37601jo = (C37601jo) AbstractC165617oR.A0o(this.A00);
                C24834BmB c24834BmB = (C24834BmB) this.A01;
                FbUserSession fbUserSession2 = c24834BmB.A01;
                if (C18N.A1X(C37601jo.A00(c37601jo), 36324011596403818L)) {
                    c24834BmB.A02.A02(c24834BmB.A00 == 7 ? EnumC131656Hr.A0Z : EnumC131656Hr.A0a, fbUserSession2, c65012wz.A00.A06);
                } else {
                    C44751xt c44751xt = c24834BmB.A06;
                    if (c44751xt != null) {
                        c44751xt.A04(c65012wz.AxD(), null, null);
                    }
                    InterfaceC88804Cb interfaceC88804Cb = c24834BmB.A07;
                    if (interfaceC88804Cb != null) {
                        c24834BmB.A02.A04(fbUserSession2, interfaceC88804Cb, c65012wz.A00.A06);
                    }
                }
                c24834BmB.A0B.invoke(c65012wz);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C120955my c120955my2 = (C120955my) obj;
                BOL bol = (BOL) obj2;
                C24750yX.A0G(c120955my2, 0);
                BXP bxpA05 = C25461Bwz.A05(c120955my2.A00);
                C24609BiY c24609BiY = (C24609BiY) this.A01;
                bxpA05.A01.A01 = c24609BiY.A00;
                bxpA05.A02.set(1);
                BOK bokA0w = bol.A0w();
                bxpA05.A01.A02 = bokA0w != null ? bokA0w.A0w() : null;
                bxpA05.A02.set(0);
                A01(bxpA05, c24609BiY, (ImmutableList) this.A00, bol);
                return bxpA05.A01;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C120955my c120955my3 = (C120955my) obj;
                BOL bol2 = (BOL) obj2;
                C24750yX.A0G(c120955my3, 0);
                BXP bxpA052 = C25461Bwz.A05(c120955my3.A00);
                C24609BiY c24609BiY2 = (C24609BiY) this.A01;
                bxpA052.A01.A01 = c24609BiY2.A00;
                bxpA052.A02.set(1);
                BOK bokA0w2 = bol2.A0w();
                bxpA052.A01.A02 = bokA0w2 != null ? bokA0w2.A0w() : null;
                bxpA052.A02.set(0);
                A01(bxpA052, c24609BiY2, ((N41) this.A00).list, bol2);
                return bxpA052.A01;
            case 44:
                C22614AoY c22614AoY = (C22614AoY) obj2;
                C25129Bqw c25129Bqw = (C25129Bqw) this.A01;
                FbUserSession fbUserSession3 = c25129Bqw.A03;
                MigColorScheme migColorScheme = c25129Bqw.A0C;
                C24750yX.A0F(c22614AoY);
                return new C25019BpA(fbUserSession3, c25129Bqw.A07, c22614AoY, c25129Bqw.A08, migColorScheme, AbstractC22356AkH.A03(this.A00));
            case 45:
                C120955my c120955my4 = (C120955my) obj;
                C03R c03r = (C03R) obj2;
                C24750yX.A0I(c120955my4, c03r);
                String str3 = (String) c03r.first;
                Object obj3 = c03r.second;
                C25209BsM c25209BsM = (C25209BsM) this.A01;
                return C25209BsM.A05(c25209BsM.A00, c120955my4, c25209BsM, obj3, str3);
            case 46:
                C0BU c0bu = (C0BU) obj2;
                C24750yX.A0G(c0bu, 1);
                C9OX c9ox = (C9OX) this.A01;
                FbUserSession fbUserSession4 = c9ox.A00;
                C9HX c9hx = (C9HX) c0bu.A01;
                InterfaceC22548AnS interfaceC22548AnS = c9ox.A03;
                boolean z2 = c9ox.A0B;
                EBF ebf = c9ox.A05;
                Function1 function12 = c9ox.A09;
                C51R c51r = c9ox.A04;
                C194919Hg c194919Hg = c9ox.A02;
                List list4 = (List) this.A00;
                return new C9OY(list4 != null ? (Drawable) list4.get(c0bu.A00) : null, fbUserSession4, c194919Hg, interfaceC22548AnS, c51r, c9hx, ebf, function12, z2, false, false, c9ox.A0C);
            case 47:
                C24750yX.A0G(obj, 0);
                ((C196509Nt) this.A01).A05.invoke(obj, AbstractC22353AkE.A0A(this.A00));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                EAW eaw = (EAW) obj;
                C24750yX.A0G(eaw, 0);
                COD cod = COD.A04;
                C25175Brg c25175Brg = (C25175Brg) this.A01;
                if (eaw == cod) {
                    C23129Axg c23129Axg = c25175Brg.A04;
                    Context contextA09 = AbstractC22353AkE.A09((C2H4) this.A00);
                    Object objA0D = C273418w.A0D(c23129Axg.A03);
                    ThreadKey threadKey = c23129Axg.A08;
                    C70z c70z = c23129Axg.A0A;
                    String string = c23129Axg.A0B.A00.toString();
                    FbUserSession fbUserSession5 = c23129Axg.A01;
                    C18O.A1M(c70z, 0, fbUserSession5);
                    AnonymousClass804.A03(contextA09, fbUserSession5, threadKey, new OP6(c70z, fbUserSession5, objA0D, threadKey, string, 69, 1));
                    C0WC c0wc = c23129Axg.A0E;
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, BTB.A00((BTB) value, null, cod, null, null, null, 62)));
                    c23129Axg.A09.A04.ASp();
                } else {
                    c25175Brg.A04.A00(AbstractC22353AkE.A09((C2H4) this.A00), eaw, null, true);
                }
                return C0Es.A00;
            default:
                List list5 = (List) obj2;
                C24750yX.A0G(list5, 1);
                C207889tm c207889tm = (C207889tm) this.A01;
                Object objA0U = AbstractC12100Xa.A0U(list5);
                C24750yX.A0G(objA0U, 0);
                c207889tm.A04.invoke(objA0U);
                c207889tm.A00.invoke();
                AbstractC167517se.A02((C137236bs) this.A00, new WriteWithAiAppliedEvent(null, null, false));
                return C0Es.A00;
        }
    }
}
