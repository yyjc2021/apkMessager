package p000X;

import android.util.JsonReader;
import android.util.JsonToken;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.NoJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49440NoJ implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetVoltronInfoMethod";
    public FbUserSession A00;
    public C48062Msw A01;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C48292Myj c48292Myj = (C48292Myj) obj;
        C24750yX.A0G(c48292Myj, 0);
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0D = "getVoltronInfo";
        c864640tA0G.A0F = "android_app_modules";
        c864640tA0G.A0E = "GET";
        c864640tA0G.A02();
        c864640tA0G.A0J = c48292Myj.A01();
        c864640tA0G.A06 = C0RG.A0N;
        c864640tA0G.A0Q = true;
        c864640tA0G.A0L = true;
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws IOException {
        C24750yX.A0G(c867842a, 1);
        try {
            C48062Msw c48062Msw = this.A01;
            int i = c867842a.A00;
            Object obj2 = c867842a.A03;
            boolean z = obj2 instanceof InputStream;
            String strA00 = AbstractC76793hO.A00(325);
            if (!z) {
                Preconditions.checkState(z, strA00);
                throw C0RU.createAndThrow();
            }
            InputStream inputStream = (InputStream) obj2;
            C24750yX.A0C(inputStream);
            try {
                if (i != 200) {
                    throw AnonymousClass001.A0H(AbstractC10760Rg.A0V(AbstractC76793hO.A00(347), i));
                }
                try {
                    JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, "UTF-8"));
                    try {
                        jsonReader.beginObject();
                        if (!jsonReader.hasNext()) {
                            throw AnonymousClass001.A0H("No data key found");
                        }
                        String strNextName = jsonReader.nextName();
                        if (!C24750yX.areEqual(strNextName, "data")) {
                            throw C18O.A0P("Expected key data, got ", strNextName);
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext() && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                            jsonReader.beginObject();
                            String strNextString = null;
                            String strNextString2 = null;
                            String strNextString3 = null;
                            String strNextString4 = null;
                            while (jsonReader.hasNext()) {
                                String strNextName2 = jsonReader.nextName();
                                if (strNextName2 != null) {
                                    int iHashCode = strNextName2.hashCode();
                                    if (iHashCode != 3355) {
                                        if (iHashCode != 3195150) {
                                            if (iHashCode != 3373707) {
                                                if (iHashCode == 1109408053 && strNextName2.equals("download_uri")) {
                                                    if (strNextString4 != null) {
                                                        throw C18O.A0P("Duplicate value for name ", strNextName2);
                                                    }
                                                    strNextString4 = jsonReader.nextString();
                                                }
                                            } else if (strNextName2.equals("name")) {
                                                if (strNextString != null) {
                                                    throw C18O.A0P("Duplicate value for name ", strNextName2);
                                                }
                                                strNextString = jsonReader.nextString();
                                            }
                                        } else if (strNextName2.equals("hash")) {
                                            if (strNextString2 != null) {
                                                throw C18O.A0P("Duplicate value for name ", strNextName2);
                                            }
                                            strNextString2 = jsonReader.nextString();
                                        }
                                    } else if (AbstractC44810L6p.A1V(strNextName2)) {
                                        if (strNextString3 != null) {
                                            throw C18O.A0P("Duplicate value for name ", strNextName2);
                                        }
                                        strNextString3 = jsonReader.nextString();
                                    }
                                }
                                throw C18O.A0P("Unexpected name: ", strNextName2);
                            }
                            jsonReader.endObject();
                            if (strNextString == null || strNextString2 == null) {
                                throw AnonymousClass001.A0H(AbstractC10760Rg.A0x("Server returned null values name: ", strNextString, ", hash: ", strNextString2));
                            }
                            AnonymousClass106 anonymousClass106 = new AnonymousClass106();
                            anonymousClass106.A03 = strNextString;
                            anonymousClass106.A01 = strNextString2;
                            anonymousClass106.A02 = strNextString3;
                            anonymousClass106.A00 = strNextString4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(anonymousClass106);
                        }
                        jsonReader.endArray();
                        jsonReader.endObject();
                        jsonReader.close();
                        c48062Msw.A00 = arrayListA0t;
                        c48062Msw.A00 = arrayListA0t;
                        NGX ngx = c48062Msw.A01;
                        ngx.A03(null, 1, arrayListA0t.size());
                        List list = c48062Msw.A00;
                        C24750yX.A0F(list);
                        if (list.isEmpty()) {
                            ngx.A04(AnonymousClass001.A0T("Failed to download module - no metadata found."), 4);
                        }
                        return null;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(jsonReader, th);
                            throw th2;
                        }
                    }
                } catch (IllegalStateException e) {
                    throw new IOException(e);
                }
            } catch (IOException e2) {
                throw e2;
            }
        } catch (IOException e3) {
            throw e3;
        }
    }
}
