package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26720CiT {
    public final CWB A00;

    public C26720CiT(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, MigColorScheme migColorScheme, ParcelableSecondaryData parcelableSecondaryData, Integer num, String str, List list) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        CWB cwb = new CWB();
        cwb.A03 = C1Y9.A02;
        cwb.A08 = C1YE.A01;
        cwb.A00 = context;
        cwb.A02 = fbUserSession;
        cwb.A09 = migColorScheme;
        cwb.A0F = list;
        cwb.A07 = threadSummary;
        cwb.A0B = num;
        cwb.A0A = parcelableSecondaryData;
        cwb.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cwb;
    }
}
