package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.telecom.CallEndpoint;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import com.facebook.acra.util.JavaProcFileReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8Bn */
/* loaded from: classes5.dex */
public final class C174218Bn {
    public int A00;
    public AudioManager A01;
    public PhoneAccountHandle A02;
    public C8CK A03;
    public InterfaceC22123Ag7 A04;
    public InterfaceC22123Ag7 A05;
    public Integer A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public final Context A0A;
    public final C273418w A0B;
    public final C174158Bg A0C;
    public final Map A0D;
    public final Set A0E;
    public final Function2 A0F;
    public final Function1 A0G;

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C174218Bn(Context context, C174158Bg c174158Bg, Function1 function1, Function1 function12, Function2 function2) {
        String str;
        C24750yX.A0G(c174158Bg, 2);
        C24750yX.A0G(function1, 3);
        C24750yX.A0G(function2, 4);
        C24750yX.A0G(function12, 5);
        this.A0A = context;
        this.A0C = c174158Bg;
        this.A0G = function1;
        this.A0F = function2;
        this.A0B = C273318u.A01(context, 65552);
        this.A0E = new CopyOnWriteArraySet();
        this.A0D = new HashMap();
        if (!c174158Bg.A06) {
            if (Build.VERSION.SDK_INT >= 30) {
                C8Bo.A00(context);
                return;
            }
            return;
        }
        C8CK c8ck = (C8CK) function12.invoke(context);
        this.A03 = c8ck;
        if (c8ck != null) {
            FbUserSession fbUserSession = c174158Bg.A01;
            String str2 = ((FbUserSessionImpl) fbUserSession).A00;
            C03G c03g = new C03G();
            ((C2BR) c174158Bg.A04.A00.get()).A00(c174158Bg.A00, fbUserSession, new UserKey(EnumC27841Bf.FACEBOOK, str2)).A02(new C90O(c03g, 2));
            User user = (User) c03g.element;
            PhoneAccountHandle phoneAccountHandleA02 = c8ck.A02(context, (user == null || (str = user.A1M) == null) ? C18P.A0i() : str);
            this.A02 = phoneAccountHandleA02;
            boolean z = phoneAccountHandleA02 != null;
            this.A08 = z;
            if (!z) {
                return;
            }
            C8CK c8ck2 = this.A03;
            if (c8ck2 != null) {
                c8ck2.A02.add(this);
                Object systemService = context.getSystemService("audio");
                if (systemService != null) {
                    this.A01 = (AudioManager) systemService;
                    return;
                }
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            } else {
                C24750yX.A0O("selfManagedConnectionManager");
            }
        }
        throw C0RU.createAndThrow();
    }

