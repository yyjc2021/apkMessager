package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.editing.photo.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerPhotoViewer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KbJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43232KbJ implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f2475$t;
    public final Object A00;

    public C43232KbJ(Object obj, int i) {
        this.f2475$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C40684JOb c40684JOb;
        InterfaceC44601KzL interfaceC44601KzL;
        if (this.f2475$t != 0) {
            C37529HsO c37529HsO = (C37529HsO) this.A00;
            CallerContext callerContext = C37529HsO.A0a;
            if (c37529HsO.A04 != null && c37529HsO.A05 != null && c37529HsO.A08 != null) {
                C6XG c6xg = c37529HsO.A0D;
                ThreadKey threadKeyAi0 = null;
                String string = (c6xg == null || c6xg.A00 == null) ? null : c37529HsO.A0D.A00.toString();
                c37529HsO.A0N.get();
                C40865JVr c40865JVr = c37529HsO.A09;
                if (c40865JVr != null && (c40684JOb = c40865JVr.A00.A06) != null && (interfaceC44601KzL = ((C42018Jtu) c40684JOb.A00.A00).A0A) != null) {
                    threadKeyAi0 = interfaceC44601KzL.Ai0();
                }
                C41112JcL.A00(c37529HsO.A04, c37529HsO.A05, threadKeyAi0, c37529HsO.A08, C37529HsO.__redex_internal_original_name, string);
            }
        } else {
            C42349K4c c42349K4c = (C42349K4c) this.A00;
            MediaResource mediaResource = (MediaResource) obj;
            if (c42349K4c.A1J.A0V() instanceof MultimediaEditorVirtualVideoPlayerPhotoViewer) {
                ListenableFuture listenableFutureA02 = ((C41873Jqt) AbstractC272018e.A05(114956)).A02(c42349K4c.A01, mediaResource.A0G, ((N22) C1C7.A04(c42349K4c.A06, 114893)).A01("media_editing", ".tmp"));
                if (listenableFutureA02 != null) {
                    C1E6.A0C(c42349K4c.A0t, new KJI(mediaResource, c42349K4c, 6), listenableFutureA02);
                }
            } else {
                c42349K4c.A1L.D2o(mediaResource.A0G, null, EnumC131556Ha.A04, C5VV.A04, C0RG.A01, mediaResource.A0w, C6HJ.IMAGINE.toString(), 6);
            }
            c42349K4c.A1L.A0Q.A0X = true;
        }
        return C0Es.A00;
    }
}
