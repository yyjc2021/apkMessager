package p000X;

import android.app.Notification;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Vibrator;
import android.telephony.TelephonyManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: X.5xZ */
/* loaded from: classes4.dex */
public final class C126535xZ {
    public final Context A00;
    public final AudioManager A01;
    public final C0M4 A02;
    public final C78773lK A03;
    public final C126545xa A04;
    public final C126555xb A05;
    public final Context A06;
    public final Vibrator A07;
    public static final long[] A0A = {0, 100};
    public static final long[] A08 = {0, 200, 200, 200};
    public static final long[] A09 = {0};

    public C126535xZ() {
        Context contextA00 = FbInjector.A00();
        this.A06 = contextA00;
        this.A01 = (AudioManager) C28231Dh.A01(contextA00, 131211);
        this.A00 = FbInjector.A00();
        this.A03 = (C78773lK) C272118f.A01(81983);
        this.A02 = C271818c.A00(49159);
        this.A07 = (Vibrator) C28231Dh.A01(contextA00, 131261);
        this.A04 = (C126545xa) C272118f.A01(81984);
        this.A05 = (C126555xb) AbstractC93744aC.A0b(82521);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0038 A[PHI: r4
      0x0038: PHI (r4v2 android.net.Uri) = (r4v1 android.net.Uri), (r4v1 android.net.Uri), (r4v1 android.net.Uri), (r4v3 android.net.Uri) binds: [B:161:0x010b, B:153:0x00e6, B:151:0x00e0, B:111:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C1518078k c1518078k, FbUserSession fbUserSession, ThreadKey threadKey, C4MI c4mi, ServerMessageAlertFlags serverMessageAlertFlags) throws IOException {
        boolean z;
        boolean z2;
        C78773lK c78773lK;
        boolean z3;
        Notification notification;
        Uri uriA02;
        Class<C126535xZ> cls;
        String str;
        C78773lK c78773lK2;
        AudioManager audioManager;
        C126555xb c126555xb = this.A05;
        int i = 0;
        if (c126555xb == null || (c78773lK2 = c126555xb.A03) == null || (audioManager = c126555xb.A01) == null || !c78773lK2.A04()) {
            z = false;
        } else {
            z = true;
            if (audioManager.isMusicActive()) {
            }
        }
        if (serverMessageAlertFlags != null) {
            z2 = serverMessageAlertFlags.A01;
        }
        c1518078k.A0N(z2);
        if (z && !c4mi.A02 && !z2) {
            if (threadKey != null) {
                uriA02 = this.A04.A00(threadKey);
                if (uriA02 != null) {
                    c1518078k.A0E(uriA02);
                } else {
                    i = 1;
                }
            } else {
                uriA02 = this.A03.A02();
                String scheme = uriA02.getScheme();
                if (scheme != null && !scheme.equals("file")) {
                    try {
                        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.A00.getContentResolver().openAssetFileDescriptor(uriA02, "r");
                        String strA00 = AbstractC76793hO.A00(50);
                        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                            try {
                                assetFileDescriptorOpenAssetFileDescriptor.close();
                            } catch (IOException e) {
                                AbstractC19000nL.A01(C126535xZ.class, strA00, e);
                            }
                            c1518078k.A0E(uriA02);
                        }
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        cls = C126535xZ.class;
                        str = "File not found while opening asset file descriptor for sound URI";
                        AbstractC19000nL.A01(cls, str, e);
                        i = 1;
                        c4mi.A02();
                        if (i != 0) {
                        }
                        c78773lK = this.A03;
                        if (c78773lK == null) {
                        }
                        if (serverMessageAlertFlags == null) {
                        }
                        if (z3) {
                            long[] jArr = A09;
                            notification = c1518078k.A08;
                            notification.vibrate = jArr;
                        }
                        if (c78773lK == null) {
                            return;
                        } else {
                            return;
                        }
                    } catch (SecurityException e3) {
                        e = e3;
                        cls = C126535xZ.class;
                        str = "Security exception while opening asset file descriptor for sound URI";
                        AbstractC19000nL.A01(cls, str, e);
                        i = 1;
                        c4mi.A02();
                        if (i != 0) {
                        }
                        c78773lK = this.A03;
                        if (c78773lK == null) {
                        }
                        if (serverMessageAlertFlags == null) {
                        }
                        if (z3) {
                        }
                        if (c78773lK == null) {
                        }
                    } catch (Throwable th) {
                        e = th;
                        cls = C126535xZ.class;
                        str = "Unexpected exception while opening asset file descriptor for sound URI";
                        AbstractC19000nL.A01(cls, str, e);
                        i = 1;
                        c4mi.A02();
                        if (i != 0) {
                        }
                        c78773lK = this.A03;
                        if (c78773lK == null) {
                        }
                        if (serverMessageAlertFlags == null) {
                        }
                        if (z3) {
                        }
                        if (c78773lK == null) {
                        }
                    }
                    i = 1;
                } else if (uriA02.getPath() == null || !AnonymousClass001.A1V(uriA02.getPath())) {
                }
            }
            c4mi.A02();
            if (i != 0) {
                c1518078k.A07(i);
            }
        }
        c78773lK = this.A03;
        if (c78773lK == null) {
            z3 = c78773lK.A06();
        }
        boolean z4 = serverMessageAlertFlags == null && serverMessageAlertFlags.A02;
        if (z3 || c4mi.A06 || z4) {
            long[] jArr2 = A09;
            notification = c1518078k.A08;
            notification.vibrate = jArr2;
        } else {
            if (((C97074gd) this.A02.get()).A03()) {
                long[] jArr3 = A0A;
                notification = c1518078k.A08;
                notification.vibrate = jArr3;
            } else {
                long[] jArr4 = A08;
                notification = c1518078k.A08;
                notification.vibrate = jArr4;
                if (C18960nH.A01.BYv(2)) {
                    Arrays.toString(jArr4);
                }
            }
            c4mi.A06();
        }
        if (c78773lK == null && c78773lK.A03() && !c4mi.A01) {
            notification.ledARGB = -16711936;
            notification.ledOnMS = MapboxConstants.ANIMATION_DURATION;
            notification.ledOffMS = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            notification.flags = (notification.flags & (-2)) | 1;
            c4mi.A07(fbUserSession);
        }
    }

    public boolean A01() {
        C1BN.A0B();
        if (this.A01.getRingerMode() == 0 || !this.A03.A06()) {
            return false;
        }
        this.A07.vibrate(A0A, -1);
        return true;
    }

    public boolean A02(C1518078k c1518078k) {
        C1BN.A0B();
        if (this.A01.getRingerMode() == 0 || !this.A03.A06()) {
            return false;
        }
        c1518078k.A08.vibrate = A08;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(Message message, boolean z, boolean z2) {
        int callState;
        C114775aW c114775aW;
        int i;
        String strA00;
        C126545xa c126545xa = this.A04;
        if (c126545xa == null) {
            return false;
        }
        boolean zA0V = C24750yX.A0V(C1BN.A08(AbstractC272018e.A05(65552)), message);
        c126545xa.A08.Bet("notif_processing", "Play sound");
        C1GO c1go = c126545xa.A02;
        if (!c1go.A0J() || !z) {
            if (c1go.A0J() && !z2) {
                C114775aW c114775aW2 = c126545xa.A07;
                C24750yX.A0B(c126545xa.A00);
                if (!c114775aW2.A0D()) {
                    return zA0V;
                }
                c114775aW2.A0A(AbstractC76793hO.A00(519));
                return zA0V;
            }
            C114775aW c114775aW3 = c126545xa.A07;
            Uri uriA00 = c126545xa.A00(message.A0V);
            Context context = c126545xa.A00;
            C24750yX.A0B(context);
            if (!((C51032No) C273418w.A0D(c114775aW3.A02)).A01()) {
                return zA0V;
            }
            if ((!C5VI.A01(context) && ((callState = ((TelephonyManager) C273418w.A0D(c114775aW3.A06)).getCallState()) == zA0V || callState == 2)) || uriA00 == null) {
                return zA0V;
            }
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
            float fA00 = C114775aW.A00(context, uriA00, c114775aW3);
            if (((AudioManager) C273418w.A0D(c114775aW3.A01)).getStreamVolume(5) <= 0) {
                return zA0V;
            }
            L8G.A04(c114775aW3, uriA00).A08(uriA00, fA00, 5);
            return zA0V;
        }
        if (C2A7.A0b(message) || C114085Wt.A00(message.A1B) != null) {
            String str = message.A1w;
            if (str == null) {
                c114775aW = c126545xa.A07;
                i = 192;
            } else {
                int iHashCode = str.hashCode();
                if (iHashCode != -1162952775) {
                    if (iHashCode == -164844909 && str.equals("369239263222822")) {
                        c114775aW = c126545xa.A07;
                        i = 194;
                    }
                } else if (str.equals("369239343222814")) {
                    c114775aW = c126545xa.A07;
                    i = 193;
                }
            }
            c114775aW.A0C(strA00);
            return zA0V;
        }
        if (!C2A7.A0c(message)) {
            if (C82883ss.A00(c126545xa.A04, message) != C4DA.PAYMENT) {
                C2A7 c2a7 = c126545xa.A05;
                if (!c2a7.A11(message) && !c2a7.A12(message)) {
                    C114775aW c114775aW4 = c126545xa.A07;
                    Context context2 = c126545xa.A00;
                    C24750yX.A0B(context2);
                    if (!c114775aW4.A0D()) {
                        return zA0V;
                    }
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context2, 65552));
                    C271918d c271918dA00 = C271918d.A00(65848);
                    if (!AbstractC879047q.A00(context2)) {
                        return zA0V;
                    }
                    c271918dA00.get();
                    return zA0V;
                }
            }
            c114775aW = c126545xa.A07;
            strA00 = AbstractC76793hO.A00(520);
            c114775aW.A0C(strA00);
            return zA0V;
        }
        boolean zA04 = C5x9.A04(message.A1w);
        c114775aW = c126545xa.A07;
        i = zA04 ? 195 : 196;
        strA00 = AbstractC165597oP.A00(i);
        c114775aW.A0C(strA00);
        return zA0V;
    }
}
