package p000X;

import android.content.Context;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: X.0u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22850u8 implements C0UJ {
    @Override // p000X.C0UJ
    public Set Bdn() {
        throw AnonymousClass001.A0T("Not implemented");
    }

    @Override // p000X.C0UJ
    public boolean CpT(C0U3 c0u3) {
        throw AnonymousClass001.A0T("Not implemented");
    }

    @Override // p000X.C0UJ
    public boolean D0T(C11310Tu c11310Tu) {
        throw AnonymousClass001.A0T("Not implemented");
    }

    @Override // p000X.C0UJ
    public void D0Y(long j) {
        throw AnonymousClass001.A0T("Not implemented");
    }

    @Override // p000X.C0UJ
    public C11310Tu B88(C0U3 c0u3) throws JSONException, IOException {
        JSONObject jSONObject;
        JSONException jSONException;
        try {
            Context contextA00 = FbInjector.A00();
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            JSONArray jSONArray = new JSONArray(new JSONTokener(((MobileConfigUnsafeContext) C1CO.A07()).BGD(36879707349713887L)));
            HashMap mapA0w = AnonymousClass001.A0w();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    jSONObject = jSONArray.getJSONObject(i);
                    C24750yX.A0C(jSONObject);
                } catch (UnsupportedEncodingException | IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException | JSONException unused) {
                }
                if (!jSONObject.has("id")) {
                    jSONException = new JSONException("Missing 'id' property");
                } else if (jSONObject.has("key")) {
                    String string = jSONObject.getString("id");
                    String string2 = jSONObject.getString("key");
                    C0U3 c0u3A00 = C0U3.A00(string);
                    byte[] bArrDecode = Base64.decode(string2, 8);
                    C24750yX.A0C(bArrDecode);
                    Charset charsetForName = Charset.forName("UTF-8");
                    C24750yX.A0C(charsetForName);
                    C11310Tu c11310Tu = new C11310Tu(c0u3A00, new String(bArrDecode, charsetForName));
                    mapA0w.put(c11310Tu.A00, c11310Tu);
                } else {
                    jSONException = new JSONException("Missing 'key' property");
                }
                throw jSONException;
            }
            if (mapA0w.containsKey(c0u3)) {
                return (C11310Tu) mapA0w.get(c0u3);
            }
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(c0u3, "Missing fallback key ", AnonymousClass001.A0k()));
        } catch (JSONException e) {
            throw new IOException("Unable to parse MobileConfig keys", e);
        }
    }
}
