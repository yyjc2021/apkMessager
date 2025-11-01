package p000X;

import com.facebook.authenticity.idv.upload.AuthenticityUploadsMethod$Params;
import com.facebook.authenticity.idv.upload.AuthenticityUploadsMethodResult;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: X.NpK */
/* loaded from: classes9.dex */
public final class C49493NpK implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticityUploadsMethod";
    public final C273418w A01 = AbstractC22354AkF.A0M();
    public final C273418w A00 = C273518x.A00(67732);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AuthenticityUploadsMethod$Params authenticityUploadsMethod$Params = (AuthenticityUploadsMethod$Params) obj;
        C24750yX.A0G(authenticityUploadsMethod$Params, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        String str = authenticityUploadsMethod$Params.A02;
        if (str != null) {
            linkedHashMapA10.put("id_or_cuid", str);
        }
        Long l = authenticityUploadsMethod$Params.A01;
        if (l != null) {
            linkedHashMapA10.put("submission_id", String.valueOf(l.longValue()));
        }
        linkedHashMapA10.put("device_id", AbstractC44813L6s.A0d(this.A01));
        String strA02 = ((C59362mL) C273418w.A0D(this.A00)).A02();
        if (strA02 == null) {
            strA02 = "";
        }
        linkedHashMapA10.put("machine_id", strA02);
        linkedHashMapA10.put("authenticity_entity_id", String.valueOf(authenticityUploadsMethod$Params.A00));
        linkedHashMapA10.put("product", authenticityUploadsMethod$Params.A03);
        linkedHashMapA10.put("session_id", authenticityUploadsMethod$Params.A05);
        linkedHashMapA10.put("return_file_handles", String.valueOf(authenticityUploadsMethod$Params.A09));
        linkedHashMapA10.put("submit_to_authenticity_platform", String.valueOf(authenticityUploadsMethod$Params.A0A));
        linkedHashMapA10.put("upload_medium", authenticityUploadsMethod$Params.A08);
        String str2 = authenticityUploadsMethod$Params.A04;
        if (str2 != null) {
            linkedHashMapA10.put("selfie_submission_id", str2);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str3 = authenticityUploadsMethod$Params.A06;
        if (str3 != null) {
            arrayListA0t.add(MaY.A00("upload1", str3));
        }
        String str4 = authenticityUploadsMethod$Params.A07;
        if (str4 != null) {
            arrayListA0t.add(MaY.A00("upload2", str4));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0E = "POST";
        c864640tA0G.A0F = "authenticity_uploads";
        c864640tA0G.A0D = C18M.A00(974);
        c864640tA0G.A07(linkedHashMapA10);
        c864640tA0G.A0I = arrayListA0t;
        return AbstractC44812L6r.A0U(c864640tA0G, C0RG.A0C);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC44814L6t.A1D(c867842a);
        Object objA1G = c867842a.A00().A1G(AuthenticityUploadsMethodResult.class);
        C24750yX.A0C(objA1G);
        return objA1G;
    }
}
