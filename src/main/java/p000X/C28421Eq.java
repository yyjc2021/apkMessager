package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Eq */
/* loaded from: classes2.dex */
public final class C28421Eq implements C47l, InterfaceC882349d {
    public Set A00;
    public JSONObject A01;

    @Override // p000X.C47l
    public boolean ALo() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155858190276534L);
    }

    @Override // p000X.C47l
    public boolean ANT() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848978024385L);
    }

    @Override // p000X.C47l
    public boolean AOQ() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848977500091L);
    }

    @Override // p000X.C47l
    public boolean AQC() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848977827776L);
    }

    @Override // p000X.C47l
    public boolean AQS() {
        C1BN.A0D(FbInjector.A00());
        return C18N.A1X(C1CO.A08(), 36312848977696702L);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0059 A[Catch: JSONException -> 0x0061, TryCatch #0 {JSONException -> 0x0061, blocks: (B:59:0x0051, B:61:0x0059), top: B:69:0x0051 }] */
    @Override // p000X.C47l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Ams(String str) {
        String str2;
        long j = -1;
        if (this.A01 == null) {
            try {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                synchronized (this) {
                    if (this.A01 == null) {
                        JSONObject jSONObject = new JSONObject();
                        String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36875798930850420L, "");
                        if (!strBGE.equals("")) {
                            jSONObject = new JSONObject(strBGE);
                        }
                        this.A01 = jSONObject;
                    }
                }
            } catch (JSONException e) {
                e = e;
                str2 = "Exception when de-serializing event latency overrides";
                C18960nH.A0I("AnalyticsExperimentConfigMobileConfig", str2, e);
                return j;
            }
            try {
                if (this.A01.has(str)) {
                    j = (long) this.A01.getDouble(str);
                    return j;
                }
            } catch (JSONException e2) {
                e = e2;
                str2 = "Exception when getting value for event latency override";
                C18960nH.A0I("AnalyticsExperimentConfigMobileConfig", str2, e);
                return j;
            }
        } else if (this.A01.has(str)) {
        }
        return j;
    }

    @Override // p000X.C47l
    public long Arb() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594323953092772L);
    }

    @Override // p000X.C47l
    public long Avi() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594323952961698L);
    }

    @Override // p000X.C47l
    public long B2L() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594323953027235L);
    }

    @Override // p000X.C47l
    public long BSf() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594323953223845L);
    }

    @Override // p000X.C47l
    public boolean BUz() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848976910265L);
    }

    @Override // p000X.C47l
    public boolean BbO() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848976779192L);
    }

    @Override // p000X.C47l
    public int Bj2() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594323953420454L);
    }

    @Override // p000X.C47l
    public boolean BlZ() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848976648119L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.AbstractCollection, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Set] */
    @Override // p000X.InterfaceC882349d
    public boolean D87(String str) {
        if (this.A00 == null) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            synchronized (this) {
                if (this.A00 == null) {
                    ?? hashSet = new HashSet();
                    try {
                        JSONArray jSONArray = new JSONArray(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36875798930457203L));
                        for (int i = 0; i < jSONArray.length(); i++) {
                            hashSet.add(jSONArray.getString(i));
                        }
                    } catch (JSONException e) {
                        C18960nH.A0I("AnalyticsExperimentConfigMobileConfig", "Failed to parse de-identified events", e);
                        hashSet = Collections.emptySet();
                    }
                    this.A00 = hashSet;
                }
            }
        }
        return this.A00.contains(str);
    }

    @Override // p000X.C47l
    public boolean DJn() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848976975802L);
    }

    @Override // p000X.C47l
    public boolean DJz() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848977565628L);
    }

    @Override // p000X.C47l
    public void DK2() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848976123828L);
    }

    @Override // p000X.C47l
    public boolean DK5() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312848976451509L);
    }
}
