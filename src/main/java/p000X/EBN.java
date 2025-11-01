package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* loaded from: classes6.dex */
public interface EBN {
    static void A00(EBN ebn, String str) {
        ebn.C13(str);
        AbstractC272018e.A05(68401);
    }

    void Bs0(C4H4 c4h4);

    void Bve(String str);

    void Bvf(ParcelableSecondaryData parcelableSecondaryData, String str, String str2);

    void C13(String str);

    void C1F(ThreadKey threadKey, String str);
}
