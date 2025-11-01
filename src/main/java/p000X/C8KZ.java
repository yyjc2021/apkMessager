package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.views.omnigrid.GridItemSize;
import com.facebook.user.model.UserKey;
import com.google.common.base.Optional;
import java.util.HashSet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8KZ */
/* loaded from: classes5.dex */
public final class C8KZ extends AbstractC191338zW {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public AbstractC190188xX A0D;
    public AbstractC190198xY A0E;
    public C4JB A0F;
    public InterfaceC21971AdU A0G;
    public C207939tu A0H;
    public C4I1 A0I;
    public UserKey A0J;
    public Function0 A0K;
    public C200249dm A0L;

    public static final C208159uR A00(C8KZ c8kz) {
        if (!Optional.fromNullable(((C8r3) c8kz).A01).isPresent()) {
            C208159uR c208159uR = new C208159uR();
            c208159uR.A07 = false;
            c208159uR.A05 = AbstractC165627oS.A1V(AbstractC165637oT.A0a(c8kz.A07).A02);
            return c208159uR;
        }
        C186878ql c186878ql = (C186878ql) Optional.fromNullable(((C8r3) c8kz).A01).get();
        C208159uR c208159uR2 = new C208159uR();
        c208159uR2.A04 = new HashSet();
        if (c186878ql == null) {
            C2N6.A06(c186878ql);
            throw C0RU.createAndThrow();
        }
        c208159uR2.A05 = c186878ql.A05;
        c208159uR2.A06 = c186878ql.A06;
        c208159uR2.A07 = c186878ql.A07;
        c208159uR2.A08 = c186878ql.A08;
        c208159uR2.A01 = c186878ql.A01;
        c208159uR2.A02 = c186878ql.A02;
        c208159uR2.A09 = c186878ql.A09;
        c208159uR2.A00 = c186878ql.A00;
        c208159uR2.A03 = c186878ql.A03;
        c208159uR2.A04 = new HashSet(c186878ql.A04);
        return c208159uR2;
    }

