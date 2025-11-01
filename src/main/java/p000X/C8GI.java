package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8GI */
/* loaded from: classes5.dex */
public final class C8GI extends AbstractC191338zW {
    public int A00;
    public int A01;
    public int A02;
    public Future A03;
    public Function0 A04;
    public boolean A05;
    public final Context A06;
    public final FbUserSession A07;
    public final AbstractC1919993c A08;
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
    public final C273418w A0N;
    public final C273418w A0O;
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
    public final InterfaceC22214Ahr A0g;
    public final AbstractC190188xX A0h;
    public final InterfaceC21964AdN A0i;
    public final AbstractC200799fs A0j;
    public final AbstractC89654Ge A0k;
    public final AbstractC201249gl A0l;
    public final AbstractC190198xY A0m;
    public final C4JB A0n;
    public final AbstractC1929398j A0o;
    public final InterfaceC22268Aio A0p;
    public final AbstractC200829fv A0q;
    public final InterfaceC21970AdT A0r;
    public final InterfaceC22110Afs A0s;
    public final C188478uY A0t;
    public final AbstractC191298zS A0u;
    public final C4I1 A0v;
    public final C4H8 A0w;
    public final C0K4 A0x;
    public final C0K4 A0y;
    public final C273418w A0z;
    public final C273418w A10;
    public final C273418w A11;
    public final Runnable A12;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8GI(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 3);
        this.A07 = fbUserSession;
        this.A06 = context;
        this.A0z = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A10 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0T = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A0O = C27791Ba.A00(context, 67472);
        this.A0b = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 65714);
        this.A0E = AbstractC29061Hl.A00(context, fbUserSession, 67464);
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        C273318u.A01(context, 68156);
        this.A0d = C273518x.A00(16426);
        this.A11 = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        C273318u.A01(context, 67473);
        this.A0W = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A0e = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A0f = C273318u.A01(context, 68627);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A0L = C273518x.A00(66440);
        this.A0Q = AbstractC29061Hl.A00(context, fbUserSession, 68146);
        this.A0K = AbstractC29061Hl.A00(context, fbUserSession, 66018);
        this.A0J = C273318u.A01(context, 66397);
        this.A0H = AbstractC29061Hl.A00(context, fbUserSession, 66073);
        this.A0c = AbstractC29061Hl.A00(context, fbUserSession, 66443);
        this.A0D = AbstractC29061Hl.A00(context, fbUserSession, 67453);
        this.A0Z = AbstractC29061Hl.A00(context, fbUserSession, 66503);
        this.A0Y = C273318u.A01(context, 67456);
        this.A0X = AbstractC29061Hl.A00(context, fbUserSession, 69439);
        this.A0S = C273318u.A01(context, 68145);
        this.A0P = AbstractC29061Hl.A02(fbUserSession, 66860);
        this.A0I = C273518x.A00(66450);
        this.A0M = C273318u.A00(66851);
        this.A0V = AbstractC29061Hl.A00(context, fbUserSession, 68180);
        this.A0N = C273318u.A01(context, 67016);
        this.A0a = AbstractC29061Hl.A00(context, fbUserSession, 66483);
        AbstractC29061Hl.A00(context, fbUserSession, 68174);
        this.A0R = C273518x.A00(66143);
        this.A0U = AbstractC29061Hl.A00(context, fbUserSession, 67478);
        this.A0A = C273518x.A00(66372);
        this.A12 = new Runnable() { // from class: X.91b
            public static final String __redex_internal_original_name = "ActiveCallControlsPresenter$hideIncallControlsRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C8GI c8gi = this.A00;
                c8gi.A03 = null;
                EffectItem effectItem = AbstractC165627oS.A0O(c8gi.A0K).A00;
                if ((effectItem != null && effectItem.A13) || !C8r3.A0T(c8gi) || C18N.A1X(C1CO.A08(), 36316632842251548L) || ((C8GR) C8GI.A07(c8gi)).A05 == 4 || C8GI.A08(c8gi).A07 == C0RG.A0C || C8GI.A09(c8gi).A0P()) {
                    return;
                }
                c8gi.A0f();
            }
        };
        this.A0g = new C1916791i(this, 0);
        this.A0w = new C187788sY(this, 3);
        this.A0i = new InterfaceC21964AdN() { // from class: X.91c
            @Override // p000X.InterfaceC21964AdN
            public void Bsc() {
                C8GI c8gi = this.A00;
                C8KV c8kvA05 = C8GI.A05(c8gi);
                c8kvA05.A0L = C8GI.A0H(c8gi);
                C8KW.A00(c8kvA05, c8gi);
            }
        };
        Integer num = C0RG.A0C;
        this.A0x = AnonymousClass016.A00(num, new C186548qD(this, 2));
        this.A0t = new C188478uY(this, 4);
        this.A0u = new C191408zd(this, 2);
        this.A0m = new C1916391e(this, 0);
        this.A0p = new C91a(this);
        this.A0j = new C1916591g(this, 0);
        this.A0n = new C188508ub(this, 2);
        this.A0s = new C91G(this, 0);
        this.A08 = new C191398zc(this, 2);
        this.A0h = new C1916691h(this, 0);
        this.A0k = new C191448zo(this, 0);
        this.A0r = new C91M(this, 0);
        this.A0q = new C1916291d(this, 0);
        this.A0l = new C1916491f(this, 0);
        this.A0o = new C91j(this);
        this.A0v = new C191368zZ(this, 1);
        this.A0y = AnonymousClass016.A00(num, new C186548qD(this, 3));
    }

    public static final int A00(C8GI c8gi) {
        int i = C01882._name_removed__res_0x7f190024;
        int dimensionPixelSize = 0;
        if (A09(c8gi).A0P()) {
            dimensionPixelSize = 0 + c8gi.A06.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        } else if (((C8GR) A07(c8gi)).A02 == 2) {
            i = C01882._name_removed__res_0x7f190025;
        }
        return dimensionPixelSize + c8gi.A06.getResources().getDimensionPixelSize(i);
    }

    public static final int A01(C8GI c8gi) {
        if (c8gi.A0G()) {
            return A08(c8gi).A06();
        }
        if (((C8GR) A07(c8gi)).A02 != 2 || ((C8GR) A07(c8gi)).A03 != 3) {
            return 0;
        }
        Context context = c8gi.A06;
        return context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190029) + AbstractC165627oS.A02(context);
    }

    public static final int A02(C8GI c8gi) throws Resources.NotFoundException {
        if (c8gi.A0G() || ((C8GR) A07(c8gi)).A02 != 2 || ((C8GR) A07(c8gi)).A03 != 4) {
            return 0;
        }
        Context context = c8gi.A06;
        return AbstractC165627oS.A02(context) + context.getResources().getDimensionPixelSize(R.dimen._name_removed__res_0x7f070062);
    }

    public static final int A03(C8GI c8gi) {
        if (((C8GR) A07(c8gi)).A02 == 2 && A09(c8gi).A0P()) {
            return c8gi.A06.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190020);
        }
        return 0;
    }

    public static final int A04(C8GI c8gi) throws Resources.NotFoundException {
        int iMax;
        C91Y c91y = (C91Y) c8gi.A0D.A00.get();
        Context context = c8gi.A06;
        C24750yX.A0G(context, 0);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190071);
        int iA02 = C0DE.A02(context, R.attr._name_removed__res_0x7f0407ed, 0);
        HTD htd = (HTD) c91y.A01.A00.get();
        synchronized (htd) {
            iMax = Math.max(htd.A04(), htd.A03());
        }
        C0M4 c0m4 = c91y.A00;
        return ((((iMax - ((C8J7) c0m4.get()).A06.top) - ((C8J7) c0m4.get()).A06.bottom) - dimensionPixelSize) - iA02) - ((C8J7) c0m4.get()).A06();
    }

    @NeverInline
    public static C8KV A05(C8GI c8gi) {
        Integer num = A08(c8gi).A07;
        A0F(c8gi);
        A08(c8gi).A0A(num);
        return A06(c8gi);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C8KV A06(C8GI c8gi) {
        boolean z;
        if (!Optional.fromNullable(((C8r3) c8gi).A01).isPresent()) {
            C8KV c8kv = new C8KV();
            c8kv.A00 = A00(c8gi);
            c8kv.A0A = A04(c8gi);
            c8kv.A07 = ((C40531pn) ((C49W) c8gi.A0G.A00.get())).A0Q ? 2132023464 : 2132023463;
            c8kv.A0B = A08(c8gi).A06.left;
            c8kv.A09 = c8gi.A06.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190022);
            c8kv.A0F = ((C8HR) c8gi.A0a.A00.get()).A00;
            C8KV.A00(c8kv, "callScreenLayout");
            return c8kv;
        }
        C8KW c8kw = (C8KW) Optional.fromNullable(((C8r3) c8gi).A01).get();
        C8KV c8kv2 = new C8KV();
        c8kv2.A0K = new HashSet();
        if (c8kw == null) {
            C2N6.A06(c8kw);
            throw C0RU.createAndThrow();
        }
        c8kv2.A0L = c8kw.A0L;
        c8kv2.A0F = c8kw.A0F;
        c8kv2.A00 = c8kw.A00;
        c8kv2.A01 = c8kw.A01;
        c8kv2.A0H = c8kw.A0H;
        c8kv2.A02 = c8kw.A02;
        c8kv2.A03 = c8kw.A03;
        c8kv2.A04 = c8kw.A04;
        c8kv2.A0M = c8kw.A0M;
        c8kv2.A05 = c8kw.A05;
        c8kv2.A06 = c8kw.A06;
        c8kv2.A07 = c8kw.A07;
        c8kv2.A0E = c8kw.A0E;
        c8kv2.A0I = c8kw.A0I;
        c8kv2.A0G = c8kw.A0G;
        c8kv2.A0N = c8kw.A0N;
        c8kv2.A0O = c8kw.A0O;
        c8kv2.A0P = c8kw.A0P;
        c8kv2.A0Q = c8kw.A0Q;
        c8kv2.A0R = c8kw.A0R;
        c8kv2.A0S = c8kw.A0S;
        c8kv2.A0T = c8kw.A0T;
        c8kv2.A0U = c8kw.A0U;
        c8kv2.A0V = c8kw.A0V;
        c8kv2.A0W = c8kw.A0W;
        c8kv2.A0X = c8kw.A0X;
        c8kv2.A0Y = c8kw.A0Y;
        c8kv2.A0Z = c8kw.A0Z;
        c8kv2.A0a = c8kw.A0a;
        c8kv2.A0C = c8kw.A0C;
        c8kv2.A08 = c8kw.A08;
        c8kv2.A09 = c8kw.A09;
        c8kv2.A0J = c8kw.A0J;
        c8kv2.A0A = c8kw.A0A;
        c8kv2.A0B = c8kw.A0B;
        c8kv2.A0D = c8kw.A0D;
        c8kv2.A0K = new HashSet(c8kw.A0K);
        c8gi.A0S.A00.get();
        if (!C189648wY.A00(c8gi.A07) || ((C4FH) C273418w.A0D(c8gi.A0F)).AdJ(C1q6.PENDING_APPROVAL).isEmpty()) {
            z = false;
        } else {
            z = true;
            if (A08(c8gi).A07 != C0RG.A00) {
            }
        }
        c8kv2.A0R = z;
        c8kv2.A0B = A08(c8gi).A06.left;
        return c8kv2;
    }

    public static final InterfaceC22289Aj9 A07(C8GI c8gi) {
        return (InterfaceC22289Aj9) c8gi.A10.A00.get();
    }

    @NeverInline
    public static final C8J7 A08(C8GI c8gi) {
        return (C8J7) c8gi.A0z.A00.get();
    }

    public static final C8JB A09(C8GI c8gi) {
        return (C8JB) c8gi.A11.A00.get();
    }

    public static void A0A(ActiveCallControls activeCallControls) {
        C8GI c8gi = (C8GI) activeCallControls.A12.getValue();
        A07(c8gi).CrG();
        A07(c8gi).DAQ(2);
    }

    @NeverInline
    public static final void A0B(C8GI c8gi) {
        Future future = c8gi.A03;
        if (future != null) {
            future.cancel(false);
        }
        c8gi.A03 = null;
    }

    public static final void A0C(C8GI c8gi) {
        C8KV c8kvA06 = A06(c8gi);
        c8kvA06.A0L = A0H(c8gi);
        c8kvA06.A03 = A01(c8gi);
        c8kvA06.A04 = A02(c8gi);
        c8kvA06.A00 = A00(c8gi);
        c8kvA06.A06 = A03(c8gi);
        c8kvA06.A0Z = A0J(c8gi);
        c8kvA06.A0Y = A0K(c8gi);
        c8kvA06.A0a = false;
        Context context = c8gi.A06;
        c8kvA06.A05 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
        int i = ((C8GR) A07(c8gi)).A02;
        Resources resources = context.getResources();
        int i2 = C01882._name_removed__res_0x7f190014;
        if (i != 2) {
            i2 = C01882._name_removed__res_0x7f19000d;
        }
        c8kvA06.A01 = resources.getDimensionPixelSize(i2);
        c8gi.A0a(new C8KW(c8kvA06));
    }

    public static final void A0D(C8GI c8gi) {
        if (c8gi.A03 == null) {
            c8gi.A03 = AbstractC93754aD.A0z(c8gi.A0d).schedule(c8gi.A12, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0E(C8GI c8gi) {
        C53062Yh c5tn;
        ArrayList arrayList;
        String string;
        int i;
        Object[] objArrA1a;
        C8KV c8kvA06 = A06(c8gi);
        C0M4 c0m4 = c8gi.A0e.A00;
        VideoChatLink videoChatLink = ((C40611px) c0m4.get()).A01;
        String str = videoChatLink != null ? videoChatLink.A0M : null;
        CallModel callModel = (CallModel) ((C80023nd) ((AbstractC191338zW) c8gi).A00.AqB().invoke()).A00(CallModel.class);
        if (((C40531pn) ((C49W) c8gi.A0G.A00.get())).A05 == null && ((C40611px) c0m4.get()).A0I() && str != null) {
            C273418w.A0G(c8gi.A0f);
            FbUserSession fbUserSession = c8gi.A07;
            C24750yX.A0G(fbUserSession, 0);
            AbstractC29061Hl.A06(fbUserSession, 65584);
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.add((Object) str);
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0F(immutableListBuild);
            C24750yX.A0G(immutableListBuild, 0);
            c5tn = new C5TN(null, immutableListBuild, null, -1L);
        } else if (C8R2.A0L(callModel) || C8R2.A0C(callModel)) {
            c5tn = ((C8LI) C273418w.A0D(c8gi.A0c)).A00;
        } else {
            C271918d c271918d = new C271918d(66859);
            if (callModel == null || !C8R2.A0B(callModel) || (arrayList = callModel.remoteParticipants) == null || arrayList.size() != 1 || !C18N.A1X(AbstractC93744aC.A0L(((C189708we) c271918d.get()).A00), 36314910565278805L)) {
                c5tn = null;
            }
        }
        c8kvA06.A0G = c5tn;
        String string2 = null;
        if (c8gi.A02 == 2 && ((C190238xc) c8gi.A0Z.A00.get()).A01.isEmpty() && c8gi.A00 == 1) {
            if (!c8gi.A05) {
                ((C191158zE) C273418w.A0D(c8gi.A0U)).A04(((AbstractC191338zW) c8gi).A01, 28);
                AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c8gi.A0b).A01, "CONNECTION_QUALITY_NOTIFICATION_SHOWN");
                c8gi.A05 = true;
            }
            string2 = c8gi.A06.getString(2132035481);
        }
        c8kvA06.A0I = string2;
        c8kvA06.A0E = null;
        c8gi.A0Y.A00.get();
        ImmutableList immutableListA00 = C189728wg.A00(c8gi.A07);
        int size = immutableListA00.size();
        if (size != 0) {
            Context context = c8gi.A06;
            if (size != 1) {
                i = 2132032172;
                if (size != 2) {
                    i = 2132032171;
                    objArrA1a = AnonymousClass001.A1a(C8MF.A00((C8MC) immutableListA00.get(0)), immutableListA00.size() - 1);
                }
                string = context.getString(i, objArrA1a);
                C24750yX.A0C(string);
            } else {
                i = 2132032173;
            }
            objArrA1a = new Object[]{C8MF.A00((C8MC) immutableListA00.get(0))};
            string = context.getString(i, objArrA1a);
            C24750yX.A0C(string);
        } else {
            string = "";
        }
        c8kvA06.A0J = string;
        c8gi.A0a(new C8KW(c8kvA06));
    }

    @NeverInline
    public static final void A0F(C8GI c8gi) {
        if (!C8J7.A05(A08(c8gi), false)) {
            A0B(c8gi);
        } else if (A08(c8gi).A07 == C0RG.A00) {
            A0D(c8gi);
        }
    }

    private final boolean A0G() {
        if (Optional.fromNullable(((C8r3) this).A00).isPresent()) {
            return ((InterfaceC22315Ajc) Optional.fromNullable(((C8r3) this).A00).get()).getContext().getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0H(C8GI c8gi) {
        C80113nm c80113nm = ((AbstractC191338zW) c8gi).A00;
        if (!C8JG.A00((C80023nd) c80113nm.AqB().invoke()).A00()) {
            if (A09(c8gi).A0P()) {
                C273418w.A0D(c8gi.A0J);
                AbstractC93764aE.A0i();
                if (!C18N.A1X(C1CO.A08(), 36316057316829709L)) {
                    if (((C8GR) A07(c8gi)).A03 != 4 && !C8R2.A0K((CallModel) ((C80023nd) c80113nm.AqB().invoke()).A00(CallModel.class))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0I(C8GI c8gi) {
        return (A08(c8gi).A07 == C0RG.A01 || A08(c8gi).A07 == C0RG.A0N) ? false : true;
    }

    public static final boolean A0J(C8GI c8gi) {
        return ((C189808wr) c8gi.A0V.A00.get()).A01 && !AbstractC165637oT.A0a(c8gi.A0T).A0H;
    }

    public static final boolean A0K(C8GI c8gi) {
        return ((C189808wr) c8gi.A0V.A00.get()).A01 && A08(c8gi).A07 == C0RG.A01 && AbstractC165637oT.A0a(c8gi.A0T).A0H;
    }

    @Override // p000X.C8r3
    public void A0W() {
        AbstractC165617oR.A0V(this.A0G).CpX(this.A0u);
        AbstractC165617oR.A0M(this.A09).A02(this.A0t);
        AbstractC165627oS.A0k(this.A0T).Cow(this.A0m);
        ((InterfaceC89804Gu) C273418w.A0D(this.A0F)).Coy(this.A0w);
        ((C189598wT) C273418w.A0D(this.A0E)).A02(this.A0i);
        ((C190598yG) C273418w.A0D(this.A0O)).A02(this.A0p);
        A09(this).A0M(this.A0j);
        A08(this).A09(this.A0h);
        A07(this).Cov(this.A0g);
        AbstractC165617oR.A0P(this.A0W).A03(this.A0n);
        C8HT c8htA0O = AbstractC165617oR.A0O(this.A0Q);
        AbstractC201249gl abstractC201249gl = this.A0l;
        C24750yX.A0G(abstractC201249gl, 0);
        c8htA0O.A09.remove(abstractC201249gl);
        ((C189808wr) C273418w.A0D(this.A0V)).A02(this.A0s);
        AbstractC165627oS.A0O(this.A0K).A0A(this.A08);
        AbstractC165627oS.A0j(this.A0e).A0D(this.A0k);
        ((C8LI) C273418w.A0D(this.A0c)).A03(this.A0r);
        ((C190238xc) C273418w.A0D(this.A0Z)).A02(this.A0o);
        AbstractC165627oS.A0v(this.A0C).A0h(this.A0v);
        ((C8HR) C273418w.A0D(this.A0a)).A01(this.A0q);
        C273418w.A0G(this.A0R);
        if (Build.VERSION.SDK_INT >= 31) {
            ((AnonymousClass924) C273418w.A0D(this.A0A)).A02((Function1) this.A0x.getValue());
        }
        A0B(this);
        Function0 function0 = this.A04;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C24750yX.A0G(interfaceC21975AdY, 0);
        C0M4 c0m4 = this.A0G.A00;
        C49W c49w = (C49W) c0m4.get();
        AbstractC191298zS abstractC191298zS = this.A0u;
        c49w.A7U(abstractC191298zS);
        C0M4 c0m42 = this.A09.A00;
        C40561pr c40561pr = (C40561pr) c0m42.get();
        C188478uY c188478uY = this.A0t;
        c40561pr.A03(c188478uY, new HashSet());
        InterfaceC22287Aj7 interfaceC22287Aj7 = (InterfaceC22287Aj7) this.A0T.A00.get();
        AbstractC190198xY abstractC190198xY = this.A0m;
        interfaceC22287Aj7.A6N(abstractC190198xY);
        InterfaceC89804Gu interfaceC89804Gu = (InterfaceC89804Gu) this.A0F.A00.get();
        C4H8 c4h8 = this.A0w;
        interfaceC89804Gu.A6Q(c4h8);
        C189598wT c189598wT = (C189598wT) this.A0E.A00.get();
        InterfaceC21964AdN interfaceC21964AdN = this.A0i;
        c189598wT.A01(interfaceC21964AdN);
        ((C190598yG) this.A0O.A00.get()).A03(this.A0p, 100);
        C8JB c8jbA09 = A09(this);
        AbstractC200799fs abstractC200799fs = this.A0j;
        c8jbA09.A0L(abstractC200799fs);
        C8J7 c8j7A08 = A08(this);
        AbstractC190188xX abstractC190188xX = this.A0h;
        c8j7A08.A08(abstractC190188xX);
        InterfaceC22289Aj9 interfaceC22289Aj9A07 = A07(this);
        InterfaceC22214Ahr interfaceC22214Ahr = this.A0g;
        interfaceC22289Aj9A07.A6M(interfaceC22214Ahr);
        ((C40601pw) this.A0W.A00.get()).A02(this.A0n);
        C189808wr c189808wr = (C189808wr) this.A0V.A00.get();
        InterfaceC22110Afs interfaceC22110Afs = this.A0s;
        c189808wr.A01(interfaceC22110Afs);
        C8HT c8ht = (C8HT) this.A0Q.A00.get();
        AbstractC201249gl abstractC201249gl = this.A0l;
        C24750yX.A0G(abstractC201249gl, 0);
        c8ht.A09.add(abstractC201249gl);
        ((C8HU) this.A0K.A00.get()).A09(this.A08);
        ((C40611px) this.A0e.A00.get()).A0C(this.A0k);
        ((C8LI) this.A0c.A00.get()).A02(this.A0r);
        ((C190238xc) this.A0Z.A00.get()).A01(this.A0o);
        C8BY c8by = (C8BY) this.A0C.A00.get();
        C4I1 c4i1 = this.A0v;
        c8by.A0i(c4i1, null);
        C8HR c8hr = (C8HR) this.A0a.A00.get();
        AbstractC200829fv abstractC200829fv = this.A0q;
        c8hr.A00(abstractC200829fv);
        this.A0R.A00.get();
        if (Build.VERSION.SDK_INT >= 31) {
            ((AnonymousClass924) this.A0A.A00.get()).A01((Function1) this.A0x.getValue());
        }
        this.A04 = ((AbstractC191338zW) this).A00.A01(new C186618qK(this, 15), true);
        abstractC191298zS.A03();
        abstractC191298zS.A06(C0RG.A0N, ((C40531pn) ((C49W) c0m4.get())).A09);
        c188478uY.CFc(((C40561pr) c0m42.get()).A01());
        abstractC190198xY.A00();
        c4h8.CJD();
        interfaceC21964AdN.Bsc();
        abstractC200799fs.A00();
        abstractC190188xX.A01();
        abstractC190188xX.A05();
        interfaceC22214Ahr.C27();
        abstractC201249gl.A01();
        interfaceC22110Afs.CUG();
        c4i1.A01();
        abstractC200829fv.A00();
    }

    @NeverInline
    public final void A0d() {
        if (A08(this).A07 == C0RG.A0C) {
            A08(this).A0A(C0RG.A00);
        }
    }

    @NeverInline
    public final void A0e() {
        A0d();
        if (A08(this).A07 == C0RG.A00 && C8J7.A05(A08(this), false)) {
            A0B(this);
            A0D(this);
        }
    }

    public final void A0f() {
        A0B(this);
        Integer num = C0RG.A00;
        EffectItem effectItem = AbstractC165627oS.A0O(this.A0K).A00;
        if ((effectItem == null || !effectItem.A13) && C8J7.A05(A08(this), false)) {
            if (A07(this).Ba7(A07(this).AXR()) || (A08(this).A07.intValue() == 0 && !A08(this).A0C && !((C8KW) C8r3.A0O(this)).A0M)) {
                num = C0RG.A01;
            }
            if (num == num) {
                A0D(this);
            }
        }
        A09(this).A0N("CONTROLS_SWITCH");
        A09(this).A0I(C8JC.A08);
        A08(this).A0A(num);
    }

    public final void A0g(String str) {
        A0d();
        AbstractC165637oT.A0n().A02(AbstractC165627oS.A0l(this.A0b).A01, new AGJ(ImmutableMap.m424of((Object) "action_type", (Object) str), str), "CALL_SETTINGS_TAP", "IN_CALL_HEADER");
        A07(this).DAQ(24);
    }
}
