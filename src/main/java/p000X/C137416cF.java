package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.AutoMeasureLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.quickreply.QuickReplyContainerView;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.widget.recyclerview.ContentWrappingLinearLayoutManager;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6cF */
/* loaded from: classes4.dex */
public final class C137416cF {
    public C137426cG A00;
    public EBB A01;
    public ThreadKey A02;
    public ThreadSummary A03;
    public C43961wV A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public InterfaceC187048r6 A0A;
    public final Context A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final List A0F;
    public final C273418w A0G;

    public C137416cF(Context context) {
        C24750yX.A0G(context, 1);
        this.A0B = context;
        this.A0C = C273518x.A00(67028);
        this.A0G = C27791Ba.A00(context, 69130);
        this.A0E = C273318u.A01(context, 101011);
        this.A0D = C273518x.A00(16494);
        this.A0F = new ArrayList();
    }

    @NeverInline
    public static final C181748gx A00(C137416cF c137416cF) {
        return (C181748gx) c137416cF.A0G.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C137416cF c137416cF, ThreadSummary threadSummary, boolean z) {
        C43961wV c43961wV;
        C137426cG c137426cG;
        C7n9 c7n9;
        int dimensionPixelSize;
        ParticipantInfo participantInfo;
        C7T8 c7t8;
        if (c137416cF.A09 || (c43961wV = c137416cF.A04) == null || (c137426cG = c137416cF.A00) == null) {
            return;
        }
        C137556cT c137556cT = ((OneLineComposerView) c137426cG.A00.A0B).A0k;
        if ((c137556cT == null || (c7t8 = (C7T8) c137556cT.A04.get("orca_edit_message")) == null || !c7t8.A04) && !(!((OneLineComposerView) c137426cG.A00.A0B).A0Z.A0P.A09())) {
            c43961wV.A04();
            Iterator it = c137416cF.A0F.iterator();
            while (it.hasNext()) {
                C137826cw c137826cw = ((C137836cx) it.next()).A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c137826cw.A07, 65552);
                FbUserSession fbUserSession = C19p.A07;
                c137826cw.A01(C1BN.A06(interfaceC90234Iy));
            }
            InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) C273318u.A05(c137416cF.A0B, 65552);
            FbUserSession fbUserSession2 = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy2);
            C181748gx c181748gxA00 = A00(c137416cF);
            ThreadKey threadKey = c137416cF.A02;
            InterfaceC187048r6 interfaceC187048r6 = c137416cF.A0A;
            boolean z2 = !z;
            C24750yX.A0G(fbUserSessionA06, 0);
            boolean z3 = false;
            if (c181748gxA00.A06 != null) {
                if (threadKey == null || !c181748gxA00.A0K) {
                    C181748gx.A02(c181748gxA00, null, false);
                } else if (threadSummary != null) {
                    c181748gxA00.A0F = threadSummary;
                    ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
                    if (threadParticipantA02 == null || (participantInfo = threadParticipantA02.A05) == null || !participantInfo.A0I.A00(64)) {
                        C137466cK c137466cK = c181748gxA00.A0C;
                        if (c137466cK == null || !c137466cK.A00() || C181748gx.A03(fbUserSessionA06, c181748gxA00, c181748gxA00.A0C)) {
                            ThreadKey threadKey2 = c181748gxA00.A0E;
                            if (threadKey2 == null || !threadKey2.equals(threadKey)) {
                                c181748gxA00.A0E = threadKey;
                                c181748gxA00.A0J = false;
                            }
                            C137456cJ c137456cJ = (C137456cJ) C1C7.A02(null, fbUserSessionA06, 69131);
                            ThreadKey threadKey3 = c137456cJ.A01.A01;
                            if (threadKey3 != null) {
                                boolean z4 = threadKey3.equals(threadKey);
                                C137466cK c137466cKA01 = c137456cJ.A01(threadKey);
                                if (!c137456cJ.A03(threadKey)) {
                                    C181748gx.A02(c181748gxA00, null, z4);
                                } else if (!c137466cKA01.A00() || C181748gx.A03(fbUserSessionA06, c181748gxA00, c137466cKA01)) {
                                    boolean z5 = c137456cJ.A08;
                                    c181748gxA00.A0L = z5;
                                    if (c137456cJ.A06 && z5) {
                                        c181748gxA00.A0T.A00.get();
                                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314030092132400L)) {
                                        }
                                    } else if (c181748gxA00.A0L || !C18N.A1X(C273418w.A09(c181748gxA00.A0T), 36314030092329010L)) {
                                        c181748gxA00.A0G = c137456cJ.A03;
                                        Context context = c181748gxA00.A0M;
                                        Resources resources = context.getResources();
                                        int dimensionPixelSize2 = resources != null ? resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190043) : 0;
                                        Resources resources2 = context.getResources();
                                        int dimensionPixelSize3 = resources2 != null ? resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f1900a0) : 0;
                                        if (C181748gx.A03(fbUserSessionA06, c181748gxA00, c137466cKA01)) {
                                            Resources resources3 = context.getResources();
                                            dimensionPixelSize = resources3 != null ? resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f190119) : 0;
                                        } else {
                                            dimensionPixelSize = dimensionPixelSize2 + dimensionPixelSize3;
                                        }
                                        Resources resources4 = context.getResources();
                                        int dimensionPixelSize4 = resources4 != null ? resources4.getDimensionPixelSize(C01882._name_removed__res_0x7f190002) : 0;
                                        Resources resources5 = context.getResources();
                                        int dimensionPixelSize5 = resources5 != null ? resources5.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d) : 0;
                                        ImmutableList immutableList = ((C137456cJ) C1C7.A02(null, fbUserSessionA06, 69131)).A01(threadKey).A00;
                                        int size = immutableList != null ? immutableList.size() : 0;
                                        if (Integer.valueOf(size) != null) {
                                            if (c181748gxA00.A0L) {
                                                dimensionPixelSize = (size * (dimensionPixelSize4 + dimensionPixelSize5)) + dimensionPixelSize3;
                                            }
                                            c181748gxA00.A00 = dimensionPixelSize;
                                        }
                                        QuickReplyContainerView quickReplyContainerView = (View) (c181748gxA00.A0L ? c181748gxA00.A06 : c181748gxA00.A0B);
                                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                        layoutParams.gravity = c181748gxA00.A0L ? 5 : 17;
                                        if (quickReplyContainerView != null) {
                                            quickReplyContainerView.setLayoutParams(layoutParams);
                                        }
                                        ContentWrappingLinearLayoutManager contentWrappingLinearLayoutManager = new ContentWrappingLinearLayoutManager(context);
                                        ((AutoMeasureLinearLayoutManager) contentWrappingLinearLayoutManager).A00 = true;
                                        contentWrappingLinearLayoutManager.A1y(c181748gxA00.A0L ? 1 : 0);
                                        RecyclerView recyclerView = c181748gxA00.A06;
                                        if (recyclerView != null) {
                                            recyclerView.A1G(contentWrappingLinearLayoutManager);
                                        }
                                        RecyclerView recyclerView2 = c181748gxA00.A06;
                                        if (recyclerView2 != null) {
                                            recyclerView2.setOnTouchListener(c181748gxA00.A0N);
                                        }
                                        if (z2 && z4) {
                                            z3 = true;
                                        }
                                        C181748gx.A01(fbUserSessionA06, c181748gxA00, c137466cKA01, interfaceC187048r6, z3);
                                    } else {
                                        C181748gx.A02(c181748gxA00, null, z4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ((QuickPerformanceLogger) c137416cF.A0D.A00.get()).markerEnd(508629498, (short) 2);
            C137426cG c137426cG2 = c137416cF.A00;
            if (c137426cG2 == null || (c7n9 = c137426cG2.A00.A0G) == null) {
                return;
            }
            c7n9.CIx();
        }
    }

    public final void A02() {
        C7n9 c7n9;
        final C43961wV c43961wV = this.A04;
        if (c43961wV != null && c43961wV.A05()) {
            c43961wV.A01().post(new Runnable() { // from class: X.96Z
                public static final String __redex_internal_original_name = "ComposerPlatformQuickReply$hideQuickReply$1";

                @Override // java.lang.Runnable
                public final void run() {
                    c43961wV.A03();
                }
            });
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(this.A0B, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C181748gx c181748gxA00 = A00(this);
        C24750yX.A0G(fbUserSessionA06, 0);
        if (c181748gxA00.A06 != null) {
            C181748gx.A02(c181748gxA00, null, false);
        }
        C137426cG c137426cG = this.A00;
        if (c137426cG != null && (c7n9 = c137426cG.A00.A0G) != null) {
            c7n9.CIx();
        }
        Iterator it = this.A0F.iterator();
        while (it.hasNext()) {
            C137826cw c137826cw = ((C137836cx) it.next()).A00;
            c137826cw.A02(C1BN.A06((InterfaceC90234Iy) C273318u.A05(c137826cw.A07, 65552)));
        }
    }

    @NeverInline
    public final void A03(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThreadSummary threadSummary, C96Q c96q) {
        C43961wV c43961wV;
        C24750yX.A0G(fbUserSession, 0);
        boolean z = this.A07;
        this.A07 = false;
        if (c96q == null || !c96q.A01 || (c43961wV = this.A04) == null) {
            return;
        }
        c43961wV.A01().post(new AV5(fbUserSession, this, interfaceC187048r6, threadSummary, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0089  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThreadSummary threadSummary, boolean z) {
        Long lValueOf;
        CO7 co7;
        String str;
        int i;
        int i2;
        C24750yX.A0G(fbUserSession, 0);
        if (this.A0A != interfaceC187048r6) {
            this.A0A = interfaceC187048r6;
        }
        if (this.A09) {
            return;
        }
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 69131);
        if (this.A02 != null && this.A08 && ((C137456cJ) c29931Lm.get()).A03(this.A02)) {
            ((QuickPerformanceLogger) this.A0D.A00.get()).markerStart(508629498);
            A01(this, threadSummary, z);
            int i3 = 1;
            if (!this.A05) {
                if (!((C137456cJ) c29931Lm.get()).A02(C8Y2.PROMPT, this.A02)) {
                    if (((C137456cJ) c29931Lm.get()).A02(C8Y2.POLL, this.A02)) {
                        if (!C2TH.A0D(threadSummary)) {
                            this.A05 = true;
                            ThreadKey threadKey = this.A02;
                            lValueOf = threadKey != null ? Long.valueOf(threadKey.A04) : null;
                            co7 = CO7.A0Y;
                            str = null;
                            i = 362;
                            i2 = 182;
                        } else {
                            if (this.A06) {
                                return;
                            }
                            if (!((C137456cJ) c29931Lm.get()).A02(C8Y2.FANDOM, this.A02) || !C2TH.A0D(threadSummary)) {
                                return;
                            }
                            this.A06 = true;
                            ThreadKey threadKey2 = this.A02;
                            lValueOf = threadKey2 != null ? Long.valueOf(threadKey2.A04) : null;
                            co7 = CO7.A0Y;
                            str = null;
                            i = 357;
                            i3 = 2;
                            i2 = 181;
                        }
                    }
                }
            }
            C22369AkV.A04(co7, lValueOf, str, str, str, i, i3, i2, 3);
        }
    }

    @NeverInline
    public final void A05(C96Q c96q) {
        this.A07 = true;
        if (c96q == null || !c96q.A01) {
            return;
        }
        AbstractC93754aD.A14(this.A0B);
        C181748gx c181748gxA00 = A00(this);
        C137466cK c137466cK = c181748gxA00.A0C;
        if (c137466cK == null || !C181748gx.A04(c181748gxA00, c137466cK)) {
            return;
        }
        A02();
    }
}
