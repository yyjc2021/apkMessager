package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.PlatformLinkShareIntentModel;
import com.facebook.share.model.LinksPreview;
import com.facebook.share.protocol.LinksPreviewParams;
import com.google.common.base.Platform;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GtI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35493GtI implements HPS, CallerContextable {
    public static final String __redex_internal_original_name = "PlatformLinkSharePreviewLoader";
    public Context A00;
    public FbUserSession A01;

    @Override // p000X.HPS
    public Class BH7() {
        return PlatformLinkShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        Integer num;
        String str;
        Integer num2;
        PlatformLinkShareIntentModel platformLinkShareIntentModel = (PlatformLinkShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(platformLinkShareIntentModel, 0);
        String str2 = platformLinkShareIntentModel.A03;
        Throwable e = null;
        if (str2 == null || str2.length() == 0) {
            num = C0RG.A01;
        } else {
            LinksPreviewParams linksPreviewParams = new LinksPreviewParams(AbstractC93734aB.A0x(), str2);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("linksPreviewParams", linksPreviewParams);
            try {
                C1EZ c1ezA09 = ECG.A09(C1EO.A01(bundleA0G, this.A01, CallerContext.A06(C35493GtI.class), (BlueServiceOperationFactory) C273318u.A05(this.A00, 65947), "csh_links_preview", 0, 130372597), true);
                if (c1ezA09.isCancelled()) {
                    e = ECF.A1I("Future cancelled before get");
                } else {
                    OperationResult operationResult = (OperationResult) c1ezA09.get();
                    if (operationResult != null && operationResult.A0A() != null) {
                        LinksPreview linksPreview = (LinksPreview) operationResult.A09();
                        C35454GsY c35454GsY = new C35454GsY(linksPreview.A00(), linksPreview.name, linksPreview.description, linksPreview.caption, linksPreview.A01());
                        String str3 = linksPreview.name;
                        Iterator<LinksPreview.Media> it = linksPreview.media.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                str = linksPreview.description;
                                break;
                            }
                            LinksPreview.Media next = it.next();
                            if ("song".equals(next.type)) {
                                str = next.artist;
                                if (!Platform.stringIsNullOrEmpty(str)) {
                                    break;
                                }
                            }
                        }
                        String strA00 = linksPreview.A00();
                        MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = platformLinkShareIntentModel.A00;
                        String str4 = null;
                        String str5 = null;
                        String str6 = null;
                        String str7 = null;
                        String str8 = null;
                        String str9 = null;
                        String str10 = null;
                        String str11 = null;
                        String str12 = null;
                        String str13 = null;
                        String str14 = null;
                        String str15 = null;
                        String str16 = null;
                        String str17 = null;
                        Integer num3 = null;
                        String str18 = null;
                        if (messengerPlatformExtensibleShareContentFields != null) {
                            str17 = messengerPlatformExtensibleShareContentFields.A0F;
                            num3 = messengerPlatformExtensibleShareContentFields.A01;
                            str10 = messengerPlatformExtensibleShareContentFields.A08;
                            str11 = messengerPlatformExtensibleShareContentFields.A09;
                            str6 = messengerPlatformExtensibleShareContentFields.A04;
                            str7 = messengerPlatformExtensibleShareContentFields.A05;
                            str18 = messengerPlatformExtensibleShareContentFields.A0H;
                            str15 = messengerPlatformExtensibleShareContentFields.A0D;
                            num2 = messengerPlatformExtensibleShareContentFields.A00;
                            str8 = messengerPlatformExtensibleShareContentFields.A07;
                            str16 = messengerPlatformExtensibleShareContentFields.A0E;
                            str4 = messengerPlatformExtensibleShareContentFields.A02;
                            str14 = messengerPlatformExtensibleShareContentFields.A0C;
                            str9 = messengerPlatformExtensibleShareContentFields.A06;
                            str5 = messengerPlatformExtensibleShareContentFields.A03;
                            str13 = messengerPlatformExtensibleShareContentFields.A0B;
                            str12 = messengerPlatformExtensibleShareContentFields.A0A;
                        } else {
                            num2 = C0RG.A00;
                        }
                        Integer num4 = num2;
                        Integer num5 = num3;
                        String str19 = str4;
                        String str20 = str5;
                        platformLinkShareIntentModel.A00 = new MessengerPlatformExtensibleShareContentFields(num4, num5, str19, str20, str6, str7, str8, str9, ECI.A10(strA00, str10), str11, str12, str13, str14, str15, str16, str17, str, str18, str3);
                        return new C34320GIa(c35454GsY);
                    }
                }
            } catch (InterruptedException | CancellationException | ExecutionException e2) {
                e = e2;
            }
            num = C0RG.A00;
        }
        return new C34320GIa(num, e);
    }
}
