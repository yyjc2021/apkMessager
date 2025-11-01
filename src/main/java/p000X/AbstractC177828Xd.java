package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutorService;

/* renamed from: X.8Xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC177828Xd {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, FbUserSession fbUserSession, C78303kQ c78303kQ, C187058r7 c187058r7, C187058r7 c187058r72, C187058r7 c187058r73, C187058r7 c187058r74, C187058r7 c187058r75, C187058r7 c187058r76, C187058r7 c187058r77, C187058r7 c187058r78, C187058r7 c187058r79, C187058r7 c187058r710, C187058r7 c187058r711, C187058r7 c187058r712, ImageAttachmentData imageAttachmentData, ThreadKey threadKey, C178388a4 c178388a4, InterfaceC21995Ads interfaceC21995Ads, C8W2 c8w2, C8W1 c8w1, C8XR c8xr, C177798Xa c177798Xa, C8XZ c8xz, C177808Xb c177808Xb, C8XS c8xs, C8XQ c8xq, C181488gO c181488gO, MigColorScheme migColorScheme, C2A6 c2a6, ExecutorService executorService, boolean z, boolean z2) {
        boolean z3;
        int i;
        Drawable colorDrawable;
        C53G c53gA0E;
        int i2;
        int i3;
        ListenableFuture listenableFutureA0f;
        Uri uri;
        c187058r7.A00 = threadKey;
        c187058r72.A00 = imageAttachmentData;
        c187058r74.A00 = Boolean.valueOf(z);
        c187058r75.A00 = migColorScheme;
        C8W6.A05(fbUserSession, c78303kQ, c187058r73, c187058r76, c187058r78, imageAttachmentData, c178388a4, interfaceC21995Ads, c8w2, c8w1, c8xz, c181488gO, executorService);
        MediaResource mediaResource = imageAttachmentData.A09;
        if (mediaResource != null && mediaResource.A0R == C5VO.A03) {
            z3 = true;
            SettableFuture settableFutureA0f = null;
            Uri uri2 = mediaResource.A0F;
            if (uri2 != null) {
                if (c8xq != null) {
                    Resources resources = context.getResources();
                    settableFutureA0f = C18N.A0f();
                    C2F8 c2f8A01 = C2F8.A01(uri2);
                    IE8 ie8 = new IE8(resources, settableFutureA0f, 2);
                    BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(c8xq.A00);
                    C2CD c2cdA04 = c2f8A01.A04();
                    CallerContext callerContext = C8XQ.A01;
                    C24750yX.A0D(callerContext);
                    bitmapUtil.A06(callerContext, ie8, c2cdA04);
                }
                c187058r77.A00 = settableFutureA0f;
                C1E6.A0E(c177798Xa, settableFutureA0f, executorService);
            }
            if (imageAttachmentData.A05 == null) {
                c187058r711.A00 = null;
                C53G c53gA0E2 = (C53G) c187058r79.A00;
                if (c53gA0E2 == null) {
                    c53gA0E2 = AbstractC165607oQ.A0E();
                }
                c53gA0E2.A06(null);
                c187058r79.A00 = c53gA0E2;
            } else {
                Resources resources2 = context.getResources();
                if (mediaResource == null || (uri = mediaResource.A0E) == null) {
                    listenableFutureA0f = C1FJ.A01;
                    C24750yX.A0C(listenableFutureA0f);
                } else {
                    listenableFutureA0f = C18N.A0f();
                    C2F8 c2f8A012 = C2F8.A01(uri);
                    if (mediaResource.A00 > mediaResource.A04) {
                        c2f8A012.A0C = new C194789Gs(90);
                    }
                    IE8 ie82 = new IE8(resources2, listenableFutureA0f, 1);
                    BitmapUtil bitmapUtil2 = (BitmapUtil) C273418w.A0D(c8xr.A00);
                    C2CD c2cdA042 = c2f8A012.A04();
                    CallerContext callerContext2 = C8XR.A01;
                    C24750yX.A0D(callerContext2);
                    bitmapUtil2.A06(callerContext2, ie82, c2cdA042);
                }
                c187058r77.A00 = listenableFutureA0f;
                C1E6.A0E(c177808Xb, listenableFutureA0f, executorService);
            }
            InterfaceC147926v3 interfaceC147926v3A00 = ((C147916v2) C1C7.A02(null, fbUserSession, 65996)).A00(threadKey);
            InterfaceC21908AcS interfaceC21908AcS = c181488gO.A0C;
            InterfaceC164647mX interfaceC164647mX = interfaceC21908AcS != null ? ((C131016Ek) interfaceC21908AcS).A00 : null;
            C83A c83aA00 = AnonymousClass839.A00(context, imageAttachmentData.A06.A02);
            ThreadSummary threadSummary = c181488gO.A05;
            c83aA00.A04 = threadSummary != null ? threadSummary.A1Y : null;
            c187058r712.A00 = interfaceC147926v3A00.AyY(fbUserSession, interfaceC164647mX, new C83B(c83aA00), 0);
        }
        z3 = false;
        String str = imageAttachmentData.A0E;
        ListenableFuture listenableFutureA00 = (str == null || (i2 = imageAttachmentData.A03) == 0 || (i3 = imageAttachmentData.A02) == 0) ? C1FJ.A01 : ((C177868Xh) c8xs.A00.A00.get()).A00(fbUserSession, str, i2 / i3);
        c187058r77.A00 = listenableFutureA00;
        C1E6.A0E(c177798Xa, listenableFutureA00, executorService);
        if (z2) {
            i = C01872._name_removed__res_0x7f180258;
        } else {
            if (!c2a6.A03(C0RG.A00) && !c178388a4.A04(c181488gO)) {
                colorDrawable = new ColorDrawable(migColorScheme.Az7());
                c187058r710.A00 = colorDrawable;
                c53gA0E = (C53G) c187058r79.A00;
                if (c53gA0E == null) {
                    c53gA0E = AbstractC165607oQ.A0E();
                }
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                c53gA0E.A08(colorDrawable, interfaceC84623wX);
                c53gA0E.A0M = true;
                c53gA0E.A05(colorDrawable);
                c53gA0E.A0D = interfaceC84623wX;
                c53gA0E.A0L = true;
                c187058r79.A00 = c53gA0E;
                if (!z3) {
                    if (imageAttachmentData.A05 == null) {
                    }
                }
                InterfaceC147926v3 interfaceC147926v3A002 = ((C147916v2) C1C7.A02(null, fbUserSession, 65996)).A00(threadKey);
                InterfaceC21908AcS interfaceC21908AcS2 = c181488gO.A0C;
                if (interfaceC21908AcS2 != null) {
                }
                C83A c83aA002 = AnonymousClass839.A00(context, imageAttachmentData.A06.A02);
                ThreadSummary threadSummary2 = c181488gO.A05;
                c83aA002.A04 = threadSummary2 != null ? threadSummary2.A1Y : null;
                c187058r712.A00 = interfaceC147926v3A002.AyY(fbUserSession, interfaceC164647mX, new C83B(c83aA002), 0);
            }
            i = C01903.placeholder_bg;
        }
        colorDrawable = context.getDrawable(i);
        c187058r710.A00 = colorDrawable;
        c53gA0E = (C53G) c187058r79.A00;
        if (c53gA0E == null) {
        }
        InterfaceC84623wX interfaceC84623wX2 = InterfaceC84623wX.A01;
        c53gA0E.A08(colorDrawable, interfaceC84623wX2);
        c53gA0E.A0M = true;
        c53gA0E.A05(colorDrawable);
        c53gA0E.A0D = interfaceC84623wX2;
        c53gA0E.A0L = true;
        c187058r79.A00 = c53gA0E;
        if (!z3) {
        }
        InterfaceC147926v3 interfaceC147926v3A0022 = ((C147916v2) C1C7.A02(null, fbUserSession, 65996)).A00(threadKey);
        InterfaceC21908AcS interfaceC21908AcS22 = c181488gO.A0C;
        if (interfaceC21908AcS22 != null) {
        }
        C83A c83aA0022 = AnonymousClass839.A00(context, imageAttachmentData.A06.A02);
        ThreadSummary threadSummary22 = c181488gO.A05;
        c83aA0022.A04 = threadSummary22 != null ? threadSummary22.A1Y : null;
        c187058r712.A00 = interfaceC147926v3A0022.AyY(fbUserSession, interfaceC164647mX, new C83B(c83aA0022), 0);
    }
}
