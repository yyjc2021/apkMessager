package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.leavecommunityrow.LeaveCommunityRowImplementation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.groupaudio.GroupAudioRtcCtaHandler;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.AnD */
/* loaded from: classes6.dex */
public final class C22534AnD extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f958$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22534AnD(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(0);
        this.f958$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A04 = obj4;
        this.A02 = obj5;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(C22534AnD c22534AnD) {
        C2KS c2ks;
        C06E c06e;
        C25228Bsf c25228Bsf = (C25228Bsf) c22534AnD.A04;
        C2JG c2jg = (C2JG) c22534AnD.A03;
        EBA eba = c25228Bsf.A0F;
        C2JG c2jg2 = (C2JG) c22534AnD.A02;
        BT2 bt2 = (BT2) ((C03G) c22534AnD.A00).element;
        NoteEasterEggManager noteEasterEggManager = (NoteEasterEggManager) c22534AnD.A01;
        C81443qI c81443qI = c25228Bsf.A0B;
        EnumC131656Hr enumC131656Hr = c25228Bsf.A06;
        MusicData musicData = c25228Bsf.A0E;
        Long lValueOf = musicData != null ? Long.valueOf(musicData.A01) : null;
        EnumC81693qi enumC81693qi = c25228Bsf.A05;
        boolean zA1S = AnonymousClass001.A1S(c25228Bsf.A0A);
        boolean z = c25228Bsf.A0C.A08;
        boolean z2 = c25228Bsf.A0K;
        if (lValueOf != null) {
            c2ks = C2KS.A0V;
        } else if (zA1S) {
            c2ks = C2KS.A0H;
        } else {
            if (!z) {
                if (z2) {
                    c2ks = C2KS.A0i;
                }
                c06e = (C06E) c2jg.A00();
                if (c06e.isEmpty()) {
                    CJA cja = (CJA) c06e.removeLast();
                    c2jg.A05(C22663ApP.A01(c06e, 40));
                    int iOrdinal = cja.ordinal();
                    if (iOrdinal == 0) {
                        C81433qH.A05(C81443qI.A00(c81443qI), 29);
                        eba.BuT();
                    } else {
                        if (iOrdinal != 1) {
                            throw C18N.A16();
                        }
                        c2jg2.A02();
                        eba.C2K(null);
                        C81443qI.A01(null, EnumC81693qi.A1S, enumC81693qi, null, enumC131656Hr, C2KN.A0M, C2KO.A0k, C2KS.A0Y, c81443qI, null, null, null, null, null, null, null, String.valueOf(bt2 != null ? Long.valueOf(bt2.A00) : null));
                        if (bt2 != null) {
                            synchronized (noteEasterEggManager.A01) {
                                noteEasterEggManager.A03.add(bt2);
                            }
                        }
                    }
                } else {
                    eba.BuT();
                }
                return C0Es.A00;
            }
            c2ks = C2KS.A0T;
        }
        C81443qI.A03(EnumC81693qi.A1S, enumC81693qi, enumC131656Hr, C2KO.A0k, c2ks, c81443qI, null, lValueOf);
        c06e = (C06E) c2jg.A00();
        if (c06e.isEmpty()) {
        }
        return C0Es.A00;
    }

    public static Object A01(C22534AnD c22534AnD) {
        Context context = ((C479229a) c22534AnD.A03).A06.A0C;
        TextureView textureView = new TextureView(context);
        AbstractC22359AkK.A19(textureView);
        ((C1075453g) c22534AnD.A02).A01(textureView);
        R7F r7f = (R7F) c22534AnD.A01;
        R7G r7gA00 = r7f != null ? QAZ.A00(context.getApplicationContext(), ((IRF) c22534AnD.A04).A01, r7f) : null;
        QMV qmv = new QMV(AbstractC93724aA.A00(43));
        qmv.A00(QDK.A03, textureView);
        QWL qwl = new QWL(qmv);
        QYB qyb = QYB.A00;
        C24750yX.A0C(context);
        C52886Pv8 c52886Pv8A00 = qyb.A00(context, qwl, r7gA00);
        ((C1075453g) c22534AnD.A00).A01(c52886Pv8A00);
        C42624KEt c42624KEt = new C42624KEt(r7gA00, (IRF) c22534AnD.A04);
        return AbstractC22352AkD.A0K(new C43752Kka(22, c42624KEt, C53660QVo.A00(new C53660QVo(), c52886Pv8A00, AbstractC53361QDt.A00, c42624KEt)));
    }

    public static Object A02(C22534AnD c22534AnD) {
        C43744KkS c43744KkS = ((C40322J9r) c22534AnD.A02).A02 ? new C43744KkS(c22534AnD.A04, 1) : null;
        Fragment fragment = (Fragment) c22534AnD.A04;
        AbstractC36487HVf.A00((C41681s6) c22534AnD.A00, (C41744Jmp) c22534AnD.A01, fragment.requireContext().getString(2132030633), fragment.requireContext().getString(2132023269), fragment.requireContext().getString(2132019061), new C43754Kkc(12, c22534AnD.A03, fragment), new C43744KkS(fragment, 2), null, null, null, c43744KkS, C29654Dw9.A00, 1.0f, 0, 0, 8388659, false);
        return C0Es.A00;
    }

    public static Object A03(C22534AnD c22534AnD) {
        Object next;
        ParticipantInfo participantInfo;
        UserKey userKey;
        String str;
        C1CI c1ciA0N = AbstractC165627oS.A0N();
        ThreadSummary threadSummary = (ThreadSummary) c22534AnD.A02;
        if (threadSummary != null) {
            ImmutableList immutableList = threadSummary.A1B;
            C24750yX.A0C(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ThreadParticipant threadParticipant = (ThreadParticipant) next;
                C24750yX.A0F(threadParticipant);
                if (!C24750yX.areEqual(C2NN.A00(threadParticipant).f3830id, threadSummary.A1r)) {
                    break;
                }
            }
            ThreadParticipant threadParticipant2 = (ThreadParticipant) next;
            if (threadParticipant2 != null && (participantInfo = threadParticipant2.A05) != null && (userKey = participantInfo.A0G) != null && (str = userKey.f3830id) != null) {
                GroupAudioRtcCtaHandler groupAudioRtcCtaHandler = (GroupAudioRtcCtaHandler) c22534AnD.A04;
                FbUserSession fbUserSession = (FbUserSession) c22534AnD.A00;
                View view = (View) c22534AnD.A03;
                ThreadKey threadKey = (ThreadKey) c22534AnD.A01;
                if (threadKey != null) {
                    c1ciA0N.A06(new AVD(view, fbUserSession, threadKey, groupAudioRtcCtaHandler, str));
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A04(C22534AnD c22534AnD) {
        C2JG c2jg = (C2JG) c22534AnD.A02;
        C2JG c2jg2 = (C2JG) c22534AnD.A01;
        int iIndexOf = ((List) c2jg.A00()).indexOf(c2jg2.A00()) + 1;
        RunnableC28839Dhc runnableC28839Dhc = (iIndexOf == -1 || iIndexOf >= AbstractC22352AkD.A02(c2jg.A00())) ? null : new RunnableC28839Dhc(c2jg2, c2jg, iIndexOf);
        C1075453g c1075453g = (C1075453g) c22534AnD.A03;
        c1075453g.A01(runnableC28839Dhc);
        C38547IPo c38547IPo = (C38547IPo) c22534AnD.A04;
        long jA07 = AnonymousClass001.A07(AbstractC22352AkD.A0n(c22534AnD.A00));
        if (runnableC28839Dhc != null) {
            c38547IPo.A02.postDelayed(runnableC28839Dhc, jA07);
        }
        return AbstractC22352AkD.A0K(new C43763Kkl(4, c1075453g, c38547IPo));
    }

    public static Object A05(C22534AnD c22534AnD) {
        if (((InterfaceC875145m) c22534AnD.A01).Baj()) {
            LeaveCommunityRowImplementation leaveCommunityRowImplementation = (LeaveCommunityRowImplementation) c22534AnD.A04;
            C273418w.A0G(leaveCommunityRowImplementation.A03);
            Context context = leaveCommunityRowImplementation.A00;
            MigColorScheme migColorScheme = leaveCommunityRowImplementation.A06;
            String str = (String) ((C03G) c22534AnD.A03).element;
            String str2 = (String) ((C03G) c22534AnD.A02).element;
            AbstractC22363AkO.A1U(context, migColorScheme, str, str2);
            C23061AwO c23061AwOA00 = C23061AwO.A00(context, migColorScheme);
            c23061AwOA00.A0P(str);
            c23061AwOA00.A0J(str2);
            c23061AwOA00.A0D(DCM.A00, 2132029486);
            AbstractC22355AkG.A17(c23061AwOA00);
            AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, ((Community) c22534AnD.A00).A0U, null, null, null, "leave_community_button", "community_settings", "community_leave_failed", "messenger", null, null));
        }
        return C0Es.A00;
    }

    public static Object A06(C22534AnD c22534AnD) {
        if (AbstractC22360AkL.A1X((C1075453g) c22534AnD.A00)) {
            return null;
        }
        if (AbstractC22360AkL.A1X((C1075453g) c22534AnD.A01) && !((C25176Brh) c22534AnD.A04).A06) {
            return null;
        }
        C25176Brh c25176Brh = (C25176Brh) c22534AnD.A04;
        C120855mo c120855mo = (C120855mo) c22534AnD.A02;
        int iA01 = AnonymousClass001.A01(AbstractC22354AkF.A0w(c22534AnD.A03));
        int iA05 = C25176Brh.A05(null, c25176Brh);
        if (iA05 == iA01) {
            return null;
        }
        C25176Brh.A06(c120855mo, iA05);
        return null;
    }

    public static Object A07(C22534AnD c22534AnD) {
        if (((BQC) c22534AnD.A04).A03 == EnumC25888CIi.A03) {
            ((C1075453g) c22534AnD.A00).A01(C18N.A0g());
            C27345Ct4 c27345Ct4 = (C27345Ct4) c22534AnD.A01;
            C6F9 c6f9 = c27345Ct4.A07;
            if (c6f9 != null) {
                c6f9.stop();
            }
            C6F9 c6f92 = c27345Ct4.A06;
            if (c6f92 != null) {
                c6f92.stop();
            }
        } else if (((BQC) AbstractC22352AkD.A0n(c22534AnD.A03)).A05) {
            C1075453g c1075453g = (C1075453g) c22534AnD.A00;
            if (!AbstractC22360AkL.A1X(c1075453g)) {
                c1075453g.A00();
                C27768D3d c27768D3d = (C27768D3d) c22534AnD.A02;
                c27768D3d.A03.A06(0.0d);
                Handler handler = c27768D3d.A00;
                Runnable runnable = c27768D3d.A07;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, 350L);
                C27345Ct4 c27345Ct42 = (C27345Ct4) c22534AnD.A01;
                C6F9 c6f93 = c27345Ct42.A07;
                if (c6f93 != null) {
                    c6f93.A01();
                }
                C23021Ava c23021Ava = c27345Ct42.A04;
                Drawable drawable = c27345Ct42.A02;
                C24750yX.A0G(drawable, 0);
                c23021Ava.A02 = drawable;
                drawable.setBounds(c23021Ava.getBounds());
                c23021Ava.A02.setCallback(c23021Ava);
                c23021Ava.invalidateSelf();
                C6F9 c6f94 = c27345Ct42.A07;
                if (c6f94 != null) {
                    C22396Akw c22396Akw = new C22396Akw(c27345Ct42, 48);
                    B6S b6s = new B6S();
                    b6s.A00 = c22396Akw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c6f94.A0D = b6s;
                }
                C6F9 c6f95 = c27345Ct42.A07;
                if (c6f95 != null) {
                    c6f95.start();
                }
            }
        }
        C27345Ct4 c27345Ct43 = (C27345Ct4) c22534AnD.A01;
        float f = ((BQC) AbstractC22352AkD.A0n(c22534AnD.A03)).A00;
        C23021Ava c23021Ava2 = c27345Ct43.A04;
        c23021Ava2.A00 = f;
        c23021Ava2.invalidateSelf();
        return AbstractC165627oS.A0S(11);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A08(C22534AnD c22534AnD) {
        boolean z;
        List list = ((C40963JZs) c22534AnD.A03).A06;
        C2JG c2jg = (C2JG) c22534AnD.A01;
        C40955JZk c40955JZk = (C40955JZk) c22534AnD.A00;
        C479229a c479229a = (C479229a) c22534AnD.A02;
        Object obj = c22534AnD.A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C40955JZk c40955JZk2 = (C40955JZk) obj2;
            boolean zA1P = AnonymousClass001.A1P(i, list.size() - 1);
            EnumC39904Iwn enumC39904Iwn = c40955JZk2.A02;
            String str = c40955JZk2.A06;
            if (c2jg.A00() == enumC39904Iwn) {
                z = true;
                if (!C24750yX.areEqual(c40955JZk2.A04, c40955JZk != null ? c40955JZk.A04 : null)) {
                    z = false;
                }
            }
            arrayListA1R.add(new IQ8(enumC39904Iwn, str, new C22563Ani(i, 27, obj, c2jg), new C22691Apr(i, 25, obj), i, AbstractC22352AkD.A04(AbstractC42038JuL.A00(c479229a, EnumC40024Iyo.A0O)), z, zA1P));
            i = i2;
        }
        return arrayListA1R;
    }

    public static Object A09(C22534AnD c22534AnD) {
        if (AbstractC22360AkL.A1X((C1075453g) c22534AnD.A00) && AbstractC22354AkF.A0w(c22534AnD.A03) == EnumC25902CJa.A03 && ((C25114Bqh) c22534AnD.A04).A08 == EnumC25902CJa.A02) {
            ((C120855mo) c22534AnD.A01).A01(0, 0);
        }
        C1075453g c1075453g = (C1075453g) c22534AnD.A03;
        if ((AbstractC22352AkD.A0m(c1075453g) == EnumC25902CJa.A03 || AbstractC22352AkD.A0m(c1075453g) == EnumC25902CJa.A04) && ((C25114Bqh) c22534AnD.A04).A08 == EnumC25902CJa.A02) {
            C0M4 c0m4 = ((C273418w) c22534AnD.A02).A00;
            C273418w.A0C(((C27185CqG) c0m4.get()).A01).markerPoint(913384463, "music_songs_populated");
            C27185CqG c27185CqG = (C27185CqG) c0m4.get();
            C273418w.A0C(c27185CqG.A01).markerEnd(913384463, c27185CqG.A00);
        }
        c1075453g.A01(((C25114Bqh) c22534AnD.A04).A08);
        return null;
    }

    public static Object A0A(C22534AnD c22534AnD) {
        AbstractC22352AkD.A1R(c22534AnD.A02);
        C78 c78 = (C78) c22534AnD.A04;
        A28 a28 = (A28) C273418w.A0D(c78.A06);
        FbUserSession fbUserSession = (FbUserSession) c22534AnD.A01;
        a28.A02(fbUserSession, AbstractC93734aB.A0B(c78.A00));
        C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(c78.A04);
        SharedAlbumArgs sharedAlbumArgs = c78.A07;
        ThreadKey threadKey = sharedAlbumArgs.A01;
        List list = (List) c22534AnD.A03;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18N.A1R(arrayListA1R, Long.parseLong(AnonymousClass001.A0h(it)));
        }
        List list2 = (List) c22534AnD.A00;
        long j = sharedAlbumArgs.A00;
        C24750yX.A0I(fbUserSession, threadKey);
        C24750yX.A0G(list2, 3);
        C22470AmA.A03(EnumC26024CNy.ALBUM_VIEWER_SELECT, EnumC26018CNs.ALBUM_VIEWER, threadKey, c22470AmAA0Y, "click", "button_remove", arrayListA1R, list2, j);
        return C0Es.A00;
    }

    public static Object A0B(C22534AnD c22534AnD) {
        C38506INz c38506INz = (C38506INz) c22534AnD.A04;
        int i = c38506INz.A01;
        List list = (List) c22534AnD.A03;
        int size = i < list.size() ? ((C39451IpF) list.get(i)).A01.size() : 0;
        C2JG c2jg = (C2JG) c22534AnD.A01;
        if (AbstractC165627oS.A08(c2jg) != i || AbstractC165627oS.A08((C2JG) c22534AnD.A02) != size) {
            ((C2JG) c22534AnD.A00).A05(new C36646Hav(19, c38506INz, list));
            c2jg.A05(new C43983Koa(c38506INz, 8));
            ((C2JG) c22534AnD.A02).A05(new C22397Akx(size, 26));
        }
        return AbstractC165627oS.A0S(40);
    }

    public static Object A0C(C22534AnD c22534AnD) {
        C27842D9h c27842D9h = C27842D9h.A00;
        C45441zC c45441zC = (C45441zC) c22534AnD.A01;
        C45441zC c45441zC2 = (C45441zC) c22534AnD.A00;
        float fA00 = C18N.A00(c45441zC2.A00);
        C2JG c2jg = (C2JG) c22534AnD.A03;
        KA2 ka2A01 = C27842D9h.A01(new AccelerateDecelerateInterpolator(), c45441zC, new KA6(c2jg, 3), fA00, 150L);
        float fA002 = C18N.A00(c45441zC.A00);
        return new KA4(c27842D9h.A02(new KA5(new InterfaceC44551KyX[]{ka2A01, C27842D9h.A01(new AccelerateDecelerateInterpolator(), c45441zC2, new DJH(c45441zC, c45441zC2, (C45441zC) c22534AnD.A04, (C45441zC) c22534AnD.A02, c2jg), fA002, 150L)}), 500L));
    }

    public static Object A0D(C22534AnD c22534AnD) {
        String str;
        ThreadKey threadKey;
        C9YH c9yhA00;
        Integer num;
        AbstractC165607oQ.A1O((C41681s6) c22534AnD.A00);
        C181488gO c181488gO = (C181488gO) c22534AnD.A02;
        FbUserSession fbUserSession = (FbUserSession) c22534AnD.A01;
        Object obj = c22534AnD.A03;
        if (obj != C9YH.A03 && obj != C9YH.A04 && obj != C9YH.A02 && (str = c181488gO.A03.A1f) != null) {
            C273418w c273418wA00 = C273318u.A00(69321);
            ThreadSummary threadSummary = c181488gO.A05;
            if (threadSummary != null && (threadKey = threadSummary.A0i) != null && (c9yhA00 = C178648aZ.A00(c181488gO)) != null) {
                int iOrdinal = c9yhA00.ordinal();
                if (iOrdinal == 2) {
                    num = C0RG.A15;
                } else if (iOrdinal == 3) {
                    num = C0RG.A0j;
                }
                C273418w.A0G(c273418wA00);
                A2F.A00(fbUserSession, threadKey, num);
            }
            C1926696p c1926696p = (C1926696p) AbstractC29061Hl.A06(fbUserSession, 69324);
            C9YH c9yh = C9YH.A05;
            if (obj == c9yh) {
                c9yh = C9YH.A06;
            }
            c1926696p.A08(c9yh, str);
        }
        return C0Es.A00;
    }

    public static Object A0E(C22534AnD c22534AnD, int i) {
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Context contextA0C = AbstractC22353AkE.A0C(c22534AnD.A04);
                InterfaceC50855OfR interfaceC50855OfR = (InterfaceC50855OfR) c22534AnD.A01;
                C03R[] c03rArr = (C03R[]) c22534AnD.A03;
                return AbstractC26611Cgb.A00(contextA0C, interfaceC50855OfR, new HUP(18, c22534AnD.A00, c22534AnD.A02), (C03R[]) Arrays.copyOf(c03rArr, c03rArr.length));
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
            case 46:
            default:
                return A0F(c22534AnD, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A0B(c22534AnD);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ImagineCanvasParams imagineCanvasParams = (ImagineCanvasParams) c22534AnD.A00;
                Function1 function1 = (Function1) c22534AnD.A04;
                Function1 function12 = (Function1) c22534AnD.A03;
                C39570IrK c39570IrKA02 = AbstractC41823JoG.A02(imagineCanvasParams, (InterfaceC44183KsR) c22534AnD.A01, (Function0) c22534AnD.A02, C29649Dw4.A00, function1, function12);
                AbstractC41947JsH.A01 = c39570IrKA02;
                return c39570IrKA02;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Object obj = c22534AnD.A00;
                InterfaceC44183KsR interfaceC44183KsR = (InterfaceC44183KsR) c22534AnD.A01;
                Function1 function13 = (Function1) c22534AnD.A04;
                Function1 function14 = (Function1) c22534AnD.A03;
                Function0 function0 = (Function0) c22534AnD.A02;
                C18Q.A0J(0, obj, function13, function14, function0);
                C39645IsZ c39645IsZ = new C39645IsZ();
                AbstractC22362AkN.A19(c39645IsZ, "fragment_props", obj);
                c39645IsZ.A04 = function13;
                c39645IsZ.A03 = function14;
                c39645IsZ.A02 = function0;
                c39645IsZ.A01 = interfaceC44183KsR;
                return c39645IsZ;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A08(c22534AnD);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ImagineEditCanvasParams imagineEditCanvasParams = (ImagineEditCanvasParams) c22534AnD.A00;
                Function1 function15 = (Function1) c22534AnD.A04;
                Function1 function16 = (Function1) c22534AnD.A03;
                C39571IrL c39571IrLA01 = AbstractC41825JoI.A01(imagineEditCanvasParams, (InterfaceC44183KsR) c22534AnD.A01, (Function0) c22534AnD.A02, function15, function16);
                JJR.A00 = c39571IrLA01;
                return c39571IrLA01;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A01(c22534AnD);
            case 44:
                return A02(c22534AnD);
            case 47:
                return null;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return A04(c22534AnD);
        }
    }

    public static Object A0F(C22534AnD c22534AnD, int i) {
        switch (i) {
            case 0:
                AbstractC93764aE.A13(c22534AnD.A01, c22534AnD.A00, null);
                throw C0RU.createAndThrow();
            case 1:
                return Boolean.valueOf(C1075053c.A01().ATM(null, (ContextChain) c22534AnD.A01, null, ((C37190Hk8) c22534AnD.A04).A03, (C1075753k) c22534AnD.A03, null, (InterfaceC60151UAv) c22534AnD.A02, c22534AnD.A00));
            default:
                C39705ItX c39705ItX = C39705ItX.A00;
                LinkConnectionJob linkConnectionJob = (LinkConnectionJob) c22534AnD.A04;
                String str = linkConnectionJob.A0E;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("[session=");
                sbA0k.append(c22534AnD.A02);
                c39705ItX.mo3i(str, AnonymousClass001.A0e("] Link setup detached, likely because the socket was abruptly closed", sbA0k));
                BT8 bt8 = new BT8(C0RG.A0C, "Airshield link setup was detached, meaning the DataX service was unregistered, likely because the socket was abruptly closed", 2);
                if (((AtomicBoolean) c22534AnD.A01).compareAndSet(false, true)) {
                    LinkConnectionJob.A02(bt8, linkConnectionJob, (InterfaceC44567Kyn) c22534AnD.A03, (InterfaceC09350Kg) c22534AnD.A00);
                }
                return C0Es.A00;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Function0 c22532AnB;
        int i;
        AbstractC187088rA abstractC187088rAA01;
        ViewOnFocusChangeListenerC22900AtY viewOnFocusChangeListenerC22900AtY;
        C1GB c1gbA05;
        int i2 = this.f958$t;
        switch (i2) {
            case 2:
                C45441zC c45441zC = (C45441zC) this.A02;
                if (c45441zC != null) {
                    ((Function2) ((C0K0) this.A04)).invoke(this.A00, this.A01);
                    C03G c03g = (C03G) this.A03;
                    Object obj = c03g.element;
                    if (obj != null) {
                        c45441zC.A01.remove(obj);
                    }
                    c03g.element = null;
                }
                return C0Es.A00;
            case 3:
                KAO kao = new KAO((InterfaceC44258Ktf) this.A03, (JXF) this.A01, (Function2) this.A02, (C08R) this.A04);
                C27557CxW c27557CxW = (C27557CxW) this.A00;
                c27557CxW.A09.A01(kao);
                c22532AnB = new C22532AnB(5, c27557CxW, kao);
                return AbstractC22352AkD.A0K(c22532AnB);
            case 4:
                return A0C(this);
            case 5:
                C2JG c2jg = (C2JG) this.A01;
                Object objA00 = c2jg.A00();
                C24820Blx c24820Blx = (C24820Blx) this.A04;
                String str = c24820Blx.A07;
                if (!C24750yX.areEqual(objA00, str)) {
                    ((C2JG) this.A02).A05(Dy9.A00);
                    ((C2JG) this.A00).A05(C29767DyA.A00);
                    D8T.A01((D8T) this.A03, str, C17700kr.A00);
                    c2jg.A05(C29967E3i.A00(c24820Blx, 37));
                }
                i = 6;
                c22532AnB = new C8sD(i);
                return AbstractC22352AkD.A0K(c22532AnB);
            case 6:
                Object obj2 = this.A00;
                if (obj2 instanceof FragmentActivity) {
                    Context context = (Context) this.A01;
                    ThreadKey threadKey = (ThreadKey) this.A03;
                    D8g.A00(context, threadKey, new C22419AlJ(11, this.A04, context, obj2, this.A02, threadKey));
                }
                return C0Es.A00;
            case 7:
                return A07(this);
            case 8:
                return A05(this);
            case 9:
                C30405ELp.A00((FbUserSession) this.A01, (InterfaceC36389HQo) this.A00, (C30405ELp) this.A04, (QuickReplyItem) this.A02, (ThreadKey) this.A03);
                return C0Es.A00;
            case 10:
                ((C34820Gfu) this.A03).DDQ();
                GEf.A01((Context) this.A01, (C31737Erc) this.A00);
                return C0Es.A00;
            case 11:
                D3S.A00((D3S) this.A04, (Message) this.A01, (MediaMessageItem) this.A03, (NavigationTrigger) this.A02, false);
                return C0Es.A00;
            case 12:
                ILW ilw = (ILW) this.A04;
                C2JG c2jg2 = (C2JG) this.A01;
                C1075453g c1075453g = (C1075453g) this.A02;
                C27144Cpb c27144Cpb = new C27144Cpb(C0RG.A00, C18P.A03(ilw.A01));
                c2jg2.A03(c27144Cpb);
                c1075453g.A01(c27144Cpb);
                C120855mo c120855mo = (C120855mo) this.A00;
                c120855mo.A04(new C22419AlJ(20, ilw, c2jg2, c120855mo, c1075453g, this.A03));
                c22532AnB = new C29674DwT(c120855mo, 42);
                return AbstractC22352AkD.A0K(c22532AnB);
            case 13:
                ((C143036mS) this.A00).A0M(AbstractC22354AkF.A03(this.A01), (C0X0) this.A02, C2ON.A0T, ((C21198ACc) this.A04).A03, new C22382Aki(this.A03, 48), C29380Drh.A00);
                return C0Es.A00;
            case 14:
                UserKey userKey = (UserKey) this.A03;
                if (userKey != null) {
                    ((C2BR) this.A00).A00(AbstractC165617oR.A09(this.A02), ((C31969EwZ) this.A04).A01, userKey).A02(new DM3(this.A01, 4));
                }
                i = 21;
                c22532AnB = new C8sD(i);
                return AbstractC22352AkD.A0K(c22532AnB);
            case 15:
                InterfaceC30122E9i interfaceC30122E9i = (InterfaceC30122E9i) this.A03;
                if (interfaceC30122E9i != null) {
                    interfaceC30122E9i.CcV(false);
                    interfaceC30122E9i.C7A(C1CQ.OUTGOING_REQUEST);
                }
                D9W.A01((FbUserSession) this.A02, C1CQ.OUTGOING_REQUEST, (User) this.A04);
                E81 e81 = (E81) this.A00;
                if (e81 != null) {
                    e81.BoH(true);
                }
                return C0Es.A00;
            case 16:
                InterfaceC30122E9i interfaceC30122E9i2 = (InterfaceC30122E9i) this.A03;
                if (interfaceC30122E9i2 != null) {
                    interfaceC30122E9i2.CcV(false);
                    interfaceC30122E9i2.C7A(C1CQ.CAN_REQUEST);
                }
                D9W.A01((FbUserSession) this.A02, C1CQ.CAN_REQUEST, (User) this.A04);
                E81 e812 = (E81) this.A00;
                if (e812 != null) {
                    e812.BoH(false);
                }
                return C0Es.A00;
            case 17:
                return A0A(this);
            case 18:
                return A0D(this);
            case 19:
                return A03(this);
            case 20:
                return A09(this);
            case 21:
                return A06(this);
            case 22:
                return new DJP((C27541Cwy) this.A00, (C1075453g) this.A02, (C1075453g) this.A01, (C25176Brh) this.A04, (List) this.A03);
            case 23:
                return A00(this);
            case 24:
                if (((C0BN) this.A01).element) {
                    TextView textView = (TextView) this.A04;
                    C22899AtX c22899AtX = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX == null) {
                        throw AnonymousClass001.A0O();
                    }
                    textView.setKeyListener(c22899AtX.A0H);
                }
                Object obj3 = ((C03G) this.A03).element;
                if (obj3 != null && (viewOnFocusChangeListenerC22900AtY = (ViewOnFocusChangeListenerC22900AtY) this.A02) != null) {
                    viewOnFocusChangeListenerC22900AtY.A00.remove(obj3);
                }
                return C0Es.A00;
            case 25:
                return ((C36651i7) this.A04).A03((C36771iL) this.A02, (ImmutableList) this.A03, ((N1n) this.A00).A00);
            case 26:
                ((InterfaceC22032AeU) this.A01).onDismiss();
                C209489xe c209489xe = (C209489xe) this.A02;
                c209489xe.A05.CEn((C41681s6) this.A00, (C6BA) this.A04, c209489xe, (InterfaceC21908AcS) this.A03);
                return C0Es.A00;
            case 27:
                D1D.A01((C4H5) this.A01, (InterfaceC30135E9v) this.A02, (COS) this.A04, (InterfaceC30059E6w) this.A03);
                return C0Es.A00;
            case 28:
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                C140626hx c140626hx = (C140626hx) this.A03;
                return new AN7(fbUserSession, (ThreadKey) this.A04, migColorScheme, c140626hx.Amx(), c140626hx.Af7(), (InterfaceC22078AfE) AbstractC22353AkE.A0t(this.A01));
            case 29:
                return new AN5((MigColorScheme) this.A00, ((C140626hx) this.A04).Amx(), (C2YN) this.A03, (InterfaceC22078AfE) AbstractC22353AkE.A0t(this.A02), (InterfaceC22193AhM) this.A01);
            case 30:
                ((LiveData) this.A02).setValue(((Function3) this.A00).invoke(((LiveData) this.A01).getValue(), ((LiveData) this.A03).getValue(), ((LiveData) this.A04).getValue()));
                return C0Es.A00;
            case 31:
                C94M c94m = (C94M) this.A04;
                C479229a c479229a = (C479229a) this.A03;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                C22726AqW c22726AqW = (C22726AqW) this.A00;
                Object obj4 = this.A02;
                long j = C94M.A0F;
                if (c22726AqW.A07) {
                    C29X c29xA00 = AbstractC120875mq.A00(C29X.A02, 0.0f);
                    C41681s6 c41681s6 = c479229a.A06;
                    C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                    C26T c26tA0Y = AbstractC165607oQ.A0Y(C94M.A05(fbUserSession2, c2h4A0V, c94m), c41681s6, c2h4A0V, c29xA00);
                    C2GD c2gd = C2GD.ABSOLUTE;
                    Integer num = C0RG.A0Y;
                    C29X c29xA01 = C61692qy.A01(null, num, c2gd, 1);
                    long jA04 = AbstractC165617oR.A04();
                    Integer num2 = C0RG.A0C;
                    C29X c29xA002 = C61682qx.A00(c29xA01, num2, 1, jA04);
                    Integer num3 = C0RG.A0N;
                    C29X c29xA0V = AbstractC22362AkN.A0V(C61682qx.A00(c29xA002, num3, 1, jA04), AbstractC165607oQ.A0s(num, 1, jA04), 1, jA04);
                    C45441zC c45441zC2 = c22726AqW.A03;
                    Integer num4 = C0RG.A1G;
                    C29X c29xA0O = AbstractC22359AkK.A0O(c45441zC2, c29xA0V, num4);
                    Integer num5 = C0RG.A1O;
                    C29X c29xA0O2 = AbstractC22359AkK.A0O(c45441zC2, c29xA0O, num5);
                    C45441zC c45441zC3 = c22726AqW.A02;
                    Integer num6 = C0RG.A00;
                    C29X c29xA0O3 = AbstractC22359AkK.A0O(c45441zC3, c29xA0O2, num6);
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                    AbstractC22353AkE.A1K(c2h4A0V2.A00, c2h4A0V2, C61692qy.A01(AbstractC165647oU.A0Q(null, C0RG.A01, num6, 33.333332f, 0), num6, obj4, 2));
                    C26T c26tA07 = C2H5.A07(c41681s6, c2h4A0V2, c29xA0O3);
                    C29X c29xA003 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num, c2gd, 1), num2, 1, jA04), num3, 1, jA04);
                    C45441zC c45441zC4 = c22726AqW.A00;
                    C29X c29xA0O4 = AbstractC22359AkK.A0O(c22726AqW.A01, AbstractC22359AkK.A0O(c45441zC4, AbstractC22359AkK.A0O(c45441zC4, c29xA003, num4), num5), C0RG.A03);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
                    C26T c26tA0Y2 = AbstractC165607oQ.A0Y(C94M.A05(fbUserSession2, c2h4A0V3, c94m), c41681s6, c2h4A0V3, c29xA0O4);
                    C29X c29xA012 = C61692qy.A01(null, num, C2GD.RELATIVE, 1);
                    C2H4 c2h4A0O = AbstractC22360AkL.A0O(c26tA0Y, c41681s6);
                    c2h4A0O.A00(c26tA07);
                    c1gbA05 = AbstractC165607oQ.A0Y(c26tA0Y2, c41681s6, c2h4A0O, c29xA012);
                } else {
                    c1gbA05 = C94M.A05(fbUserSession2, c479229a, c94m);
                }
                if (!c22726AqW.A08) {
                    return c1gbA05;
                }
                C29X c29xA004 = AbstractC120875mq.A00(C29X.A02, 0.0f);
                C41681s6 c41681s62 = c479229a.A06;
                return C2H5.A0F(c41681s62, AbstractC22360AkL.A0O(c1gbA05, c41681s62), c29xA004);
            case 32:
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) this.A02;
                AbstractC187958sr abstractC187958sr = (AbstractC187958sr) this.A03;
                Capabilities capabilities = (Capabilities) this.A00;
                if (abstractC187958sr != null && (abstractC187088rAA01 = abstractC187958sr.A01(capabilities, abstractC187088rA)) != null) {
                    abstractC187088rA = abstractC187088rAA01;
                }
                return abstractC187088rA.B09(C130946Dy.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C1075453g c1075453g2 = (C1075453g) this.A03;
                Timer timer = new Timer();
                timer.scheduleAtFixedRate(new C28981Djz((C273418w) this.A00, (C479229a) this.A02, c1075453g2, (C2JG) this.A01, (C9NT) this.A04), 0L, 1000L);
                c1075453g2.A01(timer);
                c22532AnB = new C187658sI(c1075453g2, 32);
                return AbstractC22352AkD.A0K(c22532AnB);
            case 34:
                boolean zBc3 = AbstractC40851qU.A01.Bc3();
                try {
                    if (zBc3) {
                        try {
                            AbstractC40851qU.A01("WarmupSignals:render");
                        } catch (Exception e) {
                            AbstractC36971HgL.A00((C118825ig) this.A00, "WarmupSignals", "Failed to begin warmup signals render", e);
                            if (zBc3) {
                                AbstractC40851qU.A00();
                                break;
                            }
                        }
                    }
                    C18Q.A0W((C118825ig) this.A00, (HTZ) this.A03, (HYN) this.A01);
                    C24750yX.A0G(null, 0);
                    throw C0RU.createAndThrow();
                } finally {
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 44:
            default:
                return A0E(this, i2);
            case 36:
                C2JG c2jg3 = (C2JG) this.A02;
                c2jg3.A01();
                IPS ips = (IPS) this.A04;
                boolean z = ips.A03;
                C41870Jqq c41870Jqq = (C41870Jqq) this.A01;
                if (z) {
                    C41870Jqq.A01("aymh_create_new_account");
                } else {
                    c41870Jqq.A02("sign_up_button_clicked", "", C05A.A0E());
                }
                IPS.A05((C2H4) this.A03, ips, (C41968Jsf) this.A00, ips.A02, new C43748KkW(c2jg3, 9));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((Function1) this.A01).invoke(C42781KLe.A00);
                C41681s6 c41681s63 = ((C2H4) this.A03).A00;
                C41744Jmp c41744Jmp = (C41744Jmp) this.A00;
                Object obj5 = this.A04;
                Object obj6 = this.A02;
                AbstractC36487HVf.A00(c41681s63, c41744Jmp, null, null, null, new C43752Kka(31, obj6, obj5), new C43752Kka(32, obj6, obj5), new C43752Kka(33, obj6, obj5), null, null, null, C29654Dw9.A00, 0.0f, 0, 0, 17, true);
                return C0Es.A00;
            case 45:
                ((C2JG) this.A00).A02();
                ((C1075453g) this.A02).A01(0);
                ((C2JG) this.A03).A05(E3R.A00);
                return C0Es.A00;
            case 46:
                c22532AnB = new C22534AnD(45, this.A00, this.A01, this.A03, this.A04, this.A02);
                return AbstractC22352AkD.A0K(c22532AnB);
        }
    }
}
