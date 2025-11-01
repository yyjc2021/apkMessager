package p000X;

import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.rtc.incall.impl.dialog.RtcAudioSelectorDialog;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.dominantspeaker.gen.DominantSpeakerModel;
import com.facebook.rsys.state.gen.State;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AsD */
/* loaded from: classes6.dex */
public final class C22819AsD extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1017$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22819AsD(Object obj, int i) {
        super(1);
        this.f1017$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        String strA0v;
        String str;
        boolean zEquals;
        C2GG c2gg;
        AnonymousClass277 anonymousClass277;
        boolean zA1Z;
        Function0 function0;
        C189608wU c189608wUA0T;
        int i;
        C189358w1 c189358w1;
        C27792D4l c27792D4lA03;
        CO3 co3;
        int i2;
        C26114CSl c26114CSl;
        LiveData liveData;
        int i3;
        HR4 hr4;
        C06A c06a;
        C06A c06aA08;
        E5W e5w;
        C22446Alm c22446Alm;
        String str2;
        C06A c06a2;
        C06A c06aA082;
        E5I e5i;
        C22595AoE c22595AoEA00;
        C06A c06a3;
        C06A c06aA083;
        E5E e5e;
        C22595AoE c22595AoEA002;
        switch (this.f1017$t) {
            case 0:
                C189608wU c189608wUA0T2 = AbstractC165617oR.A0T(obj);
                E5C e5c = new C072509z() { // from class: X.E5C
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return Boolean.valueOf(((C189438w9) obj2).A00());
                    }
                };
                C22595AoE c22595AoEA003 = C22595AoE.A00(null, 35);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 933486031);
                try {
                    C28343DVm c28343DVm = new C28343DVm(c22595AoEA003, 2);
                    c06a3 = c189608wUA0T2.A03;
                    c06aA083 = AbstractC22361AkM.A08(c189608wUA0T2, e5c, c28343DVm, (List) AbstractC165637oT.A0u(C189438w9.class, c06a3));
                    C02M.A00(-230425819);
                    E5D e5d = new C072509z() { // from class: X.E5D
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj2) {
                            return ((CallModel) obj2).remoteParticipants;
                        }
                    };
                    C22595AoE c22595AoEA004 = C22595AoE.A00(null, 36);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 762996632);
                    try {
                        AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a3), e5d, new C28343DVm(c22595AoEA004, 3), c06aA083);
                        C02M.A00(-1449008507);
                        e5e = new C072509z() { // from class: X.E5E
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj2) {
                                return ((CallModel) obj2).selfParticipant;
                            }
                        };
                        c22595AoEA002 = C22595AoE.A00(null, 37);
                        C02M.A05("SubscriptionInitializerV3.selectProperty", 1706104324);
                    } catch (Throwable th) {
                        th = th;
                        i = 1164288605;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 1761206075;
                }
                try {
                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a3), e5e, new C28343DVm(c22595AoEA002, 4), c06aA083);
                    i2 = 156028971;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th3) {
                    th = th3;
                    i = 1170417575;
                    C02M.A00(i);
                    throw th;
                }
            case 1:
                C189608wU c189608wUA0T3 = AbstractC165617oR.A0T(obj);
                E5F e5f = new C072509z() { // from class: X.E5F
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return Boolean.valueOf(((C189438w9) obj2).A00());
                    }
                };
                C22595AoE c22595AoEA005 = C22595AoE.A00(null, 38);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -942877875);
                try {
                    C28343DVm c28343DVm2 = new C28343DVm(c22595AoEA005, 5);
                    c06a2 = c189608wUA0T3.A03;
                    c06aA082 = AbstractC22361AkM.A08(c189608wUA0T3, e5f, c28343DVm2, (List) AbstractC165637oT.A0u(C189438w9.class, c06a2));
                    C02M.A00(1045046554);
                    E5G e5g = new C072509z() { // from class: X.E5G
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj2) {
                            return ((CallModel) obj2).remoteParticipants;
                        }
                    };
                    C22595AoE c22595AoEA006 = C22595AoE.A00(null, 39);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -947070207);
                    try {
                        AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a2), e5g, new C28343DVm(c22595AoEA006, 6), c06aA082);
                        C02M.A00(1783190669);
                        E5H e5h = new C072509z() { // from class: X.E5H
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj2) {
                                return ((CallModel) obj2).selfParticipant;
                            }
                        };
                        C22595AoE c22595AoEA007 = C22595AoE.A00(null, 40);
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -1537070842);
                        try {
                            AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a2), e5h, new C28343DVm(c22595AoEA007, 7), c06aA082);
                            C02M.A00(-1090273687);
                            e5i = new C072509z() { // from class: X.E5I
                                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                public Object get(Object obj2) {
                                    return ((DominantSpeakerModel) obj2).dominantSpeakerUserId;
                                }
                            };
                            c22595AoEA00 = C22595AoE.A00(null, 41);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 1415298645);
                        } catch (Throwable th4) {
                            th = th4;
                            i = 690650948;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        i = -1486658710;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    i = 1800634292;
                }
                try {
                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(DominantSpeakerModel.class, c06a2), e5i, new C28343DVm(c22595AoEA00, 8), c06aA082);
                    i2 = -1225366861;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th7) {
                    th = th7;
                    i = -469168174;
                    C02M.A00(i);
                    throw th;
                }
            case 2:
                C189608wU c189608wUA0T4 = AbstractC165617oR.A0T(obj);
                E5J e5j = new C072509z() { // from class: X.E5J
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return AbstractC22355AkG.A0p(obj2);
                    }
                };
                C22595AoE c22595AoEA008 = C22595AoE.A00(this.A00, 42);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1245447497);
                try {
                    C189608wU.A01(c189608wUA0T4, AbstractC165637oT.A0u(State.class, c189608wUA0T4.A03), e5j, new C28343DVm(c22595AoEA008, 9));
                    i2 = 474087739;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th8) {
                    th = th8;
                    i = 954258447;
                    C02M.A00(i);
                    throw th;
                }
            case 3:
                AbstractC22352AkD.A1P(obj);
                return Integer.valueOf(AbstractC22353AkE.A03(((C479229a) this.A00).A06.A0C, EnumC41571rt.A0v));
            case 4:
                function0 = ((C24691Bjs) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 5:
                function0 = ((C22575Anu) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 6:
                function0 = ((C22575Anu) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 7:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1U(this.A00, obj);
                return C0Es.A00;
            case 8:
                E82 e82 = ((C24997Boo) this.A00).A02;
                if (e82 != null) {
                    e82.CNp();
                }
                return C0Es.A00;
            case 9:
                c189608wUA0T = AbstractC165617oR.A0T(obj);
                E5K e5k = new C072509z() { // from class: X.E5K
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return Integer.valueOf(((CryptoE2eeModel) obj2).mode);
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1053333275);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 1193340558);
                    try {
                        C06A c06a4 = c189608wUA0T.A03;
                        C06A c06aA09 = AbstractC22361AkM.A09(c189608wUA0T, e5k, null, (List) AbstractC165637oT.A0u(CryptoE2eeModel.class, c06a4));
                        C02M.A00(1880470358);
                        C02M.A00(1665293633);
                        E5L e5l = new C072509z() { // from class: X.E5L
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj2) {
                                return AbstractC22355AkG.A0p(obj2);
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -981491140);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 495737189);
                            try {
                                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(State.class, c06a4), e5l, null, c06aA09);
                                C02M.A00(216403157);
                                C02M.A00(-1658119365);
                                E5M e5m = new C072509z() { // from class: X.E5M
                                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                    public Object get(Object obj2) {
                                        return ((CallModel) obj2).remoteParticipants;
                                    }
                                };
                                C02M.A05("SubscriptionInitializerV3.selectProperty", -999701165);
                                try {
                                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1349350158);
                                    try {
                                        AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a4), e5m, null, c06aA09);
                                        C02M.A00(-2051654846);
                                        C02M.A00(381468941);
                                        F32 f32 = (F32) this.A00;
                                        if (C18P.A1Z(((Ff3) C273418w.A0D(f32.A08)).A02)) {
                                            String strA00 = AbstractC76793hO.A00(20);
                                            C02M.A05(strA00, -1249268242);
                                            try {
                                                C02M.A05(strA00, 372981018);
                                                try {
                                                    c189608wUA0T.A04.put(C189528wK.class, null);
                                                    C02M.A00(-619032585);
                                                    C02M.A00(1402095032);
                                                } catch (Throwable th9) {
                                                    C02M.A00(984736713);
                                                    throw th9;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                i = 1639536278;
                                                C02M.A00(i);
                                                throw th;
                                            }
                                        }
                                        c189358w1 = new C189358w1(f32, 2);
                                        if (c189608wUA0T.A00 != null) {
                                            throw AbstractC165607oQ.A10();
                                        }
                                        c189608wUA0T.A00 = c189358w1;
                                        return C0Es.A00;
                                    } catch (Throwable th11) {
                                        C02M.A00(321348840);
                                        throw th11;
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    i = 844865497;
                                }
                            } catch (Throwable th13) {
                                C02M.A00(-1483569247);
                                throw th13;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            i = 276288580;
                        }
                    } catch (Throwable th15) {
                        C02M.A00(919061062);
                        throw th15;
                    }
                } catch (Throwable th16) {
                    th = th16;
                    i = -610149728;
                }
            case 10:
                C03R c03r = (C03R) obj;
                if (C24750yX.areEqual(c03r != null ? c03r.second : null, this.A00)) {
                    return null;
                }
                return c03r;
            case 11:
                function0 = ((C24129Bao) this.A00).A01.A01;
                function0.invoke();
                return C0Es.A00;
            case 12:
                C189608wU c189608wUA0T5 = AbstractC165617oR.A0T(obj);
                E5N e5n = new C072509z() { // from class: X.E5N
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return Boolean.valueOf(((AudioModel) obj2).noiseSuppressionOn);
                    }
                };
                C22595AoE c22595AoEA009 = C22595AoE.A00(this.A00, 44);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 419771525);
                try {
                    C189608wU.A01(c189608wUA0T5, AbstractC165637oT.A0u(AudioModel.class, c189608wUA0T5.A03), e5n, new C28343DVm(c22595AoEA009, 10));
                    i2 = -2106084408;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th17) {
                    th = th17;
                    i = 1137687186;
                    C02M.A00(i);
                    throw th;
                }
            case 13:
                ((InterfaceC22289Aj9) this.A00).CSX();
                return C0Es.A00;
            case 14:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                Uri uri = mediaResource.A0G;
                C22572Anr c22572Anr = (C22572Anr) this.A00;
                C80113nm c80113nm = c22572Anr.A04;
                if (c80113nm == null) {
                    str2 = "rpStore";
                } else {
                    c80113nm.A00.invoke(new C185288nX(C24750yX.A07(uri)));
                    InterfaceC22289Aj9 interfaceC22289Aj9 = c22572Anr.A03;
                    if (interfaceC22289Aj9 != null) {
                        interfaceC22289Aj9.CrE();
                        return C0Es.A00;
                    }
                    str2 = "activeDrawerSharedState";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 15:
                C189608wU c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                E5O e5o = new C072509z() { // from class: X.E5O
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return ((CallModel) obj2).remoteParticipants;
                    }
                };
                C176308Kz c176308Kz = (C176308Kz) this.A00;
                C22595AoE c22595AoEA0010 = C22595AoE.A00(c176308Kz, 46);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 2076212748);
                try {
                    C28343DVm c28343DVm3 = new C28343DVm(c22595AoEA0010, 11);
                    C06A c06a5 = c189608wU.A03;
                    C06A c06aA092 = AbstractC22361AkM.A09(c189608wU, e5o, c28343DVm3, (List) AbstractC165637oT.A0u(CallModel.class, c06a5));
                    C02M.A00(-1053980526);
                    if (((Ff3) AbstractC29061Hl.A06(c176308Kz.A01, 100573)).A00()) {
                        HT6 ht6 = new HT6(c176308Kz, 15);
                        C02M.A05(AbstractC76793hO.A00(20), -1860501558);
                        try {
                            c189608wU.A04.put(C189528wK.class, new C28344DVn(ht6, 0));
                            C02M.A00(136615238);
                            E5P e5p = new C072509z() { // from class: X.E5P
                                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                public Object get(Object obj2) {
                                    return ((AbstractC191478zr) obj2).A00;
                                }
                            };
                            C22595AoE c22595AoEA0011 = C22595AoE.A00(c176308Kz, 47);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -735382795);
                            try {
                                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(AbstractC191478zr.class, c06a5), e5p, new C28343DVm(c22595AoEA0011, 12), c06aA092);
                                i2 = -2047115900;
                                C02M.A00(i2);
                            } catch (Throwable th18) {
                                th = th18;
                                i = -265697559;
                                C02M.A00(i);
                                throw th;
                            }
                        } catch (Throwable th19) {
                            th = th19;
                            i = -1240802202;
                            C02M.A00(i);
                            throw th;
                        }
                    } else {
                        E5P e5p2 = new C072509z() { // from class: X.E5P
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj2) {
                                return ((AbstractC191478zr) obj2).A00;
                            }
                        };
                        C22595AoE c22595AoEA00112 = C22595AoE.A00(c176308Kz, 47);
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -735382795);
                        AbstractC165637oT.A1Q(AbstractC165637oT.A0u(AbstractC191478zr.class, c06a5), e5p2, new C28343DVm(c22595AoEA00112, 12), c06aA092);
                        i2 = -2047115900;
                        C02M.A00(i2);
                    }
                    return C0Es.A00;
                } catch (Throwable th20) {
                    th = th20;
                    i = 620551920;
                }
            case 16:
                ((C31930Evw) this.A00).A04.onClick(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
            case 17:
                zEquals = ((C22817AsB) this.A00).A04;
                return Boolean.valueOf(zEquals);
            case 18:
                C189608wU c189608wUA0T6 = AbstractC165617oR.A0T(obj);
                AWw aWw = AWw.A00;
                HT6 ht62 = new HT6(this.A00, 16);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 258760535);
                try {
                    C28344DVn c28344DVn = new C28344DVn(ht62, 1);
                    List list = (List) AbstractC165637oT.A0u(C9v0.class, c189608wUA0T6.A03);
                    C07260Aa.A04(aWw, 1);
                    list.add(aWw);
                    C06A c06a6 = c189608wUA0T6.A05;
                    C07260Aa.A04(aWw, 1);
                    c06a6.put(aWw, c28344DVn);
                    i2 = -2117652144;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th21) {
                    th = th21;
                    i = 626337316;
                    C02M.A00(i);
                    throw th;
                }
            case 19:
                C189608wU c189608wUA0T7 = AbstractC165617oR.A0T(obj);
                AWx aWx = AWx.A00;
                HT6 ht63 = new HT6(this.A00, 17);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -625011151);
                try {
                    C189608wU.A01(c189608wUA0T7, AbstractC165637oT.A0u(C9v0.class, c189608wUA0T7.A03), aWx, new C28344DVn(ht63, 2));
                    i2 = -488247131;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th22) {
                    th = th22;
                    i = -1581315863;
                    C02M.A00(i);
                    throw th;
                }
            case 20:
                C189608wU c189608wU2 = (C189608wU) obj;
                C24750yX.A0G(c189608wU2, 0);
                E5R e5r = new C072509z() { // from class: X.E5R
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return ((CallModel) obj2).remoteParticipants;
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -2094413404);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -699677536);
                } catch (Throwable th23) {
                    th = th23;
                    i = 1447052742;
                }
                try {
                    C06A c06a7 = c189608wU2.A03;
                    C06A c06aA084 = AbstractC22361AkM.A08(c189608wU2, e5r, null, (List) AbstractC165637oT.A0u(CallModel.class, c06a7));
                    C02M.A00(-297107861);
                    C02M.A00(-352567457);
                    E5S e5s = new C072509z() { // from class: X.E5S
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj2) {
                            return ((CallModel) obj2).selfParticipant;
                        }
                    };
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -292629874);
                    try {
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -2096616388);
                        try {
                            AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a7), e5s, null, c06aA084);
                            C02M.A00(-150386133);
                            C02M.A00(844857906);
                            C28345DVo c28345DVo = new C28345DVo(this.A00, 0);
                            if (c189608wU2.A00 != null) {
                                throw AbstractC165607oQ.A10();
                            }
                            c189608wU2.A00 = c28345DVo;
                            return C0Es.A00;
                        } catch (Throwable th24) {
                            C02M.A00(-1208776118);
                            throw th24;
                        }
                    } catch (Throwable th25) {
                        th = th25;
                        i = -1196373624;
                        C02M.A00(i);
                        throw th;
                    }
                } catch (Throwable th26) {
                    C02M.A00(-2075202442);
                    throw th26;
                }
            case 21:
                C189608wU c189608wUA0T8 = AbstractC165617oR.A0T(obj);
                E5T e5t = new C072509z() { // from class: X.E5T
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return AbstractC22363AkO.A0j(obj2);
                    }
                };
                C22446Alm c22446Alm2 = new C22446Alm(this.A00, 1);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 962274215);
                try {
                    C28343DVm c28343DVm4 = new C28343DVm(c22446Alm2, 15);
                    List list2 = (List) AbstractC165637oT.A0u(CallModel.class, c189608wUA0T8.A03);
                    C07260Aa.A04(e5t, 1);
                    list2.add(e5t);
                    C06A c06a8 = c189608wUA0T8.A05;
                    C07260Aa.A04(e5t, 1);
                    c06a8.put(e5t, c28343DVm4);
                    i2 = -205094746;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th27) {
                    th = th27;
                    i = 2035197290;
                    C02M.A00(i);
                    throw th;
                }
            case 22:
                C189608wU c189608wUA0T9 = AbstractC165617oR.A0T(obj);
                E5U e5u = new C072509z() { // from class: X.E5U
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return AbstractC22363AkO.A0j(obj2);
                    }
                };
                Object obj2 = this.A00;
                C22446Alm c22446Alm3 = new C22446Alm(obj2, 2);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 79336679);
                try {
                    C28343DVm c28343DVm5 = new C28343DVm(c22446Alm3, 16);
                    c06a = c189608wUA0T9.A03;
                    c06aA08 = AbstractC22361AkM.A08(c189608wUA0T9, e5u, c28343DVm5, (List) AbstractC165637oT.A0u(CallModel.class, c06a));
                    C02M.A00(614273127);
                    E5V e5v = new C072509z() { // from class: X.E5V
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj3) {
                            return ((CallModel) obj3).remoteParticipants;
                        }
                    };
                    C22446Alm c22446Alm4 = new C22446Alm(obj2, 3);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -970134818);
                    try {
                        AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a), e5v, new C28343DVm(c22446Alm4, 17), c06aA08);
                        C02M.A00(-1506689083);
                        e5w = new C072509z() { // from class: X.E5W
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj3) {
                                return ((CallModel) obj3).selfParticipant;
                            }
                        };
                        c22446Alm = new C22446Alm(obj2, 4);
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -1444576786);
                    } catch (Throwable th28) {
                        th = th28;
                        i = 2046748262;
                    }
                } catch (Throwable th29) {
                    th = th29;
                    i = -647261807;
                }
                try {
                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a), e5w, new C28343DVm(c22446Alm, 18), c06aA08);
                    i2 = -1751976664;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th30) {
                    th = th30;
                    i = 576462828;
                    C02M.A00(i);
                    throw th;
                }
            case 23:
                HR4 hr42 = (HR4) obj;
                LobbyRootView lobbyRootView = (LobbyRootView) this.A00;
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(lobbyRootView.A0C);
                if (hr42 instanceof F3D) {
                    F3D f3d = (F3D) hr42;
                    c0m4A0I.get();
                    lobbyRootView.getLifecycle().addObserver(f3d);
                    C8JM.A06(LobbyRootView.A01(lobbyRootView), "milestone_join_session_joinable");
                    c26114CSl = lobbyRootView.A0U;
                    liveData = ((F33) f3d).A02;
                    i3 = 12;
                    hr4 = f3d;
                } else {
                    if (!(hr42 instanceof F3C)) {
                        if (hr42 == null) {
                            LithoView lithoView = lobbyRootView.A00;
                            lithoView.A11(AbstractC474926y.A00(lithoView.A0A).A00);
                        }
                        return C0Es.A00;
                    }
                    F3C f3c = (F3C) hr42;
                    c0m4A0I.get();
                    lobbyRootView.getLifecycle().addObserver(f3c);
                    C8JM.A06(LobbyRootView.A01(lobbyRootView), "milestone_join_session_joinable");
                    c26114CSl = lobbyRootView.A0U;
                    liveData = ((F34) f3c).A01;
                    i3 = 13;
                    hr4 = f3c;
                }
                C34559GbW c34559GbW = new C34559GbW(hr4, lobbyRootView, i3);
                C24750yX.A0G(liveData, 0);
                LiveData liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(liveData);
                Function0 function02 = c26114CSl.A01;
                if (function02 != null) {
                    function02.invoke();
                }
                liveDataDistinctUntilChanged.observe(c26114CSl.A00, c34559GbW);
                c26114CSl.A01 = new C90W(37, liveDataDistinctUntilChanged, c34559GbW);
                LobbyRootView.A03(hr4, lobbyRootView);
                return C0Es.A00;
            case 24:
                ((View) this.A00).setVisibility(AbstractC165627oS.A01(((Boolean) obj).booleanValue() ? 1 : 0));
                return C0Es.A00;
            case 25:
                BT0 bt0 = (BT0) obj;
                C24750yX.A0G(bt0, 0);
                LobbyRootView lobbyRootView2 = (LobbyRootView) this.A00;
                ((C209349xP) C273418w.A0D(lobbyRootView2.A0Q)).A02(lobbyRootView2.A03, lobbyRootView2.A06, bt0.A00, bt0.A01);
                return C0Es.A00;
            case 26:
                C41681s6 c41681s6 = ((C33876FxQ) this.A00).A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC165627oS.A0W(false, 0), "updateState:PreJoinLobbyLayout.updateActiveParticipantsListShown");
                }
                return C0Es.A00;
            case 27:
                C189608wU c189608wUA0T10 = AbstractC165617oR.A0T(obj);
                E5X e5x = new C072509z() { // from class: X.E5X
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return AbstractC22355AkG.A0p(obj3);
                    }
                };
                C22446Alm c22446Alm5 = new C22446Alm(this.A00, 5);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1634731724);
                try {
                    C189608wU.A01(c189608wUA0T10, AbstractC165637oT.A0u(State.class, c189608wUA0T10.A03), e5x, new C28343DVm(c22446Alm5, 19));
                    i2 = 881083853;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th31) {
                    th = th31;
                    i = -1605064615;
                    C02M.A00(i);
                    throw th;
                }
            case 28:
                c189608wUA0T = AbstractC165617oR.A0T(obj);
                E5Y e5y = new C072509z() { // from class: X.E5Y
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return ((CallModel) obj3).remoteParticipants;
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1220621406);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 275627638);
                    try {
                        C06A c06a9 = c189608wUA0T.A03;
                        C06A c06aA085 = AbstractC22361AkM.A08(c189608wUA0T, e5y, null, (List) AbstractC165637oT.A0u(CallModel.class, c06a9));
                        C02M.A00(-62737149);
                        C02M.A00(-446961664);
                        E5Z e5z = new C072509z() { // from class: X.E5Z
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj3) {
                                return ((CallModel) obj3).selfParticipant;
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", 840268130);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 844371081);
                            try {
                                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a9), e5z, null, c06aA085);
                                C02M.A00(1503068743);
                                C02M.A00(-495425704);
                                c189358w1 = new C189358w1(this.A00, 3);
                                if (c189608wUA0T.A00 != null) {
                                    throw AbstractC165607oQ.A10();
                                }
                                c189608wUA0T.A00 = c189358w1;
                                return C0Es.A00;
                            } catch (Throwable th32) {
                                C02M.A00(1099788798);
                                throw th32;
                            }
                        } catch (Throwable th33) {
                            th = th33;
                            i = -305580836;
                            C02M.A00(i);
                            throw th;
                        }
                    } catch (Throwable th34) {
                        C02M.A00(-1419191978);
                        throw th34;
                    }
                } catch (Throwable th35) {
                    th = th35;
                    i = -1935013548;
                }
            case 29:
                c27792D4lA03 = AbstractC22358AkJ.A0c().A03(((C25191Brw) this.A00).A00);
                c27792D4lA03.A01 = EnumC26023CNx.A0A;
                c27792D4lA03.A01();
                return C0Es.A00;
            case 30:
                c27792D4lA03 = AbstractC22358AkJ.A0c().A03(((C25191Brw) this.A00).A00);
                c27792D4lA03.A01 = EnumC26023CNx.A0A;
                co3 = CO3.A0A;
                c27792D4lA03.A00 = co3;
                c27792D4lA03.A01();
                return C0Es.A00;
            case 31:
                c27792D4lA03 = AbstractC22358AkJ.A0c().A03(((C25191Brw) this.A00).A00);
                c27792D4lA03.A01 = EnumC26023CNx.A0A;
                co3 = CO3.A0F;
                c27792D4lA03.A00 = co3;
                c27792D4lA03.A01();
                return C0Es.A00;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C25218BsV c25218BsV = (C25218BsV) this.A00;
                long j = C25218BsV.A07;
                zA1Z = c25218BsV.A04;
                zEquals = !zA1Z;
                return Boolean.valueOf(zEquals);
            case 34:
                zA1Z = AbstractC22355AkG.A1Z(((C1921193q) this.A00).A01, obj);
                zEquals = !zA1Z;
                return Boolean.valueOf(zEquals);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C195719Ks c195719Ks = (C195719Ks) this.A00;
                C27288Cs2 c27288Cs2 = c195719Ks.A02;
                C8C9 c8c9 = c195719Ks.A01.A00;
                C24750yX.A0G(c8c9, 0);
                if (c27288Cs2.A00.A01()) {
                    AudioDeviceApi audioDeviceApi = (AudioDeviceApi) AbstractC272018e.A05(66510);
                    if (audioDeviceApi != null) {
                        audioDeviceApi.setAudioOutputRoute(C8N8.A00(c8c9));
                    }
                } else {
                    InterfaceC186898qn interfaceC186898qn = (InterfaceC186898qn) c27288Cs2.A03.element;
                    if (interfaceC186898qn != null) {
                        interfaceC186898qn.AES(c8c9);
                    }
                }
                if (c8c9 != c27288Cs2.A02) {
                    RtcAudioSelectorDialog rtcAudioSelectorDialog = c27288Cs2.A01;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    FbUserSession fbUserSession = rtcAudioSelectorDialog.fbUserSession;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ((InterfaceC22288Aj8) C1C7.A05(fbUserSession, 65971)).BfP("AUDIO_OUTPUT_CHANGED");
                    ((C174278Bu) C272118f.A01(66450)).A01().A00(AnonymousClass001.A0Z(c8c9, "manual audio route selected to ", AnonymousClass001.A0k()));
                }
                c27288Cs2.A01.A0z();
                return C0Es.A00;
            case 36:
                c2gg = (C2GG) obj;
                C24750yX.A0G(c2gg, 0);
                c2gg.A2S(((C199949co) this.A00).A00);
                anonymousClass277 = AnonymousClass277.START;
                c2gg.A1t(anonymousClass277, 8.0f);
                return c2gg;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c2gg = (C2GG) obj;
                C24750yX.A0G(c2gg, 0);
                AbstractC165617oR.A16(c2gg, EnumC34131dQ.A1o, (C45761zk) this.A00);
                anonymousClass277 = AnonymousClass277.END;
                c2gg.A1t(anonymousClass277, 8.0f);
                return c2gg;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c189608wUA0T = AbstractC165617oR.A0T(obj);
                C30011E5a c30011E5a = new C072509z() { // from class: X.E5a
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return Boolean.valueOf(((C189438w9) obj3).A00());
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -178164492);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 2113561355);
                    try {
                        C06A c06a10 = c189608wUA0T.A03;
                        C06A c06aA093 = AbstractC22361AkM.A09(c189608wUA0T, c30011E5a, null, (List) AbstractC165637oT.A0u(C189438w9.class, c06a10));
                        C02M.A00(900513440);
                        C02M.A00(-1956387302);
                        C30012E5b c30012E5b = new C072509z() { // from class: X.E5b
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj3) {
                                return ((CallModel) obj3).remoteParticipants;
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -975230167);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -154865853);
                            try {
                                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a10), c30012E5b, null, c06aA093);
                                C02M.A00(1848603195);
                                C02M.A00(510184338);
                                c189358w1 = new C189358w1(this.A00, 4);
                                if (c189608wUA0T.A00 != null) {
                                    throw AbstractC165607oQ.A10();
                                }
                                c189608wUA0T.A00 = c189358w1;
                                return C0Es.A00;
                            } catch (Throwable th36) {
                                C02M.A00(901506254);
                                throw th36;
                            }
                        } catch (Throwable th37) {
                            th = th37;
                            i = -370269635;
                            C02M.A00(i);
                            throw th;
                        }
                    } catch (Throwable th38) {
                        C02M.A00(-613593581);
                        throw th38;
                    }
                } catch (Throwable th39) {
                    th = th39;
                    i = 768616407;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C25190Brv c25190Brv = (C25190Brv) this.A00;
                E85 e85 = c25190Brv.A04;
                if (e85 != null) {
                    e85.C2j(c25190Brv.A06);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C25190Brv c25190Brv2 = (C25190Brv) this.A00;
                C24750yX.A0F(c27632Cyy);
                c27632Cyy.A01().A0Z(c27632Cyy.A00(), c27632Cyy.A02());
                if (c25190Brv2.A04 != null) {
                    c27632Cyy.A02().A0B(C0QJ.A08);
                    c27632Cyy.A02().A02.setScreenReaderFocusable(true);
                    c27632Cyy.A02().A0L(false);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                String strA0v2 = AbstractC22356AkH.A0v(obj);
                C190448xy c190448xy = ((C1928597z) this.A00).A00;
                C53F c53f = C190448xy.A0T;
                C176128Kb c176128Kb = (C176128Kb) c190448xy.A0P.getValue();
                C98E c98e = c176128Kb.A0f;
                if (c98e.A05 != null) {
                    C189558wN c189558wN = c98e.A05;
                    if (c189558wN == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (strA0v2.equals(c189558wN.A02)) {
                        c98e.A08 = true;
                        C176128Kb.A0A(c176128Kb);
                    }
                }
                return C0Es.A00;
            case 44:
                strA0v = AbstractC22356AkH.A0v(obj);
                str = ((LT2) this.A00).A09;
                zEquals = strA0v.equals(str);
                return Boolean.valueOf(zEquals);
            case 45:
                strA0v = AbstractC22356AkH.A0v(obj);
                str = ((LT2) this.A00).A0A;
                zEquals = strA0v.equals(str);
                return Boolean.valueOf(zEquals);
            case 46:
                function0 = ((C24637Bj0) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 47:
                function0 = ((C24637Bj0) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function0 = ((C24637Bj0) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 49:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
        }
    }
}
