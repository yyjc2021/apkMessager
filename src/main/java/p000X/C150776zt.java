package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadClosedEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150776zt implements InterfaceC164527mK {
    public boolean A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final C146906tL A04 = new C146906tL();
    public HashSet A00 = null;

    public C150776zt(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A03 = threadKey;
        this.A02 = fbUserSession;
    }

    @NeverInline
    private void A00() {
        if (this.A01) {
            return;
        }
        C146906tL c146906tL = this.A04;
        C24750yX.A0G(c146906tL, 1);
        c146906tL.A00 = AbstractC272018e.A05(68040);
        this.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(OnThreadClosedEvent.class, SelectionChangedGalleryEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "GalleryPreTranscodePlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016b  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        C1070751e c1070751eA07;
        int iA03;
        MailboxCallback edh;
        String str;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        boolean z2;
        if (composerEvent instanceof SelectionChangedGalleryEvent) {
            A00();
            SelectionChangedGalleryEvent selectionChangedGalleryEvent = (SelectionChangedGalleryEvent) composerEvent;
            FbUserSession fbUserSession = this.A02;
            ThreadKey threadKey = this.A03;
            AnonymousClass824 anonymousClass824 = (AnonymousClass824) this.A04.A00;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0J(1, selectionChangedGalleryEvent, fbUserSession, threadKey, anonymousClass824);
            GalleryMediaItem galleryMediaItem = selectionChangedGalleryEvent.A02;
            if (galleryMediaItem.A0B) {
                Context context = c137236bs.A00;
                boolean z3 = selectionChangedGalleryEvent.A04;
                String str2 = galleryMediaItem.A09;
                C24750yX.A0C(str2);
                if (AbstractC18130li.A0V(str2, "gif", false)) {
                    return;
                }
                if (AbstractC18130li.A0V(str2, "video", false)) {
                    C273418w.A0G(anonymousClass824.A01);
                    if (!threadKey.A15() || !C18N.A1X(C1CO.A03(), 72342762687374418L)) {
                        if (!AbstractC18130li.A0V(str2, "image", false)) {
                            return;
                        }
                    }
                }
                Uri uri = galleryMediaItem.A06;
                C24750yX.A0C(uri);
                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 65701);
                if (!AbstractC18130li.A0V(str2, "image", false)) {
                    if (AbstractC18130li.A0V(str2, "video", false)) {
                        C877146l c877146l = (C877146l) c29931LmA0L.get();
                        String path = uri.getPath();
                        c877146l.A0Z(path != null ? path : "");
                        return;
                    }
                    return;
                }
                int i = galleryMediaItem.A00;
                int i2 = galleryMediaItem.A02;
                C0M4 c0m4 = anonymousClass824.A00.A00;
                if (!((FbNetworkManager) c0m4.get()).A0P() || ((FbNetworkManager) c0m4.get()).A0Q()) {
                    if (((FbNetworkManager) c0m4.get()).A0S()) {
                        C273418w.A0G(anonymousClass824.A01);
                        if (threadKey.A1R()) {
                            interfaceC90164IoA08 = C1CO.A08();
                            j = 36324295063983583L;
                        } else if (threadKey.A15()) {
                            interfaceC90164IoA08 = C1CO.A08();
                            j = 36322332263992132L;
                        } else if (threadKey.A16()) {
                            interfaceC90164IoA08 = C1CO.A08();
                            j = 36324299358950880L;
                        }
                        z2 = C18N.A1X(interfaceC90164IoA08, j);
                    }
                }
                if (threadKey.A15()) {
                    C877146l c877146l2 = (C877146l) c29931LmA0L.get();
                    String path2 = uri.getPath();
                    if (path2 == null) {
                        path2 = "";
                    }
                    c877146l2.A0Y(Integer.valueOf(i), Integer.valueOf(i2), path2, z2, z3);
                    return;
                }
                if (z2) {
                    String strA00 = C112785Qg.A00(anonymousClass824.A02, threadKey);
                    C273418w.A0G(anonymousClass824.A03);
                    String strA0j = AbstractC93744aC.A0j();
                    String strA002 = AbstractC155987Tk.A00(context, uri);
                    C877146l c877146l3 = (C877146l) c29931LmA0L.get();
                    String path3 = uri.getPath();
                    if (path3 == null) {
                        path3 = "";
                    }
                    Long lValueOf = Long.valueOf(galleryMediaItem.A05);
                    int i3 = C51R.A64.f380id;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c877146l3, 0);
                    C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                    int iA032 = AbstractC62092re.A03(c1070751eA072, "openOptimisticUploadImage");
                    C18N.A1U(C18P.A1V(c1070751eA072, interfaceExecutorC879147rA0P, new C49641Nsb(c1070751eA072, c877146l3, lValueOf, strA00, strA002, path3, strA0j, iA032, i3), false), iA032);
                    c1070751eA072.addResultCallback(new C187738sR(galleryMediaItem, anonymousClass824, 19));
                    return;
                }
                return;
            }
            if (threadKey.A15() || (str = (String) anonymousClass824.A04.remove(galleryMediaItem.A06)) == null) {
                return;
            }
            C877146l c877146l4 = (C877146l) C1C7.A05(fbUserSession, 65701);
            z = false;
            interfaceExecutorC879147rARm = c877146l4.mMailboxApiHandleMetaProvider.ARm(0);
            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
            iA03 = AbstractC62092re.A03(c1070751eA07, "openCancelOptimisticImageUpload");
            edh = new Ns0(c1070751eA07, c877146l4, str, iA03);
        } else {
            if (!(composerEvent instanceof OnThreadClosedEvent)) {
                return;
            }
            A00();
            FbUserSession fbUserSession2 = this.A02;
            ThreadKey threadKey2 = this.A03;
            Object obj = this.A04.A00;
            C24750yX.A0G(fbUserSession2, 0);
            C24750yX.A0G(threadKey2, 1);
            C24750yX.A0G(obj, 2);
            if (threadKey2.A15()) {
                return;
            }
            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession2, 65701);
            z = false;
            interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
            iA03 = AbstractC62092re.A03(c1070751eA07, "openCancelAllOptimisticImageUploads");
            edh = new EDH(iA03, 4, mailboxFeature, c1070751eA07);
        }
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, edh, z), iA03);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}
