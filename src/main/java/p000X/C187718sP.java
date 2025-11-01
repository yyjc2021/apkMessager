package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.broadcastunitid.BroadcastUnitIDPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.chatentity.ChatEntityPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.chatentity.MessagePlatformChatEntity;
import com.facebook.messaging.model.platformmetadata.types.marketplace.MarketplaceTabPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePersonaPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickRepliesPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyAdIdPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyAdTypePlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyTypePlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.webhook.IgnoreForWebhookPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.webhook.WebhookPlatformPostbackMetadata;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.8sP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187718sP implements Parcelable.Creator, InterfaceC165127nN {

    /* renamed from: $t */
    public final int f525$t;

    public C187718sP(int i) {
        this.f525$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0107  */
    @Override // p000X.InterfaceC165127nN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ PlatformMetadata AKQ(AbstractC38141kx abstractC38141kx) {
        int i;
        MessagePersonaPlatformMetadata messagePersonaPlatformMetadata;
        MessagePersonaPlatformMetadata messagePersonaPlatformMetadata2;
        switch (this.f525$t) {
            case 0:
                C24750yX.A0G(abstractC38141kx, 0);
                String strA0L = abstractC38141kx.A0L();
                BroadcastUnitIDPlatformMetadata broadcastUnitIDPlatformMetadata = new BroadcastUnitIDPlatformMetadata();
                broadcastUnitIDPlatformMetadata.A00 = strA0L;
                messagePersonaPlatformMetadata2 = broadcastUnitIDPlatformMetadata;
                break;
            case 1:
                C24750yX.A0G(abstractC38141kx, 0);
                String strA0J = C0FA.A0J(abstractC38141kx.A0G("content_id"), null);
                String strA0q = AbstractC93744aC.A0q(abstractC38141kx, TraceFieldType.ContentType, null);
                MessagePlatformChatEntity messagePlatformChatEntity = new MessagePlatformChatEntity();
                messagePlatformChatEntity.A00 = strA0J;
                messagePlatformChatEntity.A01 = strA0q;
                i = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ChatEntityPlatformMetadata chatEntityPlatformMetadata = new ChatEntityPlatformMetadata();
                chatEntityPlatformMetadata.A00 = messagePlatformChatEntity;
                messagePersonaPlatformMetadata = chatEntityPlatformMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = i;
                return messagePersonaPlatformMetadata;
            case 2:
                C24750yX.A0G(abstractC38141kx, 0);
                boolean zA0R = abstractC38141kx.A0R();
                MarketplaceTabPlatformMetadata marketplaceTabPlatformMetadata = new MarketplaceTabPlatformMetadata();
                marketplaceTabPlatformMetadata.A00 = zA0R;
                messagePersonaPlatformMetadata2 = marketplaceTabPlatformMetadata;
                break;
            case 3:
                MessagePlatformPersona messagePlatformPersona = new MessagePlatformPersona(C0FA.A0J(abstractC38141kx.A0G("id"), null), AbstractC93744aC.A0q(abstractC38141kx, "name", null), AbstractC93744aC.A0q(abstractC38141kx, C18M.A00(52), null));
                MessagePersonaPlatformMetadata messagePersonaPlatformMetadata3 = new MessagePersonaPlatformMetadata();
                messagePersonaPlatformMetadata3.A00 = messagePlatformPersona;
                messagePersonaPlatformMetadata2 = messagePersonaPlatformMetadata3;
                break;
            case 4:
                ImmutableList.Builder builder = ImmutableList.builder();
                if (abstractC38141kx.A0U()) {
                    Iterator it = abstractC38141kx.iterator();
                    while (it.hasNext()) {
                        AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) it.next();
                        String strA0J2 = C0FA.A0J(abstractC38141kx2.A0G("title"), null);
                        String strA0J3 = C0FA.A0J(abstractC38141kx2.A0G(TraceFieldType.ContentType), null);
                        String strA0J4 = C0FA.A0J(abstractC38141kx2.A0G("payload"), null);
                        String strA0J5 = C0FA.A0J(abstractC38141kx2.A0G("image_url"), null);
                        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx2.A0G("data");
                        int iA02 = C0FA.A02(abstractC38141kx2.A0G("view_type"), 0);
                        if (strA0J2 != null) {
                            if (TextUtils.isEmpty(strA0J3)) {
                                c8y2 = C8Y2.UNSET_OR_UNRECOGNIZED_QUICK_REPLY_TYPE;
                                C8Y3 c8y3 = new C8Y3();
                                c8y3.A0B = strA0J2;
                                c8y3.A02 = c8y2;
                                c8y3.A0A = strA0J4;
                                c8y3.A09 = strA0J5;
                                c8y3.A06 = abstractC38141kxA0G;
                                c8y3.A03 = iA02 != -1 ? C8Y4.A00(iA02) : null;
                                builder.add((Object) new QuickReplyItem(c8y3));
                            } else {
                                for (C8Y2 c8y2 : C8Y2.values()) {
                                    if (Objects.equal(c8y2.dbValue, strA0J3.toUpperCase())) {
                                        C8Y3 c8y32 = new C8Y3();
                                        c8y32.A0B = strA0J2;
                                        c8y32.A02 = c8y2;
                                        c8y32.A0A = strA0J4;
                                        c8y32.A09 = strA0J5;
                                        c8y32.A06 = abstractC38141kxA0G;
                                        c8y32.A03 = iA02 != -1 ? C8Y4.A00(iA02) : null;
                                        builder.add((Object) new QuickReplyItem(c8y32));
                                    }
                                }
                                c8y2 = C8Y2.UNSET_OR_UNRECOGNIZED_QUICK_REPLY_TYPE;
                                C8Y3 c8y322 = new C8Y3();
                                c8y322.A0B = strA0J2;
                                c8y322.A02 = c8y2;
                                c8y322.A0A = strA0J4;
                                c8y322.A09 = strA0J5;
                                c8y322.A06 = abstractC38141kxA0G;
                                c8y322.A03 = iA02 != -1 ? C8Y4.A00(iA02) : null;
                                builder.add((Object) new QuickReplyItem(c8y322));
                            }
                        }
                    }
                }
                return new QuickRepliesPlatformMetadata(builder.build());
            case 5:
                return new QuickReplyAdIdPlatformMetadata(abstractC38141kx.A0L());
            case 6:
                return new QuickReplyAdTypePlatformMetadata(abstractC38141kx.A0L());
            case 7:
                return new QuickReplyTypePlatformMetadata(abstractC38141kx.A0L());
            case 8:
                return new IgnoreForWebhookPlatformMetadata(abstractC38141kx.A0R());
            case 9:
                return new WebhookPlatformPostbackMetadata(C0FA.A0J(abstractC38141kx.A0G("cta_id"), null), C0FA.A0J(abstractC38141kx.A0G("ref"), null), C0FA.A0J(abstractC38141kx.A0G("postback_cta_ref_source"), null), C0FA.A0J(abstractC38141kx.A0G("postback_cta_ref_type"), null), C0FA.A0J(abstractC38141kx.A0G("postback_cta_source_id"), null), C0FA.A0J(abstractC38141kx.A0G("prev_message_id"), null), C0FA.A0L(abstractC38141kx.A0G("disable_thread_bump_and_push_for_biz"), false), C0FA.A0L(abstractC38141kx.A0G("force_handle"), false));
            default:
                return null;
        }
        i = 0;
        messagePersonaPlatformMetadata = messagePersonaPlatformMetadata2;
        C$StoreFenceHelper.DUMMY_VOLATILE = i;
        return messagePersonaPlatformMetadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        PlatformMetadata webhookPlatformPostbackMetadata;
        MessagePersonaPlatformMetadata messagePersonaPlatformMetadata;
        switch (this.f525$t) {
            case 0:
                C24750yX.A0G(parcel, 0);
                BroadcastUnitIDPlatformMetadata broadcastUnitIDPlatformMetadata = new BroadcastUnitIDPlatformMetadata();
                broadcastUnitIDPlatformMetadata.A00 = parcel.readString();
                messagePersonaPlatformMetadata = broadcastUnitIDPlatformMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                webhookPlatformPostbackMetadata = messagePersonaPlatformMetadata;
                synchronized (AnonymousClass085.A00) {
                }
                return webhookPlatformPostbackMetadata;
            case 1:
                C24750yX.A0G(parcel, 0);
                ChatEntityPlatformMetadata chatEntityPlatformMetadata = new ChatEntityPlatformMetadata();
                Parcelable parcelableA07 = C18O.A07(parcel, MessagePlatformChatEntity.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0O();
                }
                chatEntityPlatformMetadata.A00 = (MessagePlatformChatEntity) parcelableA07;
                messagePersonaPlatformMetadata = chatEntityPlatformMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                webhookPlatformPostbackMetadata = messagePersonaPlatformMetadata;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                C24750yX.A0G(parcel, 0);
                MarketplaceTabPlatformMetadata marketplaceTabPlatformMetadata = new MarketplaceTabPlatformMetadata();
                marketplaceTabPlatformMetadata.A00 = AnonymousClass001.A1N(parcel.readByte());
                messagePersonaPlatformMetadata = marketplaceTabPlatformMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                webhookPlatformPostbackMetadata = messagePersonaPlatformMetadata;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                MessagePersonaPlatformMetadata messagePersonaPlatformMetadata2 = new MessagePersonaPlatformMetadata();
                messagePersonaPlatformMetadata2.A00 = (MessagePlatformPersona) C18O.A07(parcel, MessagePlatformPersona.class);
                messagePersonaPlatformMetadata = messagePersonaPlatformMetadata2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                webhookPlatformPostbackMetadata = messagePersonaPlatformMetadata;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                webhookPlatformPostbackMetadata = new QuickRepliesPlatformMetadata(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                webhookPlatformPostbackMetadata = new QuickReplyAdIdPlatformMetadata(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                webhookPlatformPostbackMetadata = new QuickReplyAdTypePlatformMetadata(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                webhookPlatformPostbackMetadata = new QuickReplyTypePlatformMetadata(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                IgnoreForWebhookPlatformMetadata ignoreForWebhookPlatformMetadata = new IgnoreForWebhookPlatformMetadata();
                ignoreForWebhookPlatformMetadata.A00 = AnonymousClass001.A1N(parcel.readByte());
                messagePersonaPlatformMetadata = ignoreForWebhookPlatformMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                webhookPlatformPostbackMetadata = messagePersonaPlatformMetadata;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                String string = parcel.readString();
                String string2 = parcel.readString();
                webhookPlatformPostbackMetadata = new WebhookPlatformPostbackMetadata(string, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), string2, C51T.A0L(parcel), C51T.A0L(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f525$t) {
            case 0:
                return new BroadcastUnitIDPlatformMetadata[i];
            case 1:
                return new ChatEntityPlatformMetadata[i];
            case 2:
                return new MarketplaceTabPlatformMetadata[i];
            case 3:
                return new MessagePersonaPlatformMetadata[i];
            case 4:
                return new QuickRepliesPlatformMetadata[i];
            case 5:
                return new QuickReplyAdIdPlatformMetadata[i];
            case 6:
                return new QuickReplyAdTypePlatformMetadata[i];
            case 7:
                return new QuickReplyTypePlatformMetadata[i];
            case 8:
                return new IgnoreForWebhookPlatformMetadata[i];
            case 9:
                return new WebhookPlatformPostbackMetadata[i];
            default:
                return C18N.A1Z();
        }
    }
}
