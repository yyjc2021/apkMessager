package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NGg {
    public final C35291fi A00 = AbstractC44814L6t.A0C();

    public static void A00(C2R7 c2r7, NGg nGg, String str, Map map) {
        c2r7.A0E("pigeon_reserved_keyword_module", "messenger_only_phone_reconfirmation_flow");
        if (str != null) {
            c2r7.A0E(AbstractC93724aA.A00(1088), str);
        }
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c2r7.A0E(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
        }
        C35291fi c35291fi = nGg.A00;
        if (C45057LNa.A00 == null) {
            synchronized (C45057LNa.class) {
                if (C45057LNa.A00 == null) {
                    C45057LNa.A00 = new C45057LNa(c35291fi);
                }
            }
        }
        C45057LNa.A00.A03(c2r7);
    }

    public void A01(ServiceException serviceException, String str, String str2) {
        ApiErrorResult apiErrorResultA0A;
        C2R7 c2r7A0A = AbstractC44815L6u.A0A(str2);
        c2r7A0A.A0G("success", false);
        EnumC37701k2 enumC37701k2 = serviceException.errorCode;
        if (enumC37701k2 != null) {
            c2r7A0A.A0E(TraceFieldType.ErrorCode, enumC37701k2.toString());
            if (serviceException.errorCode == EnumC37701k2.API_ERROR && (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) != null) {
                c2r7A0A.A0E("api_error_code", Integer.toString(apiErrorResultA0A.A00()));
            }
        }
        A00(c2r7A0A, this, str, null);
    }

    public void A02(String str) {
        A00(ECF.A0H("phone_reconfirmation_impression_event"), this, str, null);
    }

    public void A03(String str, String str2) {
        A00(AbstractC44815L6u.A0A(str2), this, str, null);
    }

    public void A04(String str, String str2, Map map) {
        C2R7 c2r7A0A = AbstractC44815L6u.A0A(str2);
        c2r7A0A.A0G("success", true);
        A00(c2r7A0A, this, str, map);
    }
}