    public static final void A01(C8KZ c8kz) {
        int i;
        C02M.A05("RemoteVideoParticipantPresenter.maybeStartRenderingVideo", -1186373697);
        try {
            if (!C8r3.A0S(c8kz) || c8kz.A0J == null || c8kz.A00 == 0 || !AbstractC165617oR.A0N(c8kz.A03).A0A) {
                i = 149143260;
            } else {
                C208159uR c208159uRA00 = A00(c8kz);
                c208159uRA00.A09 = true;
                C186878ql.A00(c208159uRA00, c8kz);
                C207939tu c207939tu = c8kz.A0H;
                ScheduledFuture scheduledFuture = c207939tu.A04;
                if (scheduledFuture == null || scheduledFuture.isDone()) {
                    long j = c207939tu.A01.A00;
                    Runnable runnableC21534AQk = c207939tu.A02;
                    if (runnableC21534AQk == null) {
                        runnableC21534AQk = new RunnableC21534AQk(c207939tu);
                        c207939tu.A02 = runnableC21534AQk;
                    }
                    c207939tu.A04 = c207939tu.A03.schedule(runnableC21534AQk, j, TimeUnit.MILLISECONDS);
                }
                if (c8kz.A0L == null) {
                    UserKey userKey = c8kz.A0J;
                    if (userKey == null) {
                        throw AnonymousClass001.A0O();
                    }
                    long jA09 = AbstractC93734aB.A09(userKey.f3830id);
                    Object objA0N = C8r3.A0N(c8kz);
                    C24750yX.A0C(objA0N);
                    InterfaceC22312AjZ interfaceC22312AjZ = (InterfaceC22312AjZ) objA0N;
                    FbUserSession fbUserSession = c8kz.A02;
                    Context context = c8kz.A01;
                    AbstractC93764aE.A0k(2, interfaceC22312AjZ, fbUserSession, context);
                    C200249dm c200249dm = new C200249dm();
                    c200249dm.A00 = fbUserSession;
                    Object objA05 = AbstractC272018e.A05(66842);
                    C207089s1 c207089s1 = (C207089s1) objA05;
                    c200249dm.A02 = c207089s1;
                    c200249dm.A01 = C273318u.A01(context, 66519);
                    synchronized (objA05) {
                        try {
                            InterfaceC140006gt interfaceC140006gt = c207089s1.A00;
                            if (interfaceC140006gt != null) {
                                interfaceC140006gt.Bdj("trace overlap");
                            }
                            c207089s1.A00 = null;
                            C125245uy c125245uyA02 = ((C125205uu) C273418w.A0D(c207089s1.A01)).A02(16260392);
                            c207089s1.A00 = c125245uyA02;
                            c125245uyA02.A6m("PEER_VIDEO_RENDER_TRACE_QUERY");
                            InterfaceC140006gt interfaceC140006gt2 = c207089s1.A00;
                            if (interfaceC140006gt2 != null) {
                                interfaceC140006gt2.BiZ("video_ssrc", jA09);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    AWH awh = new AWH(context, c200249dm);
                    SurfaceViewVideoViewController surfaceViewVideoViewController = ((C1929798o) interfaceC22312AjZ).A00;
                    if (surfaceViewVideoViewController != null) {
                        surfaceViewVideoViewController.A0D = new C187098rB(awh, 5);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c8kz.A0L = c200249dm;
                }
                i = 864434815;
            }
            C02M.A00(i);
        } catch (Throwable th2) {
            C02M.A00(1158743671);
            throw th2;
        }
    }

    public static final void A02(C8KZ c8kz) {
        if (c8kz.A0J == null) {
            C208159uR c208159uRA00 = A00(c8kz);
            c208159uRA00.A05 = true;
            C186878ql.A00(c208159uRA00, c8kz);
        }
        C208159uR c208159uRA002 = A00(c8kz);
        c208159uRA002.A05 = AbstractC165637oT.A0a(c8kz.A07).A02 == 1;
        C186878ql.A00(c208159uRA002, c8kz);
    }

    public static final void A03(C8KZ c8kz) {
        int i;
        if (c8kz.A00 == 1 && AbstractC165637oT.A0a(c8kz.A07).A02 == 3) {
            return;
        }
        Integer num = (c8kz.A05() || !((AbstractC165637oT.A0a(c8kz.A07).A07 >= 2 && AbstractC165637oT.A0a(c8kz.A07).A02 == 1) || AbstractC165637oT.A1X(c8kz.A09) || (i = c8kz.A00) == 4 || i == 5 || AbstractC185248nT.A01(((AbstractC191338zW) c8kz).A00) || A06(c8kz))) ? C0RG.A00 : C0RG.A01;
        C208159uR c208159uRA00 = A00(c8kz);
        c208159uRA00.A03 = num;
        C2N6.A07(num, "surfaceViewScaleType");
        if (!c208159uRA00.A04.contains("surfaceViewScaleType")) {
            HashSet hashSetA0y = C18N.A0y(c208159uRA00.A04);
            c208159uRA00.A04 = hashSetA0y;
            hashSetA0y.add("surfaceViewScaleType");
        }
        c208159uRA00.A00 = -1.0d;
        C186878ql.A00(c208159uRA00, c8kz);
    }

    public static final void A04(C8KZ c8kz, String str) {
        int i;
        C02M.A05("RemoteVideoParticipantPresenter.maybeStopRenderingVideo", 2075663133);
        try {
            if (!Optional.fromNullable(((C8r3) c8kz).A00).isPresent() || c8kz.A0J == null) {
                i = 27894377;
            } else {
                C208159uR c208159uRA00 = A00(c8kz);
                c208159uRA00.A09 = false;
                c8kz.A0a(new C186878ql(c208159uRA00));
                C207939tu c207939tu = c8kz.A0H;
                ScheduledFuture scheduledFuture = c207939tu.A04;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    c207939tu.A04 = null;
                    c207939tu.A00.A00();
                }
                C200249dm c200249dm = c8kz.A0L;
                if (c200249dm != null) {
                    C207089s1 c207089s1 = c200249dm.A02;
                    synchronized (c207089s1) {
                        InterfaceC140006gt interfaceC140006gt = c207089s1.A00;
                        if (interfaceC140006gt != null) {
                            interfaceC140006gt.Bdj(str);
                        }
                        c207089s1.A00 = null;
                    }
                }
                c8kz.A0L = null;
                i = 1021902829;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1796552634);
            throw th;
        }
    }

    private final boolean A05() {
        UserKey userKey = this.A0J;
        if (userKey == null || userKey.f3830id == null) {
            return false;
        }
        C80023nd c80023ndA0M = C8r3.A0M(this);
        UserKey userKey2 = this.A0J;
        if (userKey2 == null) {
            throw AnonymousClass001.A0O();
        }
        String str = userKey2.f3830id;
        C24750yX.A0C(str);
        return C8JG.A01(c80023ndA0M, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A06(C8KZ c8kz) {
        boolean z;
        CallModel callModelA00 = AbstractC186988qx.A00(c8kz.A0A.A00);
        C273418w.A0G(c8kz.A06);
        if (AbstractC165637oT.A0a(c8kz.A07).A02 == 0) {
            z = C8R2.A08(callModelA00).size() == 2;
        }
        UserKey userKey = c8kz.A0J;
        if (z) {
            if (userKey != null) {
                C189568wO c189568wO = (C189568wO) C273418w.A0D(c8kz.A08);
                C189568wO.A00();
                GridItemSize gridItemSize = (GridItemSize) AbstractC165607oQ.A0y(c189568wO.A00).get(userKey.f3830id);
                if (C8r3.A0S(c8kz) && gridItemSize != null) {
                    if (!((gridItemSize.width <= gridItemSize.height) ^ AbstractC93754aD.A1U(AbstractC165637oT.A0a(c8kz.A07).A04, 2))) {
                    }
                } else {
                    if (!c8kz.A05()) {
                        return true;
                    }
                    C273418w.A0G(c8kz.A06);
                }
            }
        }
        return false;
    }
}
