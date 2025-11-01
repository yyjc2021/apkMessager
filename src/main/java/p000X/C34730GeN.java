package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.suggestedgroupsomnipickercomponent.SuggestedGroupsOmnipickerComponentImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.GeN */
/* loaded from: classes7.dex */
public final class C34730GeN implements InterfaceC36330HOf {
    public int A00;
    public int A01;
    public Context A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C4H2 A05;
    public C41681s6 A06;
    public CLR A07;
    public C33723FuY A08;
    public ThreadKey A09;
    public ThreadSummary A0A;
    public C1YE A0B;
    public MigColorScheme A0C;
    public ParcelableSecondaryData A0D;
    public ImmutableList A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public SuggestedGroupsOmnipickerComponentImplementation A0J;
    public Object A0K;
    public String[] A0L;

    private boolean A00() {
        boolean zBooleanValue;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.suggestedgroupsomnipickercomponent.SuggestedGroupsOmnipickerComponentImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC181958hK.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC181958hK.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = this.A0A;
                        Context context = this.A02;
                        String str = this.A0F;
                        String str2 = this.A0G;
                        String str3 = this.A0I;
                        C41681s6 c41681s6 = this.A06;
                        MigColorScheme migColorScheme = this.A0C;
                        this.A0J = AbstractC26333Cbk.A00(context, this.A04, c41681s6, this.A07, this.A09, threadSummary, migColorScheme, this.A0D, this.A0E, str, str2, str3, this.A0H, this.A00);
                        this.A0K = C1Y5.A02;
                    } else {
                        this.A0K = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.InterfaceC36330HOf
    public String[] B1f() {
        String[] strArr = this.A0L;
        if (strArr == null) {
            int i = this.A01;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A01 = A1N;
                i2 = A1N;
            }
            strArr = new String[i2];
            if (A00()) {
                strArr[0] = "SUGGESTED_GROUP";
            }
            this.A0L = strArr;
        }
        return strArr;
    }

    @Override // p000X.InterfaceC36330HOf
    public C26T BCQ(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0B;
        c1ye.A05("messaging.omnipicker.secondaryomnipickercomponent.SecondaryOmnipickerComponentInterfaceSpec", "getSecondaryOmnipickerComponent");
        try {
            if (!str.equals("SUGGESTED_GROUP") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.communitymessaging.channelinvite.suggestedgroupsomnipickercomponent.SuggestedGroupsOmnipickerComponentImplementation", "getSecondaryOmnipickerComponent");
            try {
                try {
                    return this.A0J.A00();
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
