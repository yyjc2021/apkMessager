package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.audio.event.RequestCancelRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestPauseRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestRestartRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestResumeRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestSendRecording;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q6 */
/* loaded from: classes5.dex */
public final class C9Q6 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C23929BRg A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C194979Hm A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BT5 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C139046fF A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MediaResource A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C137926d9 A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22236AiG A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C209579xs A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public A2I A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C137236bs A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;
    public static final BT5 A0I = new BT5();
    public static final C194979Hm A0H = new C194979Hm(null, 3, 10, false, false);

    public C9Q6() {
        super("RecordingControlsDialog");
        this.A0E = false;
        this.A03 = A0I;
        this.A02 = A0H;
    }

    public static C9JH A05(C41681s6 c41681s6) {
        C9Q6 c9q6 = new C9Q6();
        C9JH c9jh = new C9JH(c9q6, c41681s6, 0, 0);
        c9jh.A03 = new String[]{"audioGatingConfig", "buttonListener", "colorScheme", "composerContext", "fbUserSession", "limitReachedOnLaunch", "mediaResource", "recordControlsColorsConfig", "stateController", "updateTimerTrigger", "updateVolumeTrigger", "waveformController"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(12);
        c9jh.A02 = bitSetA1D;
        c9jh.A01 = c9q6;
        c9jh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jh;
    }

    public static final void A06(C41681s6 c41681s6, C209579xs c209579xs, EnumC139026fD enumC139026fD) {
        c209579xs.A01 = enumC139026fD;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC165627oS.A0W(enumC139026fD, 0), "updateState:RecordingControlsDialog.updateStateInternal");
        }
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        BT5 bt5 = this.A03;
        C24750yX.A0G(bt5, 1);
        return (AbstractC51872Rq) bt5.A02;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C137236bs c137236bs;
        ComposerEvent composerEvent;
        ComposerEvent composerEvent2;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -668816578:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C9Q6 c9q6 = (C9Q6) c4aq;
                InterfaceC22236AiG interfaceC22236AiG = c9q6.A0A;
                C209579xs c209579xs = c9q6.A0B;
                c137236bs = c9q6.A0D;
                AbstractC93764aE.A13(c41681s6, interfaceC22236AiG, c209579xs);
                interfaceC22236AiG.Bzj();
                A06(c41681s6, c209579xs, EnumC139026fD.A02);
                if (c137236bs != null) {
                    composerEvent2 = RequestCancelRecording.A03;
                    break;
                }
                return null;
            case -30165055:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C9Q6 c9q62 = (C9Q6) c4aq2;
                InterfaceC22236AiG interfaceC22236AiG2 = c9q62.A0A;
                c137236bs = c9q62.A0D;
                C209579xs c209579xs2 = c9q62.A0B;
                C24750yX.A0I(c41681s62, interfaceC22236AiG2);
                C24750yX.A0G(c209579xs2, 3);
                interfaceC22236AiG2.CTJ();
                A06(c41681s62, c209579xs2, EnumC139026fD.A02);
                if (c137236bs != null) {
                    composerEvent2 = RequestSendRecording.A03;
                    break;
                }
                return null;
            case 850299984:
                C9Q6 c9q63 = (C9Q6) c89744Gn.A00.A01;
                InterfaceC22236AiG interfaceC22236AiG3 = c9q63.A0A;
                C209579xs c209579xs3 = c9q63.A0B;
                C18P.A1I(interfaceC22236AiG3, c209579xs3);
                c209579xs3.A01();
                interfaceC22236AiG3.Bqc();
                return null;
            case 1095119928:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                C9Q6 c9q64 = (C9Q6) c4aq3;
                InterfaceC22236AiG interfaceC22236AiG4 = c9q64.A0A;
                c137236bs = c9q64.A0D;
                C209579xs c209579xs4 = c9q64.A0B;
                C24750yX.A0G(c41681s63, 0);
                C18P.A1J(interfaceC22236AiG4, c209579xs4);
                interfaceC22236AiG4.CQ8();
                A06(c41681s63, c209579xs4, EnumC139026fD.A05);
                if (c41681s63.A02 != null) {
                    c41681s63.A0S(new C52122Sr(AbstractC93744aC.A1a(false), 1), "updateState:RecordingControlsDialog.updateLimitReached");
                }
                if (c137236bs != null) {
                    composerEvent2 = RequestRestartRecording.A03;
                    break;
                }
                return null;
            case 1989362723:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s64 = c1gf4.A00;
                C9Q6 c9q65 = (C9Q6) c4aq4;
                C197079Qa c197079Qa = (C197079Qa) AbstractC165617oR.A0K(c41681s64);
                InterfaceC22236AiG interfaceC22236AiG5 = c9q65.A0A;
                c137236bs = c9q65.A0D;
                C209579xs c209579xs5 = c9q65.A0B;
                EnumC139026fD enumC139026fD = c197079Qa.A01;
                AbstractC93764aE.A0k(1, interfaceC22236AiG5, c209579xs5, enumC139026fD);
                EnumC139026fD enumC139026fD2 = EnumC139026fD.A05;
                if (enumC139026fD != enumC139026fD2) {
                    interfaceC22236AiG5.CQg();
                    A06(c41681s64, c209579xs5, enumC139026fD2);
                    if (c137236bs != null) {
                        composerEvent = RequestResumeRecording.A03;
                        composerEvent2 = composerEvent;
                    }
                    return null;
                }
                interfaceC22236AiG5.CJR();
                A06(c41681s64, c209579xs5, EnumC139026fD.A02);
                if (c137236bs != null) {
                    composerEvent = RequestPauseRecording.A03;
                    composerEvent2 = composerEvent;
                    break;
                }
                return null;
            default:
                return null;
        }
        AbstractC167517se.A02(c137236bs, composerEvent2);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x041d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        AnonymousClass271 anonymousClass271;
        C1GB c1gb;
        C9NJ c9nj;
        String str;
        C208949wR c208949wR;
        C9c6 c9c6;
        C197079Qa c197079Qa = (C197079Qa) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A07;
        C137236bs c137236bs = this.A0D;
        A2I a2i = this.A0C;
        C209579xs c209579xs = this.A0B;
        InterfaceC22236AiG interfaceC22236AiG = this.A0A;
        C23929BRg c23929BRg = this.A01;
        C52052Sj c52052Sj = this.A04;
        C52052Sj c52052Sj2 = this.A05;
        C137926d9 c137926d9 = this.A09;
        BT5 bt5 = this.A03;
        C194979Hm c194979Hm = this.A02;
        C139046fF c139046fF = this.A06;
        boolean z = this.A0E;
        boolean z2 = this.A0G;
        EnumC139026fD enumC139026fD = c197079Qa.A01;
        MediaResource mediaResource = c197079Qa.A00;
        boolean z3 = c197079Qa.A04;
        List list = c197079Qa.A02;
        boolean z4 = c197079Qa.A03;
        AbstractC165637oT.A11(1, fbUserSession, migColorScheme, a2i);
        AbstractC93764aE.A14(c209579xs, interfaceC22236AiG, c23929BRg);
        AbstractC93764aE.A15(c137926d9, bt5, c194979Hm);
        C24750yX.A0G(enumC139026fD, 16);
        boolean zA1S = AnonymousClass001.A1S(c139046fF);
        C207779tY c207779tY = new C207779tY(c41681s6, interfaceC22236AiG, c209579xs, c137236bs);
        int i = c23929BRg.A02;
        C9M1 c9m1 = new C9M1();
        c9m1.A01 = fbUserSession;
        c9m1.A04 = enumC139026fD;
        c9m1.A05 = z3;
        c9m1.A00 = i;
        c9m1.A03 = migColorScheme;
        c9m1.A02 = c194979Hm;
        c9m1.A06 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        boolean z5 = c194979Hm.A00;
        C9M1 c9m12 = null;
        if (!z5) {
            c9m12 = c9m1;
        }
        c26uA01.A2P(c9m12);
        boolean z6 = z2 && C18N.A1X(C1CO.A08(), 36326094655478703L);
        int iBIn = migColorScheme.BIn();
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2C("RecordingControlsWaveform");
        C196979Pq c196979Pq = new C196979Pq();
        C195279Ja c195279Ja = new C195279Ja(c196979Pq, c41681s6, 0, 0);
        c195279Ja.A03 = new String[]{"audioGatingConfig", "avatarAudioMessageEnabledOnLaunch", "bottomColorFromThread", "colorScheme", "controller", "currentMediaResource", "defaultBackgroundColor", "fbUserSession", "listener", "state"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(10);
        c195279Ja.A02 = bitSetA1D;
        c195279Ja.A01 = c196979Pq;
        c195279Ja.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196979Pq.A02 = fbUserSession;
        bitSetA1D.set(7);
        c196979Pq.A0A = a2i;
        bitSetA1D.set(4);
        c196979Pq.A07 = mediaResource;
        bitSetA1D.set(5);
        c196979Pq.A06 = migColorScheme;
        bitSetA1D.set(3);
        int i2 = c23929BRg.A00;
        c196979Pq.A01 = i2;
        bitSetA1D.set(6);
        c196979Pq.A0B = enumC139026fD;
        bitSetA1D.set(9);
        c196979Pq.A09 = c207779tY;
        bitSetA1D.set(8);
        c196979Pq.A05 = c52052Sj2;
        c196979Pq.A04 = c52052Sj;
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        c195279Ja.A1z(anonymousClass277, 2132344832);
        int i3 = c23929BRg.A03;
        C196979Pq c196979Pq2 = c195279Ja.A01;
        c196979Pq2.A00 = i3;
        BitSet bitSet = c195279Ja.A02;
        bitSet.set(2);
        c196979Pq2.A0C = z;
        bitSet.set(1);
        c195279Ja.A1m(c139046fF != null ? (C57162hE) c139046fF.A0F.getValue() : null);
        c195279Ja.A01.A08 = c137926d9;
        c195279Ja.A02.set(0);
        anonymousClass273A01.A2P(c195279Ja.A2N());
        C89744Gn c89744GnA0E = c41681s6.A0E(C9Q6.class, "RecordingControlsDialog", 1989362723);
        int i4 = i3;
        if (z6) {
            i4 = iBIn;
        }
        int i5 = c23929BRg.A04;
        int iA00 = C7VG.A00(migColorScheme, migColorScheme.Abf(), migColorScheme.BOc());
        if (!z6) {
            iBIn = i2;
        }
        C9MR c9mr = new C9MR();
        c9mr.A04 = fbUserSession;
        c9mr.A07 = migColorScheme;
        c9mr.A02 = i4;
        c9mr.A03 = i5;
        c9mr.A01 = iA00;
        c9mr.A00 = iBIn;
        c9mr.A09 = list;
        c9mr.A05 = bt5;
        c9mr.A06 = c89744GnA0E;
        c9mr.A08 = enumC139026fD;
        c9mr.A0A = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A01.A2P(c9mr);
        String strA00 = AbstractC76793hO.A00(595);
        if (zA1S) {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0R();
            anonymousClass273A012.A12(0.0f);
            anonymousClass273A012.A1v(anonymousClass277, 0.0f);
            Resources resourcesA0F = C18N.A0F(c41681s6.A0C);
            float dimension = resourcesA0F.getDimension(C01882._name_removed__res_0x7f19001b);
            float dimension2 = resourcesA0F.getDimension(C01882._name_removed__res_0x7f190063);
            float dimension3 = resourcesA0F.getDimension(C01882._name_removed__res_0x7f190044);
            C273418w.A0G(c139046fF.A0C);
            FbUserSession fbUserSession2 = c139046fF.A03;
            C196679Om c196679Om = null;
            if (fbUserSession2 != null) {
                if (C181788h1.A00(fbUserSession2) && C18N.A1X(C1CO.A08(), 36322349443730252L)) {
                    C52790PtQ c52790PtQ = c139046fF.A05;
                    if (c52790PtQ == null) {
                        Context context = c139046fF.A02;
                        if (context != null) {
                            FbUserSession fbUserSession3 = c139046fF.A03;
                            if (fbUserSession3 != null) {
                                c52790PtQ = new C52790PtQ();
                                c52790PtQ.A00 = context;
                                c52790PtQ.A02 = fbUserSession3;
                                c52790PtQ.A06 = (C139016fC) AbstractC272018e.A07(context, 148421);
                                c52790PtQ.A03 = new Object() { // from class: X.9pC
                                    public C205619pC() {
                                    }
                                };
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        } else {
                            c52790PtQ = null;
                        }
                        c139046fF.A05 = c52790PtQ;
                    }
                    if (c52790PtQ != null) {
                        C196649Oj c196649Oj = new C196649Oj();
                        c196649Oj.A05 = c52790PtQ;
                        c196649Oj.A00 = dimension;
                        c196649Oj.A01 = dimension2;
                        c196649Oj.A03 = dimension3;
                        c196649Oj.A02 = 2.2f;
                        c196649Oj.A04 = 1.65f;
                        c196679Om = c196649Oj;
                    }
                    C24750yX.A0K(c196679Om, strA00);
                    anonymousClass273A012.A2P(c196679Om);
                    anonymousClass271 = anonymousClass273A012.A00;
                } else {
                    InterfaceC30098E8k interfaceC30098E8k = c139046fF.A0E;
                    C24750yX.A0G(interfaceC30098E8k, 1);
                    C196679Om c196679Om2 = new C196679Om();
                    c196679Om2.A04 = interfaceC30098E8k;
                    c196679Om2.A00 = dimension;
                    c196679Om2.A01 = dimension2;
                    c196679Om2.A02 = dimension3;
                    c196679Om2.A03 = null;
                    c196679Om = c196679Om2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0K(c196679Om, strA00);
                anonymousClass273A012.A2P(c196679Om);
                anonymousClass271 = anonymousClass273A012.A00;
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        anonymousClass271 = null;
        anonymousClass273A01.A2P(anonymousClass271);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        int i6 = C01882._name_removed__res_0x7f19000b;
        if (zA1S) {
            i6 = C01882._name_removed__res_0x7f19001b;
        }
        anonymousClass273A01.A21(anonymousClass2772, i6);
        anonymousClass273A01.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19000e);
        anonymousClass273A01.A1z(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f19000e);
        if (zA1S) {
            anonymousClass273A01.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19001a);
        }
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        if (!zA1S) {
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A013.A2C("RecordingControlsButtons");
            AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
            Integer num = C0RG.A00;
            C89744Gn c89744GnA0E2 = c41681s6.A0E(C9Q6.class, "RecordingControlsDialog", -668816578);
            C29Y c29y = C29X.A02;
            long jA08 = AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190009);
            Integer num2 = C0RG.A09;
            C29X c29xA00 = C61682qx.A00(null, num2, 0, jA08);
            String strA08 = AbstractC480029j.A08(new C479229a(c41681s6), 2132021557);
            Integer num3 = C0RG.A0N;
            C29X c29xA01 = C61692qy.A01(c29xA00, num3, strA08, 0);
            C24750yX.A0G(num, 4);
            C195889Lj c195889Lj = new C195889Lj();
            c195889Lj.A01 = fbUserSession;
            c195889Lj.A04 = migColorScheme;
            c195889Lj.A02 = c89744GnA0E2;
            c195889Lj.A05 = num;
            c195889Lj.A00 = i3;
            c195889Lj.A03 = c29xA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A014.A2P(c195889Lj);
            Integer num4 = C0RG.A01;
            C89744Gn c89744GnA0E3 = c41681s6.A0E(C9Q6.class, "RecordingControlsDialog", 1095119928);
            C29X c29xA012 = C61692qy.A01(C61682qx.A00(null, num2, 0, AbstractC480029j.A04(new C479229a(c41681s6))), num3, AbstractC480029j.A08(new C479229a(c41681s6), 2132031739), 0);
            C24750yX.A0G(num4, 4);
            C195889Lj c195889Lj2 = new C195889Lj();
            c195889Lj2.A01 = fbUserSession;
            c195889Lj2.A04 = migColorScheme;
            c195889Lj2.A02 = c89744GnA0E3;
            c195889Lj2.A05 = num4;
            c195889Lj2.A00 = i5;
            c195889Lj2.A03 = c29xA012;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A014.A2P(c195889Lj2);
            anonymousClass273A013.A2O(anonymousClass273A014);
            if (z5) {
                c1gb = null;
            } else {
                AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A015.A0T();
                anonymousClass273A015.A2V();
                anonymousClass273A015.A0G();
                anonymousClass273A015.A0R();
                anonymousClass273A015.A2P(c9m1);
                c1gb = anonymousClass273A015.A00;
            }
            anonymousClass273A013.A2P(c1gb);
            AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A016.A2S(EnumC49622Gn.FLEX_END);
            if (zA1S || !z4) {
                c9nj = null;
            } else {
                C0M4 c0m4 = c139046fF.A04;
                if (c0m4 == null || (c208949wR = (C208949wR) c0m4.get()) == null || (c9c6 = c208949wR.A01) == null || (str = c9c6.A00) == null) {
                    str = "";
                }
                C200079dA c200079dA = new C200079dA();
                c200079dA.A01 = str;
                C0M4 c0m42 = c139046fF.A04;
                C208949wR c208949wR2 = c0m42 != null ? (C208949wR) c0m42.get() : null;
                if (c200079dA.A01.length() == 0 && c208949wR2 != null) {
                    if (c139046fF.A03 != null) {
                        c208949wR2.A01(new C21359AIp(c200079dA));
                    }
                }
                C89744Gn c89744GnA0E4 = c41681s6.A0E(C9Q6.class, "RecordingControlsDialog", 850299984);
                c9nj = new C9NJ();
                c9nj.A01 = fbUserSession;
                c9nj.A03 = migColorScheme;
                c9nj.A00 = i3;
                c9nj.A02 = c89744GnA0E4;
                c9nj.A04 = c200079dA;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            anonymousClass273A016.A2P(c9nj);
            C89744Gn c89744GnA0E5 = c41681s6.A0E(C9Q6.class, "RecordingControlsDialog", -30165055);
            boolean z7 = bt5.A01;
            C29X c29xA002 = C61682qx.A00(C61692qy.A01(null, num, C28u.FLEX_END, 1), C0RG.A0B, 0, AbstractC480029j.A01(new C479229a(c41681s6)));
            C195899Lk c195899Lk = new C195899Lk();
            c195899Lk.A01 = fbUserSession;
            c195899Lk.A04 = migColorScheme;
            c195899Lk.A00 = i3;
            c195899Lk.A02 = c89744GnA0E5;
            c195899Lk.A05 = z7;
            c195899Lk.A03 = c29xA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A016.A2P(c195899Lk);
            anonymousClass273A013.A2O(anonymousClass273A016);
            anonymousClass273A013.A2S(EnumC49622Gn.SPACE_BETWEEN);
            anonymousClass273A013.A2U();
            anonymousClass273A013.A1z(anonymousClass2772, C01882._name_removed__res_0x7f19000a);
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A013);
            return c26uA01.A00;
        }
        FbUserSession fbUserSession4 = c139046fF.A03;
        if (fbUserSession4 != null) {
            C195439Jq c195439Jq = new C195439Jq();
            c195439Jq.A01 = fbUserSession4;
            c195439Jq.A00 = i3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26uA01.A2P(c195439Jq);
            AnonymousClass273 anonymousClass273A0132 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A0132.A2C("RecordingControlsButtons");
            AnonymousClass273 anonymousClass273A0142 = AbstractC474926y.A01(c41681s6, null);
            Integer num5 = C0RG.A00;
            C89744Gn c89744GnA0E22 = c41681s6.A0E(C9Q6.class, "RecordingControlsDialog", -668816578);
            C29Y c29y2 = C29X.A02;
            long jA082 = AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190009);
            Integer num22 = C0RG.A09;
            C29X c29xA003 = C61682qx.A00(null, num22, 0, jA082);
            String strA082 = AbstractC480029j.A08(new C479229a(c41681s6), 2132021557);
            Integer num32 = C0RG.A0N;
            C29X c29xA013 = C61692qy.A01(c29xA003, num32, strA082, 0);
            C24750yX.A0G(num5, 4);
            C195889Lj c195889Lj3 = new C195889Lj();
            c195889Lj3.A01 = fbUserSession;
            c195889Lj3.A04 = migColorScheme;
            c195889Lj3.A02 = c89744GnA0E22;
            c195889Lj3.A05 = num5;
            c195889Lj3.A00 = i3;
            c195889Lj3.A03 = c29xA013;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A0142.A2P(c195889Lj3);
            Integer num42 = C0RG.A01;
            C89744Gn c89744GnA0E32 = c41681s6.A0E(C9Q6.class, "RecordingControlsDialog", 1095119928);
            C29X c29xA0122 = C61692qy.A01(C61682qx.A00(null, num22, 0, AbstractC480029j.A04(new C479229a(c41681s6))), num32, AbstractC480029j.A08(new C479229a(c41681s6), 2132031739), 0);
            C24750yX.A0G(num42, 4);
            C195889Lj c195889Lj22 = new C195889Lj();
            c195889Lj22.A01 = fbUserSession;
            c195889Lj22.A04 = migColorScheme;
            c195889Lj22.A02 = c89744GnA0E32;
            c195889Lj22.A05 = num42;
            c195889Lj22.A00 = i5;
            c195889Lj22.A03 = c29xA0122;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A0142.A2P(c195889Lj22);
            anonymousClass273A0132.A2O(anonymousClass273A0142);
            if (z5) {
            }
            anonymousClass273A0132.A2P(c1gb);
            AnonymousClass273 anonymousClass273A0162 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A0162.A2S(EnumC49622Gn.FLEX_END);
            if (zA1S) {
                c9nj = null;
            }
            anonymousClass273A0162.A2P(c9nj);
            C89744Gn c89744GnA0E52 = c41681s6.A0E(C9Q6.class, "RecordingControlsDialog", -30165055);
            boolean z72 = bt5.A01;
            C29X c29xA0022 = C61682qx.A00(C61692qy.A01(null, num5, C28u.FLEX_END, 1), C0RG.A0B, 0, AbstractC480029j.A01(new C479229a(c41681s6)));
            C195899Lk c195899Lk2 = new C195899Lk();
            c195899Lk2.A01 = fbUserSession;
            c195899Lk2.A04 = migColorScheme;
            c195899Lk2.A00 = i3;
            c195899Lk2.A02 = c89744GnA0E52;
            c195899Lk2.A05 = z72;
            c195899Lk2.A03 = c29xA0022;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A0162.A2P(c195899Lk2);
            anonymousClass273A0132.A2O(anonymousClass273A0162);
            anonymousClass273A0132.A2S(EnumC49622Gn.SPACE_BETWEEN);
            anonymousClass273A0132.A2U();
            anonymousClass273A0132.A1z(anonymousClass2772, C01882._name_removed__res_0x7f19000a);
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A0132);
            return c26uA01.A00;
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C197079Qa();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C197079Qa c197079Qa = (C197079Qa) abstractC64162vT;
        boolean z = this.A0F;
        MediaResource mediaResource = this.A08;
        C209579xs c209579xs = this.A0B;
        C139046fF c139046fF = this.A06;
        boolean z2 = this.A0E;
        AbstractC165617oR.A1U(c41681s6, 0, c209579xs);
        Boolean boolValueOf = Boolean.valueOf(z);
        EnumC139026fD enumC139026fD = c209579xs.A01;
        List listA00 = c139046fF != null ? ((C209609xw) C273418w.A0D(c139046fF.A0B)).A00.A00() : null;
        c209579xs.A00 = new C9sK(c41681s6, c209579xs);
        c197079Qa.A01 = enumC139026fD;
        c197079Qa.A00 = mediaResource;
        c197079Qa.A04 = boolValueOf.booleanValue();
        c197079Qa.A02 = listA00;
        c197079Qa.A03 = !z2;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, Boolean.valueOf(this.A0E), this.A06, this.A0A, this.A07, this.A0D, this.A00, Boolean.valueOf(this.A0F), this.A08, this.A01, this.A03, this.A02, this.A0B, this.A04, this.A05, Boolean.valueOf(this.A0G), this.A0C};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
