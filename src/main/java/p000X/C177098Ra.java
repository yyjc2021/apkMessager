package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.webrtc.common.RtcUserCapabilitiesField;
import com.google.common.collect.ImmutableMap;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8Ra */
/* loaded from: classes5.dex */
public final class C177098Ra {
    public final C1Ae A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03 = C273518x.A00(65727);
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C177098Ra(C1Ae c1Ae) {
        this.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = C273318u.A03(interfaceC76673fl, 66397);
        this.A01 = C273318u.A03(interfaceC76673fl, 67899);
        this.A05 = C273318u.A03(interfaceC76673fl, 67090);
        this.A04 = C273318u.A03(interfaceC76673fl, 67058);
        this.A06 = C273318u.A03(interfaceC76673fl, 67102);
    }

    public final ImmutableMap A00(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        Charset charsetForName = Charset.forName("UTF-8");
        C24750yX.A0C(charsetForName);
        String str = new String(bArr, charsetForName);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        if (str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                try {
                    for (EnumC177128Rd enumC177128Rd : AbstractC177118Rc.A00) {
                        if (jSONObject.has(enumC177128Rd.A00())) {
                            switch (enumC177128Rd) {
                                case CAN_BE_MUTED:
                                case MK_INTERACTIVE_EFFECTS:
                                case INTERACTIVE_MULTIPLAYER:
                                case COWATCH:
                                case GROUP_COWATCH:
                                case MW_AV_ESCALATION:
                                case IG_MEDIA_PICKER:
                                case MULTIPEER_EFFECT:
                                case COWATCH_AD:
                                case LOCAL_MEDIA_SHARE:
                                    builder.put(enumC177128Rd, new RtcUserCapabilitiesField(jSONObject.getBoolean(enumC177128Rd.A00())));
                                    break;
                            }
                        }
                    }
                } catch (JSONException e) {
                    C78343kV.A03.A03("RtcUserCapabilitiesHelper", "Failed to parse user capabilities", e, new Object[0]);
                }
            } catch (JSONException e2) {
                C78343kV.A03.A03("RtcUserCapabilitiesHelper", "Invalid JSON string: %s", e2, str);
                C273418w.A06(this.A03).softReport("RtcUserCapabilitiesHelper", AbstractC10760Rg.A0Z("Failed to parse capability string: ", str), e2);
            }
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    public final boolean A01(CallModel callModel, EnumC177128Rd enumC177128Rd) {
        String str;
        byte[] bArr;
        if (callModel == null) {
            return false;
        }
        List<CallParticipant> listA0A = C8R2.A0A(callModel, true);
        if (!(listA0A instanceof Collection) || !listA0A.isEmpty()) {
            for (CallParticipant callParticipant : listA0A) {
                Map map = callModel.userCapabilities;
                if (map == null || (bArr = (byte[]) map.get(callParticipant.userId)) == null) {
                    boolean zAreEqual = C24750yX.areEqual(callParticipant.userId, callModel.selfParticipant.userId);
                    C78353kW c78353kW = C78343kV.A03;
                    StringBuilder sbA0n = AnonymousClass001.A0n("Failed UserCapability check for all users. ");
                    String strA00 = enumC177128Rd.A00();
                    if (zAreEqual) {
                        sbA0n.append(strA00);
                        str = ": Self participant does not have capability";
                    } else {
                        sbA0n.append(strA00);
                        str = ": Remote participant does not have capability";
                    }
                    c78353kW.A08("RtcUserCapabilitiesHelper", AnonymousClass001.A0e(str, sbA0n), new Object[0]);
                    return false;
                }
                if (!A00(bArr).containsKey(enumC177128Rd)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] A02(FbUserSession fbUserSession) {
        String lowerCase;
        JSONObject jSONObject = new JSONObject();
        C177108Rb c177108Rb = new C177108Rb(jSONObject, ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72620913358536934L) != 0);
        try {
            C273418w c273418wA03 = C273318u.A03(this.A00.A00.A00, 66454);
            for (EnumC177128Rd enumC177128Rd : AbstractC177118Rc.A00) {
                switch (enumC177128Rd.ordinal()) {
                    case 1:
                        this.A02.A00.get();
                        if (enumC177128Rd == EnumC177128Rd.INTERACTIVE_MULTIPLAYER) {
                            boolean z = ((C123995sc) C273418w.A0D(c273418wA03)).A01(false);
                            c177108Rb.invoke(enumC177128Rd.A00(), Boolean.valueOf(z));
                            lowerCase = enumC177128Rd.A00().toLowerCase(Locale.ROOT);
                            C24750yX.A0C(lowerCase);
                            break;
                        }
                    case 2:
                        this.A02.A00.get();
                        if (enumC177128Rd == EnumC177128Rd.INTERACTIVE_MULTIPLAYER) {
                            boolean z2 = ((C123995sc) c273418wA03.A00.get()).A01(false);
                            c177108Rb.invoke(enumC177128Rd.A00(), Boolean.valueOf(z2));
                            continue;
                        }
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    default:
                        continue;
                    case 7:
                        lowerCase = enumC177128Rd.A00().toLowerCase(Locale.ROOT);
                        C24750yX.A0C(lowerCase);
                        break;
                    case 8:
                        lowerCase = enumC177128Rd.A00().toLowerCase(Locale.ROOT);
                        C24750yX.A0C(lowerCase);
                        break;
                    case 9:
                    case 10:
                        this.A01.A00.get();
                        lowerCase = enumC177128Rd.A00();
                        break;
                    case 11:
                        lowerCase = enumC177128Rd.A00().toLowerCase(Locale.ROOT);
                        C24750yX.A0C(lowerCase);
                        break;
                    case 12:
                        c177108Rb.invoke(enumC177128Rd.A00(), true);
                        continue;
                    case 13:
                        this.A04.A00.get();
                        c177108Rb.invoke(enumC177128Rd.A00(), Boolean.valueOf(((C177188Rj) this.A05.A00.get()).A00()));
                        continue;
                    case 14:
                        c177108Rb.invoke(enumC177128Rd.A00(), Boolean.valueOf(((MobileConfigUnsafeContext) C177198Rk.A00((C177198Rk) this.A06.A00.get())).AcD(C1DO.A0A, 36315236977878607L)));
                        continue;
                    case 15:
                        c177108Rb.invoke(enumC177128Rd.A00(), Boolean.valueOf(((MobileConfigUnsafeContext) C177168Rh.A00((C177168Rh) this.A01.A00.get())).Ac4(36314575554093626L)));
                        continue;
                    case 20:
                        C1DO c1do = C1DO.A0A;
                        C24750yX.A0D(c1do);
                        if (!AbstractC189458wB.A01(c1do)) {
                            boolean z3 = AbstractC189458wB.A00(fbUserSession, c1do);
                            c177108Rb.invoke(enumC177128Rd.A00(), Boolean.valueOf(z3));
                            continue;
                        }
                }
                c177108Rb.invoke(lowerCase, false);
            }
        } catch (JSONException e) {
            C78343kV.A03.A03("RtcUserCapabilitiesHelper", "Failed to serialize user capabilities", e, new Object[0]);
        }
        String string = jSONObject.toString();
        C24750yX.A0C(string);
        Charset charsetForName = Charset.forName("UTF-8");
        C24750yX.A0C(charsetForName);
        byte[] bytes = string.getBytes(charsetForName);
        C24750yX.A0C(bytes);
        return bytes;
    }
}
