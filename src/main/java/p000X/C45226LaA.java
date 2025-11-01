package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;

/* renamed from: X.LaA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45226LaA extends AbstractC30612EWe {
    public final /* synthetic */ HQK A00;
    public final /* synthetic */ C49738Nvy A01;

    public C45226LaA(HQK hqk, C49738Nvy c49738Nvy) {
        this.A01 = c49738Nvy;
        this.A00 = hqk;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        this.A01.A05 = null;
        C79183m8 c79183m8 = (C79183m8) AbstractC059703u.A01(C79183m8.class, serviceException.getCause());
        if (c79183m8 != null) {
            ApiErrorResult apiErrorResult = c79183m8.result;
            switch (apiErrorResult.A00()) {
                case 10064:
                case 10065:
                case 10066:
                    apiErrorResult.A03().replaceFirst("^\\(\\#\\d+\\)\\s", "");
                    break;
            }
        }
    }
}
