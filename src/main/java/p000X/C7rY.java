package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.actiondrawer.listener.SendToMetaAiActionDrawerListener;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.VerifyKeysActionDrawerListener;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.botresponse.AIImagineMediaInfo;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.7rY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7rY implements InterfaceC22033AeV {
    public final Context A00;
    public final Fragment A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final ThreadKey A0N;
    public final C74W A0O;
    public final C7rV A0P;
    public final AK6 A0Q;
    public final MigColorScheme A0R;
    public final InterfaceC22128AgE A0S;
    public final C4H5 A0T;
    public final InterfaceC22133AgJ A0U;
    public final InterfaceC22133AgJ A0V;
    public final InterfaceC22133AgJ A0W;
    public final InterfaceC22133AgJ A0X;
    public final InterfaceC22133AgJ A0Y;
    public final InterfaceC22133AgJ A0Z;
    public final InterfaceC875945w A0a;
    public final InterfaceC44593KzD A0b;
    public final C7rK A0c;
    public final InterfaceC22146AgW A0d;
    public final AnonymousClass713 A0e;
    public final InterfaceC90084Ig A0f;
    public final C146676sx A0g;
    public final C4A5 A0h;
    public final C7rP A0i;
    public final boolean A0j;

    public C7rY(Context context, Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey, C74W c74w, C7rV c7rV, C146676sx c146676sx, InterfaceC22128AgE interfaceC22128AgE, C7rP c7rP, C4H5 c4h5, InterfaceC22133AgJ interfaceC22133AgJ, InterfaceC22133AgJ interfaceC22133AgJ2, InterfaceC22133AgJ interfaceC22133AgJ3, InterfaceC22133AgJ interfaceC22133AgJ4, InterfaceC22133AgJ interfaceC22133AgJ5, InterfaceC22133AgJ interfaceC22133AgJ6, InterfaceC875945w interfaceC875945w, InterfaceC44593KzD interfaceC44593KzD, C7rK c7rK, InterfaceC22146AgW interfaceC22146AgW, AnonymousClass713 anonymousClass713, InterfaceC90084Ig interfaceC90084Ig, boolean z) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c4h5, 2);
        C24750yX.A0G(interfaceC875945w, 3);
        C24750yX.A0G(interfaceC44593KzD, 4);
        C24750yX.A0G(interfaceC22146AgW, 8);
        C24750yX.A0G(c7rP, 9);
        C24750yX.A0G(interfaceC90084Ig, 10);
        C24750yX.A0G(interfaceC22133AgJ4, 18);
        C24750yX.A0G(fbUserSession, 21);
        this.A00 = context;
        this.A0T = c4h5;
        this.A0a = interfaceC875945w;
        this.A0b = interfaceC44593KzD;
        this.A0c = c7rK;
        this.A0e = anonymousClass713;
        this.A0d = interfaceC22146AgW;
        this.A0i = c7rP;
        this.A0f = interfaceC90084Ig;
        this.A0N = threadKey;
        this.A01 = fragment;
        this.A0j = z;
        this.A0O = c74w;
        this.A0V = interfaceC22133AgJ;
        this.A0Y = interfaceC22133AgJ2;
        this.A0Z = interfaceC22133AgJ3;
        this.A0W = interfaceC22133AgJ4;
        this.A0U = interfaceC22133AgJ5;
        this.A0X = interfaceC22133AgJ6;
        this.A02 = fbUserSession;
        this.A0g = c146676sx;
        this.A0P = c7rV;
        this.A0S = interfaceC22128AgE;
        this.A07 = C273318u.A00(164092);
        this.A0R = (MigColorScheme) C273318u.A01(context, 66203).A00.get();
        this.A0H = C273318u.A01(context, 67082);
        this.A0G = C273518x.A00(16710);
        this.A0K = C273318u.A00(67423);
        this.A0L = C273318u.A00(67612);
        this.A05 = C273318u.A00(68524);
        this.A0F = C273318u.A01(context, 67786);
        this.A08 = C273318u.A00(67611);
        this.A09 = C273318u.A00(67617);
        this.A0M = C273318u.A00(65962);
        this.A0B = C273318u.A00(148147);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 67155);
        this.A0J = C273318u.A01(context, 67009);
        this.A0A = C273318u.A00(115552);
        this.A03 = C273518x.A00(67762);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 67110);
        this.A0C = C273518x.A00(67766);
        this.A0I = C273318u.A00(68007);
        this.A04 = C273318u.A00(69308);
        this.A0h = C1CO.A03();
        this.A0Q = (AK6) C1C7.A02(null, fbUserSession, 67626);
        this.A06 = C273518x.A00(68559);
    }

    private final C45761zk A00() {
        return AbstractC165617oR.A0D(this.A0G);
    }

    public static C45761zk A01(C7rY c7rY, C186938qr c186938qr, int i) {
        c186938qr.A04 = i;
        return c7rY.A00();
    }

    private final C209489xe A02(ThreadKey threadKey) {
        C273418w.A0D(this.A0C);
        FbUserSession fbUserSession = this.A02;
        String strA0k = C18O.A0k(C1CO.A03(), 1225827187183059427L);
        C186938qr c186938qrA00 = C186938qr.A00();
        InterfaceC90084Ig interfaceC90084Ig = this.A0f;
        Fragment fragment = this.A01;
        C187988su c187988su = new C187988su(this, 2);
        SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener = new SendToMetaAiActionDrawerListener();
        sendToMetaAiActionDrawerListener.A02 = threadKey;
        sendToMetaAiActionDrawerListener.A01 = fbUserSession;
        sendToMetaAiActionDrawerListener.A03 = interfaceC90084Ig;
        sendToMetaAiActionDrawerListener.A00 = fragment;
        sendToMetaAiActionDrawerListener.A04 = c187988su;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c186938qrA00.A02(sendToMetaAiActionDrawerListener);
        c186938qrA00.A06 = C9ZB.A0o;
        if (strA0k.length() == 0) {
            c186938qrA00.A04 = 2132025742;
        } else {
            c186938qrA00.A08 = strA0k;
        }
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        c186938qrA00.A03 = c50202Iy.A00(C2J0.A0B);
        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
        c186938qrA00.A09 = true;
        c186938qrA00.A02 = C01882._name_removed__res_0x7f190008;
        return new C209489xe(c186938qrA00);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0469  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C209489xe A03(ThreadKey threadKey, C9ZB c9zb, InterfaceC21908AcS interfaceC21908AcS) {
        C186938qr c186938qrA00;
        C45761zk c45761zkA01;
        EnumC34131dQ enumC34131dQ;
        Context context;
        FbUserSession fbUserSession;
        String str;
        String str2;
        Fragment fragment;
        int i;
        C28449Dau c28449Dau;
        int i2;
        int iA04;
        int i3;
        boolean z;
        int i4;
        List list;
        boolean z2;
        switch (c9zb.ordinal()) {
            case 0:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h5 = this.A0T;
                InterfaceC90084Ig interfaceC90084Ig = this.A0f;
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                interfaceC164647mX.B09(AM8.A00);
                if (C18N.A1X(C1CO.A08(), 36318990789000038L) && threadKey.A18()) {
                    z2 = true;
                    if (!((AbstractC187088rA) interfaceC164647mX).A0F) {
                    }
                    AI0 ai0 = new AI0();
                    ai0.A01 = c4h5;
                    ai0.A02 = interfaceC90084Ig;
                    ai0.A03 = z2;
                    ai0.A00 = threadKey;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c186938qrA00.A02(ai0);
                    c186938qrA00.A06 = C9ZB.A0f;
                    c45761zkA01 = A01(this, c186938qrA00, 2132025730);
                    enumC34131dQ = EnumC34131dQ.A7O;
                    iA04 = c45761zkA01.A04(enumC34131dQ);
                    c186938qrA00.A03 = iA04;
                    c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                } else {
                    z2 = false;
                    AI0 ai02 = new AI0();
                    ai02.A01 = c4h5;
                    ai02.A02 = interfaceC90084Ig;
                    ai02.A03 = z2;
                    ai02.A00 = threadKey;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c186938qrA00.A02(ai02);
                    c186938qrA00.A06 = C9ZB.A0f;
                    c45761zkA01 = A01(this, c186938qrA00, 2132025730);
                    enumC34131dQ = EnumC34131dQ.A7O;
                    iA04 = c45761zkA01.A04(enumC34131dQ);
                    c186938qrA00.A03 = iA04;
                    c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                }
                return new C209489xe(c186938qrA00);
            case 1:
                c186938qrA00 = C186938qr.A00();
                c186938qrA00.A02((C35878H5q) C273418w.A0D(this.A05));
                c186938qrA00.A06 = C9ZB.A0M;
                i2 = 2132025949;
                c186938qrA00.A04 = i2;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 2:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h52 = this.A0T;
                FbUserSession fbUserSession2 = this.A02;
                AIB aib = new AIB();
                aib.A01 = c4h52;
                aib.A00 = fbUserSession2;
                C32853FdQ c32853FdQ = new C32853FdQ();
                c32853FdQ.A00 = fbUserSession2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aib.A02 = c32853FdQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(aib);
                c186938qrA00.A06 = C9ZB.A0O;
                c45761zkA01 = A01(this, c186938qrA00, 2132025720);
                enumC34131dQ = EnumC34131dQ.A2H;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 3:
                InterfaceC22146AgW interfaceC22146AgW = this.A0d;
                boolean zBWl = interfaceC22146AgW.AqL().BWl(interfaceC21908AcS);
                boolean zBWl2 = interfaceC22146AgW.Awm().BWl(interfaceC21908AcS);
                C273418w.A0G(this.A06);
                FbUserSession fbUserSession3 = this.A02;
                ThreadKey threadKey2 = this.A0N;
                boolean zA00 = C143016mQ.A00(fbUserSession3, threadKey2);
                InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS).A00;
                if (threadKey2.A1J()) {
                    i3 = 2132025734;
                    c186938qrA00 = C186938qr.A00();
                    C273418w.A0G(this.A07);
                    Context context2 = this.A00;
                    InterfaceC44593KzD interfaceC44593KzD = this.A0b;
                    if (zBWl2) {
                        if (interfaceC164647mX2 instanceof C113955Wf) {
                            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX2;
                            C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
                            if (c186288pk == null || (list = (List) c186288pk.A00) == null || list.size() != 1 || !(((C186318pn) list.get(0)).A01 instanceof C7pR)) {
                                InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
                                if (interfaceC1519178w instanceof C130906Du) {
                                    String strA00 = AbstractC93724aA.A00(3);
                                    C24750yX.A0K(interfaceC1519178w, strA00);
                                    if (C24750yX.areEqual(((C130906Du) interfaceC1519178w).A06, "xma_live_location_sharing")) {
                                        List list2 = c113955Wf.A0G;
                                        if (!list2.isEmpty()) {
                                            InterfaceC1519178w interfaceC1519178w2 = (InterfaceC1519178w) ((C186418px) list2.get(0)).A00;
                                            C24750yX.A0K(interfaceC1519178w2, strA00);
                                            if (C24750yX.areEqual(((C130906Du) interfaceC1519178w2).A06, "xma_live_location_sharing")) {
                                                if (!C18N.A1X(C1CO.A08(), 2342153745068918092L)) {
                                                }
                                                if (zA00) {
                                                }
                                                C4H5 c4h53 = this.A0T;
                                                MigColorScheme migColorScheme = this.A0R;
                                                C24750yX.A0G(migColorScheme, 8);
                                                C42694KHm c42694KHm = new C42694KHm();
                                                c42694KHm.A01 = context2;
                                                c42694KHm.A0A = interfaceC44593KzD;
                                                c42694KHm.A0C = zBWl;
                                                c42694KHm.A0B = z;
                                                c42694KHm.A07 = threadKey2;
                                                c42694KHm.A00 = i4;
                                                c42694KHm.A09 = c4h53;
                                                c42694KHm.A08 = migColorScheme;
                                                c42694KHm.A02 = fbUserSession3;
                                                c42694KHm.A04 = C273318u.A01(context2, 164091);
                                                c42694KHm.A03 = C273318u.A01(context2, 114936);
                                                c42694KHm.A06 = AbstractC29061Hl.A02(fbUserSession3, 68557);
                                                c42694KHm.A05 = C273318u.A00(69120);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c186938qrA00.A02(c42694KHm);
                                                c186938qrA00.A06 = C9ZB.A0Q;
                                                c186938qrA00.A03 = A01(this, c186938qrA00, i3).A01();
                                                c186938qrA00.A01 = zA00 ? C01872._name_removed__res_0x7f1802d6 : 0;
                                                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                                            }
                                        }
                                    }
                                }
                            } else {
                                InterfaceC21909AcT interfaceC21909AcT = (InterfaceC21909AcT) ((C186318pn) list.get(0)).A01;
                                C24750yX.A0K(interfaceC21909AcT, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.customtemplate.livelocation.LiveLocationXmaCustomTemplateProps");
                                C7pR c7pR = (C7pR) interfaceC21909AcT;
                                C186418px c186418px = c7pR.A01;
                                if (c186418px != null) {
                                    InterfaceC1519178w interfaceC1519178w3 = (InterfaceC1519178w) c186418px.A00;
                                    if (interfaceC1519178w3 instanceof C130906Du) {
                                        C24750yX.A0K(interfaceC1519178w3, AbstractC93724aA.A00(3));
                                        if (!C24750yX.areEqual(((C130906Du) interfaceC1519178w3).A06, "xma_e2ee_live_location_sharing") || c7pR.A02) {
                                        }
                                    }
                                }
                            }
                        }
                        z = true;
                        if (zA00) {
                        }
                        C4H5 c4h532 = this.A0T;
                        MigColorScheme migColorScheme2 = this.A0R;
                        C24750yX.A0G(migColorScheme2, 8);
                        C42694KHm c42694KHm2 = new C42694KHm();
                        c42694KHm2.A01 = context2;
                        c42694KHm2.A0A = interfaceC44593KzD;
                        c42694KHm2.A0C = zBWl;
                        c42694KHm2.A0B = z;
                        c42694KHm2.A07 = threadKey2;
                        c42694KHm2.A00 = i4;
                        c42694KHm2.A09 = c4h532;
                        c42694KHm2.A08 = migColorScheme2;
                        c42694KHm2.A02 = fbUserSession3;
                        c42694KHm2.A04 = C273318u.A01(context2, 164091);
                        c42694KHm2.A03 = C273318u.A01(context2, 114936);
                        c42694KHm2.A06 = AbstractC29061Hl.A02(fbUserSession3, 68557);
                        c42694KHm2.A05 = C273318u.A00(69120);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c186938qrA00.A02(c42694KHm2);
                        c186938qrA00.A06 = C9ZB.A0Q;
                        c186938qrA00.A03 = A01(this, c186938qrA00, i3).A01();
                        c186938qrA00.A01 = zA00 ? C01872._name_removed__res_0x7f1802d6 : 0;
                        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                    } else {
                        z = false;
                        if (zA00) {
                            i4 = 2132024825;
                        } else {
                            i4 = 2132021543;
                            if (threadKey2.A15()) {
                                i4 = 2132021544;
                            }
                        }
                        C4H5 c4h5322 = this.A0T;
                        MigColorScheme migColorScheme22 = this.A0R;
                        C24750yX.A0G(migColorScheme22, 8);
                        C42694KHm c42694KHm22 = new C42694KHm();
                        c42694KHm22.A01 = context2;
                        c42694KHm22.A0A = interfaceC44593KzD;
                        c42694KHm22.A0C = zBWl;
                        c42694KHm22.A0B = z;
                        c42694KHm22.A07 = threadKey2;
                        c42694KHm22.A00 = i4;
                        c42694KHm22.A09 = c4h5322;
                        c42694KHm22.A08 = migColorScheme22;
                        c42694KHm22.A02 = fbUserSession3;
                        c42694KHm22.A04 = C273318u.A01(context2, 164091);
                        c42694KHm22.A03 = C273318u.A01(context2, 114936);
                        c42694KHm22.A06 = AbstractC29061Hl.A02(fbUserSession3, 68557);
                        c42694KHm22.A05 = C273318u.A00(69120);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c186938qrA00.A02(c42694KHm22);
                        c186938qrA00.A06 = C9ZB.A0Q;
                        c186938qrA00.A03 = A01(this, c186938qrA00, i3).A01();
                        c186938qrA00.A01 = zA00 ? C01872._name_removed__res_0x7f1802d6 : 0;
                        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                    }
                } else {
                    if (zA00) {
                        i3 = 2132025721;
                    } else {
                        i3 = 2132025750;
                        if (!AbstractC204209mf.A00(interfaceC164647mX2)) {
                        }
                    }
                    c186938qrA00 = C186938qr.A00();
                    C273418w.A0G(this.A07);
                    Context context22 = this.A00;
                    InterfaceC44593KzD interfaceC44593KzD2 = this.A0b;
                    if (zBWl2) {
                    }
                }
                return new C209489xe(c186938qrA00);
            case 4:
                c186938qrA00 = C186938qr.A00();
                C7rK c7rK = this.A0c;
                C24750yX.A0G(c7rK, 1);
                C21330AHm c21330AHm = new C21330AHm();
                c21330AHm.A00 = c7rK;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21330AHm);
                c186938qrA00.A06 = C9ZB.A0R;
                c186938qrA00.A04 = 2132025727;
                iA04 = C01892.msgr_menu_more;
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 5:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h54 = this.A0T;
                NavigationTrigger navigationTriggerA00 = NavigationTrigger.A00(C51R.A5t, AbstractC93724aA.A00(1172));
                C21334AHq c21334AHq = new C21334AHq();
                c21334AHq.A01 = c4h54;
                c21334AHq.A00 = navigationTriggerA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21334AHq);
                c186938qrA00.A06 = C9ZB.A0U;
                c45761zkA01 = A01(this, c186938qrA00, 2132025724);
                enumC34131dQ = EnumC34131dQ.A3Y;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 6:
                return null;
            case 7:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h55 = this.A0T;
                C21331AHn c21331AHn = new C21331AHn();
                c21331AHn.A00 = c4h55;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21331AHn);
                c186938qrA00.A06 = C9ZB.A0i;
                c45761zkA01 = A01(this, c186938qrA00, 2132025735);
                enumC34131dQ = EnumC34131dQ.A6J;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 8:
                c186938qrA00 = C186938qr.A00();
                ThreadKey threadKey3 = this.A0N;
                InterfaceC90084Ig interfaceC90084Ig2 = this.A0f;
                FbUserSession fbUserSession4 = this.A02;
                C4H5 c4h56 = this.A0T;
                C21343AHz c21343AHz = new C21343AHz();
                c21343AHz.A01 = threadKey3;
                c21343AHz.A03 = interfaceC90084Ig2;
                c21343AHz.A00 = fbUserSession4;
                c21343AHz.A02 = c4h56;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21343AHz);
                c186938qrA00.A06 = C9ZB.A0j;
                c45761zkA01 = A01(this, c186938qrA00, 2132025736);
                enumC34131dQ = EnumC34131dQ.A1h;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 9:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h57 = this.A0T;
                C21324AHg c21324AHg = new C21324AHg();
                c21324AHg.A00 = c4h57;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21324AHg);
                c186938qrA00.A06 = C9ZB.A0k;
                i2 = 2132025948;
                c186938qrA00.A04 = i2;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 10:
                c186938qrA00 = C186938qr.A00();
                ThreadKey threadKey4 = this.A0N;
                FbUserSession fbUserSession5 = this.A02;
                C4H5 c4h58 = this.A0T;
                DWH dwh = new DWH();
                dwh.A01 = threadKey4;
                dwh.A00 = fbUserSession5;
                dwh.A02 = c4h58;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(dwh);
                c186938qrA00.A06 = C9ZB.A0g;
                c45761zkA01 = A01(this, c186938qrA00, 2132025731);
                enumC34131dQ = EnumC34131dQ.A60;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 11:
                c186938qrA00 = C186938qr.A00();
                ThreadKey threadKey5 = this.A0N;
                FbUserSession fbUserSession6 = this.A02;
                C4H5 c4h59 = this.A0T;
                DWI dwi = new DWI();
                dwi.A01 = threadKey5;
                dwi.A00 = fbUserSession6;
                dwi.A02 = c4h59;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(dwi);
                c186938qrA00.A06 = C9ZB.A0r;
                c45761zkA01 = A01(this, c186938qrA00, 2132025749);
                enumC34131dQ = EnumC34131dQ.A61;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 12:
                c186938qrA00 = C186938qr.A00();
                C273418w.A0G(this.A0M);
                ThreadKey threadKey6 = this.A0N;
                Fragment fragment2 = this.A01;
                DWG dwg = new DWG();
                dwg.A01 = threadKey6;
                dwg.A00 = fragment2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(dwg);
                c186938qrA00.A06 = C9ZB.A02;
                c45761zkA01 = A01(this, c186938qrA00, 2132025716);
                enumC34131dQ = EnumC34131dQ.A5f;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 13:
                c186938qrA00 = C186938qr.A00();
                c186938qrA00.A02(this.A0S.AwO());
                c186938qrA00.A06 = C9ZB.A03;
                c45761zkA01 = A01(this, c186938qrA00, 2132020849);
                enumC34131dQ = EnumC34131dQ.A7I;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 14:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 46:
            case 47:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            default:
                InterfaceC22167Agv interfaceC22167AgvA00 = this.A0P.A00(c9zb);
                if (interfaceC22167AgvA00 != null) {
                    return interfaceC22167AgvA00.AL5(interfaceC21908AcS);
                }
                return null;
            case 15:
                c186938qrA00 = C186938qr.A00();
                fragment = this.A01;
                C4H5 c4h510 = this.A0T;
                C201079gL c201079gL = new C201079gL();
                c201079gL.A00 = 2132026172;
                c201079gL.A02 = true;
                c201079gL.A01 = C273318u.A00(69199);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C21338AHu c21338AHu = new C21338AHu();
                c21338AHu.A00 = fragment;
                c21338AHu.A02 = c4h510;
                c21338AHu.A01 = c201079gL;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21338AHu);
                c186938qrA00.A06 = C9ZB.A0m;
                i = 2132025738;
                c186938qrA00.A03 = A01(this, c186938qrA00, i).A04(EnumC34131dQ.A2q);
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                if (fragment != null && (context = fragment.getContext()) != null) {
                    fbUserSession = this.A02;
                    str = C0RG.A00.intValue() == 0 ? "fullscreen_view" : "bottom_menu";
                    str2 = "photo";
                    c28449Dau = new C28449Dau(context, fbUserSession, str, str2);
                    c186938qrA00.A07 = c28449Dau;
                    return new C209489xe(c186938qrA00);
                }
                c28449Dau = null;
                c186938qrA00.A07 = c28449Dau;
                return new C209489xe(c186938qrA00);
            case 16:
                c186938qrA00 = C186938qr.A00();
                fragment = this.A01;
                C21325AHh c21325AHh = new C21325AHh();
                c21325AHh.A00 = fragment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21325AHh);
                c186938qrA00.A06 = C9ZB.A0l;
                i = 2132025737;
                c186938qrA00.A03 = A01(this, c186938qrA00, i).A04(EnumC34131dQ.A2q);
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                if (fragment != null) {
                    fbUserSession = this.A02;
                    if (C0RG.A00.intValue() == 0) {
                    }
                    str2 = "photo";
                    c28449Dau = new C28449Dau(context, fbUserSession, str, str2);
                    c186938qrA00.A07 = c28449Dau;
                    return new C209489xe(c186938qrA00);
                }
                c28449Dau = null;
                c186938qrA00.A07 = c28449Dau;
                return new C209489xe(c186938qrA00);
            case 17:
                c186938qrA00 = C186938qr.A00();
                Fragment fragment3 = this.A01;
                C4H5 c4h511 = this.A0T;
                C201079gL c201079gL2 = new C201079gL();
                c201079gL2.A00 = 2132026338;
                c201079gL2.A02 = true;
                c201079gL2.A01 = C273318u.A00(69199);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C21339AHv c21339AHv = new C21339AHv();
                c21339AHv.A00 = fragment3;
                c21339AHv.A02 = c4h511;
                c21339AHv.A01 = c201079gL2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21339AHv);
                c186938qrA00.A06 = C9ZB.A0n;
                c186938qrA00.A03 = A01(this, c186938qrA00, 2132025739).A04(EnumC34131dQ.A2q);
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                if (fragment3 != null && (context = fragment3.getContext()) != null) {
                    fbUserSession = this.A02;
                    str = C0RG.A00.intValue() != 0 ? "fullscreen_view" : "bottom_menu";
                    str2 = "video";
                    c28449Dau = new C28449Dau(context, fbUserSession, str, str2);
                    c186938qrA00.A07 = c28449Dau;
                    return new C209489xe(c186938qrA00);
                }
                c28449Dau = null;
                c186938qrA00.A07 = c28449Dau;
                return new C209489xe(c186938qrA00);
            case 18:
                c186938qrA00 = C186938qr.A00();
                FbUserSession fbUserSession7 = this.A02;
                C4H5 c4h512 = this.A0T;
                N1d n1d = (N1d) C273418w.A0D(this.A0J);
                C41710JmF c41710JmF = (C41710JmF) C273418w.A0D(this.A0A);
                Fragment fragment4 = this.A01;
                View view = fragment4 != null ? fragment4.mView : null;
                MigColorScheme migColorScheme3 = this.A0R;
                C93834aM c93834aM = (C93834aM) C273418w.A0D(this.A0H);
                boolean zA19 = this.A0N.A19();
                C18O.A1M(n1d, 3, c41710JmF);
                C18O.A1P(migColorScheme3, 6, c93834aM);
                AI8 ai8 = new AI8();
                ai8.A01 = fbUserSession7;
                ai8.A05 = c4h512;
                ai8.A06 = n1d;
                ai8.A02 = c41710JmF;
                ai8.A00 = view;
                ai8.A03 = migColorScheme3;
                ai8.A04 = c93834aM;
                ai8.A07 = zA19;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(ai8);
                c186938qrA00.A06 = C9ZB.A0T;
                c45761zkA01 = A01(this, c186938qrA00, 2132025723);
                enumC34131dQ = EnumC34131dQ.A1B;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 19:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h513 = this.A0T;
                N1d n1d2 = (N1d) C273418w.A0D(this.A0J);
                C41710JmF c41710JmF2 = (C41710JmF) C273418w.A0D(this.A0A);
                Fragment fragment5 = this.A01;
                View view2 = fragment5 != null ? fragment5.mView : null;
                MigColorScheme migColorScheme4 = this.A0R;
                C93834aM c93834aM2 = (C93834aM) C273418w.A0D(this.A0H);
                C24750yX.A0J(n1d2, c41710JmF2);
                AbstractC93754aD.A1M(migColorScheme4, c93834aM2);
                AI6 ai6 = new AI6();
                ai6.A04 = c4h513;
                ai6.A05 = n1d2;
                ai6.A01 = c41710JmF2;
                ai6.A00 = view2;
                ai6.A02 = migColorScheme4;
                ai6.A03 = c93834aM2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(ai6);
                c186938qrA00.A06 = C9ZB.A0h;
                c45761zkA01 = A01(this, c186938qrA00, 2132025733);
                enumC34131dQ = EnumC34131dQ.A1C;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 20:
                c186938qrA00 = C186938qr.A00();
                ThreadKey threadKey7 = this.A0N;
                InterfaceC90084Ig interfaceC90084Ig3 = this.A0f;
                Fragment fragment6 = this.A01;
                C187458rp c187458rp = new C187458rp(this, 3);
                AI3 ai3 = new AI3();
                ai3.A01 = threadKey7;
                ai3.A02 = interfaceC90084Ig3;
                ai3.A00 = fragment6;
                ai3.A03 = c187458rp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(ai3);
                c186938qrA00.A06 = C9ZB.A0X;
                c45761zkA01 = A01(this, c186938qrA00, 2132025725);
                enumC34131dQ = EnumC34131dQ.A7C;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 21:
                c186938qrA00 = C186938qr.A00();
                Fragment fragment7 = this.A01;
                View view3 = fragment7 != null ? fragment7.mView : null;
                C33331bj c33331bj = C5NW.A01;
                MigColorScheme migColorScheme5 = this.A0R;
                C24750yX.A0G(migColorScheme5, 0);
                C5NW c5nw = new C5NW(migColorScheme5);
                C21336AHs c21336AHs = new C21336AHs();
                c21336AHs.A00 = view3;
                c21336AHs.A01 = c5nw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21336AHs);
                c186938qrA00.A06 = C9ZB.A0W;
                c45761zkA01 = A01(this, c186938qrA00, 2132023148);
                enumC34131dQ = EnumC34131dQ.A4h;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 22:
                c186938qrA00 = C186938qr.A00();
                Fragment fragment8 = this.A01;
                View view4 = fragment8 != null ? fragment8.mView : null;
                C33331bj c33331bj2 = C5NW.A01;
                MigColorScheme migColorScheme6 = this.A0R;
                C24750yX.A0G(migColorScheme6, 0);
                C5NW c5nw2 = new C5NW(migColorScheme6);
                C21335AHr c21335AHr = new C21335AHr();
                c21335AHr.A00 = view4;
                c21335AHr.A01 = c5nw2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21335AHr);
                c186938qrA00.A06 = C9ZB.A0V;
                c45761zkA01 = A01(this, c186938qrA00, 2132023147);
                enumC34131dQ = EnumC34131dQ.A2i;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 23:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h514 = this.A0T;
                C21329AHl c21329AHl = new C21329AHl();
                c21329AHl.A00 = c4h514;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21329AHl);
                c186938qrA00.A06 = C9ZB.A0N;
                c45761zkA01 = A01(this, c186938qrA00, 2132025718);
                enumC34131dQ = EnumC34131dQ.A1Q;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 24:
                c186938qrA00 = C186938qr.A00();
                FbUserSession fbUserSession8 = this.A02;
                InterfaceC90084Ig interfaceC90084Ig4 = this.A0f;
                VerifyKeysActionDrawerListener verifyKeysActionDrawerListener = new VerifyKeysActionDrawerListener();
                verifyKeysActionDrawerListener.A00 = fbUserSession8;
                verifyKeysActionDrawerListener.A01 = interfaceC90084Ig4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(verifyKeysActionDrawerListener);
                c186938qrA00.A06 = C9ZB.A0s;
                c45761zkA01 = A01(this, c186938qrA00, 2132035134);
                enumC34131dQ = EnumC34131dQ.A4Z;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 25:
                c186938qrA00 = C186938qr.A00();
                FbUserSession fbUserSession9 = this.A02;
                C4H5 c4h515 = this.A0T;
                C21337AHt c21337AHt = new C21337AHt();
                c21337AHt.A00 = fbUserSession9;
                c21337AHt.A01 = c4h515;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21337AHt);
                c186938qrA00.A06 = C9ZB.A0S;
                c45761zkA01 = A01(this, c186938qrA00, 2132025722);
                enumC34131dQ = EnumC34131dQ.A5V;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 26:
                c186938qrA00 = C186938qr.A00();
                FbUserSession fbUserSession10 = this.A02;
                ThreadKey threadKey8 = this.A0N;
                C21333AHp c21333AHp = new C21333AHp();
                c21333AHp.A00 = fbUserSession10;
                c21333AHp.A01 = threadKey8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21333AHp);
                c186938qrA00.A06 = C9ZB.A06;
                c186938qrA00.A04 = 2132019352;
                C273418w.A0D(this.A03);
                boolean zA0V = C34781ei.A0V();
                c45761zkA01 = AbstractC165617oR.A0D(this.A0G);
                enumC34131dQ = zA0V ? EnumC34131dQ.A4F : EnumC34131dQ.A4h;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 27:
                c186938qrA00 = C186938qr.A00();
                FbUserSession fbUserSession11 = this.A02;
                ThreadKey threadKey9 = this.A0N;
                C21332AHo c21332AHo = new C21332AHo();
                c21332AHo.A00 = fbUserSession11;
                c21332AHo.A01 = threadKey9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21332AHo);
                c186938qrA00.A06 = C9ZB.A05;
                c186938qrA00.A04 = 2132019351;
                C273418w.A0D(this.A03);
                boolean zA0U = C34781ei.A0U();
                c45761zkA01 = AbstractC165617oR.A0D(this.A0G);
                enumC34131dQ = zA0U ? EnumC34131dQ.A4E : EnumC34131dQ.A2i;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 28:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h516 = this.A0T;
                ThreadKey threadKey10 = this.A0N;
                C21341AHx c21341AHx = new C21341AHx();
                c21341AHx.A02 = c4h516;
                c21341AHx.A00 = threadKey10;
                c21341AHx.A01 = AbstractC165627oS.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21341AHx);
                c186938qrA00.A06 = C9ZB.A0E;
                c45761zkA01 = A01(this, c186938qrA00, 2132031513);
                enumC34131dQ = EnumC34131dQ.A3y;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 29:
                c186938qrA00 = C186938qr.A00();
                FbUserSession fbUserSession12 = this.A02;
                C4H5 c4h517 = this.A0T;
                ThreadKey threadKey11 = this.A0N;
                AI1 ai1 = new AI1();
                ai1.A00 = fbUserSession12;
                ai1.A03 = c4h517;
                ai1.A01 = threadKey11;
                ai1.A02 = AbstractC165627oS.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(ai1);
                c186938qrA00.A06 = C9ZB.A07;
                c45761zkA01 = A01(this, c186938qrA00, 2132018281);
                enumC34131dQ = EnumC34131dQ.A7v;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 30:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h518 = this.A0T;
                ThreadKey threadKey12 = this.A0N;
                C21340AHw c21340AHw = new C21340AHw();
                c21340AHw.A02 = c4h518;
                c21340AHw.A00 = threadKey12;
                c21340AHw.A01 = AbstractC165627oS.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21340AHw);
                c186938qrA00.A06 = C9ZB.A09;
                c45761zkA01 = A01(this, c186938qrA00, 2132018286);
                enumC34131dQ = EnumC34131dQ.A3A;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 31:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h519 = this.A0T;
                C21327AHj c21327AHj = new C21327AHj();
                c21327AHj.A00 = c4h519;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21327AHj);
                c186938qrA00.A06 = C9ZB.A0A;
                c45761zkA01 = A01(this, c186938qrA00, 2132018293);
                enumC34131dQ = EnumC34131dQ.A02;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 32:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h520 = this.A0T;
                C21328AHk c21328AHk = new C21328AHk();
                c21328AHk.A00 = c4h520;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21328AHk);
                c186938qrA00.A06 = C9ZB.A0D;
                c45761zkA01 = A01(this, c186938qrA00, 2132018293);
                enumC34131dQ = EnumC34131dQ.A02;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c186938qrA00 = C186938qr.A00();
                InterfaceC90084Ig interfaceC90084Ig5 = this.A0f;
                C21323AHf c21323AHf = new C21323AHf();
                c21323AHf.A00 = interfaceC90084Ig5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21323AHf);
                c186938qrA00.A06 = C9ZB.A0Z;
                c186938qrA00.A04 = 2132025726;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                c186938qrA00.A03 = AbstractC165617oR.A0D(this.A0G).A04(EnumC34131dQ.A6h);
                return new C209489xe(c186938qrA00);
            case 36:
                c186938qrA00 = C186938qr.A00();
                FbUserSession fbUserSession13 = this.A02;
                InterfaceC90084Ig interfaceC90084Ig6 = this.A0f;
                ThreadKey threadKey13 = this.A0N;
                AI2 ai2 = new AI2();
                ai2.A00 = fbUserSession13;
                ai2.A03 = interfaceC90084Ig6;
                ai2.A02 = threadKey13;
                ai2.A01 = C273318u.A00(67743);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(ai2);
                c186938qrA00.A06 = C9ZB.A0Y;
                c45761zkA01 = A01(this, c186938qrA00, 2132025096);
                enumC34131dQ = EnumC34131dQ.A22;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 45:
                c186938qrA00 = C186938qr.A00();
                InterfaceC90084Ig interfaceC90084Ig7 = this.A0f;
                FbUserSession fbUserSession14 = this.A02;
                ThreadKey threadKey14 = this.A0N;
                InterfaceC875945w interfaceC875945w = this.A0a;
                C4H5 c4h521 = this.A0T;
                AI4 ai4 = new AI4();
                ai4.A04 = interfaceC90084Ig7;
                ai4.A00 = fbUserSession14;
                ai4.A01 = threadKey14;
                ai4.A03 = interfaceC875945w;
                ai4.A02 = c4h521;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(ai4);
                c186938qrA00.A06 = C9ZB.A0u;
                c45761zkA01 = A01(this, c186938qrA00, 2132025747);
                enumC34131dQ = EnumC34131dQ.A7S;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                InterfaceC164647mX interfaceC164647mX3 = ((C131016Ek) interfaceC21908AcS).A00;
                CharSequence charSequenceA00 = AbstractC170677xz.A00(interfaceC164647mX3);
                String string = charSequenceA00 != null ? charSequenceA00.toString() : null;
                c186938qrA00 = C186938qr.A00();
                ThreadKey threadKey15 = this.A0N;
                FbUserSession fbUserSession15 = this.A02;
                InterfaceC90084Ig interfaceC90084Ig8 = this.A0f;
                String str3 = ((AbstractC187088rA) interfaceC164647mX3).A08;
                if (string == null) {
                    string = "";
                }
                Fragment fragment9 = this.A01;
                View view5 = fragment9 != null ? fragment9.mView : null;
                MigColorScheme migColorScheme7 = this.A0R;
                C18O.A1P(str3, 4, migColorScheme7);
                AI7 ai7 = new AI7();
                ai7.A02 = threadKey15;
                ai7.A01 = fbUserSession15;
                ai7.A04 = interfaceC90084Ig8;
                ai7.A05 = str3;
                ai7.A06 = string;
                ai7.A00 = view5;
                ai7.A03 = migColorScheme7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(ai7);
                c186938qrA00.A06 = C9ZB.A0b;
                c45761zkA01 = A01(this, c186938qrA00, 2132025728);
                enumC34131dQ = EnumC34131dQ.A0I;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 49:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h522 = this.A0T;
                C21326AHi c21326AHi = new C21326AHi();
                c21326AHi.A00 = c4h522;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(c21326AHi);
                c186938qrA00.A06 = C9ZB.A08;
                c45761zkA01 = A01(this, c186938qrA00, 2132018282);
                enumC34131dQ = EnumC34131dQ.A4Q;
                iA04 = c45761zkA01.A04(enumC34131dQ);
                c186938qrA00.A03 = iA04;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
            case 51:
                return A02(threadKey);
            case 52:
                c186938qrA00 = C186938qr.A00();
                C4H5 c4h523 = this.A0T;
                DWF dwf = new DWF();
                dwf.A00 = c4h523;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(dwf);
                c186938qrA00.A06 = C9ZB.A0B;
                i2 = 2132018287;
                c186938qrA00.A04 = i2;
                c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                return new C209489xe(c186938qrA00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x001e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ImmutableList A04(ThreadKey threadKey, InterfaceC21908AcS interfaceC21908AcS) {
        boolean zBWn;
        C9ZB c9zb = C9ZB.A0B;
        C9ZB c9zb2 = C9ZB.A0b;
        C9ZB c9zb3 = C9ZB.A07;
        C9ZB c9zb4 = C9ZB.A09;
        C9ZB c9zb5 = C9ZB.A0E;
        C9ZB c9zb6 = C9ZB.A0C;
        List listA1H = AbstractC16250gj.A1H(c9zb, c9zb2, c9zb3, c9zb4, c9zb5, c9zb6, C9ZB.A0o);
        ImmutableList.Builder builder = ImmutableList.builder();
        for (Object obj : listA1H) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
            Capabilities capabilities = c131016Ek.A01.A00;
            switch (((C9ZB) obj).ordinal()) {
                case 28:
                    zBWn = A07(threadKey, capabilities, interfaceC164647mX);
                    if (zBWn) {
                        builder.add(obj);
                        break;
                    } else {
                        break;
                    }
                case 29:
                    zBWn = A05(threadKey, capabilities, interfaceC164647mX);
                    if (zBWn) {
                    }
                    break;
                case 30:
                    zBWn = A0C(interfaceC164647mX, threadKey.A15());
                    if (zBWn) {
                    }
                    break;
                case 46:
                    InterfaceC22167Agv interfaceC22167AgvA00 = this.A0P.A00(c9zb6);
                    if (interfaceC22167AgvA00 == null) {
                        break;
                    } else {
                        zBWn = interfaceC22167AgvA00.BWn(capabilities, interfaceC164647mX);
                        if (zBWn) {
                        }
                    }
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    zBWn = A06(threadKey, capabilities, interfaceC164647mX);
                    if (zBWn) {
                    }
                    break;
                case 51:
                    zBWn = A0A(threadKey, interfaceC21908AcS, false);
                    if (zBWn) {
                    }
                    break;
                case 52:
                    if (!(interfaceC164647mX instanceof C5W2) || C6EI.A09(interfaceC164647mX)) {
                        break;
                    } else {
                        C24750yX.A0G(interfaceC164647mX, 0);
                        if (((AbstractC187088rA) interfaceC164647mX).B09(C1296768s.A00) != null) {
                            break;
                        } else {
                            C273418w.A0D(this.A0C);
                            zBWn = C18N.A1X(C1CO.A03(), 72342732621816887L);
                            if (zBWn) {
                            }
                        }
                    }
                    break;
            }
        }
        return C1C4.A01(builder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A05(ThreadKey threadKey, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        boolean zA00;
        Context context;
        if (!AbstractC174078Aw.A00(interfaceC164647mX) && !this.A0Q.BWl(interfaceC164647mX)) {
            Fragment fragment = this.A01;
            if (fragment != null && (context = fragment.getContext()) != null && AbstractC31971Xk.A00(context)) {
                C273418w.A0D(this.A03);
                if (C18N.A1X(C1CO.A08(), 36324634367842078L)) {
                }
            } else if (!this.A0X.BWl(interfaceC164647mX)) {
                if (C6EI.A0C(interfaceC164647mX)) {
                    if (C6EI.A0B(interfaceC164647mX) && ((C34781ei) C273418w.A0D(this.A03)).A1P(threadKey, false) && !A08(threadKey, interfaceC164647mX)) {
                        return true;
                    }
                } else if (interfaceC164647mX instanceof C5WZ) {
                    C5WZ c5wz = (C5WZ) interfaceC164647mX;
                    ImmutableList immutableList = c5wz.A01;
                    if (!immutableList.isEmpty() && !((Photo) immutableList.get(0)).A0K) {
                        boolean z = c5wz.A0F;
                        boolean zA1R = this.A0N.A1R();
                        if (zA1R) {
                            C273418w.A0D(this.A03);
                            if (C18N.A1X(C1CO.A08(), 36324634367907615L) && !capabilities.A00(278)) {
                                zA00 = false;
                            } else if (zA1R) {
                                C273418w.A0D(this.A03);
                                zA00 = C18N.A1X(C1CO.A08(), 36324634367383321L) ? capabilities.A00(256) : true;
                            }
                            boolean z2 = false;
                            if (zA00 && ((Photo) immutableList.get(0)).A0J) {
                                z2 = true;
                            }
                            if (z) {
                                if (z2 || ((C34781ei) C273418w.A0D(this.A03)).A1T(AbstractC93744aC.A0n(threadKey)) || A0B(capabilities, interfaceC164647mX)) {
                                    return ((C34781ei) C273418w.A0D(this.A03)).A1L(this.A02, threadKey, false);
                                }
                            } else if (z2 || A0B(capabilities, interfaceC164647mX)) {
                                return ((C34781ei) C273418w.A0D(this.A03)).A1K(this.A02, threadKey, false);
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A06(ThreadKey threadKey, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        boolean z;
        FbUserSession fbUserSession = this.A02;
        C4A5 c4a5A03 = C1CO.A03();
        C273418w c273418w = this.A0C;
        C273418w.A0D(c273418w);
        long jA0A = C18N.A1X(C1CO.A03(), 2378184745403883097L) ? C18N.A0A(C1DO.A0A, c4a5A03, 72623211166565674L) : Long.MIN_VALUE;
        CharSequence charSequenceA00 = AbstractC170677xz.A00(interfaceC164647mX);
        if (charSequenceA00 == null || charSequenceA00.length() == 0 || charSequenceA00.length() <= jA0A) {
            return false;
        }
        C272118f.A01(67766);
        if ((C18N.A1V(C1DO.A0A, C1CO.A03(), 72341736189468243L) && C6EI.A09(interfaceC164647mX)) || this.A0X.BWl(interfaceC164647mX) || !((C78O) C273418w.A0D(c273418w)).A01(fbUserSession, threadKey, capabilities)) {
            return false;
        }
        C273418w.A0D(c273418w);
        Fragment fragment = this.A01;
        if (AbstractC31971Xk.A00(fragment != null ? fragment.getContext() : null)) {
            z = true;
        } else {
            z = false;
            if (AbstractC40721qH.A00(fragment != null ? fragment.getContext() : null)) {
            }
        }
        return C78O.A00(fbUserSession, threadKey, true, z, false, threadKey.A13());
    }

    private final boolean A07(ThreadKey threadKey, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        if (!C6EI.A0C(interfaceC164647mX)) {
            return false;
        }
        boolean zA15 = threadKey.A15();
        return (((zA15 || !((C34781ei) C273418w.A0D(this.A03)).A0t()) && (!zA15 || !((C34781ei) C273418w.A0D(this.A03)).A0q() || !C18N.A1X(C1CO.A08(), 36321052367471706L))) || A05(threadKey, capabilities, interfaceC164647mX) || A08(threadKey, interfaceC164647mX)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A08(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        List<AIImagineMediaInfo> listA08;
        EnumC198359Yq enumC198359Yq;
        C273418w c273418w;
        BotResponseMetadata botResponseMetadataA0e;
        Context context;
        Fragment fragment = this.A01;
        if (fragment == null || (context = fragment.getContext()) == null || !AbstractC31971Xk.A00(context)) {
            if (interfaceC164647mX instanceof C5WZ) {
                boolean z = ((C5WZ) interfaceC164647mX).A01.isEmpty() ? false : true;
                if (C6EI.A0A(interfaceC164647mX) && z && (listA08 = C6EI.A08(interfaceC164647mX)) != null && ((interfaceC164647mX == null || (botResponseMetadataA0e = AbstractC165617oR.A0e(interfaceC164647mX)) == null || botResponseMetadataA0e.A0C == null) && !listA08.isEmpty() && listA08.size() > 1)) {
                    if ((listA08 instanceof Collection) && listA08.isEmpty()) {
                        c273418w = this.A03;
                        if (((C34781ei) C273418w.A0D(c273418w)).A1T(AbstractC93744aC.A0n(threadKey))) {
                        }
                    } else {
                        for (AIImagineMediaInfo aIImagineMediaInfo : listA08) {
                            if (aIImagineMediaInfo.A01 == null || ((enumC198359Yq = aIImagineMediaInfo.A00) != EnumC198359Yq.SYNTHETIC && enumC198359Yq != EnumC198359Yq.MEMU)) {
                                break;
                            }
                        }
                        c273418w = this.A03;
                        if (((C34781ei) C273418w.A0D(c273418w)).A1T(AbstractC93744aC.A0n(threadKey))) {
                            C273418w.A0D(c273418w);
                            if (C18N.A1X(C1CO.A03(), 72341001750321445L)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private final boolean A09(ThreadKey threadKey, InterfaceC21908AcS interfaceC21908AcS, boolean z) {
        if (threadKey.A16() || A04(threadKey, interfaceC21908AcS).size() < 2) {
            return false;
        }
        C273418w.A0D(this.A0C);
        C4A5 c4a5A03 = C1CO.A03();
        return z ? C18N.A1X(c4a5A03, 72342732621751350L) : C18N.A1V(C1DO.A0A, c4a5A03, 72342732621751350L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0A(ThreadKey threadKey, InterfaceC21908AcS interfaceC21908AcS, boolean z) {
        ?? A1R;
        C4A5 c4a5A03;
        long j;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        Capabilities capabilities = c131016Ek.A01.A00;
        if (interfaceC164647mX instanceof C5W2) {
            C24750yX.A0G(interfaceC164647mX, 0);
            if (AbstractC165607oQ.A1Z(interfaceC164647mX) && !C6EI.A09(interfaceC164647mX)) {
                if (((AbstractC187088rA) interfaceC164647mX).B09(C1296768s.A00) == null && this.A0O.A01(this.A02, interfaceC164647mX)) {
                    C273418w c273418w = this.A0C;
                    C78O c78o = (C78O) C273418w.A0D(c273418w);
                    if (threadKey.A1R() || threadKey.A15()) {
                        C143026mR c143026mR = (C143026mR) interfaceC164647mX.B09(C1296468p.A00);
                        if ((c143026mR != null ? c143026mR.A00 : null) != C0RG.A01 && C18N.A1X(AbstractC93744aC.A0L(c78o.A02), 36325046683916337L)) {
                            C273418w.A0G(c78o.A01);
                            if (capabilities != null && capabilities.A00(258)) {
                                C273418w.A0D(c273418w);
                                C4A5 c4a5A032 = C1CO.A03();
                                if (z ? C18N.A1X(c4a5A032, 72342732621751350L) : C18N.A1V(C1DO.A0A, c4a5A032, 72342732621751350L)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (interfaceC164647mX instanceof C5WZ) {
                C273418w.A0D(this.A0C);
                c4a5A03 = C1CO.A03();
                j = 72342732622144570L;
            } else if (interfaceC164647mX instanceof C6BT) {
                C273418w.A0D(this.A0C);
                c4a5A03 = C1CO.A03();
                j = 72342732622210107L;
            } else if (interfaceC164647mX instanceof C113955Wf) {
                C273418w.A0D(this.A0C);
                C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                try {
                    List listA0N = AbstractC18130li.A0N(C18O.A0k(AbstractC93734aB.A0o(c113955Wf, 1), 72905682575884768L), new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                    A1R = AnonymousClass177.A1R(listA0N);
                    Iterator it = listA0N.iterator();
                    while (it.hasNext()) {
                        AnonymousClass001.A1J(A1R, Integer.parseInt(AbstractC18140lj.A0Y((String) it.next(), " ", "")));
                    }
                } catch (NumberFormatException unused) {
                    A1R = C17700kr.A00;
                }
                C186228pe c186228pe = (C186228pe) c113955Wf.B09(C1295168c.A00);
                if (AbstractC12100Xa.A15(A1R, c186228pe != null ? Integer.valueOf(c186228pe.A00) : null) && AbstractC27673Czi.A01(c113955Wf) != null) {
                }
            } else if (C6EI.A0A(interfaceC164647mX) && C6EI.A01(interfaceC164647mX) == EnumC142706lu.IMAGINE) {
            }
            if (C18N.A1X(c4a5A03, j)) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0B(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        boolean z;
        C273418w c273418w = this.A03;
        C273418w.A0D(c273418w);
        FbUserSession fbUserSession = this.A02;
        if (C18N.A1X(C1CO.A08(), 36324634367252247L)) {
            C130726Da c130726Da = (C130726Da) interfaceC164647mX.B09(C69D.A00);
            if (c130726Da != null) {
                long j = c130726Da.A00;
                if (Long.valueOf(j) == null || j >= ((AbstractC187088rA) interfaceC164647mX).A02) {
                }
            }
            z = false;
        } else {
            z = true;
        }
        C273418w.A0D(c273418w);
        boolean zA00 = C18N.A1X(C1CO.A08(), 36324634367907615L) ? capabilities.A00(278) : true;
        C273418w.A0D(c273418w);
        boolean zA002 = C18N.A1X(C1CO.A08(), 36324634367448858L) ? capabilities.A00(256) : true;
        if (!this.A0N.A15() || !z || !zA00 || !zA002) {
            return false;
        }
        C273418w.A0D(c273418w);
        return C34781ei.A0b(fbUserSession);
    }

    private final boolean A0C(InterfaceC164647mX interfaceC164647mX, boolean z) {
        if (!C6EI.A0E(interfaceC164647mX) && !C118395hd.A03(interfaceC164647mX)) {
            return false;
        }
        C273418w c273418w = this.A03;
        if (z) {
            C273418w.A0D(c273418w);
            C1BN.A0A();
            if (!C18N.A1X(C1CO.A08(), 36321052374484103L)) {
                return false;
            }
        } else {
            C273418w.A0D(c273418w);
            if (!C34781ei.A0K()) {
                return false;
            }
        }
        return !this.A0X.BWl(interfaceC164647mX);
    }

    public static boolean A0D(AnonymousClass473 anonymousClass473, Object obj) {
        return ((InterfaceC22133AgJ) C1C7.A05(anonymousClass473, 67626)).BWl(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:620:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0089 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:663:0x034a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:672:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:675:0x035f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:747:0x062c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:753:0x0660 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:787:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:788:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:795:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:813:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:819:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:820:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:828:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:884:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:891:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0191  */
    @Override // p000X.InterfaceC22033AeV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C201379gy AL3(InterfaceC21908AcS interfaceC21908AcS, EnumMap enumMap) {
        C9Xt c9Xt;
        C209489xe c209489xeA02;
        String str;
        EnumC198319Ym enumC198319Ym;
        boolean zA08;
        InterfaceC22133AgJ interfaceC22133AgJ;
        boolean z;
        boolean z2;
        boolean z3;
        AbstractC187088rA abstractC187088rA;
        C186248pg c186248pg;
        Long l;
        CharSequence charSequence;
        CharSequence charSequence2;
        AbstractC187088rA abstractC187088rA2;
        StickerPackMetadata stickerPackMetadata;
        Object obj;
        C9wA c9wA;
        boolean z4;
        String str2;
        boolean zA00;
        A4R a4r;
        boolean zA0D;
        boolean zA0D2;
        Integer numA00;
        boolean z5;
        InterfaceC22133AgJ interfaceC22133AgJ2;
        BTI bti;
        C142666lp c142666lp;
        boolean z6;
        C186288pk c186288pkA0U;
        CharSequence charSequence3;
        AnonymousClass713 anonymousClass713;
        String strA00;
        C209489xe c209489xeA03;
        C9Y6 c9y6 = C9Y6.A02;
        if (C24750yX.areEqual(enumMap.get(c9y6), true)) {
            c9Xt = C9Xt.A04;
        } else {
            ThreadKey threadKey = this.A0N;
            if (threadKey.A16()) {
                c9Xt = C9Xt.A05;
            } else if (threadKey.A1F() || threadKey.A1L() || threadKey.A1A()) {
                c9Xt = (C18N.A1X(C1CO.A05(this.A02), 72340937325418671L) && C18N.A1X(C1CO.A04(AbstractC165607oQ.A0I(this.A0I)), 72340937326270648L)) ? C9Xt.A02 : C9Xt.A03;
            } else {
                c9Xt = C9Xt.A06;
            }
        }
        ImmutableList immutableListA00 = c9Xt.A00();
        ThreadKey threadKey2 = this.A0N;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableListA00.iterator();
        while (it.hasNext()) {
            C9ZB c9zb = (C9ZB) it.next();
            C24750yX.A0F(c9zb);
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
            Capabilities capabilities = c131016Ek.A01.A00;
            if (capabilities.A00(c9zb.requiredCapability)) {
                List listA1H = AbstractC16250gj.A1H(C9ZB.A0B, C9ZB.A0b, C9ZB.A07, C9ZB.A09, C9ZB.A0E, C9ZB.A0C, C9ZB.A0o);
                if (!(listA1H instanceof Collection) || !listA1H.isEmpty()) {
                    Iterator it2 = listA1H.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (it2.next() == c9zb) {
                                if (A09(threadKey2, interfaceC21908AcS, false)) {
                                }
                            }
                        }
                    }
                }
                switch (c9zb.ordinal()) {
                    case 0:
                        interfaceC164647mX.B09(AM8.A00);
                        if (!C18N.A1X(C1CO.A08(), 36318990789000038L) || !threadKey2.A18()) {
                            break;
                        } else {
                            zA08 = ((AbstractC187088rA) interfaceC164647mX).A0F;
                            if (!zA08) {
                                c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                if (c209489xeA03 != null) {
                                    break;
                                } else {
                                    builder.add((Object) c209489xeA03);
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    case 1:
                    case 6:
                    case 9:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    case 51:
                        break;
                    case 2:
                        if (interfaceC164647mX instanceof C113955Wf) {
                            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                            if (c113955Wf.A0C.length() > 0 || !((strA00 = C83s.A00(c113955Wf)) == null || strA00.length() == 0)) {
                                z6 = !AbstractC169727wR.A00(interfaceC164647mX) || ((AbstractC187088rA) c113955Wf).A0F;
                                boolean z7 = !(interfaceC164647mX instanceof C5W2) && ((anonymousClass713 = this.A0e) == null || !anonymousClass713.A02(interfaceC164647mX)) && (!AbstractC169727wR.A00(interfaceC164647mX) || ((AbstractC187088rA) interfaceC164647mX).A0F);
                                c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C1298569k.A00);
                                if (c186288pkA0U != null || (charSequence3 = (CharSequence) c186288pkA0U.A00) == null) {
                                    zA00 = true;
                                    if (!z6 && !z7) {
                                        if (zA00) {
                                            break;
                                        }
                                    }
                                    c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                    if (c209489xeA03 != null) {
                                    }
                                } else {
                                    zA00 = false;
                                    if (charSequence3.length() == 0) {
                                    }
                                    if (!z6) {
                                    }
                                    c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                    if (c209489xeA03 != null) {
                                    }
                                }
                            } else {
                                InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
                                boolean z8 = interfaceC1519178w instanceof C130906Du;
                                if (z8) {
                                    List listA0y = AbstractC165617oR.A0y("xma_external_link", "xma_web_url");
                                    String strA002 = AbstractC93724aA.A00(3);
                                    C24750yX.A0K(interfaceC1519178w, strA002);
                                    C130906Du c130906Du = (C130906Du) interfaceC1519178w;
                                    if (listA0y.contains(c130906Du.A06)) {
                                        C24750yX.A0K(interfaceC1519178w, strA002);
                                        if (c130906Du.A00 == null) {
                                            if (z8) {
                                                String strA003 = AbstractC93724aA.A00(3);
                                                C24750yX.A0K(interfaceC1519178w, strA003);
                                                C130906Du c130906Du2 = (C130906Du) interfaceC1519178w;
                                                if (C24750yX.areEqual(c130906Du2.A06, "xma_open_native")) {
                                                    C24750yX.A0K(interfaceC1519178w, strA003);
                                                    if (c130906Du2.A00 == null || AbstractC169757wU.A00(c113955Wf) || !C18N.A1X(C1CO.A08(), 36318990787165007L)) {
                                                    }
                                                }
                                            }
                                            if (interfaceC164647mX instanceof C5W2) {
                                                c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C1298569k.A00);
                                                if (c186288pkA0U != null) {
                                                    zA00 = true;
                                                    if (!z6) {
                                                    }
                                                    c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                                    if (c209489xeA03 != null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        InterfaceC22146AgW interfaceC22146AgW = this.A0d;
                        if (interfaceC22146AgW.Awm().BWl(interfaceC21908AcS)) {
                            c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                            if (c209489xeA03 != null) {
                            }
                        } else {
                            zA08 = interfaceC22146AgW.AqL().BWl(interfaceC21908AcS);
                            if (!zA08) {
                            }
                        }
                        break;
                    case 4:
                        interfaceC22133AgJ = this.A0W;
                        zA08 = interfaceC22133AgJ.BWl(interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 5:
                        zA08 = this.A0O.A01(this.A02, interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 7:
                        if (threadKey2.A16() && !this.A0U.BWl(interfaceC164647mX)) {
                            break;
                        } else {
                            C206559qv c206559qv = (C206559qv) C273418w.A0D(this.A0L);
                            FbUserSession fbUserSession = this.A02;
                            C186248pg c186248pgA0R = AbstractC165627oS.A0R(interfaceC164647mX, 1);
                            if (c186248pgA0R != null) {
                                boolean z9 = c186248pgA0R.A00;
                                C273418w.A0G(c206559qv.A00);
                                boolean zA01 = C31481Sx.A01();
                                if (!AbstractC165607oQ.A1Z(interfaceC164647mX) || (interfaceC164647mX instanceof C131196Ff) || (interfaceC164647mX instanceof C142646ln) || (!zA01 && z9)) {
                                    break;
                                } else if (AbstractC169577wC.A00(interfaceC164647mX) || AbstractC169577wC.A01(interfaceC164647mX)) {
                                    break;
                                } else if (C169567wB.A00.A01(((AK6) C1C7.A05(fbUserSession, 67626)).A00, interfaceC164647mX) || ((c142666lp = (C142666lp) interfaceC164647mX.B09(C130086Ah.A00)) != null && c142666lp.A00)) {
                                    break;
                                } else {
                                    c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                    if (c209489xeA03 != null) {
                                    }
                                }
                            }
                        }
                        break;
                    case 8:
                        boolean zA1X = C18N.A1X(C1CO.A0B(interfaceC164647mX, 1), 36314876201608110L);
                        if (!(interfaceC164647mX instanceof C113955Wf) || (bti = ((C113955Wf) interfaceC164647mX).A03) == null) {
                            z5 = false;
                            if (!((AbstractC187088rA) interfaceC164647mX).A0F || !zA1X || (interfaceC164647mX instanceof C131196Ff) || (interfaceC164647mX instanceof C142646ln) || z5 || C6EI.A0A(interfaceC164647mX)) {
                                break;
                            } else {
                                interfaceC22133AgJ2 = this.A0U;
                                zA00 = interfaceC22133AgJ2.BWl(interfaceC164647mX);
                                if (zA00) {
                                }
                            }
                        } else {
                            z5 = true;
                            if (bti.A01 == null) {
                            }
                            if (((AbstractC187088rA) interfaceC164647mX).A0F) {
                            }
                        }
                        break;
                    case 10:
                        if (!threadKey2.A16()) {
                            a4r = (A4R) C273418w.A0D(this.A0K);
                            FbUserSession fbUserSession2 = this.A02;
                            C186248pg c186248pgA0R2 = AbstractC165627oS.A0R(interfaceC164647mX, 1);
                            if (c186248pgA0R2 != null) {
                                boolean z10 = c186248pgA0R2.A00;
                                boolean zA15 = threadKey2.A15();
                                InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(C1295868j.A00);
                                if (!zA15) {
                                    if (interfaceC118405heB09 == null && AbstractC165607oQ.A1Z(interfaceC164647mX) && !(interfaceC164647mX instanceof C131196Ff) && !(interfaceC164647mX instanceof C142646ln) && !z10 && !AbstractC169577wC.A00(interfaceC164647mX)) {
                                        zA0D2 = A0D(fbUserSession2, interfaceC164647mX);
                                        if (zA0D2) {
                                            break;
                                        } else {
                                            numA00 = ((C113295Tf) C273418w.A0D(a4r.A00)).A00(threadKey2);
                                            if (numA00 == C0RG.A01) {
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                } else if (interfaceC118405heB09 == null && AbstractC165607oQ.A1Z(interfaceC164647mX) && !(interfaceC164647mX instanceof C131196Ff) && !AbstractC169727wR.A00(interfaceC164647mX) && !A4R.A01(interfaceC164647mX) && !(interfaceC164647mX instanceof C142646ln) && !z10 && !AbstractC169577wC.A00(interfaceC164647mX) && !A4R.A00(interfaceC164647mX)) {
                                    zA0D = A0D(fbUserSession2, interfaceC164647mX);
                                    if (!zA0D) {
                                        a4r.A00.get();
                                        numA00 = C0RG.A01;
                                        if (numA00 == C0RG.A01) {
                                            break;
                                        } else {
                                            c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                            if (c209489xeA03 != null) {
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        } else if (!this.A0U.BWl(interfaceC164647mX)) {
                            break;
                        } else {
                            a4r = (A4R) C273418w.A0D(this.A0K);
                            FbUserSession fbUserSession3 = this.A02;
                            C186248pg c186248pgA0R3 = AbstractC165627oS.A0R(interfaceC164647mX, 1);
                            if (c186248pgA0R3 != null) {
                                boolean z11 = c186248pgA0R3.A00;
                                boolean zA152 = threadKey2.A15();
                                boolean zA1Z = AbstractC165607oQ.A1Z(interfaceC164647mX);
                                if (zA152) {
                                    if (!zA1Z || (interfaceC164647mX instanceof C131196Ff) || AbstractC169727wR.A00(interfaceC164647mX) || A4R.A01(interfaceC164647mX) || z11 || AbstractC169577wC.A00(interfaceC164647mX) || A4R.A00(interfaceC164647mX)) {
                                        break;
                                    } else {
                                        zA0D = A0D(fbUserSession3, interfaceC164647mX);
                                        if (!zA0D) {
                                        }
                                    }
                                } else if (!zA1Z || (interfaceC164647mX instanceof C131196Ff) || (interfaceC164647mX instanceof C142646ln) || z11 || AbstractC169577wC.A00(interfaceC164647mX)) {
                                    break;
                                } else {
                                    zA0D2 = A0D(fbUserSession3, interfaceC164647mX);
                                    if (zA0D2) {
                                    }
                                }
                            }
                        }
                        break;
                    case 11:
                        if (!threadKey2.A16()) {
                            a4r = (A4R) C273418w.A0D(this.A0K);
                            C186248pg c186248pgA0R4 = AbstractC165627oS.A0R(interfaceC164647mX, 1);
                            if (c186248pgA0R4 != null) {
                                boolean z12 = c186248pgA0R4.A00;
                                boolean zA153 = threadKey2.A15();
                                InterfaceC118405he interfaceC118405heB092 = interfaceC164647mX.B09(C1295868j.A00);
                                if (zA153) {
                                    if (interfaceC118405heB092 == null || !AbstractC165607oQ.A1Z(interfaceC164647mX) || (interfaceC164647mX instanceof C131196Ff) || AbstractC169727wR.A00(interfaceC164647mX) || A4R.A01(interfaceC164647mX) || (interfaceC164647mX instanceof C142646ln) || z12 || AbstractC169577wC.A00(interfaceC164647mX)) {
                                        break;
                                    } else {
                                        zA0D = A4R.A00(interfaceC164647mX);
                                        if (!zA0D) {
                                        }
                                    }
                                } else if (interfaceC118405heB092 == null || !AbstractC165607oQ.A1Z(interfaceC164647mX) || (interfaceC164647mX instanceof C131196Ff) || (interfaceC164647mX instanceof C142646ln) || z12) {
                                    break;
                                } else {
                                    zA0D2 = AbstractC169577wC.A00(interfaceC164647mX);
                                    if (zA0D2) {
                                    }
                                }
                            }
                        } else if (!this.A0U.BWl(interfaceC164647mX)) {
                        }
                        break;
                    case 12:
                        C205819pZ c205819pZ = (C205819pZ) C273418w.A0D(this.A0M);
                        FbUserSession fbUserSession4 = this.A02;
                        C24750yX.A0G(interfaceC164647mX, 1);
                        InterfaceC90164Io interfaceC90164IoA09 = C273418w.A09(c205819pZ.A00);
                        if (AbstractC165607oQ.A1Z(interfaceC164647mX) && !A0D(fbUserSession4, interfaceC164647mX)) {
                            boolean z13 = interfaceC164647mX instanceof C5WZ;
                            if (z13) {
                                ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                                if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                                    Iterator<E> it3 = immutableList.iterator();
                                    while (it3.hasNext()) {
                                        if (((Photo) it3.next()).A0K) {
                                            break;
                                        }
                                    }
                                }
                            }
                            if (!z13 && !(interfaceC164647mX instanceof C113945We)) {
                                break;
                            } else if (AbstractC174078Aw.A00(interfaceC164647mX)) {
                                break;
                            } else if ((!threadKey2.A1L() || !C18N.A1X(interfaceC90164IoA09, 36320811845436260L)) && (!ThreadKey.A0q(threadKey2) || !C18N.A1X(interfaceC90164IoA09, 36320811846222704L))) {
                                if (!threadKey2.A15()) {
                                    break;
                                } else {
                                    zA08 = C18N.A1X(interfaceC90164IoA09, 36320811845698408L);
                                    if (!zA08) {
                                    }
                                }
                            } else {
                                c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                if (c209489xeA03 != null) {
                                }
                            }
                        } else {
                            break;
                        }
                        break;
                    case 13:
                        zA08 = this.A0S.BWk(threadKey2, interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 14:
                    case 34:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    case 44:
                    case 46:
                    case 47:
                    default:
                        InterfaceC22167Agv interfaceC22167AgvA00 = this.A0P.A00(c9zb);
                        zA08 = C24750yX.areEqual(interfaceC22167AgvA00 != null ? Boolean.valueOf(interfaceC22167AgvA00.BWn(capabilities, interfaceC164647mX)) : null, true);
                        if (!zA08) {
                        }
                        break;
                    case 15:
                        if (!(interfaceC164647mX instanceof C5WZ)) {
                            break;
                        } else {
                            C24750yX.A0G(interfaceC164647mX, 0);
                            if (AbstractC165607oQ.A1Z(interfaceC164647mX) && !AbstractC169727wR.A00(interfaceC164647mX) && !AbstractC174078Aw.A00(interfaceC164647mX)) {
                                C5WZ c5wz = (C5WZ) interfaceC164647mX;
                                ImmutableList immutableList2 = c5wz.A01;
                                if (immutableList2.size() != 1) {
                                    if (C18N.A1V(C1DO.A0A, ((C200069d9) C273418w.A0D(this.A0D)).A01, threadKey2.A19() ? 72343003204691360L : 72343003204756897L)) {
                                        break;
                                    }
                                }
                                if (!AbstractC204259mk.A00(interfaceC164647mX)) {
                                    if (ThreadKey.A0Z(threadKey2) && c5wz.B09(C1299469t.A00) != null) {
                                        String str3 = ((Photo) immutableList2.get(0)).A0F;
                                        if ((C24750yX.areEqual(str3, "image/gif") || C24750yX.areEqual(str3, "image/webp")) && !C18N.A1X(C1CO.A08(), 36323345876209834L)) {
                                            break;
                                        }
                                    }
                                    AK6 ak6 = this.A0Q;
                                    if (!((AbstractC187088rA) interfaceC164647mX).A0F && C169567wB.A00.A00(ak6.A00, interfaceC164647mX)) {
                                        break;
                                    } else {
                                        zA00 = AbstractC169737wS.A00(interfaceC164647mX);
                                        if (zA00) {
                                        }
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        break;
                    case 16:
                        if (!(interfaceC164647mX instanceof C5WZ) || ((C5WZ) interfaceC164647mX).A01.size() <= 1) {
                            break;
                        } else {
                            C24750yX.A0G(interfaceC164647mX, 0);
                            if (!AbstractC165607oQ.A1Z(interfaceC164647mX) || AbstractC169727wR.A00(interfaceC164647mX)) {
                                break;
                            } else {
                                zA08 = C18N.A1V(C1DO.A09, ((C200069d9) C273418w.A0D(this.A0D)).A01, threadKey2.A19() ? 72343003204691360L : 72343003204756897L);
                                if (!zA08) {
                                }
                            }
                        }
                        break;
                    case 17:
                        if (!(interfaceC164647mX instanceof C113945We) && !AbstractC204259mk.A00(interfaceC164647mX)) {
                            break;
                        } else {
                            C24750yX.A0G(interfaceC164647mX, 0);
                            if (!AbstractC165607oQ.A1Z(interfaceC164647mX) || AbstractC169727wR.A00(interfaceC164647mX)) {
                                break;
                            } else {
                                zA00 = AbstractC174078Aw.A00(interfaceC164647mX);
                                if (zA00) {
                                }
                            }
                        }
                        break;
                    case 18:
                        obj = enumMap.get(C9Y6.A03);
                        c9wA = (C9wA) C273418w.A0D(this.A09);
                        z4 = false;
                        boolean zAreEqual = C24750yX.areEqual(obj, z4);
                        boolean zA154 = threadKey2.A15();
                        C24750yX.A0G(interfaceC164647mX, 0);
                        if (AbstractC165607oQ.A1Z(interfaceC164647mX) || !((interfaceC164647mX instanceof C113935Wc) || (interfaceC164647mX instanceof C6EA))) {
                            break;
                        } else {
                            StickerPackMetadata stickerPackMetadata2 = (StickerPackMetadata) ((AbstractC187088rA) interfaceC164647mX).B09(C5WU.A00);
                            if (stickerPackMetadata2 == null || (str2 = stickerPackMetadata2.A04) == null || str2.length() == 0) {
                                break;
                            } else {
                                C24750yX.A0G(stickerPackMetadata2.A05, 0);
                                if (!(!r6.equals("2191329907595522"))) {
                                    break;
                                } else {
                                    if (!zA154) {
                                        C273418w.A0G(c9wA.A00);
                                    }
                                    if (!zAreEqual) {
                                        C273418w.A0G(c9wA.A00);
                                        break;
                                    } else {
                                        c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                        if (c209489xeA03 != null) {
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 19:
                        obj = enumMap.get(C9Y6.A03);
                        c9wA = (C9wA) C273418w.A0D(this.A09);
                        z4 = true;
                        boolean zAreEqual2 = C24750yX.areEqual(obj, z4);
                        boolean zA1542 = threadKey2.A15();
                        C24750yX.A0G(interfaceC164647mX, 0);
                        if (AbstractC165607oQ.A1Z(interfaceC164647mX)) {
                            break;
                        }
                    case 20:
                        C273418w.A0G(this.A0B);
                        C24750yX.A0G(interfaceC164647mX, 1);
                        if (!threadKey2.A15() || !(interfaceC164647mX instanceof C6EA)) {
                            if (!threadKey2.A16() && (interfaceC164647mX instanceof C113935Wc)) {
                                abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
                                stickerPackMetadata = (StickerPackMetadata) abstractC187088rA2.B09(C5WU.A00);
                                if (stickerPackMetadata != null) {
                                    break;
                                } else {
                                    zA08 = AbstractC188278uD.A00(stickerPackMetadata.A05);
                                    if (!zA08) {
                                    }
                                }
                            } else {
                                break;
                            }
                        } else {
                            StickerPackMetadata stickerPackMetadata3 = (StickerPackMetadata) ((AbstractC187088rA) interfaceC164647mX).B09(C5WU.A00);
                            if (stickerPackMetadata3 == null) {
                                break;
                            } else {
                                String str4 = stickerPackMetadata3.A05;
                                if (!C18N.A1X(C1CO.A08(), 36319566306688444L)) {
                                    break;
                                } else {
                                    zA08 = AbstractC188278uD.A00(str4);
                                    if (!zA08) {
                                    }
                                }
                            }
                        }
                        break;
                    case 21:
                    case 22:
                        AbstractC165617oR.A19(this.A0B, interfaceC164647mX, 0);
                        if (!threadKey2.A1S() || !(interfaceC164647mX instanceof C113935Wc)) {
                            break;
                        } else {
                            abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
                            if (!abstractC187088rA2.A0F) {
                                break;
                            } else {
                                stickerPackMetadata = (StickerPackMetadata) abstractC187088rA2.B09(C5WU.A00);
                                if (stickerPackMetadata != null) {
                                }
                            }
                        }
                        break;
                    case 23:
                        interfaceC22133AgJ = this.A0V;
                        zA08 = interfaceC22133AgJ.BWl(interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 24:
                        interfaceC22133AgJ = this.A0Y;
                        zA08 = interfaceC22133AgJ.BWl(interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 25:
                        C1298569k c1298569k = C1298569k.A00;
                        C186288pk c186288pkA0U2 = AbstractC165607oQ.A0U(interfaceC164647mX, c1298569k);
                        if (c186288pkA0U2 == null || (charSequence2 = (CharSequence) c186288pkA0U2.A00) == null) {
                            z = true;
                            z2 = interfaceC164647mX instanceof C5W2;
                            if (!z2 || !z) {
                                if (capabilities.A00(42)) {
                                    break;
                                } else {
                                    C0M4 c0m4 = this.A08.A00;
                                    C9sN c9sN = (C9sN) c0m4.get();
                                    C186288pk c186288pkA0U3 = AbstractC165607oQ.A0U(interfaceC164647mX, c1298569k);
                                    if (c186288pkA0U3 == null || (charSequence = (CharSequence) c186288pkA0U3.A00) == null) {
                                        z3 = true;
                                        if (!z2 || !z3) {
                                            abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                                            if (!abstractC187088rA.A0F && AbstractC165607oQ.A1Z(interfaceC164647mX) && !AbstractC169577wC.A00(interfaceC164647mX) && ((c186248pg = (C186248pg) interfaceC164647mX.B09(C69M.A00)) == null || !c186248pg.A00)) {
                                                C130736Db c130736Db = (C130736Db) interfaceC164647mX.B09(C1299069p.A00);
                                                if (c130736Db != null && c130736Db.A04) {
                                                    break;
                                                } else {
                                                    C6EC c6ec = (C6EC) interfaceC164647mX.B09(C1296068l.A00);
                                                    if (c6ec != null && c6ec.A00 >= 5) {
                                                        break;
                                                    } else {
                                                        long jA00 = C273418w.A00(c9sN.A00) - abstractC187088rA.A02;
                                                        TimeUnit timeUnit = TimeUnit.MINUTES;
                                                        if (jA00 < timeUnit.toMillis(15L) && interfaceC164647mX.B09(C1298869n.A00) == null && interfaceC164647mX.B09(C5WK.A00) == null && (!z2 || ((C5W2) interfaceC164647mX).A01 == null)) {
                                                            if (interfaceC164647mX.B09(C1298369i.A00) == null && (!z2 || interfaceC164647mX.B09(C131186Fe.A00) == null)) {
                                                                if (capabilities.A00(223) && threadKey2.A1J()) {
                                                                    break;
                                                                } else {
                                                                    C9sN c9sN2 = (C9sN) c0m4.get();
                                                                    C273418w.A0G(c9sN2.A01);
                                                                    if (!threadKey2.A15() || (threadKey2.A11() && (!C18N.A1X(C1CO.A08(), 36319493291457895L) || (l = abstractC187088rA.A06) == null || C273418w.A00(c9sN2.A00) - l.longValue() >= timeUnit.toMillis(15L)))) {
                                                                        zA08 = ((C1280561j) C273418w.A0D(((C9sN) c0m4.get()).A01)).A02(threadKey2);
                                                                        if (!zA08) {
                                                                        }
                                                                    } else {
                                                                        c209489xeA03 = A03(threadKey2, c9zb, interfaceC21908AcS);
                                                                        if (c209489xeA03 != null) {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        int length = charSequence.length();
                                        z3 = false;
                                        if (length == 0) {
                                        }
                                        if (!z2) {
                                        }
                                        abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                                        if (!abstractC187088rA.A0F) {
                                        }
                                    }
                                }
                            } else {
                                break;
                            }
                        } else {
                            int length2 = charSequence2.length();
                            z = false;
                            if (length2 == 0) {
                            }
                            z2 = interfaceC164647mX instanceof C5W2;
                            if (!z2) {
                            }
                            if (capabilities.A00(42)) {
                            }
                        }
                        break;
                    case 26:
                    case 27:
                        interfaceC22133AgJ = this.A0U;
                        zA08 = interfaceC22133AgJ.BWl(interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 28:
                        zA08 = A07(threadKey2, capabilities, interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 29:
                        zA08 = A05(threadKey2, capabilities, interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 30:
                        zA08 = A0C(interfaceC164647mX, threadKey2.A15());
                        if (!zA08) {
                        }
                        break;
                    case 31:
                        if (!C6EI.A0A(interfaceC164647mX) || C6EI.A01(interfaceC164647mX) != EnumC142706lu.IMAGINE_RESTYLE) {
                            break;
                        } else {
                            C273418w.A0D(this.A03);
                            zA08 = C18N.A1X(C1CO.A03(), 72342380434825955L);
                            if (!zA08) {
                            }
                        }
                        break;
                    case 32:
                        if (!C6EI.A0E(interfaceC164647mX) && !C118395hd.A03(interfaceC164647mX)) {
                            break;
                        } else {
                            C273418w.A0D(this.A03);
                            if (!C18N.A1X(C1CO.A08(), 36321052378154148L)) {
                                break;
                            } else {
                                interfaceC22133AgJ2 = this.A0X;
                                zA00 = interfaceC22133AgJ2.BWl(interfaceC164647mX);
                                if (zA00) {
                                }
                            }
                        }
                        break;
                    case 36:
                        C273418w c273418w = this.A03;
                        if (!((C34781ei) C273418w.A0D(c273418w)).A1T(AbstractC93744aC.A0n(threadKey2)) || !C6EI.A0A(interfaceC164647mX) || C6EI.A02(interfaceC164647mX) != EnumC198319Ym.SUBSCRIPTION || C6EI.A03(interfaceC164647mX) == null) {
                            break;
                        } else {
                            C273418w.A0D(c273418w);
                            zA08 = C34781ei.A0P();
                            if (!zA08) {
                            }
                        }
                        break;
                    case 45:
                        interfaceC22133AgJ = this.A0Z;
                        zA08 = interfaceC22133AgJ.BWl(interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        zA08 = A06(threadKey2, capabilities, interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                    case 49:
                        zA08 = A08(threadKey2, interfaceC164647mX);
                        if (!zA08) {
                        }
                        break;
                }
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS).A00;
        boolean zA16 = threadKey2.A16();
        if (zA16) {
            C138236df c138236df = (C138236df) C273418w.A0D(this.A0E);
            C24750yX.A0G(interfaceC164647mX2, 1);
            BotResponseMetadata botResponseMetadataA0e = AbstractC165617oR.A0e(interfaceC164647mX2);
            if (botResponseMetadataA0e != null) {
                str = botResponseMetadataA0e.A0E;
                enumC198319Ym = botResponseMetadataA0e.A01;
            } else {
                str = null;
                enumC198319Ym = null;
            }
            if (enumC198319Ym == EnumC198319Ym.SUBSCRIPTION) {
                C2J8.A0I(C6EI.A00(interfaceC164647mX2), threadKey2, (C2J8) C273418w.A0D(((C81Z) AbstractC272018e.A05(67743)).A00), null, str, 7, 30);
            }
            AbstractC187088rA abstractC187088rA3 = (AbstractC187088rA) interfaceC164647mX2;
            C138236df.A01(C83W.LONG_CLICK, EnumC125845w6.A0A, null, threadKey2, c138236df, abstractC187088rA3.A05.A06, abstractC187088rA3.A08, str, abstractC187088rA3.A02);
        } else {
            C139736gO c139736gO = (C139736gO) C273418w.A0D(this.A0F);
            FbUserSession fbUserSession5 = this.A02;
            C186248pg c186248pgA0R5 = AbstractC165627oS.A0R(interfaceC164647mX2, 2);
            boolean z14 = c186248pgA0R5 == null ? false : c186248pgA0R5.A00;
            BotResponseMetadata botResponseMetadataA0e2 = AbstractC165617oR.A0e(interfaceC164647mX2);
            C139736gO.A05(fbUserSession5, c139736gO, threadKey2, botResponseMetadataA0e2 != null ? botResponseMetadataA0e2.A0E : null, z14, false);
        }
        if (C6EI.A09(interfaceC164647mX2)) {
            C62112rg c62112rgA0A = C18O.A0A(C2J8.A00((C2J8) C273418w.A0D(this.A04)), "ls_message_click");
            if (c62112rgA0A.isSampled()) {
                C9BD c9bd = new C9BD();
                AbstractC187088rA abstractC187088rA4 = (AbstractC187088rA) interfaceC164647mX2;
                c9bd.A07("id", abstractC187088rA4.A08);
                String str5 = abstractC187088rA4.A05.A06;
                C24750yX.A0C(str5);
                c9bd.A06("sender_id", C18O.A0c(str5));
                c9bd.A04("sent_time", Double.valueOf(abstractC187088rA4.A02));
                C9BC c9bc = new C9BC();
                C2J9 c2j9 = C2J8.A02;
                boolean z15 = interfaceC164647mX2 instanceof C5WZ;
                if (z15) {
                    ImmutableList immutableList3 = ((C5WZ) interfaceC164647mX2).A01;
                    EnumC125845w6 enumC125845w6 = (immutableList3.size() == 1 && ((Photo) immutableList3.get(0)).A0K) ? EnumC125845w6.A04 : z15 ? EnumC125845w6.A03 : EnumC125845w6.A0A;
                    c9bc.A01(enumC125845w6, "type");
                    C9BE c9be = new C9BE();
                    c9be.A07("id", C18O.A0g(threadKey2));
                    c9be.A07("key", threadKey2.A0z());
                    c9be.A01(C2J9.A00(threadKey2), "type");
                    C9BB c9bb = new C9BB();
                    c9bb.A01(C83W.LONG_CLICK, "category");
                    HashMap mapA02 = c2j9.A02(threadKey2, interfaceC164647mX2);
                    String string = mapA02 != null ? new JSONObject(mapA02).toString() : null;
                    AbstractC165637oT.A18(c9bb, c9bc, c9be, c9bd, c62112rgA0A);
                    c62112rgA0A.A7f("extra", string);
                    c62112rgA0A.Beo();
                }
            }
        }
        int iA08 = (zA16 || C6EI.A0A(interfaceC164647mX2)) ? 5 : (threadKey2.A1F() || threadKey2.A1L() || threadKey2.A1A()) ? C18N.A08(this.A0h, 72622622756242538L) : 4;
        if (!this.A0j) {
            if (A0A(threadKey2, interfaceC21908AcS, true) || A09(threadKey2, interfaceC21908AcS, true)) {
                if (A09(threadKey2, interfaceC21908AcS, false)) {
                    C186938qr c186938qrA00 = C186938qr.A00();
                    FbUserSession fbUserSession6 = this.A02;
                    InterfaceC90084Ig interfaceC90084Ig = this.A0f;
                    ImmutableList immutableListA04 = A04(threadKey2, interfaceC21908AcS);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    Iterator<E> it4 = immutableListA04.iterator();
                    while (it4.hasNext()) {
                        C9ZB c9zb2 = (C9ZB) it4.next();
                        C24750yX.A0F(c9zb2);
                        C209489xe c209489xeA032 = A03(threadKey2, c9zb2, interfaceC21908AcS);
                        if (c209489xeA032 != null) {
                            builder2.add((Object) c209489xeA032);
                        }
                    }
                    ImmutableList immutableListA012 = C1C4.A01(builder2);
                    AI5 ai5 = new AI5();
                    ai5.A00 = fbUserSession6;
                    ai5.A03 = interfaceC90084Ig;
                    ai5.A04 = immutableListA012;
                    ai5.A01 = threadKey2;
                    ai5.A05 = true;
                    ai5.A02 = AbstractC165627oS.A10();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c186938qrA00.A02(ai5);
                    c186938qrA00.A06 = C9ZB.A0b;
                    c186938qrA00.A04 = 2132025729;
                    C50202Iy c50202Iy = C50202Iy.A01;
                    C24750yX.A0C(c50202Iy);
                    c186938qrA00.A03 = c50202Iy.A00(C2J0.A0B);
                    c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
                    c186938qrA00.A02 = C01882._name_removed__res_0x7f190008;
                    c186938qrA00.A09 = true;
                    c209489xeA02 = new C209489xe(c186938qrA00);
                } else if (A0A(threadKey2, interfaceC21908AcS, false)) {
                    c209489xeA02 = A02(threadKey2);
                }
                if (!C24750yX.areEqual(enumMap.get(c9y6), true)) {
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    int i = iA08 - 2;
                    builder3.addAll(immutableListA01.subList(0, i));
                    builder3.add((Object) c209489xeA02);
                    builder3.addAll(immutableListA01.subList(i, immutableListA01.size()));
                    immutableListA01 = C1C4.A01(builder3);
                }
            }
            if (immutableListA01.size() > iA08) {
                ImmutableList.Builder builder4 = ImmutableList.builder();
                int i2 = iA08 - 1;
                builder4.addAll(immutableListA01.subList(0, i2));
                ImmutableList immutableListSubList = immutableListA01.subList(i2, immutableListA01.size());
                C24750yX.A0C(immutableListSubList);
                C186938qr c186938qrA002 = C186938qr.A00();
                InterfaceC90084Ig interfaceC90084Ig2 = this.A0f;
                C4H5 c4h5 = this.A0T;
                C21342AHy c21342AHy = new C21342AHy();
                c21342AHy.A01 = interfaceC90084Ig2;
                c21342AHy.A00 = c4h5;
                c21342AHy.A02 = immutableListSubList;
                c21342AHy.A03 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA002.A02(c21342AHy);
                c186938qrA002.A06 = C9ZB.A0c;
                c186938qrA002.A03 = A01(this, c186938qrA002, 2132027021).A04(EnumC34131dQ.A5D);
                c186938qrA002.A00 = R.attr._name_removed__res_0x7f040bca;
                builder4.add((Object) new C209489xe(c186938qrA002));
                immutableListA01 = C1C4.A01(builder4);
            }
        }
        C9sJ c9sJ = new C9sJ();
        c9sJ.A01 = immutableListA01;
        c9sJ.A00 = iA08;
        C201379gy c201379gy = new C201379gy();
        c201379gy.A00 = iA08;
        ImmutableList immutableList4 = c9sJ.A01;
        C2N6.A07(immutableList4, "menuItems");
        c201379gy.A01 = immutableList4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c201379gy;
    }
}
