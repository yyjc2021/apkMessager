package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.DUa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28306DUa implements InterfaceC30091E8d {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CXK A01;
    public final /* synthetic */ C27614Cyd A02;
    public final /* synthetic */ C45907LmD A03;
    public final /* synthetic */ GamingLoginNativeToSComponent A04;
    public final /* synthetic */ C27658CzT A05;
    public final /* synthetic */ C2H4 A06;

    public C28306DUa(FbUserSession fbUserSession, CXK cxk, C27614Cyd c27614Cyd, C45907LmD c45907LmD, GamingLoginNativeToSComponent gamingLoginNativeToSComponent, C27658CzT c27658CzT, C2H4 c2h4) {
        this.A04 = gamingLoginNativeToSComponent;
        this.A00 = fbUserSession;
        this.A06 = c2h4;
        this.A03 = c45907LmD;
        this.A02 = c27614Cyd;
        this.A05 = c27658CzT;
        this.A01 = cxk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0154  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC30091E8d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Buc() {
        String str;
        List listA0t;
        String strA0m;
        GamingLoginNativeToSComponent gamingLoginNativeToSComponent = this.A04;
        FbUserSession fbUserSession = this.A00;
        Context contextA00 = AbstractC480329m.A00(this.A06);
        C48215Mw4 c48215Mw4 = gamingLoginNativeToSComponent.A09;
        C45907LmD c45907LmD = this.A03;
        C27614Cyd c27614Cyd = this.A02;
        C27658CzT c27658CzT = this.A05;
        CXK cxk = this.A01;
        FbUserSession fbUserSession2 = gamingLoginNativeToSComponent.A04;
        C23416B7l c23416B7lA0w = c45907LmD.A0w();
        String strA0m2 = c23416B7lA0w != null ? c23416B7lA0w.A0m() : null;
        CNG cng = gamingLoginNativeToSComponent.A02;
        CNH cnh = gamingLoginNativeToSComponent.A03;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("requestedScope", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", AbstractC93764aE.A0R(c45907LmD, 109264468), null, -1));
        mapA0w.put("selectedProfile", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", c27614Cyd.A01(), null, -1));
        mapA0w.put("selectedPrivacyOption", c27614Cyd.A00());
        EnumC46568MFv enumC46568MFv = c27614Cyd.A01;
        if (enumC46568MFv == null) {
            str = "selectedProfileType";
        } else {
            EnumC46568MFv enumC46568MFv2 = EnumC46568MFv.A02;
            if (enumC46568MFv == enumC46568MFv2) {
                mapA0w.put("avatarID", String.valueOf(c27614Cyd.A03));
                mapA0w.put("avatarType", "AVATAR");
            }
            C27658CzT.A00(cng, cnh, fbUserSession2, strA0m2, "click", mapA0w);
            C48215Mw4 c48215Mw42 = gamingLoginNativeToSComponent.A09;
            if (c48215Mw42 != null && c48215Mw42.A0u) {
                SUU suu = SUU.TOS_SCREEN_APPEAR;
                C23416B7l c23416B7lA0w2 = c45907LmD.A0w();
                if (c23416B7lA0w2 == null || (strA0m = c23416B7lA0w2.A0m()) == null) {
                    strA0m = "";
                }
                String str2 = c48215Mw42.A0Y;
                String strValueOf = String.valueOf(c48215Mw42.A06);
                AbstractC272018e.A05(131885);
                cxk.A00(suu, strA0m, str2, strValueOf, System.currentTimeMillis());
            }
            gamingLoginNativeToSComponent.A06.A00();
            C273418w c273418wA01 = C273318u.A01(contextA00, 82935);
            C273418w c273418wA00 = C27791Ba.A00(contextA00, 82936);
            C23416B7l c23416B7lA0w3 = c45907LmD.A0w();
            String strA0m3 = c23416B7lA0w3 != null ? c23416B7lA0w3.A0m() : null;
            List listA01 = c27614Cyd.A01();
            EnumC46568MFv enumC46568MFv3 = c27614Cyd.A01;
            if (enumC46568MFv3 != null) {
                if (enumC46568MFv3 == enumC46568MFv2) {
                    listA0t = AnonymousClass001.A0t();
                    for (Object obj : listA01) {
                        if (!C24750yX.areEqual(obj, "gaming_user_picture")) {
                            listA0t.add(obj);
                        }
                    }
                } else {
                    listA0t = listA01;
                }
                if (gamingLoginNativeToSComponent.A0A) {
                    CX9 cx9 = (CX9) C273418w.A0D(c273418wA00);
                    List list = c27614Cyd.A08;
                    if (list != null) {
                        cx9.A00(contextA00, fbUserSession, enumC46568MFv3, strA0m3, c27614Cyd.A00(), c27614Cyd.A05, listA0t, list, new C43993Koo(46, gamingLoginNativeToSComponent, contextA00), false);
                        return;
                    }
                } else {
                    CWj cWj = (CWj) C273418w.A0D(c273418wA01);
                    List list2 = c27614Cyd.A08;
                    if (list2 != null) {
                        cWj.A00(c27614Cyd.A00, fbUserSession, new C28003DIa(contextA00, cxk, gamingLoginNativeToSComponent, c27658CzT, c48215Mw4, strA0m3), strA0m3, c27614Cyd.A00(), c27614Cyd.A03, listA0t, list2);
                        return;
                    }
                }
                str = "requestedPermissions";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
