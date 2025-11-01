package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.52Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C52Q implements C4GX {
    public boolean A00;
    public boolean A01;
    public final Context A02;
    public final C105014wG A03;
    public final C0M4 A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C52R A0A;
    public final List A0B;
    public final List A0C;
    public final List A0D;
    public final AtomicBoolean A0E;
    public final Rect A0F;
    public volatile WeakReference A0G;

    public C52Q(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A06 = C273518x.A00(114725);
        this.A0D = new ArrayList();
        this.A0B = new ArrayList();
        this.A0C = new ArrayList();
        this.A07 = C273518x.A00(16833);
        this.A09 = C273518x.A00(66885);
        this.A05 = C273518x.A00(49291);
        this.A08 = C273518x.A00(16431);
        this.A0F = new Rect();
        this.A0E = new AtomicBoolean(false);
        C52R c52r = (C52R) C272118f.A01(49274);
        C105014wG c105014wG = (C105014wG) C272118f.A01(114727);
        this.A04 = C27791Ba.A00(context, 114762);
        C27791Ba.A00(context, 147526);
        if (AnonymousClass039.A00(this.A02, Activity.class) != null) {
            C0M4 c0m4 = this.A06.A00;
            ((C52U) c0m4.get()).A03.add(new C52V(this));
            ((C52U) c0m4.get()).A05(this);
        }
        this.A00 = false;
        this.A0A = c52r;
        this.A03 = c105014wG;
    }

    public static final ArrayList A00(C52Q c52q, List list) {
        C0M4 c0m4 = c52q.A07.A00;
        if (((C57832iR) c0m4.get()).A01 || !((C57832iR) c0m4.get()).A00()) {
            C6F1.A00(list);
        }
        return new ArrayList(list);
    }

    private final void A01() {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310899067455185L)) {
            synchronized (this) {
                A02();
            }
        } else {
            A02();
        }
        int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595758472760157L);
        Object obj = this.A08.A00.get();
        if (iAxI > 0) {
            ((ScheduledExecutorService) obj).schedule(new RO9(this), iAxI, TimeUnit.MILLISECONDS);
        } else {
            ((Executor) obj).execute(new RunnableC51174OlZ(this));
        }
    }

    private final void A02() {
        Iterator it = A00(this, this.A0C).iterator();
        while (it.hasNext()) {
            RichVideoPlayer richVideoPlayer = (RichVideoPlayer) ((Reference) it.next()).get();
            if (richVideoPlayer != null) {
                richVideoPlayer.A0I();
            }
        }
        this.A0G = null;
    }

    private final void A03() {
        if (!C18N.A1X(C1CO.A08(), 36310899067455185L)) {
            A04();
        } else {
            synchronized (this) {
                A04();
            }
        }
    }

    private final void A04() {
        VideoPlayerParams videoPlayerParams;
        C0M4 c0m4 = this.A07.A00;
        if (((C57832iR) c0m4.get()).A01 || !((C57832iR) c0m4.get()).A00()) {
            Iterator it = A00(this, this.A0C).iterator();
            while (it.hasNext()) {
                RichVideoPlayer richVideoPlayer = (RichVideoPlayer) ((Reference) it.next()).get();
                if (richVideoPlayer != null) {
                    if (richVideoPlayer.A09 != null && !RichVideoPlayer.A08(richVideoPlayer, richVideoPlayer.A08)) {
                        C6J9 c6j9 = richVideoPlayer.A09;
                        if (c6j9 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C6J8 c6j8 = new C6J8(c6j9.A01);
                        c6j8.A03(c6j9);
                        int i = richVideoPlayer.A01;
                        if (i > 0 && richVideoPlayer.A05 != null) {
                            c6j8.A04(Integer.valueOf(i), "SeekPositionMsKey");
                        }
                        Integer num = richVideoPlayer.A0D;
                        Integer num2 = C0RG.A01;
                        if (num != num2) {
                            C6J1 c6j1 = new C6J1();
                            VideoPlayerParams videoPlayerParams2 = c6j9.A03;
                            C24750yX.A0B(videoPlayerParams2);
                            c6j1.A00(videoPlayerParams2);
                            c6j1.A1X = C18O.A1W(richVideoPlayer.A0D, C0RG.A00);
                            c6j8.A02 = new VideoPlayerParams(c6j1);
                            richVideoPlayer.A0D = num2;
                        }
                        c6j8.A02(c6j9.A02);
                        if (richVideoPlayer.B6N() == C6I3.A09) {
                            C273418w.A0G(richVideoPlayer.A0S);
                        }
                        RichVideoPlayer.A03(richVideoPlayer, c6j8.A01(), false, true);
                        ImageView imageViewA0F = richVideoPlayer.A0F();
                        if (imageViewA0F != null) {
                            imageViewA0F.setVisibility(0);
                            imageViewA0F.setAlpha(1.0f);
                        }
                        C51056OjJ c51056OjJ = richVideoPlayer.A05;
                        if (c51056OjJ != null) {
                            int i2 = richVideoPlayer.A01;
                            if (i2 > 0) {
                                EnumC105054wK enumC105054wK = EnumC105054wK.A08;
                                C6J9 c6j92 = richVideoPlayer.A08;
                                if (c6j92 == null || (videoPlayerParams = c6j92.A03) == null || !videoPlayerParams.A1a) {
                                    c51056OjJ.Cub(enumC105054wK, i2);
                                } else {
                                    c51056OjJ.A0G(enumC105054wK, i2);
                                }
                            }
                            float f = richVideoPlayer.A00;
                            if (f >= 0.0f && f <= 1.0d) {
                                c51056OjJ.A0F(EnumC105054wK.A24, f);
                            }
                        }
                        richVideoPlayer.A09 = null;
                        richVideoPlayer.A01 = 0;
                    }
                    if (richVideoPlayer.A0F && richVideoPlayer.A0E) {
                        richVideoPlayer.A0E = false;
                        richVideoPlayer.A0F = false;
                        if (richVideoPlayer.A0H) {
                            richVideoPlayer.ChJ(EnumC105054wK.A0w);
                        }
                    }
                    Iterator it2 = richVideoPlayer.A0G().A07.iterator();
                    while (it2.hasNext()) {
                        AbstractC36482HUz abstractC36482HUzA0s = AbstractC93734aB.A0s(it2);
                        if (abstractC36482HUzA0s.A0E) {
                            abstractC36482HUzA0s.A0J();
                        }
                    }
                }
            }
        }
    }

    public static final void A05(EnumC105054wK enumC105054wK, C52Q c52q, boolean z, boolean z2) {
        EnumC105054wK enumC105054wK2;
        RichVideoPlayer richVideoPlayer;
        C0M4 c0m4 = c52q.A09.A00;
        C4GG it = ((C131276Fw) c0m4.get()).A0B().iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C167227rv c167227rv = (C167227rv) it.next();
            C167327sI c167327sIA04 = c167227rv.A04();
            if (c167327sIA04 != null && !c167227rv.A0b && (!z2 || c167327sIA04.A1U())) {
                PlayerOrigin playerOriginB6J = c167327sIA04.B6J();
                if (playerOriginB6J != null) {
                    if (!playerOriginB6J.equals(PlayerOrigin.A0j) && !playerOriginB6J.equals(PlayerOrigin.A0B) && !playerOriginB6J.equals(new PlayerOrigin(EnumC131616Hn.A0H, "rooms_cowatch")) && !playerOriginB6J.equals(PlayerOrigin.A0o)) {
                        WeakReference weakReference = c52q.A0G;
                        if (weakReference != null && (richVideoPlayer = (RichVideoPlayer) weakReference.get()) != null) {
                            if (PlayerOrigin.A03.equals(richVideoPlayer.A0l)) {
                                String str = PlayerOrigin.A0C.A01;
                                if (str == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String str2 = playerOriginB6J.A01;
                                if (str.equals(str2)) {
                                    continue;
                                } else {
                                    String str3 = PlayerOrigin.A0D.A01;
                                    if (str3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    if (str3.equals(str2)) {
                                    }
                                }
                            }
                        }
                        if (!playerOriginB6J.equals(new PlayerOrigin(EnumC131616Hn.A0G, "fb_shorts_in_stories_reshare_sticker")) && (enumC105054wK != (enumC105054wK2 = EnumC105054wK.A2Y) || !playerOriginB6J.equals(new PlayerOrigin(EnumC131616Hn.A1I, "messenger_reels_player")))) {
                            if (!enumC105054wK.equals(enumC105054wK2) || !playerOriginB6J.equals(new PlayerOrigin(EnumC131616Hn.A1J, "viewer_rvp"))) {
                            }
                        }
                    }
                }
                if (c167327sIA04.B6L().A00()) {
                    c167327sIA04.Cgd(enumC105054wK);
                    if (EnumC105054wK.A0w == enumC105054wK) {
                        c0m4.get();
                    }
                    if (z) {
                        c52q.A0B.add(AbstractC93734aB.A1C(c167327sIA04));
                    }
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.52Q) */
    public static final synchronized void A06(EnumC105054wK enumC105054wK, C52Q c52q, boolean z, boolean z2) {
        List list;
        C6IX c6ixB6L;
        synchronized (c52q) {
            ArrayList arrayListA00 = A00(c52q, c52q.A0C);
            if (z2) {
                list = c52q.A0D;
                ListIterator listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    RichVideoPlayer richVideoPlayer = (RichVideoPlayer) ((WeakReference) listIterator.next()).get();
                    if (richVideoPlayer != null && richVideoPlayer.A0V()) {
                        listIterator.remove();
                    }
                }
                ListIterator listIterator2 = c52q.A0B.listIterator();
                while (listIterator2.hasNext()) {
                    C167327sI c167327sI = (C167327sI) ((WeakReference) listIterator2.next()).get();
                    if (c167327sI != null && c167327sI.A1U()) {
                        listIterator2.remove();
                    }
                }
            } else {
                list = c52q.A0D;
                list.clear();
                c52q.A0B.clear();
            }
            Iterator it = arrayListA00.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                RichVideoPlayer richVideoPlayer2 = (RichVideoPlayer) weakReference.get();
                if (richVideoPlayer2 != null && richVideoPlayer2.B5z() != null && (!z2 || richVideoPlayer2.A0V())) {
                    L6Q l6qB5z = richVideoPlayer2.B5z();
                    if (l6qB5z != null && (c6ixB6L = l6qB5z.B6L()) != null && c6ixB6L.A00()) {
                        richVideoPlayer2.Cgd(enumC105054wK);
                        if (z) {
                            list.add(weakReference);
                        }
                    }
                }
            }
            A05(enumC105054wK, c52q, z, z2);
            c52q.A0G = null;
        }
    }

    private final void A07(boolean z) {
        C89L c89l;
        C4GG c4ggA0e = C18N.A0e(((C131276Fw) C273418w.A0D(this.A09)).A0B());
        while (c4ggA0e.hasNext()) {
            C167327sI c167327sIA04 = ((C167227rv) c4ggA0e.next()).A04();
            if (c167327sIA04 != null && (c89l = c167327sIA04.A08) != null) {
                c89l.Bo8(z);
            }
        }
    }

    @Override // p000X.C4GX
    public int B7X() {
        return 0;
    }

    @Override // p000X.C4GX
    public void Bnp(Activity activity) {
        ((C190978yv) this.A04.get()).A00();
    }

    @Override // p000X.C4GX
    public void C03(Activity activity) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4GX
    public void CJK(Activity activity) {
        C24750yX.A0G(activity, 0);
        boolean zIsInPictureInPictureMode = activity.isInPictureInPictureMode();
        this.A01 = zIsInPictureInPictureMode;
        if (!zIsInPictureInPictureMode) {
            ((C52U) this.A06.A00.get()).A06(this);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(activity, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            A01();
            this.A0E.set(true);
            C190978yv c190978yv = (C190978yv) this.A04.get();
            ((Executor) c190978yv.A01.A00.get()).execute(new C91N(c190978yv));
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312995032996174L)) {
            A07(false);
        }
    }

    @Override // p000X.C4GX
    public void CQZ(Activity activity) {
        C24750yX.A0G(activity, 0);
        if (!this.A01) {
            this.A0E.set(false);
            ((C190978yv) this.A04.get()).A00();
            AbstractC93754aD.A13(activity);
            A03();
            ((C52U) C273418w.A0D(this.A06)).A05(this);
        }
        this.A01 = false;
        if (C18N.A1X(C1CO.A08(), 36312995032996174L)) {
            A07(true);
        }
    }

    @Override // p000X.C4GX
    public void CVj(Activity activity) {
        C24750yX.A0G(activity, 0);
        if (this.A01) {
            ((C190978yv) this.A04.get()).A00();
            AbstractC93754aD.A13(activity);
            A03();
            ((C52U) C273418w.A0D(this.A06)).A05(this);
        }
    }

    @Override // p000X.C4GX
    public void CWu(Activity activity) {
        C24750yX.A0G(activity, 0);
        if (this.A01) {
            ((C52U) C273418w.A0D(this.A06)).A06(this);
            AbstractC93754aD.A13(activity);
            A01();
            C190978yv c190978yv = (C190978yv) this.A04.get();
            C273418w.A0E(c190978yv.A01).execute(new C91N(c190978yv));
        }
    }
}
