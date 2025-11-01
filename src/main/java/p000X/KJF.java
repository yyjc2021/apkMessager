package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Preconditions;
import com.google.common.p123io.Files;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class KJF implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2439$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public KJF(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2439$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj4;
    }

    public static String A00(C0M4 c0m4, String str) {
        return AbstractC10760Rg.A0Z(str, ((NGl) c0m4.get()).A03());
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0086  */
    @Override // p000X.InterfaceC878647k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) throws IOException {
        boolean z;
        switch (this.f2439$t) {
            case 0:
                String str = (String) obj;
                SettableFuture settableFutureA0f = C18N.A0f();
                String strA00 = AbstractC44809L6o.A00(213);
                if (str == null) {
                    C18960nH.A0F(strA00, " Model is not available");
                    settableFutureA0f.set(Collections.emptyList());
                    throw AnonymousClass001.A0P("Module is not available");
                }
                try {
                    ((NE1) this.A00).A0A.set(AbstractC47462MiW.A00(str));
                } catch (Throwable th) {
                    C18960nH.A0I(strA00, "Module load failed. ", th);
                    settableFutureA0f.setException(th);
                }
                NE1 ne1 = (NE1) this.A00;
                C0M4 c0m4 = ne1.A09;
                QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                C0M4 c0m42 = ne1.A03;
                quickPerformanceLoggerA0V.markerPoint(48889857, A00(c0m42, "fbnet_qat_img_idle_request_begin_"));
                QuickPerformanceLogger quickPerformanceLoggerA0V2 = C18N.A0V(c0m4);
                String strA002 = A00(c0m42, "fbnet_qat_img_count_annotation_");
                List list = (List) this.A02;
                quickPerformanceLoggerA0V2.markerAnnotate(48889857, strA002, Integer.toString(list.size()));
                return C1E6.A04(list).A01(new CallableC43215Kax((JKK) ne1.A04.get(), new L7T(this, 6), A00(c0m42, "fbnet_qat_img_idle_request_"), A00(c0m42, "fbnet_qat_img_inference_"), list), (AbstractC89874Hd) this.A03);
            case 1:
                String str2 = (String) obj;
                SettableFuture settableFutureA0f2 = C18N.A0f();
                String strA003 = AbstractC44809L6o.A00(259);
                if (str2 == null) {
                    C18960nH.A0F(strA003, " Model is not available");
                    settableFutureA0f2.set(Collections.emptyList());
                    throw AnonymousClass001.A0P("Module is not available");
                }
                try {
                    ((C48194Mvi) this.A00).A09.set(AbstractC47462MiW.A00(str2));
                } catch (Throwable th2) {
                    C18960nH.A0I(strA003, "Module load failed. ", th2);
                    settableFutureA0f2.setException(th2);
                }
                C48194Mvi c48194Mvi = (C48194Mvi) this.A00;
                C0M4 c0m43 = c48194Mvi.A08;
                QuickPerformanceLogger quickPerformanceLoggerA0V3 = C18N.A0V(c0m43);
                C0M4 c0m44 = c48194Mvi.A02;
                quickPerformanceLoggerA0V3.markerPoint(48889857, A00(c0m44, "deceptive_links_phishing_fbnet_img_idle_request_begin_"));
                QuickPerformanceLogger quickPerformanceLoggerA0V4 = C18N.A0V(c0m43);
                String strA004 = A00(c0m44, "deceptive_links_phishing_fbnet_img_count_annotation_");
                List list2 = (List) this.A02;
                quickPerformanceLoggerA0V4.markerAnnotate(48889857, strA004, Integer.toString(list2.size()));
                return C1E6.A04(list2).A01(new CallableC43215Kax((JKK) c48194Mvi.A03.get(), new L7T(this, 7), A00(c0m44, "deceptive_links_phishing_fbnet_img_idle_request_"), A00(c0m44, "deceptive_links_phishing_fbnet_img_inference_"), list2), (AbstractC89874Hd) this.A03);
            case 2:
                MediaUploadResult mediaUploadResult = (MediaUploadResult) obj;
                String path = ((Uri) this.A01).getPath();
                if (path == null) {
                    throw AnonymousClass001.A0P("Encrypted file URI path is null");
                }
                String str3 = mediaUploadResult.A08;
                if (str3 == null) {
                    throw AnonymousClass001.A0P("Media FBID is null in upload result");
                }
                File fileA0G = AnonymousClass001.A0G(path);
                File fileA00 = C41089Jby.A00(((C117275fI) this.A00).A02, (ThreadKey) this.A03, str3);
                if (fileA00 == null) {
                    throw AnonymousClass001.A0P("Failed to get destination file for encrypted attachment");
                }
                Preconditions.checkArgument(!fileA0G.equals(fileA00), AbstractC93724aA.A00(848), fileA0G, fileA00);
                if (!fileA0G.renameTo(fileA00)) {
                    Files.A03(fileA0G, fileA00);
                    if (!fileA0G.delete()) {
                        boolean zDelete = fileA00.delete();
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        if (zDelete) {
                            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(fileA0G, "Unable to delete ", sbA0k));
                        }
                        throw AnonymousClass001.A0H(AnonymousClass001.A0Z(fileA00, "Unable to delete ", sbA0k));
                    }
                }
                return new C1FJ(mediaUploadResult);
            case 3:
                C42347K4a c42347K4a = (C42347K4a) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A02;
                EnumC113715Vc enumC113715Vc = (EnumC113715Vc) this.A03;
                C2D2 c2d2 = (C2D2) obj;
                if (!c42347K4a.A07.A10()) {
                    z = c42347K4a.A0D;
                }
                if (c2d2 == null || !c2d2.A0A()) {
                    return AbstractC165617oR.A0h(AnonymousClass001.A0T("Photo hasn't loaded yet."));
                }
                try {
                    C40346JAp c40346JAp = (C40346JAp) c42347K4a.A05.get();
                    KDA kda = c42347K4a.A0B;
                    KD9 kd9 = kda.A0Q;
                    int i = kd9.A00;
                    MontageComposerFragment montageComposerFragment = c42347K4a.A08;
                    MediaResourceSendSource mediaResourceSendSourceA0c = AbstractC36439HSu.A0c(montageComposerFragment.A0A, kd9.A0T, i, z);
                    KD9 kd92 = kda.A0Q;
                    MediaResourceCameraPosition mediaResourceCameraPositionA00 = AbstractC157977az.A00(kd92.A00);
                    C5VV c5vv = kd92.A0P;
                    EnumC131556Ha enumC131556HaA0B = kd92.A0B();
                    KD9 kd93 = kda.A0Q;
                    return c40346JAp.A00(fbUserSession, c2d2, threadKey, enumC131556HaA0B, c5vv, enumC113715Vc, montageComposerFragment.A0B.A0G, mediaResourceCameraPositionA00, mediaResourceSendSourceA0c, kd93.A0V, kd93.A0U, kd93.A00);
                } finally {
                    c2d2.close();
                }
            default:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult == null) {
                    throw AnonymousClass001.A0O();
                }
                FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResult.A0A();
                MessagesCollection messagesCollection = fetchThreadResult != null ? fetchThreadResult.A03 : null;
                if (operationResult.success && fetchThreadResult != null && fetchThreadResult != FetchThreadResult.A0C && messagesCollection != null && !messagesCollection.A01.isEmpty()) {
                    FYD fyd = (FYD) this.A01;
                    String str4 = fyd.A02;
                    long j = fyd.A00;
                    if (!C2A7.A10(messagesCollection, str4, j)) {
                        C34673GdR c34673GdR = (C34673GdR) this.A03;
                        return ECJ.A0Z(c34673GdR.A01, new ECW(fetchThreadResult, 63), C34673GdR.A00((FbUserSession) this.A00, (ThreadKey) this.A02, c34673GdR, str4, j));
                    }
                }
                C47g c47g = new C47g();
                c47g.set(operationResult);
                return c47g;
        }
    }
}
