package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.platform.utilities.OpenGraphMessageBatchOperation$Params;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.facebook.platform.opengraph.model.OpenGraphObject;
import com.facebook.platform.opengraph.server.GetRobotextPreviewMethod$Params;
import com.facebook.platform.opengraph.server.PublishOpenGraphActionMethod$Params;
import com.facebook.platform.server.protocol.GetAppNameMethod$Params;
import com.facebook.platform.server.protocol.ProxiedAppMethodParams;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.share.model.LinksPreview;
import com.facebook.share.model.OpenGraphShareItemData;
import com.facebook.share.model.ShareItem;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FAZ extends AbstractC46914MWc implements CallerContextable {
    public static final String __redex_internal_original_name = "OpenGraphMessageBatchOperation";
    public final C5RA A00;
    public final C34058G2j A01;
    public final C34927Ghg A02;
    public final C34908GhN A03;
    public final C34909GhO A04;

    public FAZ() {
        super.A00 = C18M.A00(SnAppManagerProtos.SNAPP_STOP_RESPONSE_MSGTYPE);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = (C5RA) C272118f.A01(65736);
        this.A01 = (C34058G2j) C272118f.A01(101040);
        this.A03 = (C34908GhN) AbstractC272018e.A05(101042);
        this.A04 = (C34909GhO) AbstractC272018e.A05(101035);
        this.A02 = (C34927Ghg) AbstractC272018e.A05(101041);
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x022f  */
    @Override // p000X.AbstractC46914MWc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A00(C1NL c1nl) {
        C43O c43o;
        LinksPreview linksPreview;
        GS5 gs5;
        ComposerAppAttribution composerAppAttribution;
        OpenGraphShareItemData openGraphShareItemData;
        String str;
        String str2;
        if (!C24750yX.areEqual(super.A00, c1nl.A06)) {
            throw C18N.A0k();
        }
        OpenGraphMessageBatchOperation$Params openGraphMessageBatchOperation$Params = (OpenGraphMessageBatchOperation$Params) c1nl.A00.getParcelable("platform_open_graph_share_upload_params");
        if (openGraphMessageBatchOperation$Params == null) {
            c43o = null;
        } else {
            ShareItem shareItem = openGraphMessageBatchOperation$Params.A01;
            if (shareItem == null || (openGraphShareItemData = shareItem.A01) == null || (str = openGraphShareItemData.A02) == null) {
                gs5 = null;
                if (shareItem == null) {
                    composerAppAttribution = null;
                }
                Bundle bundle = openGraphMessageBatchOperation$Params.A00;
                String str3 = openGraphMessageBatchOperation$Params.A02;
                if (gs5 == null && composerAppAttribution != null) {
                    c43o = new C43O(this.A00.A00);
                    String str4 = gs5.A03;
                    if (!gs5.A01) {
                        throw AnonymousClass001.A0P("OpenGraphRequest::validate was not called.");
                    }
                    C2L6 c2l6 = gs5.A02;
                    C2L6 c2l6A0D = c2l6.A0D();
                    C24750yX.A0F(c2l6A0D);
                    GS5.A02(gs5, c2l6A0D);
                    if (bundle != null) {
                        GS5.A01(bundle, c2l6A0D);
                        Iterator it = gs5.A04.iterator();
                        while (it.hasNext()) {
                            C2L6 c2l62 = (C2L6) c2l6A0D.A0G(AnonymousClass001.A0h(it));
                            if (c2l62 != null) {
                                GS5.A01(bundle, c2l62);
                            }
                        }
                    }
                    C77173i9 c77173i9 = (C77173i9) c2l6A0D.A0G("image");
                    if (c77173i9 != null) {
                        int size = c77173i9._children.size();
                        for (int i = 0; i < size; i++) {
                            AbstractC38141kx abstractC38141kxA0E = c77173i9.A0E(i);
                            C24750yX.A0K(abstractC38141kxA0E, AbstractC93724aA.A00(46));
                            Iterator itA0Q = abstractC38141kxA0E.A0Q();
                            while (itA0Q.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                                C24750yX.A0F(entryA13);
                                c2l6A0D.A0i((AbstractC38141kx) entryA13.getValue(), StringFormatUtil.formatStrLocaleSafe("image[%d][%s]", Integer.valueOf(i), entryA13.getKey()));
                            }
                        }
                        c2l6A0D._children.remove("image");
                    }
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    String str5 = composerAppAttribution.A01;
                    String str6 = composerAppAttribution.A04;
                    String str7 = composerAppAttribution.A02;
                    PublishOpenGraphActionMethod$Params publishOpenGraphActionMethod$Params = new PublishOpenGraphActionMethod$Params();
                    ((ProxiedAppMethodParams) publishOpenGraphActionMethod$Params).A01 = str5;
                    ((ProxiedAppMethodParams) publishOpenGraphActionMethod$Params).A02 = str6;
                    ((ProxiedAppMethodParams) publishOpenGraphActionMethod$Params).A00 = str7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    publishOpenGraphActionMethod$Params.A00 = str4;
                    publishOpenGraphActionMethod$Params.A01 = "message";
                    publishOpenGraphActionMethod$Params.A06 = C18N.A0y(hashSetA0x);
                    publishOpenGraphActionMethod$Params.A04 = null;
                    publishOpenGraphActionMethod$Params.A03 = null;
                    publishOpenGraphActionMethod$Params.A02 = null;
                    publishOpenGraphActionMethod$Params.A08 = false;
                    publishOpenGraphActionMethod$Params.A07 = false;
                    publishOpenGraphActionMethod$Params.A05 = AnonymousClass001.A0w();
                    Iterator itA0Q2 = c2l6A0D.A0Q();
                    C24750yX.A0C(itA0Q2);
                    while (itA0Q2.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA0Q2);
                        Object key = entryA132.getKey();
                        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entryA132.getValue();
                        publishOpenGraphActionMethod$Params.A05.put(key, abstractC38141kx.A0c() ? abstractC38141kx.A0L() : abstractC38141kx.toString());
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C34908GhN c34908GhN = this.A03;
                    TriState triState = TriState.UNSET;
                    c43o.A02(new C43S(triState, c34908GhN, publishOpenGraphActionMethod$Params, null, "og_action"));
                    GetAppNameMethod$Params getAppNameMethod$Params = new GetAppNameMethod$Params();
                    getAppNameMethod$Params.A00 = str5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c43o.A02(new C43S(triState, this.A04, getAppNameMethod$Params, null, "get_app_name"));
                    if (!gs5.A01) {
                        throw AnonymousClass001.A0P("OpenGraphRequest::validate was not called.");
                    }
                    C2L6 c2l6A0D2 = c2l6.A0D();
                    C24750yX.A0F(c2l6A0D2);
                    GS5.A02(gs5, c2l6A0D2);
                    if (c2l6A0D2.A0d("image")) {
                        c2l6A0D2._children.remove("image");
                    }
                    Iterator it2 = gs5.A04.iterator();
                    while (it2.hasNext()) {
                        C2L6 c2l63 = (C2L6) c2l6A0D2.A0G(AnonymousClass001.A0h(it2));
                        if (c2l63 != null && c2l63.A0d("image")) {
                            c2l63._children.remove("image");
                        }
                    }
                    String string = c2l6A0D2.toString();
                    GetRobotextPreviewMethod$Params getRobotextPreviewMethod$Params = new GetRobotextPreviewMethod$Params();
                    getRobotextPreviewMethod$Params.A04 = string;
                    getRobotextPreviewMethod$Params.A00 = str4;
                    getRobotextPreviewMethod$Params.A01 = str5;
                    getRobotextPreviewMethod$Params.A02 = str7;
                    getRobotextPreviewMethod$Params.A03 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c43o.A02(new C43S(triState, this.A02, getRobotextPreviewMethod$Params, null, "get_robotext_preview"));
                    if (str3 != null) {
                        c43o.A02(new C43S(triState, (C34923Ghc) AbstractC272018e.A05(100881), null, null, "get_open_graph_url"));
                    }
                    c43o.A01(AbstractC93744aC.A0C(this), "openGraphShareUpload");
                }
            } else {
                String str8 = openGraphShareItemData.A00;
                if (str8 == null || (str2 = openGraphShareItemData.A01) == null) {
                    gs5 = null;
                } else {
                    C34058G2j c34058G2j = this.A01;
                    C54035Qmg c54035Qmg = (C54035Qmg) C273418w.A0D(c34058G2j.A01);
                    Context context = c34058G2j.A00;
                    AbstractC38141kx abstractC38141kxA01 = ((C4n5) C273418w.A0D(c34058G2j.A02)).A01(str);
                    C24750yX.A0K(abstractC38141kxA01, AbstractC93724aA.A00(46));
                    gs5 = new GS5(context, c54035Qmg, (C2L6) abstractC38141kxA01, str8, str2);
                }
                if (gs5 != null) {
                    gs5.A04();
                }
            }
            composerAppAttribution = shareItem.A00;
            Bundle bundle2 = openGraphMessageBatchOperation$Params.A00;
            String str32 = openGraphMessageBatchOperation$Params.A02;
            if (gs5 == null) {
                c43o = null;
            }
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("og_post_id", c43o != null ? AbstractC93744aC.A0t("og_action", c43o.A06) : null);
        bundleA0G.putString("app_name", c43o != null ? AbstractC93744aC.A0t("get_app_name", c43o.A06) : null);
        bundleA0G.putParcelable("robotext_preview_result", c43o != null ? (OpenGraphActionRobotext) c43o.A06.get("get_robotext_preview") : null);
        if (c43o != null && (linksPreview = (LinksPreview) c43o.A06.get("get_open_graph_url")) != null) {
            String str9 = linksPreview.name;
            String str10 = linksPreview.description;
            String strA00 = linksPreview.A00();
            OpenGraphObject openGraphObject = new OpenGraphObject();
            openGraphObject.A02 = str9;
            openGraphObject.A00 = str10;
            openGraphObject.A01 = strA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bundleA0G.putParcelable("object_details", openGraphObject);
        }
        return OperationResult.A01(bundleA0G);
    }
}
