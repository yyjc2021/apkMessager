package p000X;

import android.os.Bundle;
import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.OZc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC50567OZc {
    static String A00(InterfaceC50567OZc interfaceC50567OZc) {
        Bundle bundleAZG = interfaceC50567OZc.AZG();
        return bundleAZG != null ? bundleAZG.getString("payment_type", "PAYMENT_SETTINGS") : "PAYMENT_SETTINGS";
    }

    void AGE(int i, String str);

    void AGi(String str);

    Bundle AZG();

    String B4w();

    long B5f();

    String BFy(String str);

    EnumC46577MGe BMT();

    void BQv(ServiceException serviceException, OYj oYj, boolean z);

    void BhT();

    void BlT();

    void C6h();

    void CK9();

    void CUm();

    void D2V(int i);

    void DDe(String str, String str2);

    void DFH(int i);
}
