package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtQ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33662FtQ {
    public final InterfaceC36330HOf A00;

    /* JADX WARN: Multi-variable type inference failed */
    public C33662FtQ(Context context, C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, CLR clr, C33723FuY c33723FuY, ThreadKey threadKey, ThreadSummary threadSummary, MigColorScheme migColorScheme, ParcelableSecondaryData parcelableSecondaryData, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        C34730GeN c34730GeN;
        if (str.equals("PublicChannel")) {
            C34730GeN c34730GeN2 = new C34730GeN();
            c34730GeN2.A05 = C1Y9.A02;
            c34730GeN2.A01 = -1;
            c34730GeN2.A0B = C1YE.A01;
            c34730GeN2.A02 = context;
            c34730GeN2.A08 = c33723FuY;
            c34730GeN2.A0F = str2;
            c34730GeN2.A0G = str3;
            c34730GeN2.A0H = str4;
            c34730GeN2.A0I = str5;
            c34730GeN2.A0C = migColorScheme;
            c34730GeN2.A06 = c41681s6;
            c34730GeN2.A07 = clr;
            c34730GeN2.A0A = threadSummary;
            c34730GeN2.A09 = threadKey;
            c34730GeN2.A03 = c0x0;
            c34730GeN2.A04 = fbUserSession;
            c34730GeN2.A0E = immutableList;
            c34730GeN2.A0D = parcelableSecondaryData;
            c34730GeN2.A00 = i;
            c34730GeN = c34730GeN2;
        } else {
            if (!str.equals("CommunityMessaging")) {
                throw C18P.A0h(str);
            }
            C34731GeO c34731GeO = new C34731GeO();
            c34731GeO.A05 = C1Y9.A02;
            c34731GeO.A01 = -1;
            c34731GeO.A0B = C1YE.A01;
            c34731GeO.A02 = context;
            c34731GeO.A08 = c33723FuY;
            c34731GeO.A0F = str2;
            c34731GeO.A0G = str3;
            c34731GeO.A0I = str4;
            c34731GeO.A0J = str5;
            c34731GeO.A0C = migColorScheme;
            c34731GeO.A06 = c41681s6;
            c34731GeO.A07 = clr;
            c34731GeO.A0A = threadSummary;
            c34731GeO.A09 = threadKey;
            c34731GeO.A03 = c0x0;
            c34731GeO.A04 = fbUserSession;
            c34731GeO.A0E = immutableList;
            c34731GeO.A0D = parcelableSecondaryData;
            c34731GeO.A0H = str6;
            c34731GeO.A00 = i;
            c34730GeN = c34731GeO;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34730GeN;
    }
}
