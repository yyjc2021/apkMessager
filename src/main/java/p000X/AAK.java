package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.omnistore.IndexedFields;

/* loaded from: classes5.dex */
public final class AAK implements InterfaceC22163Agr {
    public IndexedFields A00;

    @Override // p000X.InterfaceC22163Agr
    public void A5w(String str, float f) {
        this.A00.addFieldValue(str, StringFormatUtil.formatStrLocaleSafe("%f", Float.valueOf(f)));
    }

    @Override // p000X.InterfaceC22163Agr
    public void A6Y(long j) {
        this.A00.addFieldValue("added_time_ms", StringFormatUtil.formatStrLocaleSafe("%d", Long.valueOf(j)));
    }

    @Override // p000X.InterfaceC22163Agr
    public void A7g(String str, String str2) {
        this.A00.addFieldValue(str, str2);
    }
}
