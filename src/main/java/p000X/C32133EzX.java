package p000X;

import android.content.Context;
import android.location.Geocoder;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.Place;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.EzX */
/* loaded from: classes7.dex */
public final class C32133EzX extends AbstractC42502KAa {
    public Context A00;
    public Geocoder A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public static final Address A00(C32133EzX c32133EzX, List list, double d, double d2) {
        String string = list.isEmpty() ? c32133EzX.A00.getString(2132030543) : ((android.location.Address) list.get(0)).getAddressLine(0);
        C2N6.A07(string, "localizedAddress");
        return new Address(new Location(AnonymousClass001.A0x(), d, d2, -1, -1L), string, false);
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x003e: INVOKE (r4 I:kotlin.jvm.functions.Function1), (r0 I:java.lang.Object) INTERFACE call: kotlin.jvm.functions.Function1.invoke(java.lang.Object):java.lang.Object A[MD:(java.lang.Object):java.lang.Object (m)], block:B:31:0x003e */
    private final void A01(Function1 function1, Function1 function12, double d, double d2) throws IOException {
        Function1 function1Invoke;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                this.A01.getFromLocation(d, d2, 1, new GUX(this, function1, function12, d, d2));
                return;
            }
            List<android.location.Address> fromLocation = this.A01.getFromLocation(d, d2, 1);
            if (fromLocation == null || fromLocation.isEmpty()) {
                return;
            }
            function1.invoke(A00(this, fromLocation, d, d2));
        } catch (IOException e) {
            function1Invoke.invoke(e);
        }
    }

    @Override // p000X.AbstractC42502KAa
    public void A02(InterfaceC36416HRw interfaceC36416HRw, Address address, String str, String str2) throws IOException {
        C24750yX.A0I(str, address);
        HKD hkd = new HKD(null, this, interfaceC36416HRw, str, str2, 2);
        String str3 = address.A01;
        C24750yX.A0C(str3);
        if (str3.length() != 0) {
            hkd.invoke(address);
            return;
        }
        Location location = address.A00;
        A01(hkd, new C22554AnZ(interfaceC36416HRw, 11), location.A00, location.A01);
    }

    @Override // p000X.AbstractC42502KAa
    public void A03(EnumC32492FMk enumC32492FMk, String str, String str2, String str3, String str4, String str5, String str6) throws JSONException, NumberFormatException {
        Object string;
        String str7 = str4;
        C24750yX.A0G(str, 0);
        C18P.A1I(str2, str3);
        C34173GAr c34173GAr = (C34173GAr) C273418w.A0D(this.A05);
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKeyA01 = C8A2.A01(str);
        C24750yX.A0G(fbUserSession, 0);
        SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams(null, null, null, null, "none", null, null, null, null, null, null, null, null, null, null, str3, null, null, null, null, null, 0, 3003, false);
        A6P a6p = (A6P) C273418w.A0D(c34173GAr.A04);
        SentShareAttachment sentShareAttachmentA00 = GF5.A00(null, null, sendTamXMAMessageParams);
        C5QF c5qfA0L = ECH.A0L(fbUserSession, threadKeyA01, a6p, str6);
        c5qfA0L.A0S = sentShareAttachmentA00;
        Message messageA0g = AbstractC93734aB.A0g(c5qfA0L);
        C34173GAr c34173GAr2 = (C34173GAr) C273418w.A0D(this.A05);
        String str8 = ((FbUserSessionImpl) fbUserSession).A00;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (str4 == null) {
            str7 = "";
        }
        try {
            jSONObjectA15.put(AbstractC93724aA.A00(1124), str7);
        } catch (JSONException unused) {
        }
        try {
            jSONObjectA15.put("session_id", str3);
        } catch (JSONException unused2) {
        }
        try {
            jSONObjectA15.put(C18M.A00(575), enumC32492FMk.toString());
        } catch (JSONException unused3) {
        }
        try {
            jSONObjectA15.put("user_id", str8);
        } catch (JSONException unused4) {
        }
        Long lValueOf = Long.valueOf(C273418w.A00(c34173GAr2.A02));
        String strA00 = AbstractC93724aA.A00(335);
        if (lValueOf == null || (string = lValueOf.toString()) == null) {
            try {
                string = JSONObject.NULL;
            } catch (JSONException unused5) {
            }
        }
        jSONObjectA15.put(strA00, string);
        try {
            jSONObjectA15.put("server_thread_key", str2);
        } catch (JSONException unused6) {
        }
        String strA002 = AbstractC93724aA.A00(1219);
        try {
            if (str5 == null) {
                AbstractC93734aB.A1Z(strA002, jSONObjectA15);
            } else {
                jSONObjectA15.put(strA002, str5);
            }
        } catch (JSONException unused7) {
        }
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("__typename", "XMSGXmaLiveLocationMetadata");
        } catch (JSONException unused8) {
        }
        try {
            jSONObjectA152.put(AbstractC93724aA.A00(1287), jSONObjectA15);
        } catch (JSONException unused9) {
        }
        EZX ezx = new EZX();
        ezx.A03(EnumC138776ej.SINGLE, "layout_type");
        ezx.A05(TraceFieldType.ContentType, 3003);
        ezx.A04("is_shareable", false);
        EZW ezw = new EZW();
        try {
            jSONObjectA152.put("__typename", "XMSGXmaLocationTemplateData");
        } catch (JSONException unused10) {
        }
        try {
            AbstractC93734aB.A1O(ezw, jSONObjectA152, "custom_template_data");
        } catch (JSONException unused11) {
        }
        EZZ.A02(ezw, ezx);
        ((C5QQ) C273418w.A0D(this.A03)).A0N(C5QV.A0K, new C5XE(ezx.A00), messageA0g, null, NavigationTrigger.A03("encrypted_location_share"), "encrypted_location_share", null, false);
    }

    @Override // p000X.InterfaceC44516Kxy
    public void AXt(InterfaceC36417HRx interfaceC36417HRx, double d, double d2) throws IOException {
        A01(new C22554AnZ(interfaceC36417HRx, 9), new C22554AnZ(interfaceC36417HRx, 10), d, d2);
    }

    @Override // p000X.InterfaceC44516Kxy
    public void D7F(InterfaceC36416HRw interfaceC36416HRw, Place place, String str) {
        C18960nH.A0E("EncryptedPointOfInterestRepository", "sharePlace should not be called for encrypted location share as we do not support Place ID");
    }
}
