package p000X;

import android.os.Process;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.pushlite.hpke.JsonKeypair;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.voicecard.core.impl.p130ui.litho.VoiceCardBotTranscriptionComponentV3;
import com.meta.trusteddevice.attestation.credentialstore.AttestedCredential;
import java.io.File;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.AkZ */
/* loaded from: classes6.dex */
public final class C22373AkZ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f857$t;
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22373AkZ(String str, int i) {
        super(1);
        this.f857$t = i;
        this.A00 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00aa A[PHI: r7
      0x00aa: PHI (r7v29 java.lang.Object) = (r7v31 java.lang.Object), (r7v32 java.lang.Object), (r7v33 java.lang.Object) binds: [B:143:0x00a0, B:121:0x0034, B:108:0x000b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC60094U7o interfaceC60094U7o;
        Map mapA0y;
        boolean z;
        C58462jc c58462jc;
        String strA0A;
        String strA0Z;
        String strA0Z2;
        boolean z2;
        Object obj2;
        switch (this.f857$t) {
            case 0:
                interfaceC60094U7o = (InterfaceC60094U7o) obj;
                THm.A01(interfaceC60094U7o, this.A00);
                return C0Es.A00;
            case 1:
                WorkDatabase workDatabase = (WorkDatabase) obj;
                C24750yX.A0G(workDatabase, 0);
                C0L8 c0l8 = C101824pG.A0O;
                C102894rF c102894rF = (C102894rF) workDatabase.A0M();
                Object objApply = c0l8.apply(DBUtil__DBUtil_androidKt.A02(c102894rF.A02, new C50237OHx(this.A00, c102894rF, 0), true, true));
                C24750yX.A0C(objApply);
                return objApply;
            case 2:
                JSONObject jSONObject = (JSONObject) obj;
                C24750yX.A0G(jSONObject, 0);
                String strOptString = jSONObject.optString("uid", "");
                C24750yX.A0C(strOptString);
                String str = this.A00;
                C24750yX.A0F(str);
                return new BRZ(strOptString, jSONObject.optString("value", ""), str, 0);
            case 3:
                JSONObject jSONObject2 = (JSONObject) obj;
                C24750yX.A0G(jSONObject2, 0);
                String strOptString2 = jSONObject2.optString("uid", "");
                C24750yX.A0C(strOptString2);
                return new BRZ(strOptString2, jSONObject2.optString("value", ""), this.A00, 0);
            case 4:
                File file = (File) obj;
                C24750yX.A0G(file, 0);
                File parentFile = file.getParentFile();
                obj2 = file;
                if (parentFile != null) {
                    return new File(parentFile, this.A00);
                }
            case 5:
                return C24750yX.A04(this.A00);
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                Object obj3 = this.A00;
                obj2 = obj3;
                return obj3 == null ? "" : obj2;
            case 10:
                BaseItem baseItem = (BaseItem) obj;
                return AbstractC22353AkE.A0q(C24750yX.areEqual(baseItem != null ? baseItem.A09 : null, this.A00));
            case 11:
                C4BP c4bp = (C4BP) obj;
                C24750yX.A0G(c4bp, 0);
                return c4bp.An2(this.A00);
            case 12:
                mapA0y = (Map) obj;
                z = false;
                C24750yX.A0G(mapA0y, 0);
                mapA0y.put("name", this.A00);
                mapA0y.put("wasInterrupted", Boolean.valueOf(z));
                mapA0y.put("threadPriority", Integer.valueOf(Process.getThreadPriority(Process.myTid())));
                return C0Es.A00;
            case 13:
                mapA0y = AbstractC22355AkG.A0y(obj);
                mapA0y.put("name", this.A00);
                z = true;
                mapA0y.put("wasInterrupted", Boolean.valueOf(z));
                mapA0y.put("threadPriority", Integer.valueOf(Process.getThreadPriority(Process.myTid())));
                return C0Es.A00;
            case 14:
            case 15:
            case 16:
                mapA0y = AbstractC22355AkG.A0y(obj);
                mapA0y.put("name", this.A00);
                mapA0y.put("threadPriority", Integer.valueOf(Process.getThreadPriority(Process.myTid())));
                return C0Es.A00;
            case 17:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                interfaceC60094U7o = (InterfaceC60094U7o) obj;
                C24750yX.A0G(interfaceC60094U7o, 0);
                THm.A01(interfaceC60094U7o, this.A00);
                return C0Es.A00;
            case 18:
                C1925195w c1925195w = (C1925195w) obj;
                C24750yX.A0G(c1925195w, 0);
                String str2 = this.A00;
                int i = c1925195w.A00;
                EnumC177648We enumC177648We = c1925195w.A01;
                C18P.A1I(enumC177648We, str2);
                return new C1925195w(enumC177648We, str2, i);
            case 19:
            case 20:
                AbstractC22352AkD.A1P(obj);
                return this.A00;
            case 21:
                return AbstractC10760Rg.A0Z(AbstractC22356AkH.A0v(obj), this.A00);
            case 22:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                TLT tlt = QIM.A02;
                if (abstractC1519679d == null || (c58462jc = (C58462jc) abstractC1519679d.A03) == null) {
                    throw C18O.A0W("null model. musicId: ", this.A00);
                }
                return tlt.A01(c58462jc);
            case 23:
                C7TU c7tu = (C7TU) obj;
                C24750yX.A0G(c7tu, 0);
                strA0A = c7tu.A0A();
                return Boolean.valueOf(C24750yX.areEqual(strA0A, this.A00));
            case 24:
                JsonKeypair jsonKeypair = (JsonKeypair) obj;
                C24750yX.A0G(jsonKeypair, 0);
                strA0A = jsonKeypair.A00;
                return Boolean.valueOf(C24750yX.areEqual(strA0A, this.A00));
            case 25:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 36:
                return this.A00;
            case 26:
                C24750yX.A0G(this.A00, 1);
                return new C27083Coa();
            case 27:
                JY6 jy6 = (JY6) obj;
                C24750yX.A0G(jy6, 0);
                strA0A = jy6.A00();
                return Boolean.valueOf(C24750yX.areEqual(strA0A, this.A00));
            case 28:
                AbstractC165617oR.A0b(obj).Bou(this.A00);
                return C0Es.A00;
            case 29:
                AbstractC165617oR.A0b(obj).BqC(this.A00);
                return C0Es.A00;
            case 30:
                AbstractC165617oR.A0b(obj).CKJ(this.A00);
                return C0Es.A00;
            case 31:
                AbstractC165617oR.A0b(obj).CXN(this.A00);
                return C0Es.A00;
            case 32:
                C167227rv c167227rv = (C167227rv) obj;
                C24750yX.A0G(c167227rv, 0);
                strA0A = c167227rv.BNI();
                return Boolean.valueOf(C24750yX.areEqual(strA0A, this.A00));
            case 34:
                AnonymousClass813 anonymousClass813 = (AnonymousClass813) obj;
                C24750yX.A0G(anonymousClass813, 0);
                anonymousClass813.A03 = this.A00;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC22425AlP abstractC22425AlP = (AbstractC22425AlP) obj;
                C24750yX.A0G(abstractC22425AlP, 0);
                abstractC22425AlP.A05 = this.A00;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InterfaceC60094U7o interfaceC60094U7o2 = (InterfaceC60094U7o) obj;
                C24750yX.A0G(interfaceC60094U7o2, 0);
                THm.A01(interfaceC60094U7o2, this.A00);
                THm.A00(interfaceC60094U7o2, 5);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                InterfaceC60094U7o interfaceC60094U7o3 = (InterfaceC60094U7o) obj;
                C24750yX.A0G(interfaceC60094U7o3, 0);
                interfaceC60094U7o3.Cvk(T9h.A0O, this.A00);
                interfaceC60094U7o3.Cvk(T9h.A0b, Float.valueOf(0.0f));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                c27632Cyy.A02().A0A(new C0QJ(16, this.A00));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                D5X d5x = (D5X) obj;
                C24750yX.A0G(d5x, 0);
                String str3 = d5x.A01;
                String str4 = this.A00;
                String strA0Z3 = AbstractC10760Rg.A0Z(str3, str4);
                boolean z3 = d5x.A05;
                d5x.A04.set(str3.length() + 1);
                if (!z3) {
                    strA0Z = AbstractC10760Rg.A0Z(d5x.A00, str4);
                } else {
                    if (d5x.A02.length() == 0 && C24750yX.areEqual(str4, " ")) {
                        strA0Z = d5x.A00;
                        strA0Z2 = d5x.A02;
                        z2 = d5x.A05;
                        return D5X.A00(strA0Z, strA0Z2, strA0Z3, d5x.A03, d5x.A04, z2);
                    }
                    strA0Z = d5x.A00;
                }
                strA0Z2 = z3 ? AbstractC10760Rg.A0Z(d5x.A02, str4) : d5x.A02;
                if (!z3) {
                    z2 = false;
                    if (VoiceCardBotTranscriptionComponentV3.A03.contains(str4)) {
                        z2 = true;
                    }
                }
                return D5X.A00(strA0Z, strA0Z2, strA0Z3, d5x.A03, d5x.A04, z2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AttestedCredential attestedCredential = (AttestedCredential) obj;
                String str5 = attestedCredential != null ? attestedCredential.credentialId : null;
                obj2 = attestedCredential;
                if (C24750yX.areEqual(str5, this.A00)) {
                    return null;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AttestedCredential attestedCredential2 = (AttestedCredential) obj;
                if (attestedCredential2 != null) {
                    return AttestedCredential.copy$default(attestedCredential2, null, null, null, null, null, this.A00, null, 95, null);
                }
                return null;
        }
    }
}
