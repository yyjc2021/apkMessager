package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.telecom.CallEndpoint;
import android.telecom.CallEndpointException;
import android.telecom.ConnectionRequest;
import android.telecom.PhoneAccount;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rtc.connectionservice.RtcSelfManagedConnectionService;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8CK */
/* loaded from: classes5.dex */
public final class C8CK {
    public static C8CK A04;
    public static final C8Bo A05 = new C8Bo();
    public final TelecomManager A00;
    public final C0SJ A01;
    public final Set A02;
    public final Context A03;

    public C8CK(Context context) {
        this.A03 = context;
        Object systemService = context.getSystemService("telecom");
        if (systemService == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = (TelecomManager) systemService;
        this.A02 = new CopyOnWriteArraySet();
        this.A01 = new C0SJ(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0015  */
    @NeverInline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C8SN A00(C8CK c8ck, String str) {
        C8SN c8sn;
        C0SJ c0sj = c8ck.A01;
        synchronized (c0sj) {
            if (str != null) {
                c8sn = !c0sj.isEmpty() ? (C8SN) c0sj.get(str) : null;
            }
        }
        return c8sn;
    }

    public final CallEndpoint A01(String str) {
        C8SN c8snA00 = A00(this, str);
        if (c8snA00 != null) {
            return c8snA00.getCurrentCallEndpoint();
        }
        return null;
    }

    public final PhoneAccountHandle A02(Context context, String str) {
        List<PhoneAccountHandle> ownSelfManagedPhoneAccounts;
        PhoneAccountHandle next;
        C24750yX.A0G(str, 1);
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                ownSelfManagedPhoneAccounts = this.A00.getOwnSelfManagedPhoneAccounts();
                if (ownSelfManagedPhoneAccounts == null) {
                    C24750yX.A0F(ownSelfManagedPhoneAccounts);
                }
            } catch (IllegalStateException e) {
                C78333kU.A00.A05("RtcSelfManagedConnectionManager", "Failed to get existing phone accounts due to illegal state", e);
                ownSelfManagedPhoneAccounts = C17700kr.A00;
            }
        } else {
            ownSelfManagedPhoneAccounts = C17700kr.A00;
        }
        Iterator<PhoneAccountHandle> it = ownSelfManagedPhoneAccounts.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(next.getId(), str)) {
                break;
            }
        }
        PhoneAccountHandle phoneAccountHandle = next;
        if (ownSelfManagedPhoneAccounts.size() == 1 && phoneAccountHandle != null) {
            C78333kU.A00.A04("RtcSelfManagedConnectionManager", "Phone account is already registered for this user ID, retrieving handle.", null);
            return phoneAccountHandle;
        }
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("RtcSelfManagedConnectionManager", "Matching account not found \u2013 clearing all of them.", null);
        C8Bo.A00(context);
        Uri uriFromParts = Uri.fromParts("fb-messenger", str, null);
        PhoneAccountHandle phoneAccountHandle2 = new PhoneAccountHandle(new ComponentName(context, (Class<?>) RtcSelfManagedConnectionService.class), str);
        CharSequence applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
        C24750yX.A0C(applicationLabel);
        PhoneAccount.Builder capabilities = PhoneAccount.builder(phoneAccountHandle2, "User PhoneAccount").addSupportedUriScheme("fb-messenger").setAddress(uriFromParts).setShortDescription(context.getString(2132030403, applicationLabel)).setCapabilities(3080);
        Bundle bundle = new Bundle();
        bundle.putBoolean("android.telecom.extra.LOG_SELF_MANAGED_CALLS", false);
        capabilities.setExtras(bundle);
        try {
            this.A00.registerPhoneAccount(capabilities.build());
            c78333kU.A04("RtcSelfManagedConnectionManager", "Phone Account registered", null);
            return phoneAccountHandle2;
        } catch (IllegalArgumentException e2) {
            c78333kU.A05("RtcSelfManagedConnectionManager", "Too many phone accounts registered", e2);
            return null;
        } catch (SecurityException e3) {
            c78333kU.A05("RtcSelfManagedConnectionManager", "Unable to register Phone Account", e3);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x013d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0093 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C8SN A03(ConnectionRequest connectionRequest, boolean z) {
        Bundle bundle;
        Object objRemove;
        C8CK c8ck;
        C78333kU c78333kU;
        String str;
        String str2;
        Bundle extras = connectionRequest.getExtras();
        if (extras != null) {
            if (z) {
                bundle = extras;
            } else {
                bundle = extras.getBundle("android.telecom.extra.INCOMING_CALL_EXTRAS");
                if (bundle == null) {
                    c78333kU = C78333kU.A00;
                    str = "RtcSelfManagedConnectionManager";
                    str2 = "Invalid ConnectionRequest: incoming call extras are null";
                }
            }
            String string = bundle.getString("call_id");
            String string2 = bundle.getString("peer_display_name");
            if (string == null || (string2 == null && !z)) {
                C78333kU.A00.A06("RtcSelfManagedConnectionManager", AbstractC10760Rg.A1A("Invalid ConnectionRequest: callId is null: ", " | displayName is null: ", AnonymousClass001.A1T(string), string2 == null && !z), null);
                return null;
            }
            C8SN c8sn = new C8SN(this, string);
            c8sn.setConnectionProperties(128);
            c8sn.setAddress(connectionRequest.getAddress(), 1);
            c8sn.setCallerDisplayName(string2, 1);
            c8sn.setVideoState(connectionRequest.getVideoState());
            if (z) {
                c8sn.setDialing();
                c8sn.setAudioModeIsVoip(true);
            } else {
                c8sn.setRinging();
            }
            c8sn.setExtras(extras);
            C0SJ c0sj = this.A01;
            synchronized (c0sj) {
                c0sj.put(c8sn.A02, c8sn);
            }
            C78333kU c78333kU2 = C78333kU.A00;
            c78333kU2.A04("RtcSelfManagedConnectionManager", "Call connection added", null);
            for (C174218Bn c174218Bn : this.A02) {
                if (z) {
                    if (c174218Bn.A05 == null || !string.equals(c174218Bn.A07)) {
                        c78333kU2.A04("ConnectionServiceCoordinatorImpl", "onCreateOutgoingConnection: callId does not match current call ID, removing the connection", null);
                        C8CK c8ck2 = c174218Bn.A03;
                        if (c8ck2 == null) {
                            C24750yX.A0O("selfManagedConnectionManager");
                            throw C0RU.createAndThrow();
                        }
                        c8ck2.A06(string);
                        c174218Bn.A07 = null;
                        objRemove = c174218Bn.A0D.remove(string);
                    } else {
                        c78333kU2.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0Z("onCreateOutgoingConnection: callback.onContinueCall() for callId: ", string), null);
                        InterfaceC22123Ag7 interfaceC22123Ag7 = c174218Bn.A05;
                        if (interfaceC22123Ag7 != null) {
                            interfaceC22123Ag7.ByH();
                        }
                        c174218Bn.A05 = null;
                        objRemove = c174218Bn.A0D.get(string);
                        if (objRemove == null) {
                            throw AnonymousClass001.A0P("onCreateOutgoingConnection for untracked call");
                        }
                    }
                    String str3 = (String) objRemove;
                    FbUserSession fbUserSession = C19p.A07;
                    C1BN.A06((InterfaceC90234Iy) c174218Bn.A0B.A00.get());
                    if (str3 != null) {
                        C174218Bn.A02(str3, false, true);
                    }
                } else {
                    Map map = c174218Bn.A0D;
                    String str4 = (String) map.get(string);
                    if (c174218Bn.A04 != null) {
                        String str5 = c174218Bn.A07;
                        if (!string.equals(str5) && str5 != null) {
                            if (str4 == null) {
                            }
                            c8ck = c174218Bn.A03;
                            if (c8ck != null) {
                                C24750yX.A0O("selfManagedConnectionManager");
                                throw C0RU.createAndThrow();
                            }
                            c8ck.A06(string);
                            c174218Bn.A07 = null;
                            map.remove(string);
                            FbUserSession fbUserSession2 = C19p.A07;
                            C1BN.A06((InterfaceC90234Iy) c174218Bn.A0B.A00.get());
                            if (str4 == null) {
                            }
                        } else if (str4 != null) {
                            c78333kU2.A06("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0Z("onCreateIncomingConnection: callback.onContinueCall() for callId: ", string), null);
                            c174218Bn.A07 = string;
                            InterfaceC22123Ag7 interfaceC22123Ag72 = c174218Bn.A04;
                            if (interfaceC22123Ag72 != null) {
                                interfaceC22123Ag72.ByH();
                            }
                            c174218Bn.A04 = null;
                            FbUserSession fbUserSession22 = C19p.A07;
                            C1BN.A06((InterfaceC90234Iy) c174218Bn.A0B.A00.get());
                            if (str4 == null) {
                                C174218Bn.A02(str4, true, true);
                            }
                        }
                        c78333kU2.A05("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0Z("onCreateIncomingConnection for untracked call with telecom callId: ", string), null);
                        c8ck = c174218Bn.A03;
                        if (c8ck != null) {
                        }
                    }
                }
            }
            return c8sn;
        }
        c78333kU = C78333kU.A00;
        str = "RtcSelfManagedConnectionManager";
        str2 = "Invalid ConnectionRequest: extras are null";
        c78333kU.A06(str, str2, null);
        return null;
    }

    public final void A04(OutcomeReceiver outcomeReceiver, CallEndpoint callEndpoint, String str) {
        C8SN c8snA00 = A00(this, str);
        if (c8snA00 != null) {
            c8snA00.requestCallEndpointChange(callEndpoint, this.A03.getMainExecutor(), outcomeReceiver);
        } else {
            C78333kU.A00.A03("RtcSelfManagedConnectionManager", AbstractC10760Rg.A0Z("setAudioRoute no-op | callId: ", str));
            outcomeReceiver.onError(new CallEndpointException(AbstractC10760Rg.A0Z("No connection found for callId: ", str), 4));
        }
    }

    public final void A05(CallEndpoint callEndpoint) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((C174218Bn) it.next()).A07(callEndpoint);
        }
    }

