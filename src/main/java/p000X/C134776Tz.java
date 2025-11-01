package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134776Tz extends C79Z implements InterfaceC162527is {
    public Context A00;
    public View A01;
    public LifecycleOwner A02;
    public MenuDialogFragment A03;
    public MigColorScheme A04;
    public boolean A05;
    public final FbUserSession A06;
    public final C0M4 A07;
    public final C0M4 A08 = new C271918d(100646);
    public final C0M4 A09 = new C271818c(65727);
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final C0M4 A0N;
    public final C0M4 A0O;
    public final InterfaceC187048r6 A0P;
    public final InterfaceC162517ir A0Q;
    public final InterfaceC141096ir A0R;
    public final InterfaceC164467mE A0S;
    public final C6U0 A0T;
    public final C6U6 A0U;
    public final InterfaceC165037nE A0V;
    public final InterfaceC163717ku A0W;
    public final InterfaceC1519378y A0X;
    public final Executor A0Y;
    public final Context A0Z;
    public final Context A0a;
    public final C0M4 A0b;
    public final C0M4 A0c;
    public final C0M4 A0d;
    public final C0M4 A0e;
    public final C0M4 A0f;
    public final C0M4 A0g;
    public final C0M4 A0h;
    public final C0M4 A0i;
    public final C0M4 A0j;
    public final C0M4 A0k;
    public final C0M4 A0l;
    public final C0M4 A0m;
    public final C0M4 A0n;
    public final C0M4 A0o;
    public final C0M4 A0p;
    public final C0M4 A0q;
    public final C0M4 A0r;
    public final C6U2 A0s;
    public final C6U4 A0t;
    public final InterfaceC164577mQ A0u;
    public final InterfaceC162607j0 A0v;
    public final InterfaceC163727kv A0w;

    /* JADX WARN: Type inference failed for: r0v37, types: [X.6U4] */
    public C134776Tz(final Context context, LifecycleOwner lifecycleOwner, final FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC162517ir interfaceC162517ir, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, EAJ eaj, InterfaceC163717ku interfaceC163717ku, InterfaceC164577mQ interfaceC164577mQ, InterfaceC162607j0 interfaceC162607j0, InterfaceC163727kv interfaceC163727kv, InterfaceC1519378y interfaceC1519378y) {
        Context contextA00 = FbInjector.A00();
        this.A0Z = contextA00;
        this.A0O = new C271818c(16398);
        this.A0f = new C271918d(100950);
        this.A0d = new C271918d(69453);
        C271918d c271918d = new C271918d(100588);
        C271918d c271918d2 = new C271918d(100589);
        this.A0r = new C271918d(69427);
        this.A0K = new C271918d(163905);
        C271918d c271918d3 = new C271918d(68288);
        this.A0A = new C271818c(67424);
        this.A0e = new C271918d(148189);
        this.A0q = new C271918d(148044);
        this.A0E = new C271818c(67605);
        this.A07 = new C271918d(67868);
        this.A0g = new C271818c(65648);
        this.A0b = new C271818c(82426);
        this.A0p = new C271818c(67757);
        this.A0C = new C271918d(68588);
        this.A0o = new C271818c(68201);
        this.A0m = new C271918d(100590);
        this.A0G = new C271918d(68380);
        this.A0h = new C271818c(16759);
        this.A0Y = (Executor) C272118f.A01(16398);
        this.A04 = LightColorScheme.A00();
        this.A0i = new C271918d(68007);
        this.A0T = new C6U0(this);
        this.A05 = false;
        this.A0a = context;
        this.A0B = new C271918d(context, 67008);
        this.A0l = new C271918d(context, 100952);
        this.A0D = new C271918d(69425);
        this.A0L = new C271918d(69426);
        this.A0j = new C271918d(100436);
        this.A0k = new C271918d(context, 100951);
        this.A0c = new C271918d(context, 100587);
        c271918d.get();
        this.A0s = new C6U2(fbUserSession, context);
        c271918d2.get();
        this.A0t = new InterfaceC22216Aht(fbUserSession, context) { // from class: X.6U4
            public final C273418w A03;
            public final Context A04;
            public final FbUserSession A05;
            public final C273418w A01 = C273518x.A00(16710);
            public final C273418w A00 = C273318u.A00(100646);
            public final C273418w A02 = C273318u.A00(83174);

            {
                this.A04 = context;
                this.A05 = fbUserSession;
                this.A03 = C273318u.A01(context, 98730);
            }

            @Override // p000X.InterfaceC22216Aht
            public MenuDialogItem AK6(Context context2, Parcelable parcelable, Message message, String str) {
                GSX gsx = new GSX();
                gsx.A02 = FN2.A0d.f1747id;
                gsx.A04 = parcelable;
                gsx.A03 = 2132018115;
                gsx.A01 = ((C45761zk) C273418w.A0D(this.A01)).A04(EnumC34131dQ.A7S);
                gsx.A00 = C01872._name_removed__res_0x7f1802b7;
                gsx.A06 = "rename_album";
                return new MenuDialogItem(gsx);
            }

            @Override // p000X.InterfaceC22216Aht
            public String Ach() {
                return "CLick on Menu Item: Rename album";
            }

            @Override // p000X.InterfaceC22216Aht
            public FN2 Auk() {
                return FN2.A0d;
            }

            @Override // p000X.InterfaceC22216Aht
            public boolean CEj(Context context2, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir2, InterfaceC165037nE interfaceC165037nE2, MigColorScheme migColorScheme, boolean z) {
                C118265hN c118265hNBG0;
                C118275hO c118275hOA0y;
                C118285hP c118285hPA11;
                C18O.A1P(view, 1, message);
                ((C34360GJv) C273418w.A0D(this.A00)).A01(FN2.A0d.name());
                ThreadKey threadKey = message.A0V;
                if (threadKey == null) {
                    return false;
                }
                InterfaceC22304AjR interfaceC22304AjR = message.A09;
                if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || (c118285hPA11 = c118275hOA0y.A11()) == null) {
                    return true;
                }
                String strA0q = c118285hPA11.A0q();
                String strA0t = c118285hPA11.A0t(-815576439);
                if (strA0t == null || strA0q == null) {
                    return true;
                }
                SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(threadKey, C0RG.A01, strA0q, Long.parseLong(strA0t));
                C27612Cya c27612Cya = new C27612Cya(view, sharedAlbumArgs);
                C22470AmA c22470AmA = (C22470AmA) C273418w.A0D(this.A02);
                ThreadKey threadKey2 = sharedAlbumArgs.A01;
                long j = sharedAlbumArgs.A00;
                C24750yX.A0G(threadKey2, 0);
                C22470AmA.A06(EnumC26024CNy.ALBUM_VIEWER_GRID, threadKey2, c22470AmA, AbstractC22351AkC.A00(599), "click", null, j);
                c27612Cya.A00(AbstractC93734aB.A0B(view), this.A05, strA0q);
                return true;
            }

            @Override // p000X.InterfaceC22216Aht
            public boolean D8k(Context context2, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
                C2A9 c2a9A04;
                C24750yX.A0G(message, 1);
                if (!z && (c2a9A04 = message.A04()) != C2A9.A0M && c2a9A04 != C2A9.A0A && C2A7.A0t(message)) {
                    if (((C32869Fdh) C273418w.A0D(this.A03)).A00(this.A05, message.A0V, threadSummary)) {
                        return true;
                    }
                }
                return false;
            }
        };
        this.A0n = new C271918d(context, 100953);
        this.A00 = context;
        this.A0H = new C271918d(67786);
        this.A0M = new C271918d(context, 81979);
        this.A0N = new C271918d(context, 68195);
        this.A0F = new C27801Bb(context, 68367);
        this.A0I = new C27801Bb(context, 66930);
        this.A0J = new C27801Bb(context, 66931);
        interfaceC163697ks.Cm5(this);
        this.A0V = interfaceC165037nE;
        this.A0R = interfaceC141096ir;
        this.A0X = interfaceC1519378y;
        this.A0Q = interfaceC162517ir;
        this.A0S = interfaceC164467mE;
        this.A0w = interfaceC163727kv;
        this.A0W = interfaceC163717ku;
        this.A0u = interfaceC164577mQ;
        this.A0v = interfaceC162607j0;
        InterfaceC187048r6 interfaceC187048r6BJM = eaj.BJM();
        this.A0P = interfaceC187048r6BJM;
        c271918d3.get();
        this.A0U = new C6U6(context, fbUserSession, interfaceC187048r6BJM);
        this.A04 = (MigColorScheme) AbstractC272018e.A07(contextA00, 66203);
        this.A06 = fbUserSession;
        this.A02 = lifecycleOwner;
    }

    private ImmutableList A00(Message message) {
        ThreadKey threadKey = message.A0V;
        if (threadKey != null && threadKey.A17()) {
            this.A0b.get();
            FbUserSession fbUserSession = this.A06;
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36321503335171728L) || C18N.A1X(C1CO.A09(this.A0o), 36321688018831354L)) {
                boolean z = C7a1.A00(fbUserSession, message, false) || C7a1.A01(fbUserSession, threadKey);
                if (message.A0U != null) {
                    C0M4 c0m4 = this.A0p;
                    c0m4.get();
                    if (C113005Rn.A00(fbUserSession) && C18N.A1X(C1CO.A09(c0m4), 36321657954322390L)) {
                        return z ? InterfaceC22273Ait.A08 : InterfaceC22273Ait.A06;
                    }
                }
                this.A0h.get();
                return !C2A7.A0B(fbUserSession, message) ? InterfaceC22273Ait.A05 : z ? InterfaceC22273Ait.A07 : InterfaceC22273Ait.A04;
            }
        }
        if (AbstractC182408iA.A09(message)) {
            return InterfaceC22273Ait.A02;
        }
        C0M4 c0m42 = this.A0i;
        c0m42.get();
        FbUserSession fbUserSession2 = this.A06;
        if (C18N.A1X(C1CO.A05(fbUserSession2), 72340937325418671L)) {
            c0m42.get();
            if (C18N.A1X(C1CO.A05(fbUserSession2), 72340937326270648L)) {
                return InterfaceC22273Ait.A01;
            }
        }
        return InterfaceC22273Ait.A09;
    }

    public static HashMap A01(Message message, C134776Tz c134776Tz) {
        HashMap mapA02 = c134776Tz.A02(message, null);
        HashMap mapA0w = AnonymousClass001.A0w();
        Context context = c134776Tz.A0S.getContext();
        Capabilities capabilitiesBIo = c134776Tz.A0Q.BIo();
        C60U c60uAiQ = c134776Tz.A0X.AiQ();
        C33684Ftm c33684Ftm = (C33684Ftm) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_contextmenu_ContextMenuPluginInterfaceSpec", "FailedMessages", new Object[]{context, message, capabilitiesBIo, c60uAiQ.A03, c134776Tz.A0T, c134776Tz.A0P, c60uAiQ.A06, c134776Tz.A06, c134776Tz.A02});
        FTM ftm = new FTM();
        ftm.A00 = c33684Ftm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        for (int i : c33684Ftm.A00.B1e()) {
            Integer numValueOf = Integer.valueOf(i);
            C35545Gu8 c35545Gu8 = new C35545Gu8();
            c35545Gu8.A01 = ftm;
            c35545Gu8.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA0w.put(numValueOf, c35545Gu8);
        }
        mapA02.putAll(mapA0w);
        if (message.A1w != null) {
            c134776Tz.A0C.get();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            C0M4 c0m4 = c134776Tz.A0L;
            c0m4.get();
            A04(c0m4, FN2.A0c, mapA0w2);
            C0M4 c0m42 = c134776Tz.A0D;
            c0m42.get();
            A04(c0m42, FN2.A0Q, mapA0w2);
            mapA02.putAll(mapA0w2);
        }
        return mapA02;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HashMap A02(Message message, Boolean bool) {
        boolean z;
        ThreadSummary threadSummaryA00;
        boolean z2;
        C0M4 c0m4;
        FN2 fn2;
        ImmutableList immutableList;
        HashMap mapA0w = AnonymousClass001.A0w();
        C0M4 c0m42 = this.A0j;
        c0m42.get();
        A04(c0m42, FN2.A0g, mapA0w);
        this.A0f.get();
        FbUserSession fbUserSession = this.A06;
        C24750yX.A0G(fbUserSession, 1);
        C158967cr c158967cr = new C158967cr();
        c158967cr.A00 = fbUserSession;
        c158967cr.A02 = C273318u.A00(100646);
        c158967cr.A04 = C273518x.A00(32873);
        c158967cr.A01 = C273518x.A00(32879);
        c158967cr.A03 = C273518x.A00(68841);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A08(FN2.A0x, c158967cr, mapA0w);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(598);
        InterfaceC164577mQ interfaceC164577mQ = this.A0u;
        AbstractC272018e.A0F(c4mp);
        try {
            C24750yX.A0G(interfaceC164577mQ, 2);
            C158957cq c158957cq = new C158957cq();
            c158957cq.A00 = fbUserSession;
            c158957cq.A03 = interfaceC164577mQ;
            c158957cq.A02 = C273518x.A00(32873);
            c158957cq.A01 = C273518x.A00(32879);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            A08(FN2.A0V, c158957cq, mapA0w);
            A08(FN2.A0K, this.A0U, mapA0w);
            InterfaceC1519378y interfaceC1519378y = this.A0X;
            C60U c60uAiQ = interfaceC1519378y.AiQ();
            ThreadSummary threadSummary = c60uAiQ.A03;
            User user = c60uAiQ.A05;
            C157137Ym c157137Ym = (C157137Ym) this.A0e.get();
            boolean zA1X = false;
            C24750yX.A0G(this.A0Z, 1);
            if ((threadSummary == null || user == null || !C5S5.A00.A01(threadSummary, user)) && ((((C34331dm) C273418w.A0D(c157137Ym.A00)).A03(fbUserSession, 45) || ((C40851JVd) C273418w.A0D(c157137Ym.A02)).A00(fbUserSession)) && C18N.A1X(C1CO.A08(), 2342156605514128816L))) {
                if (C2TH.A07(threadSummary)) {
                    zA1X = C18N.A1X(C273418w.A08(c157137Ym.A01), 36318990784871228L);
                } else {
                    z = true;
                    if (C2TH.A04(threadSummary)) {
                    }
                }
                z = zA1X;
            } else {
                z = zA1X;
            }
            if (z) {
                A08(FN2.A0R, C28231Dh.A01(this.A0a, 69451), mapA0w);
            }
            C0M4 c0m43 = this.A0c;
            ((C35550GuD) c0m43.get()).A08 = this.A05;
            c0m43.get();
            A04(c0m43, FN2.A03, mapA0w);
            C0M4 c0m44 = this.A0d;
            c0m44.get();
            A04(c0m44, FN2.A05, mapA0w);
            A08(FN2.A0L, this.A0s, mapA0w);
            A08(FN2.A0d, this.A0t, mapA0w);
            C0M4 c0m45 = this.A0l;
            c0m45.get();
            A04(c0m45, FN2.A0m, mapA0w);
            boolean zA1X2 = true;
            C24750yX.A0G(message, 1);
            if (ThreadKey.A0r(message.A0V) && AbstractC182408iA.A07(message) && (immutableList = message.A10) != null && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((Attachment) it.next()).A04 == EnumC55002cn.ANIMATED_IMAGE) {
                        zA1X2 = C18N.A1X(C1CO.A08(), 36323345876209834L);
                        break;
                    }
                }
            }
            if (zA1X2) {
                C0M4 c0m46 = this.A0k;
                c0m46.get();
                A04(c0m46, FN2.A0j, mapA0w);
            }
            C0M4 c0m47 = this.A0m;
            c0m47.get();
            A04(c0m47, FN2.A0n, mapA0w);
            if (bool != null) {
                if (bool.booleanValue()) {
                    c0m4 = this.A0L;
                    c0m4.get();
                    fn2 = FN2.A0c;
                } else {
                    c0m4 = this.A0D;
                    c0m4.get();
                    fn2 = FN2.A0Q;
                }
                A04(c0m4, fn2, mapA0w);
            }
            this.A0q.get();
            if (!(InterfaceC1519378y.A00(interfaceC1519378y) == null ? false : r0.A2L)) {
                this.A0r.get();
                InterfaceC163727kv interfaceC163727kv = this.A0w;
                C24750yX.A0G(interfaceC163727kv, 2);
                C35546Gu9 c35546Gu9 = new C35546Gu9();
                c35546Gu9.A00 = fbUserSession;
                c35546Gu9.A04 = interfaceC163727kv;
                c35546Gu9.A02 = C273318u.A00(100646);
                c35546Gu9.A01 = C273518x.A00(49288);
                c35546Gu9.A03 = C273518x.A00(16710);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A08(FN2.A0y, c35546Gu9, mapA0w);
            }
            if (C18N.A1X(C1CO.A08(), 2342157103730401358L)) {
                ThreadSummary threadSummaryA002 = InterfaceC1519378y.A00(interfaceC1519378y);
                if (!(threadSummaryA002 != null ? threadSummaryA002.A2L : false)) {
                    C0M4 c0m48 = this.A0n;
                    c0m48.get();
                    A04(c0m48, FN2.A0p, mapA0w);
                }
            }
            C33684Ftm c33684Ftm = (C33684Ftm) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_contextmenu_ContextMenuPluginInterfaceSpec", "Messages", new Object[]{this.A0S.getContext(), message, this.A0Q.BIo(), threadSummary, this.A0T, this.A0P, interfaceC1519378y.AiQ().A06, fbUserSession, this.A02});
            FTM ftm = new FTM();
            ftm.A00 = c33684Ftm;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int[] iArrB1e = c33684Ftm.A00.B1e();
            int length = iArrB1e.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrB1e[i];
                if ((i2 == FN2.A0e.f1747id || i2 == FN2.A0Y.f1747id || i2 == FN2.A0N.f1747id || i2 == FN2.A0B.f1747id) && (threadSummaryA00 = InterfaceC1519378y.A00(interfaceC1519378y)) != null) {
                    z2 = threadSummaryA00.A2L;
                }
                if (!z2) {
                    if (!(C2A7.A0t(message) && (i2 == FN2.A0Y.f1747id || i2 == FN2.A0Z.f1747id))) {
                        Integer numValueOf = Integer.valueOf(i2);
                        C35545Gu8 c35545Gu8 = new C35545Gu8();
                        c35545Gu8.A01 = ftm;
                        c35545Gu8.A00 = i2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        mapA0w.put(numValueOf, c35545Gu8);
                    }
                }
            }
            return mapA0w;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A03(Parcelable parcelable, View view, C1518378o c1518378o, Message message, C134776Tz c134776Tz, C181488gO c181488gO, Capabilities capabilities, Boolean bool, Boolean bool2, float[] fArr) {
        Integer num;
        HashMap mapA02 = c134776Tz.A02(message, bool2);
        C4GG it = c134776Tz.A00(message).iterator();
        while (it.hasNext()) {
            InterfaceC22216Aht interfaceC22216Aht = (InterfaceC22216Aht) mapA02.get(it.next());
            if (interfaceC22216Aht != null) {
                Context context = c134776Tz.A0S.getContext();
                if (interfaceC22216Aht.D8k(context, parcelable, message, c134776Tz.A0X.BJ8(), capabilities, false)) {
                    c1518378o.A03.add(interfaceC22216Aht.AK6(context, parcelable, message, "forward_longclick"));
                }
            }
        }
        c1518378o.A03.size();
        if (bool.booleanValue()) {
            num = c1518378o.A03.isEmpty() ? C0RG.A01 : C0RG.A00;
        } else {
            A05(c1518378o, message, c134776Tz);
            num = C0RG.A0C;
        }
        c134776Tz.A0v.Bjd(parcelable, view, c1518378o.A03.isEmpty() ? null : new MenuDialogParams(c1518378o), c181488gO, capabilities, num, fArr);
    }

    public static void A04(C0M4 c0m4, FN2 fn2, AbstractMap abstractMap) {
        abstractMap.put(Integer.valueOf(fn2.f1747id), c0m4.get());
    }

    public static void A05(C1518378o c1518378o, Message message, C134776Tz c134776Tz) {
        C208339un c208339un = (C208339un) AbstractC272018e.A05(67860);
        if (((AnonymousClass497) c134776Tz.A0g.get()).Aa9() != C0RG.A00 || c208339un.A00(message) || C2A7.A0I(message) || C2A7.A0P(message) || C2A7.A0u(message)) {
            return;
        }
        GSX gsx = new GSX();
        gsx.A02 = 3;
        gsx.A03 = 2132025727;
        gsx.A01 = C01892.msgr_menu_more;
        C1518378o.A01(gsx, c1518378o, "details");
    }

    public static void A06(Message message, C134776Tz c134776Tz, Capabilities capabilities) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("rowMessage", message);
        C1518378o c1518378o = new C1518378o();
        c1518378o.A00 = 2132034523;
        c1518378o.A01 = bundleA0G;
        HashMap mapA01 = A01(message, c134776Tz);
        C4GG it = c134776Tz.A00(message).iterator();
        while (it.hasNext()) {
            InterfaceC22216Aht interfaceC22216Aht = (InterfaceC22216Aht) mapA01.get(it.next());
            if (interfaceC22216Aht != null) {
                Context context = c134776Tz.A0S.getContext();
                if (interfaceC22216Aht.D8k(context, null, message, c134776Tz.A0X.BJ8(), capabilities, true)) {
                    c1518378o.A03.add(interfaceC22216Aht.AK6(context, null, message, null));
                }
            }
        }
        if (c1518378o.A03.isEmpty()) {
            return;
        }
        MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
        c134776Tz.A03 = menuDialogFragmentA06;
        menuDialogFragmentA06.A02 = new AC9(c134776Tz, 1);
        menuDialogFragmentA06.A0x(c134776Tz.A0W.getChildFragmentManager(), "message_menu_dialog");
    }

    public static void A07(C134776Tz c134776Tz) {
        C0X0 childFragmentManager = c134776Tz.A0W.getChildFragmentManager();
        Fragment fragmentA0a = childFragmentManager.A0a("delete_message_dialog_tag");
        if (fragmentA0a instanceof C09Z) {
            ((C09Z) fragmentA0a).A10();
        }
        Fragment fragmentA0a2 = childFragmentManager.A0a("unsend_message_dialog_tag");
        if (fragmentA0a2 instanceof C09Z) {
            ((C09Z) fragmentA0a2).A10();
        }
    }

    public static void A08(FN2 fn2, Object obj, AbstractMap abstractMap) {
        abstractMap.put(Integer.valueOf(fn2.f1747id), obj);
    }

    public void A09() {
        C0X0 childFragmentManager = this.A0W.getChildFragmentManager();
        Fragment fragmentA0a = childFragmentManager.A0a("resend_dialog");
        if (fragmentA0a instanceof C09Z) {
            ((C09Z) fragmentA0a).A10();
        }
        Fragment fragmentA0a2 = childFragmentManager.A0a("message_menu_dialog");
        if (fragmentA0a2 instanceof C09Z) {
            ((C09Z) fragmentA0a2).A10();
        }
        A07(this);
        this.A0U.A01();
    }

    @Override // p000X.InterfaceC162527is
    public AC9 AL4() {
        return new AC9(this, 1);
    }
}