    public static final void A00(InterfaceC22123Ag7 interfaceC22123Ag7, C174218Bn c174218Bn, String str, String str2, int i, boolean z) {
        if (i == 0) {
            c174218Bn.A07 = str;
            return;
        }
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A06("ConnectionServiceCoordinatorImpl", "Connection Failed: callback.onCallNotPermitted()", null);
        interfaceC22123Ag7.Bsd();
        A02(str2, z, false);
        c174218Bn.A04 = null;
        c174218Bn.A05 = null;
        c174218Bn.A0D.remove(str);
        c78333kU.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0Z("handleConnectionResult: removed call ID mapping for ", str), null);
    }

    public static final void A01(C174218Bn c174218Bn) {
        Function1 function1 = c174218Bn.A0G;
        if (C24750yX.areEqual(function1, AbstractC174188Bk.A00)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Map map = c174218Bn.A0D;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            if (!AbstractC165627oS.A1Z(entryA13.getValue(), function1)) {
                arrayList.add(entryA13.getKey());
            }
        }
        if (!arrayList.isEmpty()) {
            AbstractC78323kT.A00(EnumC78313kS.A0G, null, AbstractC93744aC.A0t(AbstractC12100Xa.A0U(arrayList), map), null, C18O.A0x("count", String.valueOf(arrayList.size())));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            C8CK c8ck = c174218Bn.A03;
            if (c8ck == null) {
                C24750yX.A0O("selfManagedConnectionManager");
                throw C0RU.createAndThrow();
            }
            c8ck.A06(strA0h);
            map.remove(strA0h);
            if (C24750yX.areEqual(c174218Bn.A07, strA0h)) {
                c174218Bn.A07 = null;
                c174218Bn.A09 = false;
            }
        }
    }

    public static final void A02(String str, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        AbstractC78323kT.A00(EnumC78313kS.A0E, null, str, null, C05A.A0D(new C03R("is_incoming", String.valueOf(z)), new C03R("is_successful", String.valueOf(z2))));
    }

    public int A03() {
        C8CK c8ck = this.A03;
        if (c8ck == null) {
            C24750yX.A0O("selfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        String str = this.A07;
        C8SN c8snA00 = C8CK.A00(c8ck, str);
        if (c8snA00 != null && c8snA00.getCallAudioState() != null) {
            return c8snA00.getCallAudioState().getRoute();
        }
        C78333kU.A00.A04("RtcSelfManagedConnectionManager", AbstractC10760Rg.A0Z("getAudioRoute defaulting to earpiece | callId: ", str), null);
        return 1;
    }

    public CallEndpoint A04() {
        C8CK c8ck = this.A03;
        if (c8ck != null) {
            return c8ck.A01(this.A07);
        }
        C24750yX.A0O("selfManagedConnectionManager");
        throw C0RU.createAndThrow();
    }

    public List A05() {
        C8CK c8ck = this.A03;
        if (c8ck == null) {
            C24750yX.A0O("selfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        String str = this.A07;
        C8SN c8snA00 = C8CK.A00(c8ck, str);
        if (c8snA00 == null) {
            C78333kU.A00.A04("RtcSelfManagedConnectionManager", AbstractC10760Rg.A0Z("getAvailableCallEndpoints no-op | callId: ", str), null);
        } else {
            List list = c8snA00.A00;
            if (list != null) {
                return list;
            }
        }
        return C17700kr.A00;
    }

    public void A06(OutcomeReceiver outcomeReceiver, CallEndpoint callEndpoint) {
        C8CK c8ck = this.A03;
        if (c8ck == null) {
            C24750yX.A0O("selfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        c8ck.A04(outcomeReceiver, callEndpoint, this.A07);
    }

    public void A07(CallEndpoint callEndpoint) {
        Iterator it = this.A0E.iterator();
        while (it.hasNext()) {
            ((C8CL) it.next()).A09(callEndpoint);
        }
    }

    public void A08(CallParticipant callParticipant, InterfaceC22123Ag7 interfaceC22123Ag7, String str, boolean z) {
        String string;
        String string2;
        int i;
        C24750yX.A0G(str, 1);
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("ConnectionServiceCoordinatorImpl", "receiveIncomingCall", null);
        if (!this.A08) {
            throw AnonymousClass001.A0P("receiveIncomingCall must only be called if connection service is enabled");
        }
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A0B.A00.get());
        A01(this);
        this.A04 = interfaceC22123Ag7;
        UserProfile userProfile = callParticipant.userProfile;
        if (userProfile == null || (string = userProfile.thirdPartyId) == null) {
            c78333kU.A04("ConnectionServiceCoordinatorImpl", "Third party ID not available. Using fallback UUID for peer ID", null);
            string = AbstractC066106z.A00().toString();
        }
        UserProfile userProfile2 = callParticipant.userProfile;
        if (userProfile2 == null || (string2 = userProfile2.name) == null) {
            Context context = this.A0A;
            string2 = context.getString(2132019658, context.getPackageManager().getApplicationLabel(context.getApplicationInfo()));
            C24750yX.A0C(string2);
        }
        AbstractC78323kT.A00(EnumC78313kS.A0I, null, str, null, C03S.A01(new C03R("is_incoming", String.valueOf(true))));
        this.A0D.put(string, str);
        c78333kU.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0x("receiveIncomingCall: added call ID mapping ", string, JavaProcFileReader.LS_SYMLINK_ARROW, str), null);
        C8CK c8ck = this.A03;
        if (c8ck == null) {
            C24750yX.A0O("selfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        PhoneAccountHandle phoneAccountHandle = this.A02;
        if (phoneAccountHandle == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(string, 0);
        TelecomManager telecomManager = c8ck.A00;
        if (telecomManager.isIncomingCallPermitted(phoneAccountHandle)) {
            Uri uriFromParts = Uri.fromParts("fb-messenger", string, null);
            Bundle bundle = new Bundle();
            if (z) {
                bundle.putInt("android.telecom.extra.START_CALL_WITH_VIDEO_STATE", 3);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("call_id", string);
            bundle2.putString("CALL_APP", "rp_parties");
            bundle2.putInt("UI_CAPABILITY_BITMASK", 7);
            bundle2.putString("peer_display_name", string2);
            bundle.putParcelable("android.telecom.extra.INCOMING_CALL_EXTRAS", bundle2);
            bundle.putParcelable("android.telecom.extra.INCOMING_CALL_ADDRESS", uriFromParts);
            try {
                telecomManager.addNewIncomingCall(phoneAccountHandle, bundle);
                c78333kU.A04("RtcSelfManagedConnectionManager", "Incoming call added through Telecom Manager", null);
                i = 0;
            } catch (SecurityException e) {
                c78333kU.A05("RtcSelfManagedConnectionManager", "Failed to add incoming call", e);
                i = 2;
            }
        } else {
            c78333kU.A06("RtcSelfManagedConnectionManager", AbstractC10760Rg.A0Z("Incoming call not permitted for this Phone Account Handle: ", phoneAccountHandle.getId()), null);
            i = 1;
        }
        A00(interfaceC22123Ag7, this, string, str, i, true);
    }

    public void A09(C8CL c8cl) {
        this.A0E.add(c8cl);
        if (Build.VERSION.SDK_INT >= 34) {
            C8CK c8ck = this.A03;
            if (c8ck == null) {
                C24750yX.A0O("selfManagedConnectionManager");
                throw C0RU.createAndThrow();
            }
            CallEndpoint callEndpointA01 = c8ck.A01(this.A07);
            if (callEndpointA01 != null) {
                c8cl.A09(callEndpointA01);
            }
        }
    }

    public void A0A(String str) {
        C24750yX.A0G(str, 0);
        Map map = this.A0D;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (C24750yX.areEqual(entryA13.getValue(), str)) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        String str2 = (String) AbstractC12100Xa.A0O(linkedHashMapA10.keySet());
        if (str2 != null) {
            C8CK c8ck = this.A03;
            if (c8ck == null) {
                C24750yX.A0O("selfManagedConnectionManager");
                throw C0RU.createAndThrow();
            }
            c8ck.A06(str2);
            map.remove(str2);
            if (C24750yX.areEqual(this.A07, str2)) {
                this.A07 = null;
                this.A09 = false;
            }
        }
    }

    public boolean A0B(int i) {
        C8CK c8ck = this.A03;
        if (c8ck == null) {
            C24750yX.A0O("selfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        String str = this.A07;
        C8SN c8snA00 = C8CK.A00(c8ck, str);
        if (c8snA00 != null) {
            c8snA00.setAudioRoute(i);
            return true;
        }
        C78333kU.A00.A03("RtcSelfManagedConnectionManager", AbstractC10760Rg.A0Z("setAudioRoute no-op | callId: ", str));
        this.A06 = Integer.valueOf(i);
        return false;
    }
}
