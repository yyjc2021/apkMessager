package com.facebook.video.player;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.browser.lite.BrowserLiteActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.systrace.Systrace;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.VideoControlPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import p000X.ATC;
import p000X.AbstractC10200Or;
import p000X.AbstractC10760Rg;
import p000X.AbstractC131876Iq;
import p000X.AbstractC1521779z;
import p000X.AbstractC16250gj;
import p000X.AbstractC165597oP;
import p000X.AbstractC18130li;
import p000X.AbstractC272018e;
import p000X.AbstractC34521e6;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36482HUz;
import p000X.AbstractC39108Igg;
import p000X.AbstractC39151IhR;
import p000X.AbstractC40458JFb;
import p000X.AbstractC51089Ojq;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass039;
import p000X.AnonymousClass899;
import p000X.C02M;
import p000X.C03R;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C103434sb;
import p000X.C105724xx;
import p000X.C1070450z;
import p000X.C115155bM;
import p000X.C115585c8;
import p000X.C118835ih;
import p000X.C131756Id;
import p000X.C131836Im;
import p000X.C138286dl;
import p000X.C154977Lm;
import p000X.C167227rv;
import p000X.C167327sI;
import p000X.C17700kr;
import p000X.C186188pa;
import p000X.C186198pb;
import p000X.C187628sF;
import p000X.C188798v6;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C190978yv;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CI;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C209639xz;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C39140IhC;
import p000X.C39157IhZ;
import p000X.C41681s6;
import p000X.C4C8;
import p000X.C4MP;
import p000X.C51056OjJ;
import p000X.C51057OjK;
import p000X.C51070OjX;
import p000X.C51119OkP;
import p000X.C52Q;
import p000X.C57832iR;
import p000X.C63012tB;
import p000X.C6G1;
import p000X.C6G2;
import p000X.C6I3;
import p000X.C6I4;
import p000X.C6I5;
import p000X.C6I9;
import p000X.C6IA;
import p000X.C6IB;
import p000X.C6IC;
import p000X.C6IF;
import p000X.C6IN;
import p000X.C6IV;
import p000X.C6IW;
import p000X.C6IX;
import p000X.C6IY;
import p000X.C6IZ;
import p000X.C6J1;
import p000X.C6J2;
import p000X.C6J8;
import p000X.C6J9;
import p000X.C6JU;
import p000X.C6JV;
import p000X.ECE;
import p000X.EnumC105054wK;
import p000X.EnumC36521HWy;
import p000X.EnumC39803IvA;
import p000X.EnumC51010OiU;
import p000X.FKZ;
import p000X.HTD;
import p000X.HV0;
import p000X.HVB;
import p000X.HWV;
import p000X.HWW;
import p000X.HWX;
import p000X.HWY;
import p000X.HWb;
import p000X.HWc;
import p000X.InterfaceC164627mV;
import p000X.InterfaceC165437nx;
import p000X.InterfaceC22232AiA;
import p000X.InterfaceC44137Krh;
import p000X.InterfaceC56173RxD;
import p000X.InterfaceC90234Iy;
import p000X.KX5;
import p000X.L6Q;
import p000X.L6R;
import p000X.RunnableC21647AUt;
import p000X.RunnableC51093Oju;
import redex.C$StoreFenceHelper;

@Deprecated(message = "")
/* loaded from: classes4.dex */
public class RichVideoPlayer extends HV0 implements L6R, InterfaceC165437nx, CallerContextable {
    public static final List A0o = AbstractC16250gj.A1E("REGULAR_360_VIDEO", "LIVE_360_VIDEO", "PREVIOUSLY_LIVE_360_VIDEO");
    public static final Set A0p;
    public float A00;
    public int A01;
    public C6I4 A02;
    public C6I3 A03;
    public EnumC105054wK A04;
    public C51056OjJ A05;
    public HWV A06;
    public InterfaceC22232AiA A07;
    public C6J9 A08;
    public C6J9 A09;
    public InterfaceC44137Krh A0A;
    public C6IC A0B;
    public C6IB A0C;
    public Integer A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public AudioManager A0I;
    public ImageView A0J;
    public boolean A0K;
    public final Context A0L;
    public final Rect A0M;
    public final C186188pa A0N;
    public final C0M4 A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C273418w A0f;
    public final C186198pb A0g;
    public final C6I5 A0h;
    public final AtomicBoolean A0i;
    public final FbUserSession A0j;
    public final C6I9 A0k;
    public volatile PlayerOrigin A0l;
    public volatile Boolean A0m;
    public volatile C03R A0n;