    @NeverInline
    public final void A06(String str) {
        C24750yX.A0G(str, 0);
        C78333kU.A00.A04("RtcSelfManagedConnectionManager", "disconnectAndRemoveConnection", null);
        C8SN c8sn = (C8SN) this.A01.get(str);
        if (c8sn != null) {
            c8sn.A01(2);
        }
    }

    public final void A07(String str, int i) {
        CallApi callApiAZD;
        CallApi callApiAZD2;
        C24750yX.A0G(str, 0);
        for (C174218Bn c174218Bn : this.A02) {
            String str2 = c174218Bn.A07;
            if (str2 != null && str2.equals(str)) {
                C78333kU.A00.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0V("onConnectionStateChanged to ", i), null);
                Map map = c174218Bn.A0D;
                Object obj = map.get(str);
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                String str3 = (String) obj;
                if (i == 0) {
                    C174158Bg c174158Bg = c174218Bn.A0C;
                    C24750yX.A0G(str3, 0);
                    C8MG c8mg = (C8MG) C273418w.A0D(c174158Bg.A03);
                    Context context = c174158Bg.A00;
                    C8ML c8mlA00 = c8mg.A00(context, C8MK.A03, str3);
                    c8mlA00.A04 = true;
                    AbstractC93754aD.A0c(c174158Bg.A05).A0B(context, c8mlA00.A00());
                } else if (i != 1) {
                    if (i != 2) {
                        InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str3);
                        if (interfaceC186928qqA0U != null && (callApiAZD2 = interfaceC186928qqA0U.AZD()) != null) {
                            callApiAZD2.end(1, "ConnectionServiceHangUp", true);
                        }
                        Iterator it = c174218Bn.A0E.iterator();
                        while (it.hasNext()) {
                            ((AbstractC190368xq) it.next()).D4q(false);
                        }
                    } else {
                        AudioManager audioManager = c174218Bn.A01;
                        if (audioManager != null && !audioManager.isBluetoothScoOn() && c174218Bn.A09) {
                            AbstractC78323kT.A00(EnumC78313kS.A0D, null, str3, null, null);
                        }
                        InterfaceC186928qq interfaceC186928qqA0U2 = AbstractC165617oR.A0U(str3);
                        if (interfaceC186928qqA0U2 != null && (callApiAZD = interfaceC186928qqA0U2.AZD()) != null) {
                            callApiAZD.end(0, "ConnectionServiceRejectCall", true);
                        }
                    }
                    map.remove(str);
                } else {
                    C24750yX.A0G(str3, 0);
                }
            }
        }
    }

    public final void A08(String str, int i) {
        C8SN c8snA00 = A00(this, str);
        if (c8snA00 != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("AUDIO_CHANNEL", i);
            c8snA00.sendConnectionEvent("AUDIO_CHANNEL_CHANGED", bundleA0G);
        }
    }
}
