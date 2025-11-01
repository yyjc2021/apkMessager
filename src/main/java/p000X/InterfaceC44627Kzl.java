package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;

/* renamed from: X.Kzl */
/* loaded from: classes8.dex */
public interface InterfaceC44627Kzl {
    static void A00(C06T c06t, InterfaceC44627Kzl interfaceC44627Kzl, C40971Ja0 c40971Ja0, Object obj, Object obj2) {
        C06T.A00(c06t, obj, "output_quantity");
        C06T.A00(c06t, obj2, TraceFieldType.RequestID);
        C06T.A00(c06t, c40971Ja0.A0A, "surface_session_id");
        C06T.A00(c06t, WriteWithAINetworkService.A02(c40971Ja0.A05), "target_surface");
        C06T.A00(c06t, interfaceC44627Kzl.BIU(), "user_selected_prompt");
    }

    String BIU();
}
