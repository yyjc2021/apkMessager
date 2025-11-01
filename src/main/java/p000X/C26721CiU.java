package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26721CiU {
    public final E9F A00;

    /* JADX WARN: Multi-variable type inference failed */
    public C26721CiU(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC30071E7i interfaceC30071E7i, EnumC28011By enumC28011By, ThreadSummary threadSummary, C28565Dct c28565Dct, MigColorScheme migColorScheme, ParcelableSecondaryData parcelableSecondaryData, Integer num, String str) {
        C27999DHw c27999DHw;
        if (str.equals("Top")) {
            C27999DHw c27999DHw2 = new C27999DHw();
            c27999DHw2.A03 = C1Y9.A02;
            c27999DHw2.A0D = C1YE.A01;
            c27999DHw2.A00 = context;
            c27999DHw2.A0E = migColorScheme;
            c27999DHw2.A02 = fbUserSession;
            c27999DHw2.A09 = interfaceC30071E7i;
            c27999DHw2.A0A = enumC28011By;
            c27999DHw2.A0G = num;
            c27999DHw2.A0F = parcelableSecondaryData;
            c27999DHw2.A01 = c0x0;
            c27999DHw2.A0C = c28565Dct;
            c27999DHw2.A0B = threadSummary;
            c27999DHw = c27999DHw2;
        } else {
            if (!str.equals("Bottom")) {
                throw C18P.A0h(str);
            }
            C27998DHv c27998DHv = new C27998DHv();
            c27998DHv.A03 = C1Y9.A02;
            c27998DHv.A08 = C1YE.A01;
            c27998DHv.A00 = context;
            c27998DHv.A09 = migColorScheme;
            c27998DHv.A02 = fbUserSession;
            c27998DHv.A05 = interfaceC30071E7i;
            c27998DHv.A0A = parcelableSecondaryData;
            c27998DHv.A01 = c0x0;
            c27998DHv.A07 = c28565Dct;
            c27998DHv.A06 = threadSummary;
            c27999DHw = c27998DHv;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27999DHw;
    }
}