    static {
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        C24750yX.A0C(setNewSetFromMap);
        A0p = setNewSetFromMap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RichVideoPlayer(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    private final CallerContext A00() {
        C6J9 c6j9 = this.A08;
        return c6j9 != null ? c6j9.A02 : AbstractC93744aC.A0C(this);
    }

    private final void A01() {
        if (this.A0B == null) {
            C1CI c1ci = (C1CI) this.A0P.A00.get();
            C4C8 c4c8 = (C4C8) this.A0Q.A00.get();
            this.A0a.A00.get();
            C6IC c6ic = new C6IC(c4c8, c1ci);
            synchronized (c6ic) {
            }
            if (c6ic != this.A0B) {
                C6IB c6ib = this.A0C;
                if (c6ib != null) {
                    if (c6ib.A01 != null) {
                        for (AbstractC1521779z abstractC1521779z : c6ib.A0O) {
                            C6IC c6ic2 = c6ib.A01;
                            if (c6ic2 != null) {
                                c6ic2.A0B(abstractC1521779z);
                            }
                        }
                    }
                    c6ib.A01 = c6ic;
                    for (AbstractC1521779z abstractC1521779z2 : c6ib.A0O) {
                        C6IC c6ic3 = c6ib.A01;
                        if (c6ic3 != null) {
                            c6ic3.Cm7(abstractC1521779z2);
                        }
                    }
                }
                c6ic.Cm7(((C6IW) this.A0T.A00.get()).A00);
                this.A0B = c6ic;
                HWV hwv = this.A06;
                if (hwv != null) {
                    hwv.A03 = c6ic;
                    Iterator it = hwv.A07.iterator();
                    while (it.hasNext()) {
                        AbstractC93734aB.A0s(it).A0e(c6ic);
                    }
                }
            }
        }
    }

    public static final void A02() {
        if (!C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            throw AnonymousClass001.A0P("Not called from the right thread");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:404:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x020d A[Catch: all -> 0x0622, TryCatch #1 {all -> 0x0622, blocks: (B:431:0x01b1, B:433:0x01b5, B:434:0x01b8, B:436:0x01be, B:439:0x01cc, B:441:0x01d5, B:443:0x01d9, B:445:0x01dd, B:447:0x01e6, B:449:0x01ea, B:451:0x01ee, B:453:0x01f2, B:455:0x01fd, B:457:0x0201, B:459:0x0207, B:525:0x02d4, B:527:0x02fa, B:529:0x0303, B:538:0x0350, B:700:0x061b, B:701:0x0621, B:539:0x0356, B:541:0x035a, B:542:0x0360, B:688:0x05fb, B:698:0x0616, B:461:0x020d, B:463:0x0211, B:465:0x0215, B:469:0x021c, B:471:0x022c, B:473:0x0236, B:475:0x023c, B:477:0x0244, B:479:0x024a, B:481:0x0250, B:483:0x025a, B:485:0x0260, B:487:0x0266, B:489:0x026c, B:491:0x0272, B:493:0x0278, B:495:0x027e, B:497:0x0282, B:499:0x0288, B:501:0x0290, B:503:0x0298, B:505:0x029e, B:507:0x02a4, B:509:0x02aa, B:511:0x02b0, B:513:0x02b6, B:515:0x02bc, B:517:0x02c2, B:520:0x02c9, B:521:0x02cc, B:543:0x0368, B:545:0x0379, B:694:0x060e, B:695:0x0611, B:568:0x03e1, B:569:0x03e7, B:570:0x03eb, B:572:0x03f1, B:573:0x03f9, B:577:0x0403, B:579:0x0422, B:583:0x0465, B:584:0x046b, B:612:0x04e0, B:613:0x04e6, B:614:0x04ea, B:616:0x04f0, B:617:0x04fa, B:619:0x0500, B:621:0x0508, B:622:0x051b, B:624:0x0521, B:626:0x0526, B:627:0x0528, B:629:0x052c, B:631:0x0530, B:632:0x0535, B:634:0x0539, B:636:0x053d, B:638:0x0541, B:640:0x054c, B:642:0x0550, B:645:0x055a, B:673:0x05d0, B:676:0x05dc, B:678:0x05e0, B:680:0x05e4, B:681:0x05e6, B:686:0x05f0, B:687:0x05f2, B:684:0x05eb, B:530:0x030b, B:532:0x0317, B:534:0x0347, B:536:0x034c, B:537:0x034f), top: B:706:0x01b1, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:584:0x046b A[Catch: all -> 0x0612, TryCatch #0 {all -> 0x0612, blocks: (B:543:0x0368, B:545:0x0379, B:694:0x060e, B:695:0x0611, B:568:0x03e1, B:569:0x03e7, B:570:0x03eb, B:572:0x03f1, B:573:0x03f9, B:577:0x0403, B:579:0x0422, B:583:0x0465, B:584:0x046b, B:612:0x04e0, B:613:0x04e6, B:614:0x04ea, B:616:0x04f0, B:617:0x04fa, B:619:0x0500, B:621:0x0508, B:622:0x051b, B:624:0x0521, B:626:0x0526, B:627:0x0528, B:629:0x052c, B:631:0x0530, B:632:0x0535, B:634:0x0539, B:636:0x053d, B:638:0x0541, B:640:0x054c, B:642:0x0550, B:645:0x055a, B:673:0x05d0, B:676:0x05dc, B:678:0x05e0, B:680:0x05e4, B:681:0x05e6, B:686:0x05f0, B:687:0x05f2, B:684:0x05eb), top: B:705:0x0368, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:586:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0494 A[Catch: all -> 0x0608, TryCatch #4 {all -> 0x0608, blocks: (B:550:0x038d, B:551:0x0393, B:552:0x0399, B:554:0x039f, B:556:0x03ab, B:566:0x03db, B:609:0x04d7, B:610:0x04dd, B:590:0x0482, B:591:0x0488, B:592:0x048e, B:594:0x0494, B:596:0x04a0, B:606:0x04d0, B:558:0x03b5, B:561:0x03c0, B:562:0x03ca, B:598:0x04aa, B:601:0x04b5, B:602:0x04bf), top: B:711:0x038d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:612:0x04e0 A[Catch: all -> 0x0612, TRY_ENTER, TryCatch #0 {all -> 0x0612, blocks: (B:543:0x0368, B:545:0x0379, B:694:0x060e, B:695:0x0611, B:568:0x03e1, B:569:0x03e7, B:570:0x03eb, B:572:0x03f1, B:573:0x03f9, B:577:0x0403, B:579:0x0422, B:583:0x0465, B:584:0x046b, B:612:0x04e0, B:613:0x04e6, B:614:0x04ea, B:616:0x04f0, B:617:0x04fa, B:619:0x0500, B:621:0x0508, B:622:0x051b, B:624:0x0521, B:626:0x0526, B:627:0x0528, B:629:0x052c, B:631:0x0530, B:632:0x0535, B:634:0x0539, B:636:0x053d, B:638:0x0541, B:640:0x054c, B:642:0x0550, B:645:0x055a, B:673:0x05d0, B:676:0x05dc, B:678:0x05e0, B:680:0x05e4, B:681:0x05e6, B:686:0x05f0, B:687:0x05f2, B:684:0x05eb), top: B:705:0x0368, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:616:0x04f0 A[Catch: all -> 0x0612, LOOP:6: B:614:0x04ea->B:616:0x04f0, LOOP_END, TryCatch #0 {all -> 0x0612, blocks: (B:543:0x0368, B:545:0x0379, B:694:0x060e, B:695:0x0611, B:568:0x03e1, B:569:0x03e7, B:570:0x03eb, B:572:0x03f1, B:573:0x03f9, B:577:0x0403, B:579:0x0422, B:583:0x0465, B:584:0x046b, B:612:0x04e0, B:613:0x04e6, B:614:0x04ea, B:616:0x04f0, B:617:0x04fa, B:619:0x0500, B:621:0x0508, B:622:0x051b, B:624:0x0521, B:626:0x0526, B:627:0x0528, B:629:0x052c, B:631:0x0530, B:632:0x0535, B:634:0x0539, B:636:0x053d, B:638:0x0541, B:640:0x054c, B:642:0x0550, B:645:0x055a, B:673:0x05d0, B:676:0x05dc, B:678:0x05e0, B:680:0x05e4, B:681:0x05e6, B:686:0x05f0, B:687:0x05f2, B:684:0x05eb), top: B:705:0x0368, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0521 A[Catch: all -> 0x0612, TryCatch #0 {all -> 0x0612, blocks: (B:543:0x0368, B:545:0x0379, B:694:0x060e, B:695:0x0611, B:568:0x03e1, B:569:0x03e7, B:570:0x03eb, B:572:0x03f1, B:573:0x03f9, B:577:0x0403, B:579:0x0422, B:583:0x0465, B:584:0x046b, B:612:0x04e0, B:613:0x04e6, B:614:0x04ea, B:616:0x04f0, B:617:0x04fa, B:619:0x0500, B:621:0x0508, B:622:0x051b, B:624:0x0521, B:626:0x0526, B:627:0x0528, B:629:0x052c, B:631:0x0530, B:632:0x0535, B:634:0x0539, B:636:0x053d, B:638:0x0541, B:640:0x054c, B:642:0x0550, B:645:0x055a, B:673:0x05d0, B:676:0x05dc, B:678:0x05e0, B:680:0x05e4, B:681:0x05e6, B:686:0x05f0, B:687:0x05f2, B:684:0x05eb), top: B:705:0x0368, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:666:0x05ae A[Catch: all -> 0x05d7, TryCatch #3 {all -> 0x05d7, blocks: (B:646:0x0562, B:648:0x0566, B:650:0x0571, B:652:0x0575, B:654:0x0579, B:656:0x0583, B:658:0x0587, B:660:0x058b, B:662:0x0591, B:666:0x05ae, B:668:0x05ba, B:670:0x05c4, B:672:0x05ca, B:663:0x0596, B:665:0x059f), top: B:709:0x0562 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(RichVideoPlayer richVideoPlayer, C6J9 c6j9, boolean z, boolean z2) {
        boolean z3;
        VideoPlayerParams videoPlayerParams;
        boolean zA0F;
        Iterator it;
        C6J9 c6j92;
        C6IX c6ix;
        int i;
        VideoPlayerParams videoPlayerParams2;
        C51056OjJ c51056OjJ;
        C6IC c6ic;
        C209639xz c209639xz;
        C6J9 c6j93;
        C51056OjJ c51056OjJ2;
        boolean zA1V;
        C6J9 c6j9A01 = c6j9;
        if (A08(richVideoPlayer, c6j9A01)) {
            Iterator it2 = richVideoPlayer.A0G().A07.iterator();
            while (it2.hasNext()) {
                richVideoPlayer.A0h.A0E.add(AbstractC93734aB.A0s(it2).A0F());
            }
            AbstractC93754aD.A14(richVideoPlayer.A0L);
            List list = C17700kr.A00;
            C24750yX.A0G(list, 1);
            richVideoPlayer.A0G().A02(list);
            if (c6j9A01.A03().length() == 0) {
                C6J8 c6j8 = new C6J8(c6j9A01.A01);
                c6j8.A03(c6j9A01);
                C6J1 c6j1 = new C6J1();
                VideoPlayerParams videoPlayerParams3 = c6j9A01.A03;
                C24750yX.A0B(videoPlayerParams3);
                c6j1.A00(videoPlayerParams3);
                c6j1.A03(C18O.A0e());
                c6j8.A02 = new VideoPlayerParams(c6j1);
                c6j9A01 = c6j8.A01();
            }
            richVideoPlayer.A0k.A00 = c6j9A01;
            C6IB c6ib = richVideoPlayer.A0C;
            if (c6ib != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(c6ib.A0L);
                Iterator it3 = arrayListA0t.iterator();
                while (it3.hasNext()) {
                    AbstractC1521779z abstractC1521779z = (AbstractC1521779z) it3.next();
                    C6IC c6ic2 = c6ib.A01;
                    if (c6ic2 != null) {
                        c6ic2.A0B(abstractC1521779z);
                    }
                    c6ib.A0O.remove(abstractC1521779z);
                }
                c6ib.A0O.removeAll(arrayListA0t);
            }
            C6IC c6ic3 = richVideoPlayer.A0B;
            if (c6ic3 != null) {
                C6I5 c6i5 = richVideoPlayer.A0h;
                C6I3 c6i3 = richVideoPlayer.A03;
                Context context = richVideoPlayer.getContext();
                PlayerOrigin playerOrigin = richVideoPlayer.A0l;
                C18O.A1N(c6i3, 2, playerOrigin);
                LithoView lithoView = c6i5.A00;
                if (lithoView == null) {
                    C24750yX.A0F(context);
                    C41681s6 c41681s6 = new C41681s6(context);
                    LithoView lithoViewA03 = LithoView.A03(C6I5.A01(c41681s6, c6i3, playerOrigin, c6j9A01, c6ic3, c6i5, c6i5.A0E), c41681s6);
                    c6i5.A00 = lithoViewA03;
                    richVideoPlayer.addView(lithoViewA03);
                    if (!c6i5.A0G.get()) {
                        C51119OkP c51119OkP = (C51119OkP) C273418w.A0D(c6i5.A0B);
                        if (c51119OkP.A02) {
                            zA1V = c51119OkP.A01;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, c51119OkP.A0A, 36312423777572006L);
                            c51119OkP.A01 = zA1V;
                            c51119OkP.A02 = true;
                        }
                        if (!zA1V) {
                            C39140IhC c39140IhC = c6i5.A05;
                            if (c39140IhC == null) {
                                c39140IhC = new C39140IhC(45, c6i5);
                                c6i5.A05 = c39140IhC;
                            }
                            c6ic3.Cm7(c39140IhC);
                        }
                    }
                } else {
                    C41681s6 c41681s62 = lithoView.A0A;
                    C24750yX.A0C(c41681s62);
                    lithoView.A10(C6I5.A01(c41681s62, c6i3, playerOrigin, c6j9A01, c6ic3, c6i5, c6i5.A0E));
                }
                c6i5.A02 = playerOrigin;
                c6i5.A04 = c6ic3;
                c6i5.A06 = c6j9A01.A03();
                c6i5.A03 = c6j9A01;
            }
            richVideoPlayer.A05(c6j9A01);
            return;
        }
        C6IB c6ib2 = richVideoPlayer.A0C;
        if (c6ib2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c6ib2.A0L);
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                AbstractC1521779z abstractC1521779z2 = (AbstractC1521779z) it4.next();
                C6IC c6ic4 = c6ib2.A01;
                if (c6ic4 != null) {
                    c6ic4.A0B(abstractC1521779z2);
                }
                c6ib2.A0O.remove(abstractC1521779z2);
            }
            c6ib2.A0O.removeAll(arrayList);
        }
        C0M4 c0m4 = richVideoPlayer.A0X.A00;
        if (!((C57832iR) c0m4.get()).A01 && ((C57832iR) c0m4.get()).A00()) {
            C273418w.A07(richVideoPlayer.A0P).A07(new RunnableC21647AUt(richVideoPlayer, c6j9A01, z, z2), 500L);
            return;
        }
        ((C4C8) richVideoPlayer.A0Q.A00.get()).Chn(new HWY(richVideoPlayer));
        C02M.A05("RichVideoPlayer.internalLoad", 531871044);
        if (!z2) {
            try {
                if (richVideoPlayer.A09 != null) {
                    richVideoPlayer.A09 = null;
                }
            } catch (Throwable th) {
                C02M.A00(1928360567);
                throw th;
            }
        }
        String strBNI = richVideoPlayer.BNI();
        if (strBNI != null) {
            z3 = strBNI.equals(c6j9A01.A03());
        }
        boolean z4 = false;
        C24750yX.A0G(c6j9A01, 0);
        C6J9 c6j94 = richVideoPlayer.A08;
        if (c6j94 != null) {
            videoPlayerParams = c6j9A01.A03;
            if (videoPlayerParams == null || !videoPlayerParams.A1M) {
                VideoDataSource videoDataSource = videoPlayerParams.A0a;
                if (videoDataSource != null) {
                    VideoPlayerParams videoPlayerParams4 = c6j94.A03;
                    boolean z5 = false;
                    if ((videoPlayerParams4 != null ? videoPlayerParams4.A0a : null) != null) {
                        VideoDataSource videoDataSource2 = videoPlayerParams4.A0a;
                        boolean z6 = videoPlayerParams4.A1a;
                        if (VideoDataSource.A00(videoDataSource2, videoDataSource, null, false, !z6, false) && C24750yX.areEqual(videoPlayerParams.A0u, videoPlayerParams4.A0u) && videoPlayerParams.A0O == videoPlayerParams4.A0O && videoPlayerParams.A04 == videoPlayerParams4.A04 && videoPlayerParams.A26 == videoPlayerParams4.A26 && videoPlayerParams.A29 == videoPlayerParams4.A29 && C24750yX.areEqual(videoPlayerParams.A0Z, videoPlayerParams4.A0Z) && videoPlayerParams.A0A == videoPlayerParams4.A0A && videoPlayerParams.A09 == videoPlayerParams4.A09 && videoPlayerParams.A08 == videoPlayerParams4.A08 && videoPlayerParams.A0D == videoPlayerParams4.A0D && videoPlayerParams.A25 == videoPlayerParams4.A25 && videoPlayerParams.A1M == videoPlayerParams4.A1M && videoPlayerParams.A1a == z6 && videoPlayerParams.A1b == videoPlayerParams4.A1b && videoPlayerParams.A0S == videoPlayerParams4.A0S && videoPlayerParams.A0T == videoPlayerParams4.A0T && videoPlayerParams.A1c == videoPlayerParams4.A1c && videoPlayerParams.A1N == videoPlayerParams4.A1N && videoPlayerParams.A1q == videoPlayerParams4.A1q && videoPlayerParams.A0Y == videoPlayerParams4.A0Y && videoPlayerParams.A0b == videoPlayerParams4.A0b && videoPlayerParams.A0K == videoPlayerParams4.A0K && videoPlayerParams.A0I == videoPlayerParams4.A0I && videoPlayerParams.A0J == videoPlayerParams4.A0J) {
                            z5 = true;
                        }
                    }
                    z4 = !z5;
                }
            } else {
                C6J2 c6j2 = videoPlayerParams.A0Y;
                C24750yX.A0G(c6j2, 0);
                if ((c6j2 == C6J2.SEAL_STARTED || c6j2 == C6J2.LIVE_STOPPED || c6j2 == C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) && (c6j93 = richVideoPlayer.A08) != null) {
                    VideoPlayerParams videoPlayerParams5 = c6j93.A03;
                    C24750yX.A0B(videoPlayerParams5);
                    if (!videoPlayerParams.A01(videoPlayerParams5) || ((c51056OjJ2 = richVideoPlayer.A05) != null && (c51056OjJ2.A0G == C6IX.A04 || c51056OjJ2.Ba0()))) {
                    }
                }
            }
        } else {
            videoPlayerParams = c6j9A01.A03;
            z4 = videoPlayerParams.A0a != null;
        }
        richVideoPlayer.A05(c6j9A01);
        richVideoPlayer.A0e.A00.get();
        C0M4 c0m42 = richVideoPlayer.A0O;
        if (!((MobileConfigUnsafeContext) ((C115155bM) c0m42.get()).A00).Ac5(36323938583335840L, false)) {
            FbUserSession fbUserSession = c6j9A01.A01;
            C24750yX.A0B(fbUserSession);
            if (richVideoPlayer.A05 == null) {
                C02M.A05("RichVideoPlayer.PlaybackControllerProvider.get", 1224701172);
                try {
                    C186188pa c186188pa = richVideoPlayer.A0N;
                    Context context2 = richVideoPlayer.A0L;
                    AbstractC272018e.A0F(c186188pa);
                    try {
                        C51056OjJ c51056OjJ3 = new C51056OjJ(fbUserSession, context2);
                        AbstractC272018e.A0D();
                        richVideoPlayer.A05 = c51056OjJ3;
                        PlayerOrigin playerOrigin2 = richVideoPlayer.A0l;
                        C24750yX.A0G(playerOrigin2, 0);
                        c51056OjJ3.A09.D38(playerOrigin2);
                        EnumC105054wK enumC105054wK = richVideoPlayer.A04;
                        C24750yX.A0G(enumC105054wK, 0);
                        c51056OjJ3.A08 = enumC105054wK;
                        C6I3 c6i32 = richVideoPlayer.A03;
                        C24750yX.A0G(c6i32, 0);
                        c51056OjJ3.A06 = c6i32;
                        c51056OjJ3.A09.D3A(c6i32);
                        C6I4 c6i4 = richVideoPlayer.A02;
                        C24750yX.A0G(c6i4, 0);
                        c51056OjJ3.A09.CxH(c6i4);
                        if (richVideoPlayer.A08 == null) {
                            richVideoPlayer.A00();
                        }
                        C02M.A00(-1070366942);
                    } catch (Throwable th2) {
                        AbstractC272018e.A0D();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    C02M.A00(1827711037);
                    throw th3;
                }
            }
            if (richVideoPlayer.A05 == null) {
                throw AnonymousClass001.A0O();
            }
        }
        C02M.A05("RichVideoPlayer.initPlayerInVideoPluginManager", -1028751362);
        try {
            FbUserSession fbUserSession2 = c6j9A01.A01;
            C24750yX.A0B(fbUserSession2);
            HWV hwvA0G = richVideoPlayer.A0G();
            if (richVideoPlayer.A0i.get()) {
                C6J9 c6j95 = richVideoPlayer.A08;
                A02();
                zA0F = Systrace.A0F(32L);
                if (zA0F) {
                    try {
                        C02M.A05(z ? "RichVideoPlayer.RichVideoPlayerPlugins.reload" : "RichVideoPlayer.RichVideoPlayerPlugins.load", 213761145);
                    } catch (Throwable th4) {
                        th = th4;
                        if (!zA0F) {
                            throw th;
                        }
                        i = 869956314;
                    }
                }
                List<AbstractC36482HUz> list2 = hwvA0G.A07;
                for (AbstractC36482HUz abstractC36482HUz : list2) {
                    if (Systrace.A0F(32L)) {
                        if (zA0F) {
                            try {
                                C02M.A05(AbstractC10760Rg.A0b(AbstractC34521e6.A01(abstractC36482HUz), z ? "reload" : "load", '.'), -152405392);
                            } catch (Throwable th5) {
                                if (zA0F) {
                                    C02M.A00(1657115951);
                                }
                                throw th5;
                            }
                        }
                        HWV.A00(hwvA0G.A00, hwvA0G.A05, c6j95, abstractC36482HUz, z);
                        if (zA0F) {
                            C02M.A00(1562933986);
                        }
                    } else {
                        HWV.A00(hwvA0G.A00, hwvA0G.A05, c6j95, abstractC36482HUz, z);
                    }
                }
                if (zA0F) {
                    C02M.A00(-825744322);
                }
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    AbstractC93734aB.A0s(it5).A0I();
                }
            }
            C51056OjJ c51056OjJ4 = richVideoPlayer.A05;
            hwvA0G.A00 = c51056OjJ4;
            if (!z4 || z || c51056OjJ4 == null) {
                C6J9 c6j96 = richVideoPlayer.A08;
                C131756Id c131756Id = (C131756Id) hwvA0G;
                A02();
                zA0F = Systrace.A0F(32L);
                if (zA0F) {
                    C02M.A05(z ? "RichVideoPlayer.RichVideoPlayerPlugins.reload" : "RichVideoPlayer.RichVideoPlayerPlugins.load", 213761145);
                }
                List<AbstractC36482HUz> list3 = c131756Id.A07;
                for (AbstractC36482HUz abstractC36482HUz2 : list3) {
                    if (Systrace.A0F(32L)) {
                        if (zA0F) {
                            C02M.A05(AbstractC10760Rg.A0b(AbstractC34521e6.A01(abstractC36482HUz2), z ? "reload" : "load", '.'), -152405392);
                        }
                        HWV.A00(c131756Id.A00, c131756Id.A05, c6j96, abstractC36482HUz2, z);
                        if (zA0F) {
                            C02M.A00(1562933986);
                        }
                    } else {
                        HWV.A00(c131756Id.A00, c131756Id.A05, c6j96, abstractC36482HUz2, z);
                    }
                }
                if (zA0F) {
                    C02M.A00(-825744322);
                }
                it = list3.iterator();
                while (it.hasNext()) {
                    ((AbstractC36482HUz) it.next()).A0I();
                }
                c6j92 = richVideoPlayer.A08;
                if (c6j92 != null && !c6j92.A05.isEmpty()) {
                    C6J8 c6j82 = new C6J8(c6j92.A01);
                    c6j82.A03(c6j92);
                    c6j82.A04 = true;
                    richVideoPlayer.A08 = c6j82.A01();
                }
                if (!richVideoPlayer.ADY()) {
                    HWV hwv = richVideoPlayer.A06;
                    if ((hwv != null ? hwv.A03 : null) != richVideoPlayer.A0B && richVideoPlayer.A0G) {
                        C18960nH.A0F("RichVideoPlayer", "Playback event bus does match plugin event bus");
                    }
                    C6IC c6ic5 = richVideoPlayer.A0B;
                    if (c6ic5 != null && (c51056OjJ = richVideoPlayer.A05) != null && (c6ic = c51056OjJ.A0H) != c6ic5) {
                        AbstractC131876Iq.A00(c6ic5, c6ic, c51056OjJ.A0M);
                        c51056OjJ.A0H = c6ic5;
                        if (c51056OjJ.A0q && (c209639xz = c51056OjJ.A0m) != null) {
                            c209639xz.A09.set(c6ic5);
                        }
                    }
                    if (z4) {
                        C02M.A05("RichVideoPlayer.PlaybackController.bindVideoSources", -1174075667);
                        try {
                            C6J9 c6j97 = richVideoPlayer.A08;
                            if (c6j97 != null) {
                                VideoPlayerParams videoPlayerParams6 = c6j97.A03;
                                C24750yX.A0B(videoPlayerParams6);
                                if (videoPlayerParams.A01(videoPlayerParams6) && (videoPlayerParams2 = c6j97.A03) != null && videoPlayerParams2.A1M) {
                                    C6J2 c6j22 = videoPlayerParams2.A0Y;
                                    C24750yX.A0G(c6j22, 0);
                                    if ((c6j22 == C6J2.SEAL_STARTED || c6j22 == C6J2.LIVE_STOPPED || c6j22 == C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) && richVideoPlayer.isPlaying()) {
                                        richVideoPlayer.Cgd(EnumC105054wK.A2q);
                                    }
                                } else if (C24750yX.areEqual(c6j97.A03.A0u, videoPlayerParams.A0u) && ((C115155bM) c0m42.get()).A01 && richVideoPlayer.isPlaying()) {
                                    richVideoPlayer.Cgd(EnumC105054wK.A2E);
                                }
                            }
                            boolean zA03 = HVB.A03(fbUserSession2, c6j9A01, false);
                            C51056OjJ c51056OjJ5 = richVideoPlayer.A05;
                            if (c51056OjJ5 != null) {
                                C24750yX.A0B(videoPlayerParams);
                                C51056OjJ.A03(fbUserSession2, videoPlayerParams, c51056OjJ5, zA03, z3, true);
                            }
                            C02M.A00(652307343);
                        } catch (Throwable th6) {
                            th = th6;
                            i = -1837874789;
                        }
                    } else {
                        C51056OjJ c51056OjJ6 = richVideoPlayer.A05;
                        if (c51056OjJ6 != null) {
                            c6ix = c51056OjJ6.A0G;
                            if (c6ix == null) {
                                c6ix = C6IX.A09;
                            }
                        } else {
                            c6ix = C6IX.A0B;
                        }
                        C6IC c6ic6 = richVideoPlayer.A0B;
                        if (c6ic6 != null) {
                            c6ic6.A0A(new C6IN(null, c6ix, videoPlayerParams != null ? videoPlayerParams.A0u : null));
                        }
                    }
                }
                C02M.A00(468870753);
                C02M.A00(-1884244455);
                return;
            }
            PlayerOrigin playerOrigin3 = richVideoPlayer.A0l;
            EnumC105054wK enumC105054wK2 = richVideoPlayer.A04;
            C6I3 c6i33 = richVideoPlayer.A03;
            C6I4 c6i42 = richVideoPlayer.A02;
            richVideoPlayer.A00();
            C24750yX.A0G(playerOrigin3, 1);
            C24750yX.A0G(enumC105054wK2, 2);
            C24750yX.A0G(c6i33, 3);
            C24750yX.A0G(c6i42, 4);
            if (c51056OjJ4.A09 == null) {
                C02M.A05("VideoPlayerManager.createVideoPlayer", 776124775);
                try {
                    InterfaceC56173RxD interfaceC56173RxD = c51056OjJ4.A09;
                    C51057OjK c51057OjK = c51056OjJ4.A0F;
                    interfaceC56173RxD.Cpj(c51057OjK);
                    C51070OjX c51070OjXA00 = c51056OjJ4.A0B.A00(c51056OjJ4.A03, C1BN.A02(), c51057OjK, c51056OjJ4.A0A, c51056OjJ4.A0J);
                    c51056OjJ4.A09 = c51070OjXA00;
                    c51070OjXA00.D38(playerOrigin3);
                    c51056OjJ4.A08 = enumC105054wK2;
                    c51056OjJ4.A06 = c6i33;
                    c51056OjJ4.A09.D3A(c6i33);
                    c51056OjJ4.A09.CxH(c6i42);
                    C02M.A00(-212587966);
                    C6J9 c6j962 = richVideoPlayer.A08;
                    C131756Id c131756Id2 = (C131756Id) hwvA0G;
                    A02();
                    zA0F = Systrace.A0F(32L);
                    if (zA0F) {
                    }
                    List<AbstractC36482HUz> list32 = c131756Id2.A07;
                    while (r12.hasNext()) {
                    }
                    if (zA0F) {
                    }
                    it = list32.iterator();
                    while (it.hasNext()) {
                    }
                    c6j92 = richVideoPlayer.A08;
                    if (c6j92 != null) {
                        C6J8 c6j822 = new C6J8(c6j92.A01);
                        c6j822.A03(c6j92);
                        c6j822.A04 = true;
                        richVideoPlayer.A08 = c6j822.A01();
                    }
                    if (!richVideoPlayer.ADY()) {
                    }
                    C02M.A00(468870753);
                    C02M.A00(-1884244455);
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    i = -1987745246;
                }
            }
            C02M.A00(i);
            throw th;
        } catch (Throwable th8) {
            C02M.A00(-265814157);
        }
    }

    private final void A04(C6J9 c6j9) {
        C0M4 c0m4 = this.A0f.A00;
        ((QuickPerformanceLogger) ((C6IA) c0m4.get()).A01.A00.get()).markerAnnotate(1900570, hashCode(), "playerOrigin", this.A0l.toString());
        if (c6j9 != null) {
            ((QuickPerformanceLogger) ((C6IA) c0m4.get()).A01.A00.get()).markerAnnotate(1900570, hashCode(), "videoFormat", c6j9.A04() ? "live" : "vod");
        }
    }

    private final void A05(C6J9 c6j9) {
        C6J9 c6j92 = this.A08;
        if (c6j92 != null && C24750yX.areEqual(c6j92.A03(), c6j9.A03())) {
            C6J8 c6j8 = new C6J8(c6j92.A01);
            c6j8.A03(c6j92);
            c6j8.A03(c6j9);
            c6j9 = c6j8.A01();
        }
        this.A08 = c6j9;
    }

    public static final boolean A06(C115585c8 c115585c8, PlayerOrigin playerOrigin, C6J9 c6j9) {
        boolean zA1V;
        VideoPlayerParams videoPlayerParams;
        boolean zAcD;
        C24750yX.A0G(playerOrigin, 1);
        C24750yX.A0G(c115585c8, 2);
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null) {
            zA1V = false;
        } else {
            EnumC36521HWy enumC36521HWyA00 = HWX.A00(c6j9);
            if (!videoPlayerParams.A1i) {
                if (c115585c8.A3o) {
                    zAcD = c115585c8.A3n;
                } else {
                    zAcD = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36311624942226918L);
                    c115585c8.A3n = zAcD;
                    c115585c8.A3o = true;
                }
                zA1V = zAcD & (!A0o.contains(enumC36521HWyA00.name()));
                List listSingletonList = Collections.singletonList("background_play");
                C24750yX.A0C(listSingletonList);
                Iterator it = listSingletonList.iterator();
                while (it.hasNext()) {
                    zA1V &= !AbstractC18130li.A0V(playerOrigin.toString(), (String) it.next(), false);
                }
            } else if (c115585c8.A3m) {
                zA1V = c115585c8.A3l;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36311624942292455L);
                c115585c8.A3l = zA1V;
                c115585c8.A3m = true;
            }
        }
        List listSingletonList2 = Collections.singletonList("simple_picker");
        C24750yX.A0C(listSingletonList2);
        if (!zA1V && playerOrigin != PlayerOrigin.A0m) {
            Iterator it2 = listSingletonList2.iterator();
            while (it2.hasNext()) {
                if (AbstractC18130li.A0V(playerOrigin.toString(), (String) it2.next(), false)) {
                    zA1V = true;
                }
            }
        }
        return zA1V;
    }

    public static final boolean A07(RichVideoPlayer richVideoPlayer) {
        C6J9 c6j9;
        synchronized (richVideoPlayer) {
            c6j9 = richVideoPlayer.A08;
        }
        return A06((C115585c8) richVideoPlayer.A0W.A00.get(), richVideoPlayer.A0l, c6j9);
    }

    public static final boolean A08(RichVideoPlayer richVideoPlayer, C6J9 c6j9) {
        return A06((C115585c8) richVideoPlayer.A0W.A00.get(), richVideoPlayer.A0l, c6j9);
    }

    public final int A0E() {
        AudioManager audioManager = this.A0I;
        if (audioManager == null) {
            return 0;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        if (streamMaxVolume != 0) {
            return (streamVolume * 100) / streamMaxVolume;
        }
        return 0;
    }

    public ImageView A0F() {
        ImageView imageView = this.A0J;
        if (imageView == null) {
            Iterator it = A0G().A07.iterator();
            while (true) {
                if (!it.hasNext()) {
                    imageView = null;
                    break;
                }
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) it.next();
                if (abstractC36482HUz instanceof HWW) {
                    imageView = ((HWW) abstractC36482HUz).A00;
                    break;
                }
            }
            this.A0J = imageView;
        }
        return imageView;
    }

    public final HWV A0G() {
        HWV hwv = this.A06;
        if (hwv != null) {
            return hwv;
        }
        C6IC c6ic = this.A0B;
        C1CI c1ci = (C1CI) this.A0P.A00.get();
        C1070450z c1070450z = (C1070450z) this.A0e.A00.get();
        C24750yX.A0G(c1ci, 3);
        C24750yX.A0G(c1070450z, 4);
        C131756Id c131756Id = new C131756Id(c1ci, c1070450z, this, c6ic);
        this.A06 = c131756Id;
        return c131756Id;
    }

    public AbstractC36482HUz A0H(Class cls) {
        Iterator it = A0G().A07.iterator();
        while (it.hasNext()) {
            AbstractC36482HUz abstractC36482HUzA0s = AbstractC93734aB.A0s(it);
            if (cls.isInstance(abstractC36482HUzA0s)) {
                return abstractC36482HUzA0s;
            }
        }
        return null;
    }

    public void A0I() {
        Iterator it = A0G().A07.iterator();
        while (it.hasNext()) {
            it.next();
        }
        C6J9 c6j9 = this.A08;
        if (c6j9 == null || A08(this, c6j9)) {
            return;
        }
        A0F();
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ != null) {
            this.A01 = c51056OjJ.Ahp();
            this.A0D = c51056OjJ.BNU();
            if (c51056OjJ.A09.Bce()) {
                this.A00 = c51056OjJ.A09.BOO();
            }
        }
        C6J9 c6j92 = this.A08;
        if (B6N() == C6I3.A09) {
            C273418w.A0G(this.A0S);
        }
        A0J();
        this.A09 = c6j92;
    }

    public final void A0J() {
        boolean z;
        C39140IhC c39140IhC;
        if (A08(this, this.A08)) {
            C6I5 c6i5 = this.A0h;
            LithoView lithoView = c6i5.A00;
            if (lithoView != null) {
                removeView(lithoView);
                C6IC c6ic = c6i5.A04;
                if (c6ic != null && (c39140IhC = c6i5.A05) != null) {
                    c6ic.A0B(c39140IhC);
                }
                c6i5.A00 = null;
                z = true;
            } else {
                z = false;
            }
            c6i5.A02 = null;
            c6i5.A05 = null;
            c6i5.A0D.clear();
            c6i5.A06 = null;
            c6i5.A04 = null;
            c6i5.A01 = C6I3.A0F;
            if (z) {
                this.A0B = null;
                AbstractC93754aD.A14(this.A0L);
                A01();
            }
            this.A08 = null;
            return;
        }
        this.A0n = C18N.A17(false, "");
        if (this.A0A != null) {
            this.A0A = null;
        }
        this.A08 = null;
        this.A09 = null;
        HWV hwv = this.A06;
        if (hwv != null) {
            hwv.A01 = null;
            A02();
            C02M.A05("RichVideoPlayer.unload", -1337971486);
            try {
                Iterator it = hwv.A07.iterator();
                while (it.hasNext()) {
                    AbstractC36482HUz abstractC36482HUzA0s = AbstractC93734aB.A0s(it);
                    C02M.A05(AbstractC10760Rg.A0Z(AbstractC34521e6.A01(abstractC36482HUzA0s), ".unload"), -851816510);
                    abstractC36482HUzA0s.A0Q();
                    C02M.A00(1343159120);
                }
                C51056OjJ c51056OjJ = hwv.A00;
                if (c51056OjJ != null) {
                    InterfaceC56173RxD interfaceC56173RxD = c51056OjJ.A09;
                    if (interfaceC56173RxD instanceof C51070OjX) {
                        C24750yX.A0K(interfaceC56173RxD, "null cannot be cast to non-null type com.facebook.video.engine.interfaces.RTCPlayer");
                        ((C51070OjX) interfaceC56173RxD).A00();
                    }
                    if (C18N.A1X(C103434sb.A01((C103434sb) C273418w.A0D(c51056OjJ.A0Y)), 36311629217926677L)) {
                        C51056OjJ.A05(c51056OjJ);
                    }
                    C51056OjJ.A07(c51056OjJ);
                }
                C02M.A00(1623714455);
            } catch (Throwable th) {
                C02M.A00(1807251675);
                throw th;
            }
        }
        this.A0h.A0G.set(false);
    }

    public final void A0K(C6I3 c6i3) {
        this.A03 = c6i3;
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ != null) {
            c51056OjJ.A06 = c6i3;
            c51056OjJ.A09.D3A(c6i3);
        }
    }

    public void A0L(EnumC105054wK enumC105054wK, float f) {
        C6IC c6icA07;
        C24750yX.A0G(enumC105054wK, 1);
        if (!A07(this)) {
            C51056OjJ c51056OjJ = this.A05;
            if (c51056OjJ != null) {
                c51056OjJ.A0F(enumC105054wK, f);
                return;
            }
            return;
        }
        C167227rv c167227rvA00 = C6I5.A00(this.A0h);
        if (c167227rvA00 == null || (c6icA07 = c167227rvA00.A07()) == null) {
            return;
        }
        C6IV c6iv = new C6IV();
        c6iv.A00 = f;
        c6iv.A01 = enumC105054wK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c6icA07.A0A(c6iv);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0M(EnumC105054wK enumC105054wK, int i) {
        boolean z;
        C6IC c6ic;
        int iAhp;
        C6JV c6jv;
        VideoPlayerParams videoPlayerParams;
        C6J9 c6j9 = this.A08;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null) {
            z = false;
            c6ic = this.A0B;
            if (z) {
                if (c6ic == null) {
                    return;
                }
                iAhp = Ahp();
                c6jv = new C6JV(enumC105054wK, i, -1, iAhp, false, false);
            } else if (c6ic == null) {
                return;
            } else {
                c6jv = new C6JV(enumC105054wK, -1, i, -1, false, false);
            }
        } else {
            boolean z2 = videoPlayerParams.A1a;
            if (z2 && enumC105054wK == EnumC105054wK.A04) {
                c6ic = this.A0B;
                if (c6ic == null) {
                    return;
                }
                if (A07(this)) {
                    C6I5 c6i5 = this.A0h;
                    iAhp = c6i5.A02().A01(c6i5.A02, c6i5.A06);
                } else {
                    C51056OjJ c51056OjJ = this.A05;
                    iAhp = c51056OjJ != null ? c51056OjJ.A0D() : 0;
                }
                c6jv = new C6JV(enumC105054wK, i, -1, iAhp, false, false);
            } else if (z2 && enumC105054wK != EnumC105054wK.A1V) {
                z = true;
                if (enumC105054wK == EnumC105054wK.A05) {
                }
                c6ic = this.A0B;
                if (z) {
                }
            }
        }
        c6ic.A0A(c6jv);
    }

    public void A0N(EnumC105054wK enumC105054wK, int i) {
        boolean zAcD;
        C6J9 c6j9;
        VideoPlayerParams videoPlayerParams;
        VideoDataSource videoDataSource;
        String string;
        HashSet hashSetA0x;
        ImmutableList immutableListA06;
        C6IC c6icA07;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(this.A0L, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (A08(this, this.A08)) {
            C6I5 c6i5 = this.A0h;
            C167227rv c167227rvA00 = C6I5.A00(c6i5);
            if (c167227rvA00 == null || (c6icA07 = c167227rvA00.A07()) == null || c6icA07 != c6i5.A04) {
                c6i5.A0D.add(new KX5(enumC105054wK, c6i5, i));
                return;
            } else {
                c6icA07.A0A(new C6JU(enumC105054wK, i));
                return;
            }
        }
        if (this.A0i.get()) {
            C18960nH.A0F("RichVideoPlayer", "Fallback experience will not permit play");
            return;
        }
        C51119OkP c51119OkP = (C51119OkP) this.A0U.A00.get();
        if (c51119OkP.A04) {
            zAcD = c51119OkP.A03;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c51119OkP.A0A).AcD(C1DO.A09, 36312423778227367L);
            c51119OkP.A03 = zAcD;
            c51119OkP.A04 = true;
        }
        if (zAcD) {
            HWV hwv = this.A06;
            AbstractC39108Igg abstractC39108Igg = hwv != null ? hwv.A01 : null;
            if (this.A08 != null) {
                HWV hwvA0G = A0G();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                hashSetA0x = AnonymousClass001.A0x();
                AbstractC39108Igg abstractC39108Igg2 = hwvA0G.A01;
                if (abstractC39108Igg2 != null && (immutableListA06 = abstractC39108Igg2.A06()) != null) {
                    arrayListA0t.addAll(immutableListA06);
                }
                Iterator it = hwvA0G.A07.iterator();
                while (it.hasNext()) {
                    AbstractC36482HUz abstractC36482HUzA0s = AbstractC93734aB.A0s(it);
                    if (C24750yX.areEqual(abstractC36482HUzA0s.A0G(), "InlineSoundTogglePlugin")) {
                        hashSetA0x.add(EnumC39803IvA.A03);
                    }
                    if (abstractC36482HUzA0s instanceof VideoPlugin) {
                        hashSetA0x.add(EnumC39803IvA.A05);
                    }
                }
            } else {
                hashSetA0x = AnonymousClass001.A0x();
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("UsageType", "PlayRequestLogging");
            mapA0w.put("InUseByHoldout", String.valueOf(AnonymousClass001.A1U(this.A0n.first)));
            mapA0w.put("InUseByHoldoutCause", this.A0n.second);
            String str = StrictModeDI.empty;
            mapA0w.put("PluginSelectorTag", abstractC39108Igg != null ? abstractC39108Igg.A07() : StrictModeDI.empty);
            C6J9 c6j92 = this.A08;
            if (c6j92 != null) {
                mapA0w.put("IsSponsored", String.valueOf(c6j92.A03.A1i));
            }
            mapA0w.put("VideoType", HWX.A00(this.A08).name());
            mapA0w.put("PlayerFormat", B6N().value);
            mapA0w.put("ContainsVideoPlugin", String.valueOf(hashSetA0x.contains(EnumC39803IvA.A05)));
            mapA0w.put("ContainsSoundToggle", String.valueOf(hashSetA0x.contains(EnumC39803IvA.A03)));
            mapA0w.put(AbstractC165597oP.A00(370), this.A0l.toString());
            mapA0w.put("CallerContext", A00().toString());
            String strBNI = BNI();
            if (strBNI != null) {
                str = strBNI;
            }
            mapA0w.put("VideoId", str);
            int iHashCode = hashCode();
            C0M4 c0m4 = this.A0a.A00;
            C18N.A0W(c0m4).markerStart(1910831, iHashCode);
            Iterator itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                C18N.A0W(c0m4).markerAnnotate(1910831, iHashCode, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            C18N.A0W(c0m4).markerEnd(1910831, hashCode(), (short) 2);
        }
        C0M4 c0m42 = this.A0f.A00;
        C6IA c6ia = (C6IA) c0m42.get();
        int iHashCode2 = hashCode();
        C0M4 c0m43 = c6ia.A01.A00;
        if (!((QuickPerformanceLogger) c0m43.get()).isMarkerOn(1900570, iHashCode2)) {
            ((QuickPerformanceLogger) c0m43.get()).markerStart(1900570, iHashCode2);
            SparseBooleanArray sparseBooleanArray = c6ia.A00;
            synchronized (sparseBooleanArray) {
                sparseBooleanArray.put(iHashCode2, true);
            }
        }
        A04(this.A08);
        C02M.A05("RichVideoPlayer.play", 246004270);
        try {
            if (!((MobileConfigUnsafeContext) ((C115155bM) this.A0O.get()).A00).Ac5(36323938583335840L, false)) {
                HWV hwvA0G2 = A0G();
                List list = hwvA0G2.A06;
                C24750yX.A0G(list, 0);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                C6IC c6ic = hwvA0G2.A03;
                if (c6ic == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c6ic.A0A(new C6JU(enumC105054wK, i));
            } else if (enumC105054wK == EnumC105054wK.A2g && (c6j9 = this.A08) != null) {
                c6j9.A02("GraphQLStoryProps");
                Uri uri = null;
                C6J9 c6j93 = this.A08;
                if (c6j93 == null || (videoPlayerParams = c6j93.A03) == null || (videoDataSource = videoPlayerParams.A0a) == null || (uri = videoDataSource.A07) == null || (string = uri.toString()) == null || !C24750yX.A0W("file://", 1, string)) {
                    Context context = getContext();
                    Intent data = C18N.A0E(context, BrowserLiteActivity.class).setData(uri);
                    Intent intentA0C = AbstractC93734aB.A0C();
                    intentA0C.putExtra(ECE.A00(102), context.getResources().getConfiguration().locale);
                    intentA0C.putExtra("BrowserLiteIntent.EXTRA_SHOW_DOMAIN_NAME", false);
                    data.putExtras(intentA0C);
                    AbstractC10200Or.A09(context, data);
                } else {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(string));
                    Intent intentA0C2 = AbstractC93734aB.A0C();
                    intentA0C2.setDataAndType(uri, mimeTypeFromExtension);
                    AbstractC10200Or.A0B(getContext(), intentA0C2);
                }
            }
            ((Handler) this.A0Y.A00.get()).postDelayed(new RunnableC51093Oju(this, this), 3000L);
            C02M.A00(-2072926057);
            C6IA.A00((C6IA) c0m42.get(), hashCode());
        } catch (Throwable th) {
            C02M.A00(36678976);
            throw th;
        }
    }

    public final void A0O(PlayerOrigin playerOrigin) {
        this.A0l = playerOrigin;
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ != null) {
            c51056OjJ.A09.D38(playerOrigin);
        }
    }

    public synchronized void A0P(C6J9 c6j9) {
        ((C6IA) this.A0f.A00.get()).A01(hashCode());
        A04(c6j9);
        A03(this, c6j9, false, false);
    }

    public synchronized void A0Q(C6J9 c6j9) {
        C0M4 c0m4 = this.A0X.A00;
        if (((C57832iR) c0m4.get()).A01 || !((C57832iR) c0m4.get()).A00()) {
            ((C6IA) C273418w.A0D(this.A0f)).A01(hashCode());
            A04(c6j9);
            A03(this, c6j9, true, false);
        } else {
            C273418w.A07(this.A0P).A07(new ATC(this, c6j9), 500L);
        }
    }

    public final void A0R(AbstractC36482HUz abstractC36482HUz) {
        C24750yX.A0G(abstractC36482HUz, 0);
        if (A08(this, this.A08)) {
            hashCode();
            this.A0h.A0E.add(abstractC36482HUz.A0F());
            return;
        }
        if (!(!((MobileConfigUnsafeContext) ((C115155bM) this.A0O.get()).A00).Ac5(36323938583335840L, false)) && !(abstractC36482HUz instanceof VideoPlugin) && !(abstractC36482HUz instanceof HWW) && !(abstractC36482HUz instanceof C138286dl) && !(abstractC36482HUz instanceof AbstractC39151IhR) && !(abstractC36482HUz instanceof C39157IhZ) && !(abstractC36482HUz instanceof VideoControlPlugin)) {
            String strA0X = AnonymousClass001.A0X(abstractC36482HUz);
            if (!C24750yX.areEqual(strA0X, "WnGQueueingPlugin") && !C24750yX.areEqual(strA0X, "PlayDownloadAfterPlaybackPlugin") && !C24750yX.areEqual(strA0X, "CallToActionEndscreenBasePlugin") && !C24750yX.areEqual(strA0X, "PlayButtonPlugin") && !C24750yX.areEqual(strA0X, "ThreadViewVideoPlayButton")) {
                return;
            }
        }
        abstractC36482HUz.hashCode();
        hashCode();
        HWV.A01(A0G(), abstractC36482HUz);
    }

    public final void A0S(FKZ fkz) {
        FKZ[] fkzArr = {fkz};
        VideoPlugin videoPlugin = A0G().A04;
        if (videoPlugin != null) {
            FKZ[] fkzArr2 = (FKZ[]) Arrays.copyOf(fkzArr, 1);
            C24750yX.A0G(fkzArr2, 0);
            FrameLayout frameLayout = videoPlugin.A03;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.video.plugins.common.AnchorLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(15, 0);
            layoutParams2.addRule(10, 0);
            layoutParams2.addRule(9, 0);
            for (FKZ fkz2 : fkzArr2) {
                int iOrdinal = fkz2.ordinal();
                if (iOrdinal == 1) {
                    layoutParams2.addRule(10);
                } else if (iOrdinal == 2) {
                    layoutParams2.addRule(9);
                } else {
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    layoutParams2.addRule(15);
                }
            }
            frameLayout.setLayoutParams(layoutParams2);
        }
    }

    public final void A0T(Class cls) {
        AbstractC93754aD.A14(this.A0L);
        HWV hwvA0G = A0G();
        List list = hwvA0G.A07;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) list.get(i);
            if (cls.isInstance(abstractC36482HUz)) {
                C24750yX.A0G(abstractC36482HUz, 0);
                abstractC36482HUz.A0Q();
                abstractC36482HUz.A0M();
                abstractC36482HUz.A0H();
                list.remove(i);
                if (abstractC36482HUz instanceof VideoPlugin) {
                    hwvA0G.A04 = null;
                    return;
                }
                return;
            }
            List list2 = hwvA0G.A06;
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                it.next();
                if (cls.isInstance(null)) {
                    list2.remove((Object) null);
                }
            }
        }
    }

    public final void A0U(boolean z) {
        LithoView lithoView;
        if (!A07(this)) {
            VideoPlugin videoPlugin = A0G().A04;
            if (videoPlugin != null) {
                videoPlugin.A07 = z;
                return;
            }
            return;
        }
        C6I5 c6i5 = this.A0h;
        if (!c6i5.A0F.compareAndSet(!z, z) || (lithoView = c6i5.A00) == null || c6i5.A02 == null || c6i5.A03 == null) {
            return;
        }
        C41681s6 c41681s6 = lithoView.A0A;
        C24750yX.A0C(c41681s6);
        C6J9 c6j9 = c6i5.A03;
        if (c6j9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C6IC c6ic = c6i5.A04;
        C6I3 c6i3 = c6i5.A01;
        PlayerOrigin playerOrigin = c6i5.A02;
        if (playerOrigin == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        lithoView.A10(C6I5.A01(c41681s6, c6i3, playerOrigin, c6j9, c6ic, c6i5, null));
    }

    public final boolean A0V() {
        InterfaceC56173RxD interfaceC56173RxD;
        C188798v6 c188798v6B05;
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ == null || (interfaceC56173RxD = c51056OjJ.A09) == null || (c188798v6B05 = interfaceC56173RxD.B05()) == null) {
            return false;
        }
        return c188798v6B05.A0C;
    }

    @Override // p000X.L6R
    public boolean ADY() {
        if (!(!((MobileConfigUnsafeContext) ((C115155bM) this.A0O.get()).A00).Ac5(36323938583335840L, false))) {
            return true;
        }
        if (this.A05 == null) {
            throw AnonymousClass001.A0O();
        }
        return false;
    }

    @Override // p000X.InterfaceC44592KzC
    public int Ahp() {
        if (A07(this)) {
            C6I5 c6i5 = this.A0h;
            return c6i5.A02().A02(c6i5.A02, c6i5.A06);
        }
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ != null) {
            return c51056OjJ.Ahp();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002e  */
    @Override // p000X.L6R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public L6Q B5z() {
        L6Q l6q;
        boolean zA1V;
        if (A07(this)) {
            C51119OkP c51119OkP = (C51119OkP) C273418w.A0D(this.A0U);
            if (c51119OkP.A08) {
                zA1V = c51119OkP.A07;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c51119OkP.A0A, 36312423778292904L);
                c51119OkP.A07 = zA1V;
                c51119OkP.A08 = true;
            }
            l6q = zA1V ? this.A0k : this.A05;
        }
        return l6q;
    }

    @Override // p000X.InterfaceC44592KzC
    public PlayerOrigin B6J() {
        return this.A0l;
    }

    @Override // p000X.InterfaceC44592KzC
    public C6IX B6L() {
        C167327sI c167327sIA04;
        if (A07(this)) {
            C167227rv c167227rvA00 = C6I5.A00(this.A0h);
            return (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null) ? C6IX.A0C : c167327sIA04.B6L();
        }
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ != null) {
            return c51056OjJ.A0G;
        }
        return null;
    }

    @Override // p000X.InterfaceC44592KzC
    public C6I3 B6N() {
        return A07(this) ? this.A0h.A01 : this.A03;
    }

    @Override // p000X.L6S
    public C6J9 BB3() {
        return this.A08;
    }

    @Override // p000X.InterfaceC44592KzC
    public int BND() {
        if (A07(this)) {
            C6I5 c6i5 = this.A0h;
            return c6i5.A02().A03(c6i5.A02, c6i5.A06);
        }
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ != null) {
            return c51056OjJ.BND();
        }
        return 0;
    }

    @Override // p000X.InterfaceC165437nx
    public InterfaceC164627mV BNF() {
        return C6G1.A00();
    }

    @Override // p000X.L6S, p000X.InterfaceC165437nx
    public String BNI() {
        VideoPlayerParams videoPlayerParams;
        C6J9 c6j9 = this.A08;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null) {
            return null;
        }
        return videoPlayerParams.A0u;
    }

    @Override // p000X.InterfaceC165437nx
    public View BNl() {
        AbstractC51089Ojq abstractC51089Ojq;
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ == null || (abstractC51089Ojq = c51056OjJ.A0C) == null) {
            return null;
        }
        return ((C131836Im) abstractC51089Ojq).A01;
    }

    @Override // p000X.L6S
    public boolean BZT() {
        if (!A07(this)) {
            C51056OjJ c51056OjJ = this.A05;
            if (c51056OjJ != null) {
                return c51056OjJ.A0O;
            }
            return true;
        }
        C6I5 c6i5 = this.A0h;
        if (c6i5.A02 == null) {
            return false;
        }
        AnonymousClass899 anonymousClass899A02 = c6i5.A02();
        String str = c6i5.A06;
        PlayerOrigin playerOrigin = c6i5.A02;
        C24750yX.A0F(playerOrigin);
        return anonymousClass899A02.A0A(playerOrigin, str);
    }

    @Override // p000X.L6R
    public boolean Bbl() {
        if (A07(this)) {
            C6I5 c6i5 = this.A0h;
            return c6i5.A02().A0D(c6i5.A02, c6i5.A06);
        }
        C51056OjJ c51056OjJ = this.A05;
        return c51056OjJ != null && c51056OjJ.A09.Bbl();
    }

    @Override // p000X.L6T
    public void Cgd(EnumC105054wK enumC105054wK) {
        C6IC c6icA07;
        C24750yX.A0G(enumC105054wK, 0);
        if (A08(this, this.A08)) {
            C167227rv c167227rvA00 = C6I5.A00(this.A0h);
            if (c167227rvA00 == null || (c6icA07 = c167227rvA00.A07()) == null) {
                return;
            }
            c6icA07.A0A(new C6IF(enumC105054wK));
            return;
        }
        A04(this.A08);
        C02M.A05("RichVideoPlayer.pause", -938698541);
        try {
            HWV hwvA0G = A0G();
            List list = hwvA0G.A06;
            C24750yX.A0G(list, 0);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
            C6IC c6ic = hwvA0G.A03;
            if (c6ic == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c6ic.A0A(new C6IF(enumC105054wK));
            C02M.A00(-952952124);
            C6IA c6ia = (C6IA) this.A0f.A00.get();
            int iHashCode = hashCode();
            C6IA.A00(c6ia, iHashCode);
            SparseBooleanArray sparseBooleanArray = c6ia.A00;
            synchronized (sparseBooleanArray) {
                sparseBooleanArray.delete(iHashCode);
            }
            ((QuickPerformanceLogger) c6ia.A01.A00.get()).markerEnd(1900570, iHashCode, (short) 549);
        } catch (Throwable th) {
            C02M.A00(-623644398);
            throw th;
        }
    }

    @Override // p000X.L6T
    public void ChJ(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        A0N(enumC105054wK, -1);
    }

    @Override // p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) throws JSONException {
        String strName;
        C24750yX.A0G(c6g2, 0);
        C6G2 c6g22 = C6G1.A00().A02;
        C24750yX.A0G(c6g22, 0);
        c6g22.A00();
        c6g22.A02(C0RG.A15, "RichVideoPlayer");
        Integer num = C0RG.A00;
        c6g22.A02(num, this.A0l.toString());
        Integer num2 = C0RG.A01;
        c6g22.A02(num2, B6N().toString());
        c6g22.A02(C0RG.A0C, this.A04.toString());
        C6J9 c6j9 = this.A08;
        if (c6j9 != null) {
            c6j9.Cqg(c6g22);
        } else {
            c6g22.A05("RVP", "Error", "RichVideoPlayerParamsNotExist");
        }
        c6g22.A02(C0RG.A0J, String.valueOf(((C105724xx) C273418w.A0D(this.A0c)).A00));
        C51056OjJ c51056OjJ = this.A05;
        Integer num3 = C0RG.A0U;
        if (c51056OjJ == null) {
            strName = "PlaybackControllerNull";
        } else {
            Object obj = c51056OjJ.A0n.get();
            C24750yX.A0C(obj);
            strName = ((EnumC51010OiU) obj).name();
        }
        c6g22.A02(num3, strName);
        c6g22.A02(C0RG.A0l, String.valueOf(C118835ih.A00()));
        c6g22.A02(C0RG.A0b, Integer.toHexString(hashCode()));
        AbstractC40458JFb.A00(this, c6g22, "RVP");
        C51056OjJ c51056OjJ2 = this.A05;
        c6g22.A05("RVP", AbstractC36434HSp.A00(83), c51056OjJ2 == null ? "" : AbstractC93744aC.A0s(c51056OjJ2));
        c6g22.A05("RVP", "State", AbstractC10760Rg.A0k(AbstractC10760Rg.A1D("initialized=", AnonymousClass001.A1S(this.A08)), AbstractC10760Rg.A1D(";dialogOpen=", this.A0F), AbstractC10760Rg.A1D(";resumeFromDialog", this.A0E)));
        C6IC c6ic = this.A0B;
        c6g22.A05("RVP", AbstractC36434HSp.A00(72), c6ic != null ? AbstractC93744aC.A0s(c6ic) : "");
        c6g22.A05("RVP", "AudioVolume", String.valueOf(A0E()));
        c6g22.A05("RVP", "Muted", String.valueOf(BZT()));
        if (A0E() == 0 && !BZT()) {
            c6g22.A03("ZeroSoundVolume", num2);
        }
        Rect rect = this.A0M;
        getHitRect(rect);
        int iHeight = rect.height();
        int iWidth = rect.width();
        boolean globalVisibleRect = getGlobalVisibleRect(rect);
        int iHeight2 = rect.height();
        int iWidth2 = rect.width();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, Pos: [%d, %d/%d]", rect.toString(), Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(((HTD) C273418w.A0D(this.A0b)).A05()));
        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("h(%d/%d) - w(%d/%d), %f", Integer.valueOf(iHeight2), Integer.valueOf(iHeight), Integer.valueOf(iWidth2), Integer.valueOf(iWidth), Float.valueOf((iHeight2 * iWidth2) / (iHeight * iWidth)));
        String strA0G = A00().A0G();
        Integer numValueOf = Integer.valueOf(A00().describeContents());
        String str = A00().A02;
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        String str2 = A00().A05;
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        String str3 = A00().A04;
        if (str3 == null) {
            str3 = XplatRemoteAsset.UNKNOWN;
        }
        String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe("%s | %s | %s | %s | %s", strA0G, numValueOf, str, str2, str3);
        C24750yX.A0F(strLocaleSafe3);
        boolean z = !globalVisibleRect;
        C24750yX.A0F(strLocaleSafe);
        C24750yX.A0F(strLocaleSafe2);
        C24750yX.A0G(strLocaleSafe, 2);
        C24750yX.A0G(strLocaleSafe2, 3);
        C24750yX.A0G(strLocaleSafe3, 4);
        if (z) {
            c6g22.A03("VideoOffScreen", num);
        }
        c6g22.A05("RVP", "OffScreen", String.valueOf(z));
        c6g22.A05("RVP", "RvpPos", strLocaleSafe);
        c6g22.A05("RVP", "RvpSize", strLocaleSafe2);
        c6g22.A05("RVP", "RvpCaller", strLocaleSafe3);
        HWV hwv = this.A06;
        if (hwv == null) {
            c6g22.A03("RVPPluginManagerNotExist", num);
            c6g22.A05("RVP", "Error", "RVPPluginManagerNotExist");
        } else {
            hwv.Cqg(c6g22);
        }
        C51056OjJ c51056OjJ3 = this.A05;
        if (c51056OjJ3 == null) {
            c6g22.A03("PlaybackControllerNotExist", num);
            c6g22.A05("RVP", "Error", "PlaybackControllerNotExist");
        } else {
            c51056OjJ3.Cqg(c6g22);
        }
        c6g22.A01(c6g2);
        c6g22.A00();
        c6g2.A02(C0RG.A0n, "PostCollect");
    }

    @Override // p000X.L6T
    public void Cub(EnumC105054wK enumC105054wK, int i) {
        VideoPlayerParams videoPlayerParams;
        C6IC c6icA07;
        C24750yX.A0G(enumC105054wK, 1);
        if (A07(this)) {
            C167227rv c167227rvA00 = C6I5.A00(this.A0h);
            if (c167227rvA00 == null || (c6icA07 = c167227rvA00.A07()) == null) {
                return;
            }
            c6icA07.A0A(new C6JV(enumC105054wK, i));
            return;
        }
        C6J9 c6j9 = this.A08;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null || !videoPlayerParams.A1a) {
            A0M(enumC105054wK, i);
        }
    }

    @Override // p000X.L6R
    public void D1c(EnumC105054wK enumC105054wK, boolean z) {
        C24750yX.A0G(enumC105054wK, 1);
        if (A07(this)) {
            this.A0h.A03(enumC105054wK, !z ? 1 : 0);
            return;
        }
        C51056OjJ c51056OjJ = this.A05;
        if (c51056OjJ != null) {
            C51056OjJ.A0C(enumC105054wK, c51056OjJ, z);
            c51056OjJ.A0O = z;
            if (z) {
                C51056OjJ.A05(c51056OjJ);
            } else if (c51056OjJ.A0G.A00() || c51056OjJ.A09.Bbl()) {
                C51056OjJ.A06(c51056OjJ);
            }
            c51056OjJ.A09.Bkt(enumC105054wK, z);
            c51056OjJ.A00 = !z ? 1 : 0;
            C6IC c6ic = this.A0B;
            if (c6ic != null) {
                c6ic.A0A(new HWb(z));
            }
        }
    }

    @Override // p000X.InterfaceC44592KzC
    public boolean isPlaying() {
        if (A07(this)) {
            C6I5 c6i5 = this.A0h;
            return c6i5.A02().A0B(c6i5.A02, c6i5.A06);
        }
        C51056OjJ c51056OjJ = this.A05;
        return c51056OjJ != null && c51056OjJ.isPlaying();
    }

    @Override // p000X.HV0, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C6IC c6ic = this.A0B;
        if (c6ic != null) {
            c6ic.A0A(new C154977Lm());
        }
    }

    @Override // p000X.HV0, android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(-869127604);
        super.onFinishInflate();
        if (!this.A0K) {
            ArrayList arrayList = new ArrayList();
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                C24750yX.A0C(childAt);
                if (childAt instanceof AbstractC36482HUz) {
                    arrayList.add(childAt);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC36482HUz abstractC36482HUzA0s = AbstractC93734aB.A0s(it);
                A0R(abstractC36482HUzA0s);
                removeViewInLayout(abstractC36482HUzA0s);
            }
            this.A0K = true;
        }
        C0DX.A0C(-1737034164, iA06);
    }

    @Override // p000X.HV0, com.facebook.widget.CustomRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            ((C1CI) this.A0P.A00.get()).A04(new HWc(this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RichVideoPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0L = context;
        this.A0P = C273518x.A00(16424);
        this.A0S = C273518x.A00(131140);
        this.A0O = C273518x.A00(147563);
        this.A0Z = C27791Ba.A00(context, 114726);
        this.A0b = C273518x.A00(67301);
        this.A0N = (C186188pa) AbstractC272018e.A05(221);
        this.A0d = C273518x.A00(66680);
        this.A0f = C273518x.A00(49524);
        C273318u.A01(context, 98486);
        this.A0T = C273518x.A00(114779);
        this.A0e = C27791Ba.A00(context, 147526);
        C27791Ba.A00(context, 115025);
        this.A0R = C273518x.A00(147621);
        this.A0Y = C273318u.A00(131276);
        this.A0Q = C273318u.A00(16425);
        this.A0X = C273518x.A00(16833);
        this.A0a = C273518x.A00(16494);
        this.A0c = C273518x.A00(66887);
        this.A0U = C273518x.A00(66698);
        this.A0W = C273518x.A00(66242);
        this.A0V = C273318u.A00(222);
        this.A0i = new AtomicBoolean(false);
        this.A0l = PlayerOrigin.A0m;
        this.A03 = C6I3.A0F;
        this.A02 = C6I4.A05;
        this.A04 = EnumC105054wK.A2g;
        this.A0D = C0RG.A01;
        C271918d c271918d = new C271918d(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A0j = fbUserSessionA06;
        AbstractC272018e.A0F((C4MP) this.A0V.A00.get());
        try {
            C6I5 c6i5 = new C6I5(fbUserSessionA06, context);
            AbstractC272018e.A0D();
            this.A0h = c6i5;
            this.A0M = new Rect();
            this.A0n = new C03R(false, "");
            this.A0g = new C186198pb(this, 14);
            this.A0k = new C6I9(c6i5);
            ((C6IA) this.A0f.A00.get()).A01(hashCode());
            C02M.A05("RichVideoPlayer.create", -1155676501);
            try {
                Object systemService = context.getSystemService("audio");
                if (systemService == null) {
                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                    throw C0RU.createAndThrow();
                }
                this.A0I = (AudioManager) systemService;
                FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
                C1CI c1ci = (C1CI) this.A0P.A00.get();
                this.A0e.A00.get();
                C6IB c6ib = new C6IB(fbUserSessionA062, c1ci, this);
                this.A0C = c6ib;
                c6ib.A00 = C1CO.A08();
                A01();
                C6IY c6iy = (C6IY) this.A0R.A00.get();
                final C6IZ c6iz = new C6IZ(this);
                ((C4C8) c6iy.A00.A00.get()).Chn(new Runnable() { // from class: X.6Ia
                    public static final String __redex_internal_original_name = "FacecastLiveWithFeature$checkLiveWithGuestEnabled$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        RichVideoPlayer richVideoPlayer = c6iz.A00;
                        List list = RichVideoPlayer.A0o;
                        C186198pb c186198pb = richVideoPlayer.A0g;
                        C6IC c6ic = richVideoPlayer.A0B;
                        if (c6ic != null) {
                            c6ic.Cm7(c186198pb);
                        }
                    }
                });
                C52Q c52q = (C52Q) this.A0Z.A00.get();
                synchronized (c52q) {
                    try {
                        if (!c52q.A00) {
                            Context context2 = c52q.A02;
                            if (AnonymousClass039.A00(context2, FbFragmentActivity.class) != null) {
                                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) AnonymousClass039.A00(context2, FbFragmentActivity.class);
                                if (fbFragmentActivity != null) {
                                    fbFragmentActivity.A5G(c52q);
                                }
                                C190978yv c190978yv = (C190978yv) c52q.A04.get();
                                c190978yv.A03.set(c52q);
                                c190978yv.A02.set(new C63012tB(new C187628sF(c190978yv, 20), "android.intent.action.HDMI_PLUGGED"));
                                c190978yv.A00();
                                ((ExecutorService) c190978yv.A01.A00.get()).execute(new Runnable() { // from class: X.8yx
                                    public static final String __redex_internal_original_name = "HDMIConnectionListener$initialize$2";

                                    /* JADX WARN: Removed duplicated region for block: B:8:0x002a A[Catch: Exception -> 0x0042, all -> 0x0060, PHI: r2
                                      0x002a: PHI (r2v2 java.io.File) = (r2v1 java.io.File), (r2v3 java.io.File) binds: [B:4:0x001a, B:6:0x0027] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {Exception -> 0x0042, blocks: (B:3:0x000f, B:5:0x001c, B:8:0x002a, B:10:0x0033, B:15:0x003e, B:16:0x0041), top: B:25:0x000f, outer: #0 }] */
                                    @Override // java.lang.Runnable
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void run() {
                                        int i2;
                                        C131746Ic c131746IcA00 = C131746Ic.A00();
                                        C02M.A05("HDMIConnectionListenerImpl.isHDMIConnected", -179521246);
                                        try {
                                            try {
                                                File file = new File("/sys/devices/virtual/switch/hdmi/state");
                                                if (!file.exists()) {
                                                    file = new File("/sys/class/switch/hdmi/state");
                                                    if (file.exists()) {
                                                        Scanner scanner = new Scanner(file);
                                                        try {
                                                            z = scanner.nextInt() > 0;
                                                            i2 = 522194410;
                                                        } finally {
                                                            scanner.close();
                                                        }
                                                    } else {
                                                        i2 = 716256446;
                                                    }
                                                }
                                            } catch (Exception e) {
                                                C18960nH.A0F("HDMIConnectionListener", AnonymousClass001.A0Z(e, "Failed to get HDMI status. Exception : ", AnonymousClass001.A0k()));
                                                i2 = 1774295388;
                                            }
                                            C02M.A00(i2);
                                            c131746IcA00.A00.set(z);
                                        } catch (Throwable th) {
                                            C02M.A00(-1737365482);
                                            throw th;
                                        }
                                    }
                                });
                                c52q.A00 = true;
                            }
                        }
                        c52q.A0C.add(new WeakReference(this));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.A0G = ((TriState) AbstractC272018e.A05(66263)).asBoolean(false);
                A0p.add(this);
                C02M.A00(-2066049231);
            } catch (Throwable th2) {
                C02M.A00(270702027);
                throw th2;
            }
        } catch (Throwable th3) {
            AbstractC272018e.A0D();
            throw th3;
        }
    }

    public /* synthetic */ RichVideoPlayer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RichVideoPlayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
