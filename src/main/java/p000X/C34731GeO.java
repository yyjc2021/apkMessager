package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.copylinkomnipickercomponent.CopyLinkOmnipickerComponentImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.suggestedgroupsomnipickercomponent.SuggestedGroupsOmnipickerComponentImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeO */
/* loaded from: classes7.dex */
public final class C34731GeO implements InterfaceC36330HOf {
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
    public String A0J;
    public CopyLinkOmnipickerComponentImplementation A0K;
    public SuggestedGroupsOmnipickerComponentImplementation A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public String[] A0W;

    public static NullPointerException A00() {
        C272118f.A01(16710);
        return new NullPointerException("componentContext");
    }

    public static void A01(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        if (AbstractC181958hK.A00(i) == null) {
            AbstractC181958hK.A01(c1ye, atomicInteger, i);
        }
    }

    private boolean A02() {
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.addtostorybutton.AddToStoryButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || c4h2.BZU(strA00) == null) {
                        A01(c1ye, atomicIntegerA15);
                    }
                    this.A0M = C1Y5.A03;
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x004c A[Catch: Exception -> 0x0083, all -> 0x0089, TryCatch #1 {Exception -> 0x0083, blocks: (B:41:0x0014, B:43:0x0018, B:45:0x001e, B:51:0x0036, B:56:0x004f, B:57:0x0080, B:55:0x004c, B:46:0x0023, B:48:0x002b, B:49:0x0030), top: B:69:0x0014, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.copylinkomnipickercomponent.CopyLinkOmnipickerComponentImplementation");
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
                        FbUserSession fbUserSession = this.A04;
                        ThreadSummary threadSummary = this.A0A;
                        String str = this.A0H;
                        C24750yX.A0G(threadSummary, 1);
                        boolean zA03 = C1289065j.A00.A03(threadSummary.A06);
                        if (str == null || zA03) {
                            obj = C1Y5.A03;
                        } else {
                            C41681s6 c41681s6 = this.A06;
                            MigColorScheme migColorScheme = this.A0C;
                            CLR clr = this.A07;
                            ThreadKey threadKey = this.A09;
                            C33723FuY c33723FuY = this.A08;
                            AbstractC93764aE.A0j(1, c41681s6, migColorScheme, clr);
                            AbstractC93754aD.A1M(threadKey, c33723FuY);
                            C24750yX.A0G(fbUserSession, 8);
                            CopyLinkOmnipickerComponentImplementation copyLinkOmnipickerComponentImplementation = new CopyLinkOmnipickerComponentImplementation();
                            copyLinkOmnipickerComponentImplementation.A01 = c41681s6;
                            copyLinkOmnipickerComponentImplementation.A06 = migColorScheme;
                            copyLinkOmnipickerComponentImplementation.A02 = clr;
                            copyLinkOmnipickerComponentImplementation.A05 = threadSummary;
                            copyLinkOmnipickerComponentImplementation.A04 = threadKey;
                            copyLinkOmnipickerComponentImplementation.A03 = c33723FuY;
                            copyLinkOmnipickerComponentImplementation.A07 = str;
                            copyLinkOmnipickerComponentImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = copyLinkOmnipickerComponentImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0N = obj;
                    }
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    private boolean A04() {
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.qrcodebutton.QrCodeButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || c4h2.BZU(strA00) == null) {
                        A01(c1ye, atomicIntegerA15);
                    }
                    this.A0O = C1Y5.A03;
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    private boolean A05() {
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.sharelinkbutton.ShareLinkButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || c4h2.BZU(strA00) == null) {
                        A01(c1ye, atomicIntegerA15);
                    }
                    this.A0P = C1Y5.A03;
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    private boolean A06() {
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.sharetofacebookbutton.ShareToFacebookButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || c4h2.BZU(strA00) == null) {
                        A01(c1ye, atomicIntegerA15);
                    }
                    this.A0Q = C1Y5.A03;
                } catch (Exception e) {
                    this.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Q != C1Y5.A03;
    }

