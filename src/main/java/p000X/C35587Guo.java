package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.keyboard.topsheet.model.BusinessInboxComposerTopSheetOpenParams;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.SavedRepliesCollapseDrawerEvent;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import com.facebook.xapp.messaging.composer.topsheet.event.OpenTopSheetEvent;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Guo */
/* loaded from: classes7.dex */
public final class C35587Guo implements UBW {

    /* renamed from: $t */
    public final int f1924$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C35587Guo(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1924$t = i;
        this.A00 = obj2;
        this.A03 = str;
        this.A02 = obj3;
        this.A01 = obj;
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        GQ0 gq0;
        String str;
        switch (this.f1924$t) {
            case 0:
                C40852JVe c40852JVe = ((C34406GPw) this.A00).A0C;
                String str2 = this.A03;
                SavedReplyItem savedReplyItem = (SavedReplyItem) this.A02;
                Context context = (Context) this.A01;
                String str3 = savedReplyItem.A0A;
                BusinessInboxComposerTopSheetOpenParams businessInboxComposerTopSheetOpenParams = str3 != null ? new BusinessInboxComposerTopSheetOpenParams(str3, context.getString(2132025708), context.getString(2132025709)) : null;
                C39189IiE c39189IiE = c40852JVe.A00;
                c39189IiE.A02.get();
                FbUserSession fbUserSession = c39189IiE.A00;
                Preconditions.checkNotNull(fbUserSession);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1680));
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "business__inbox__saved__replies");
                    C34419GQl.A01(new ES2(), c62112rgA0A, fbUserSession);
                }
                JNU jnu = c39189IiE.A0B;
                if (jnu != null && !jnu.A00.A0g()) {
                    c39189IiE.A0B.A00.A0b(null, true);
                }
                EBB ebb = c39189IiE.A06;
                if (ebb != null) {
                    ebb.CxZ(str2);
                    ((C136726b0) c39189IiE.A06).A00.A1a();
                    String str4 = savedReplyItem.A08;
                    String strA00 = AbstractC93724aA.A00(66);
                    if (str4 != null && savedReplyItem.A07 != null && savedReplyItem.A06 != null) {
                        c39189IiE.A06.BSd();
                        c39189IiE.A06.CgE(businessInboxComposerTopSheetOpenParams, strA00);
                        EBB ebb2 = c39189IiE.A06;
                        C5VS c5vs = new C5VS();
                        String str5 = savedReplyItem.A07;
                        Preconditions.checkNotNull(str5);
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(str5);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        Preconditions.checkNotNull(uriA04);
                        c5vs.A03(uriA04);
                        c5vs.A0U = new MediaUploadResult(savedReplyItem.A06);
                        c5vs.A02();
                        ebb2.A5a(AbstractC93734aB.A0p(c5vs));
                        break;
                    } else {
                        c39189IiE.A06.BSc(strA00);
                        break;
                    }
                }
                break;
            case 1:
                C4H5 c4h5 = ((C31969EwZ) this.A02).A04;
                c4h5.ARf(ClearTextEvent.A00);
                c4h5.ARf(C7VS.A00(this.A03));
                String str6 = ((SavedReplyItem) this.A00).A07;
                if (str6 != null) {
                    C49D c49d = (C49D) this.A01;
                    BTM btm = new BTM(AbstractC480029j.A08(c49d, 2132025709), AbstractC480029j.A08(c49d, 2132025708), C0RG.A06, str6);
                    OpenTopSheetEvent openTopSheetEvent = new OpenTopSheetEvent();
                    openTopSheetEvent.A00 = btm;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4h5.ARf(openTopSheetEvent);
                }
                c4h5.ARf(SavedRepliesCollapseDrawerEvent.A00);
                break;
            default:
                ContactShareModel contactShareModel = (ContactShareModel) this.A00;
                if (contactShareModel == null || !contactShareModel.A07 || contactShareModel.A05 == null) {
                    gq0 = (GQ0) this.A02;
                    gq0.A05.get();
                    FbUserSession fbUserSession2 = gq0.A02;
                    String str7 = ((G6C) this.A01).A0Z;
                    C24750yX.A0G(fbUserSession2, 0);
                    C30185ECc.A05(fbUserSession2, str7 != null ? AbstractC18180ln.A0g(str7) : null, 93, 51, 18);
                } else {
                    gq0 = (GQ0) this.A02;
                    ((D9J) gq0.A09.get()).A0B(C0RG.A00, contactShareModel.A00, contactShareModel.A08);
                }
                Context context2 = gq0.A01;
                HXU.A00(context2);
                C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                new BitSet(0);
                String str8 = ((G6C) this.A01).A0Z;
                String strA0Z = "";
                if (str8 == null) {
                    str8 = "";
                }
                mapA0w.put("thread_id", str8);
                if (contactShareModel != null && (str = contactShareModel.A03) != null) {
                    strA0Z = AbstractC10760Rg.A0Z("prefill_text:", str);
                }
                mapA0w.put("extra_data", strA0Z);
                mapA0w.put("link_url", this.A03);
                HashMap mapA01 = C3K5.A01(mapA0w);
                String strA002 = AbstractC22351AkC.A00(472);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w4 = AnonymousClass001.A0w();
                mapA0w4.putAll(mapA0w3);
                L7Y.A02(context2, c49946O5f, strA002, arrayListA0t, mapA0w4, mapA0w2, mapA01);
                break;
        }
    }
}
