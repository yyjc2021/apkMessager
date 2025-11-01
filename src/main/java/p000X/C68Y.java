package p000X;

import com.facebook.graphql.enums.EnumHelper;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.68Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C68Y implements C68G {
    public static final C68Y A00 = new C68Y();
    public static final InterfaceC21907AcR A02 = C68Z.A00;
    public static final Set A01 = AbstractC061004r.A0G(new EnumC1294968a[]{EnumC1294968a.SHORTS_VIDEO, EnumC1294968a.LIVE_VIDEO, EnumC1294968a.VOD_VIDEO});

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    @Override // p000X.C68G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        boolean z;
        Enum enumA00;
        String strOptString;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        JSONObject jSONObject = null;
        if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7) {
            return null;
        }
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        if (interfaceC114275YqBPU != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E = c139056fGAgD.A0E()) != null) {
            AbstractC187648sH abstractC187648sHA02 = c139066fHA0E.A02(C139076fI.class, "overlay");
            if (abstractC187648sHA02 != null) {
                jSONObject = abstractC187648sHA02.A00;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                enumA00 = jSONObject.isNull("overlayContentType") ? null : EnumHelper.A00(jSONObject.optString("overlayContentType"), EnumC1294968a.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            }
            if (AbstractC12100Xa.A15(A01, enumA00)) {
                return null;
            }
            if (!z || jSONObject.isNull("overlay_text") || (strOptString = jSONObject.optString("overlay_text")) == null || strOptString.length() == 0) {
                strOptString = null;
            }
            return new C186428py(null, strOptString, 1);
        }
        z = false;
        enumA00 = null;
        if (AbstractC12100Xa.A15(A01, enumA00)) {
        }
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