    private boolean A07() {
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.sharetoinstagrambutton.ShareToInstagramButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || c4h2.BZU(strA00) == null) {
                        A01(c1ye, atomicIntegerA15);
                    }
                    this.A0R = C1Y5.A03;
                } catch (Exception e) {
                    this.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    private boolean A08() {
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.sharetolinebutton.ShareToLineButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || c4h2.BZU(strA00) == null) {
                        A01(c1ye, atomicIntegerA15);
                    }
                    this.A0S = C1Y5.A03;
                } catch (Exception e) {
                    this.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    private boolean A09() {
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.sharetotelegrambutton.ShareToTelegramButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || c4h2.BZU(strA00) == null) {
                        A01(c1ye, atomicIntegerA15);
                    }
                    this.A0T = C1Y5.A03;
                } catch (Exception e) {
                    this.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    private boolean A0A() {
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.sharetowhatsappbutton.ShareToWhatsappButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || c4h2.BZU(strA00) == null) {
                        A01(c1ye, atomicIntegerA15);
                    }
                    this.A0U = C1Y5.A03;
                } catch (Exception e) {
                    this.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0U != C1Y5.A03;
    }

    private boolean A0B() {
        boolean zBooleanValue;
        Boolean boolBZU;
        if (this.A0V == null) {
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
                        String str3 = this.A0J;
                        C41681s6 c41681s6 = this.A06;
                        MigColorScheme migColorScheme = this.A0C;
                        this.A0L = AbstractC26333Cbk.A00(context, this.A04, c41681s6, this.A07, this.A09, threadSummary, migColorScheme, this.A0D, this.A0E, str, str2, str3, this.A0I, this.A00);
                        this.A0V = C1Y5.A02;
                    } else {
                        this.A0V = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0V != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    @Override // p000X.InterfaceC36330HOf
    public String[] B1f() {
        String[] strArr = this.A0W;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A01;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
            int i3 = A1N;
            if (A05()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A04()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A06()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A02()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A07()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0A()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A08()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A09()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A0B()) {
                i11 = i10 + 1;
            }
            this.A01 = i11;
            i2 = i11;
        }
        String[] strArr2 = new String[i2];
        int i12 = 0;
        if (A03()) {
            strArr2[0] = "COPY_LINK";
            i12 = 1;
        }
        if (A05()) {
            strArr2[i12] = "NATIVE_SHARE_SHEET";
            i12++;
        }
        if (A04()) {
            strArr2[i12] = "QR_CODE";
            i12++;
        }
        if (A06()) {
            strArr2[i12] = "SHARE_TO_FACEBOOK";
            i12++;
        }
        if (A02()) {
            strArr2[i12] = "SHARE_TO_STORY";
            i12++;
        }
        if (A07()) {
            strArr2[i12] = "SHARE_TO_INSTAGRAM";
            i12++;
        }
        if (A0A()) {
            strArr2[i12] = "SHARE_TO_WHATSAPP";
            i12++;
        }
        if (A08()) {
            strArr2[i12] = "SHARE_TO_LINE";
            i12++;
        }
        if (A09()) {
            strArr2[i12] = "SHARE_TO_TELEGRAM";
            i12++;
        }
        if (A0B()) {
            strArr2[i12] = "SUGGESTED_GROUP";
        }
        this.A0W = strArr2;
        return strArr2;
    }

    @Override // p000X.InterfaceC36330HOf
    public C26T BCQ(String str) {
        C26T c26tA00;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0B;
        c1ye.A05("messaging.omnipicker.secondaryomnipickercomponent.SecondaryOmnipickerComponentInterfaceSpec", "getSecondaryOmnipickerComponent");
        try {
            try {
                try {
                    if (str.equals("COPY_LINK") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelinvite.copylinkomnipickercomponent.CopyLinkOmnipickerComponentImplementation", "getSecondaryOmnipickerComponent");
                        CopyLinkOmnipickerComponentImplementation copyLinkOmnipickerComponentImplementation = this.A0K;
                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        C41681s6 c41681s6 = copyLinkOmnipickerComponentImplementation.A01;
                        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                        String strA0k = AbstractC93744aC.A0k(resourcesA09, 2132021063);
                        MigColorScheme migColorScheme = copyLinkOmnipickerComponentImplementation.A06;
                        builderA0x.add((Object) AbstractC22770ArN.A00(new Gw3(copyLinkOmnipickerComponentImplementation, 0), migColorScheme, strA0k, null));
                        String strA0k2 = AbstractC93744aC.A0k(resourcesA09, 2132024471);
                        C26u c26uA00 = C26D.A00(c41681s6);
                        C58H c58hA05 = C58G.A05(c41681s6);
                        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
                        c1083656wA0W.A04(EnumC1083756x.MEDIUM);
                        c1083656wA0W.A08(strA0k2);
                        String str2 = copyLinkOmnipickerComponentImplementation.A07;
                        if (str2 == null) {
                            str2 = LigerHttpResponseHandler.DEFAULT_REASON;
                        }
                        c1083656wA0W.A07(str2);
                        c1083656wA0W.A03 = AbstractC27714D0z.A01("", c45761zkA0O.A04(EnumC34131dQ.A4j), migColorScheme.B7V(), migColorScheme.B7P());
                        c1083656wA0W.A06(builderA0x.build());
                        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0W);
                        c26tA00 = AbstractC165607oQ.A0X(c26uA00, c58hA05.A2N());
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (str.equals("NATIVE_SHARE_SHEET") && A05()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelinvite.sharelinkbutton.ShareLinkButtonImplementation", "getSecondaryOmnipickerComponent");
                            throw A00();
                        }
                        if (str.equals("QR_CODE") && A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelinvite.qrcodebutton.QrCodeButtonImplementation", "getSecondaryOmnipickerComponent");
                            throw A00();
                        }
                        if (str.equals("SHARE_TO_FACEBOOK") && A06()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelinvite.sharetofacebookbutton.ShareToFacebookButtonImplementation", "getSecondaryOmnipickerComponent");
                            throw A00();
                        }
                        if (str.equals("SHARE_TO_STORY") && A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelinvite.addtostorybutton.AddToStoryButtonImplementation", "getSecondaryOmnipickerComponent");
                            throw A00();
                        }
                        if (str.equals("SHARE_TO_INSTAGRAM") && A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelinvite.sharetoinstagrambutton.ShareToInstagramButtonImplementation", "getSecondaryOmnipickerComponent");
                            throw A00();
                        }
                        if (str.equals("SHARE_TO_WHATSAPP") && A0A()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelinvite.sharetowhatsappbutton.ShareToWhatsappButtonImplementation", "getSecondaryOmnipickerComponent");
                            throw A00();
                        }
                        if (str.equals("SHARE_TO_LINE") && A08()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelinvite.sharetolinebutton.ShareToLineButtonImplementation", "getSecondaryOmnipickerComponent");
                            throw A00();
                        }
                        if (str.equals("SHARE_TO_TELEGRAM") && A09()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelinvite.sharetotelegrambutton.ShareToTelegramButtonImplementation", "getSecondaryOmnipickerComponent");
                            throw A00();
                        }
                        if (!str.equals("SUGGESTED_GROUP") || !A0B()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelinvite.suggestedgroupsomnipickercomponent.SuggestedGroupsOmnipickerComponentImplementation", "getSecondaryOmnipickerComponent");
                        c26tA00 = this.A0L.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c26tA00;
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }
}
