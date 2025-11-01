package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.platform.utilities.LinkShareMessageBatchOperation$Params;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.share.model.LinksPreview;
import com.facebook.share.model.ShareItem;
import com.facebook.share.protocol.LinksPreviewParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableMap;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FAY extends AbstractC46914MWc implements CallerContextable {
    public static final String __redex_internal_original_name = "LinkShareMessageBatchOperation";
    public final C5RA A00;
    public final C34923Ghc A01;
    public final C47P A02;

    public FAY() {
        super.A00 = C18M.A00(SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = (C5RA) C272118f.A01(65736);
        this.A02 = (C47P) C272118f.A01(98421);
        this.A01 = (C34923Ghc) AbstractC272018e.A05(100881);
    }

    @Override // p000X.AbstractC46914MWc
    public OperationResult A00(C1NL c1nl) {
        String str;
        if (!C24750yX.areEqual(super.A00, c1nl.A06)) {
            throw C18N.A0k();
        }
        LinkShareMessageBatchOperation$Params linkShareMessageBatchOperation$Params = (LinkShareMessageBatchOperation$Params) c1nl.A00.getParcelable("platform_link_share_upload_params");
        if (linkShareMessageBatchOperation$Params == null) {
            throw AnonymousClass001.A0O();
        }
        ShareItem shareItem = linkShareMessageBatchOperation$Params.A00;
        C43O c43o = new C43O(this.A00.A00);
        if (shareItem == null) {
            throw AnonymousClass001.A0O();
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        ComposerAppAttribution composerAppAttribution = shareItem.A00;
        if (composerAppAttribution == null || (str = composerAppAttribution.A01) == null) {
            str = "";
        }
        mapA0w.put("third_party_id", str);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, ConstantsKt.CAMERA_ID_BACK);
        HashMap mapA0w3 = AnonymousClass001.A0w();
        mapA0w3.put("type", "link");
        String str2 = shareItem.A08;
        if (str2 != null) {
            mapA0w3.put("name", str2);
        }
        String str3 = shareItem.A07;
        if (str3 != null) {
            mapA0w3.put("description", str3);
        }
        String str4 = shareItem.A06;
        if (str4 != null) {
            mapA0w3.put("caption", str4);
        }
        String str5 = shareItem.A03;
        if (str5 != null) {
            mapA0w3.put("image", str5);
        }
        C92214Su c92214Su = new C92214Su();
        c92214Su.A03 = "message_preview";
        c92214Su.A01 = ImmutableMap.copyOf((Map) mapA0w);
        c92214Su.A00 = ImmutableMap.copyOf((Map) mapA0w2);
        c92214Su.A02 = ImmutableMap.copyOf((Map) mapA0w3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c43o.A01 = c92214Su;
        c43o.A02(new C43S(TriState.UNSET, this.A01, new LinksPreviewParams(AbstractC93734aB.A0x(), shareItem.A02), null, "preview"));
        c43o.A01(AbstractC93744aC.A0C(this), "messagePreview");
        Bundle bundleA0G = C18N.A0G();
        Object obj = c43o.A06.get("preview");
        C24750yX.A0C(obj);
        LinksPreview linksPreview = (LinksPreview) obj;
        C92114Sj c92114Sj = c43o.A02;
        C24750yX.A0C(c92114Sj);
        if (c92114Sj.A01 != null) {
            C4Qu c4Qu = new C4Qu(null, c92114Sj.A02);
            c4Qu.A00 = this.A02;
            linksPreview = (LinksPreview) c4Qu.A1G(LinksPreview.class);
        }
        bundleA0G.putParcelable("links_preview_result", linksPreview);
        return OperationResult.A01(bundleA0G);
    }
}
