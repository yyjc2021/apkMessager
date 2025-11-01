package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.K3j */
/* loaded from: classes8.dex */
public final class C42330K3j implements HRT, InterfaceC36417HRx {

    /* renamed from: $t */
    public final int f2355$t;
    public final Object A00;

    public C42330K3j(Object obj, int i) {
        this.f2355$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        switch (this.f2355$t) {
            case 0:
                C37744Hvw c37744Hvw = ((KRI) this.A00).A00;
                ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw).A00).A05();
                AbstractC37745Hvx.A06(EnumC39814IvL.ERROR, c37744Hvw, "address error", th, C18N.A1Z());
                break;
            case 1:
            case 2:
            case 3:
            default:
                C37744Hvw.A04((C37744Hvw) this.A00, th);
                break;
            case 4:
                break;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:125|(8:127|(3:129|(4:132|(3:157|134|160)(1:159)|158|130)|156)|137|145|138|139|(1:141)|142)(1:135)|136|137|145|138|139|(0)|142) */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0056  */
    @Override // p000X.InterfaceC36417HRx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Resources.NotFoundException {
        InterfaceC44515Kxx interfaceC44515Kxx;
        PendingIntent pendingIntentA03;
        switch (this.f2355$t) {
            case 0:
                AbstractC37745Hvx.A07(((KRI) this.A00).A00, obj, "PIN_ADDRESS_UPDATED");
                break;
            case 1:
                ImmutableList immutableList = (ImmutableList) obj;
                C37744Hvw c37744Hvw = (C37744Hvw) this.A00;
                if (((AbstractC40147J2l) c37744Hvw).A01) {
                    AbstractC37745Hvx.A07(c37744Hvw, immutableList, "SHARERS_UPDATED");
                    ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw).A00).A0B(C37744Hvw.A00(c37744Hvw).A03, immutableList, c37744Hvw.A0L);
                    break;
                }
                break;
            case 2:
                Location location = (Location) obj;
                C37744Hvw c37744Hvw2 = (C37744Hvw) this.A00;
                AbstractC37745Hvx.A07(c37744Hvw2, location, "CURRENT_LOCATION_UPDATED");
                InterfaceC44515Kxx interfaceC44515Kxx2 = null;
                if ("m_armadillo_thread".equalsIgnoreCase(c37744Hvw2.A0N)) {
                    interfaceC44515Kxx = null;
                    interfaceC44515Kxx2 = c37744Hvw2.A09;
                } else {
                    interfaceC44515Kxx = c37744Hvw2.A09;
                }
                InterfaceC44552KyY interfaceC44552KyY = c37744Hvw2.A0A;
                C42338K3r c42338K3r = new C42338K3r();
                c42338K3r.A01 = interfaceC44515Kxx;
                c42338K3r.A02 = interfaceC44552KyY;
                c42338K3r.A00 = interfaceC44515Kxx2;
                c42338K3r.A03 = location;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44552KyY.AXT(new C42331K3k(new C42324K3d(), c42338K3r, 3));
                break;
            case 3:
                LiveLocationSession liveLocationSession = (LiveLocationSession) obj;
                C37744Hvw c37744Hvw3 = (C37744Hvw) this.A00;
                AbstractC40987JaH abstractC40987JaH = c37744Hvw3.A0D;
                if (!abstractC40987JaH.A02 || abstractC40987JaH.A01) {
                    abstractC40987JaH.A01();
                    abstractC40987JaH.A02 = true;
                }
                AbstractC37745Hvx.A07(c37744Hvw3, liveLocationSession, "LIVE_LOCATION_STARTED");
                ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw3).A00).A09(liveLocationSession);
                c37744Hvw3.A0E.A02(C0RG.A00);
                C37744Hvw.A01(c37744Hvw3);
                break;
            default:
                C41699Jm1 c41699Jm1 = ((KRW) this.A00).A00;
                long jA0D = C18P.A0D(c41699Jm1.A04);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C4GG it = ((ImmutableCollection) obj).iterator();
                LiveLocationSession liveLocationSession2 = null;
                while (it.hasNext()) {
                    LiveLocationSession liveLocationSession3 = (LiveLocationSession) it.next();
                    long j = liveLocationSession3.A01;
                    if (j - jA0D <= 0) {
                        FbUserSession fbUserSession = c41699Jm1.A02;
                        C119465kB c119465kBA01 = c41699Jm1.A03.A01(fbUserSession);
                        C42328K3h c42328K3h = new C42328K3h(c41699Jm1, 6);
                        int i = liveLocationSession3.A00;
                        if (i != -1) {
                            boolean z = i == -2;
                            new C42340K3t((InterfaceC44515Kxx) C1C7.A04(fbUserSession, z ? 100930 : 115530), c119465kBA01.A00, null, liveLocationSession3).A00(c42328K3h);
                        }
                    } else if (liveLocationSession2 == null || j > liveLocationSession2.A01) {
                        hashSetA0x.add(liveLocationSession3);
                        liveLocationSession2 = liveLocationSession3;
                    }
                }
                if (liveLocationSession2 == null) {
                    c41699Jm1.A05.A00();
                    break;
                } else {
                    int iIntValue = c41699Jm1.A06.intValue();
                    if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            JW7 jw7 = c41699Jm1.A05;
                            hashSetA0x.size();
                            LiveLocationForegroundService liveLocationForegroundService = jw7.A01;
                            C117245fE c117245fE = (C117245fE) ECG.A0t(liveLocationForegroundService.A00);
                            AbstractC272018e.A09(c117245fE.A01, 82532);
                            C117245fE.A00(c117245fE, C0RG.A01);
                            InterfaceC12750aj interfaceC12750aj = liveLocationForegroundService.A03;
                            Preconditions.checkNotNull(interfaceC12750aj);
                            String str = ((UserKey) interfaceC12750aj.get()).f3830id;
                            Iterator it2 = hashSetA0x.iterator();
                            while (it2.hasNext()) {
                                LiveLocationSession liveLocationSession4 = (LiveLocationSession) it2.next();
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(liveLocationForegroundService.A04), C18M.A00(1468));
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A5q(EnumC40052IzS.SYSTEM, Property.SYMBOL_Z_ORDER_SOURCE);
                                    c62112rgA0A.A6X("location_share_id", AbstractC36439HSu.A0n(c62112rgA0A, liveLocationSession4, str));
                                    c62112rgA0A.A7f("message_id", liveLocationSession4.A06);
                                    c62112rgA0A.Beo();
                                }
                            }
                        }
                        JW7 jw72 = c41699Jm1.A05;
                        String str2 = liveLocationSession2.A05;
                        long j2 = liveLocationSession2.A01 - jA0D;
                        LiveLocationForegroundService liveLocationForegroundService2 = jw72.A01;
                        JUZ juz = (JUZ) ECG.A0t(liveLocationForegroundService2.A01);
                        FbUserSession fbUserSession2 = jw72.A00;
                        ThreadKey threadKeyA01 = C8A2.A01(str2);
                        Intent intentA0E = C18N.A0E(liveLocationForegroundService2, LiveLocationForegroundService.class);
                        intentA0E.putExtra("ACTION_EXTRA_KEY", "ACTION_STOP_ALL_SHARING");
                        C072409y c072409y = new C072409y();
                        c072409y.A0C(intentA0E);
                        pendingIntentA03 = c072409y.A03(liveLocationForegroundService2, 0, 0);
                        C24750yX.A0G(fbUserSession2, 0);
                        JUZ.A00(juz, threadKeyA01).cancel();
                        String strA00 = ((JVJ) C273418w.A0D(juz.A04)).A00(j2);
                        C100474md c100474md = (C100474md) C273418w.A0D(juz.A06);
                        Context context = juz.A00;
                        C5V0 c5v0A00 = c100474md.A00(context, fbUserSession2, 20009);
                        c5v0A00.A0K(context.getResources().getString(2132024743));
                        C1518078k.A03(c5v0A00, 2, true);
                        c5v0A00.A0A(JUZ.A00(juz, threadKeyA01));
                        ((C1518078k) c5v0A00).A01 = ((C126735xu) C273418w.A0D(juz.A0A)).A01(context, fbUserSession2, ((C36611i3) C1C7.A03(juz.A01.A00.A00, fbUserSession2, 16671)).A05(threadKeyA01));
                        c5v0A00.A0J(strA00);
                        int iA00 = AbstractC165617oR.A0D(juz.A07).A00();
                        String string = context.getResources().getString(2132024744);
                        if (pendingIntentA03 == null) {
                            String strA01 = ((C104894vt) C273418w.A0D(juz.A02)).A01("LIVE_LOCATION_STOP_SHARING");
                            C24750yX.A0C(strA01);
                            Intent intent = new Intent(strA01);
                            intent.putExtra(C18M.A00(193), true);
                            intent.putExtra("trigger", "live_location_notification_stop_all_shares");
                            int iNextInt = ((Random) C273418w.A0D(juz.A09)).nextInt();
                            C072409y c072409y2 = new C072409y();
                            Context context2 = juz.A00;
                            c072409y2.A0D(intent, context2.getClassLoader());
                            c072409y2.A0A();
                            c072409y2.A08 = new C83953vD(C273418w.A06(juz.A03), AnonymousClass000.A00(186));
                            pendingIntentA03 = c072409y2.A02(context2, iNextInt, 268435456);
                        }
                        c5v0A00.A0C(pendingIntentA03, string, iA00);
                        ((C1518078k) c5v0A00).A03 = 2;
                        c5v0A00.A09(0L);
                        Notification notificationA06 = c5v0A00.A06();
                        C24750yX.A0C(notificationA06);
                        ((C5VG) C273418w.A0D(juz.A08)).A00(notificationA06, "live_location");
                        LiveLocationForegroundService.A02(notificationA06, liveLocationForegroundService2);
                        break;
                    } else {
                        C117245fE c117245fE2 = (C117245fE) ECG.A0t(c41699Jm1.A05.A01.A00);
                        AbstractC272018e.A09(c117245fE2.A01, 82532);
                        C117245fE.A00(c117245fE2, C0RG.A01);
                    }
                    c41699Jm1.A06 = C0RG.A0Y;
                    C41699Jm1.A00(c41699Jm1);
                    JW7 jw722 = c41699Jm1.A05;
                    String str22 = liveLocationSession2.A05;
                    long j22 = liveLocationSession2.A01 - jA0D;
                    LiveLocationForegroundService liveLocationForegroundService22 = jw722.A01;
                    JUZ juz2 = (JUZ) ECG.A0t(liveLocationForegroundService22.A01);
                    FbUserSession fbUserSession22 = jw722.A00;
                    ThreadKey threadKeyA012 = C8A2.A01(str22);
                    Intent intentA0E2 = C18N.A0E(liveLocationForegroundService22, LiveLocationForegroundService.class);
                    intentA0E2.putExtra("ACTION_EXTRA_KEY", "ACTION_STOP_ALL_SHARING");
                    C072409y c072409y3 = new C072409y();
                    c072409y3.A0C(intentA0E2);
                    pendingIntentA03 = c072409y3.A03(liveLocationForegroundService22, 0, 0);
                    C24750yX.A0G(fbUserSession22, 0);
                    JUZ.A00(juz2, threadKeyA012).cancel();
                    String strA002 = ((JVJ) C273418w.A0D(juz2.A04)).A00(j22);
                    C100474md c100474md2 = (C100474md) C273418w.A0D(juz2.A06);
                    Context context3 = juz2.A00;
                    C5V0 c5v0A002 = c100474md2.A00(context3, fbUserSession22, 20009);
                    c5v0A002.A0K(context3.getResources().getString(2132024743));
                    C1518078k.A03(c5v0A002, 2, true);
                    c5v0A002.A0A(JUZ.A00(juz2, threadKeyA012));
                    ((C1518078k) c5v0A002).A01 = ((C126735xu) C273418w.A0D(juz2.A0A)).A01(context3, fbUserSession22, ((C36611i3) C1C7.A03(juz2.A01.A00.A00, fbUserSession22, 16671)).A05(threadKeyA012));
                    c5v0A002.A0J(strA002);
                    int iA002 = AbstractC165617oR.A0D(juz2.A07).A00();
                    String string2 = context3.getResources().getString(2132024744);
                    if (pendingIntentA03 == null) {
                    }
                    c5v0A002.A0C(pendingIntentA03, string2, iA002);
                    ((C1518078k) c5v0A002).A03 = 2;
                    c5v0A002.A09(0L);
                    Notification notificationA062 = c5v0A002.A06();
                    C24750yX.A0C(notificationA062);
                    ((C5VG) C273418w.A0D(juz2.A08)).A00(notificationA062, "live_location");
                    LiveLocationForegroundService.A02(notificationA062, liveLocationForegroundService22);
                }
                break;
        }
    }
}
