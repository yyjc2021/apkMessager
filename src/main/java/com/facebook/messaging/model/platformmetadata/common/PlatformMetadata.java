package com.facebook.messaging.model.platformmetadata.common;

import android.os.Parcelable;
import com.facebook.messaging.model.platformmetadata.types.broadcastunitid.BroadcastUnitIDPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.chatentity.ChatEntityPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.chatentity.MessagePlatformChatEntity;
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
import com.google.common.collect.ImmutableList;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.C18M;
import p000X.C18N;
import p000X.C2L6;
import p000X.C2R9;
import p000X.C38941mF;
import p000X.C4GG;
import p000X.C77173i9;
import p000X.C77863jZ;
import p000X.EnumC113895Vy;

/* loaded from: classes5.dex */
public abstract class PlatformMetadata implements Parcelable {
    public EnumC113895Vy A00() {
        return this instanceof WebhookPlatformPostbackMetadata ? EnumC113895Vy.A0A : this instanceof IgnoreForWebhookPlatformMetadata ? EnumC113895Vy.A06 : this instanceof QuickReplyTypePlatformMetadata ? EnumC113895Vy.A0C : this instanceof QuickReplyAdTypePlatformMetadata ? EnumC113895Vy.A03 : this instanceof QuickReplyAdIdPlatformMetadata ? EnumC113895Vy.A02 : this instanceof QuickRepliesPlatformMetadata ? EnumC113895Vy.A0B : this instanceof MessagePersonaPlatformMetadata ? EnumC113895Vy.A09 : this instanceof ChatEntityPlatformMetadata ? EnumC113895Vy.A05 : EnumC113895Vy.A04;
    }

    public AbstractC38141kx A01() {
        String str;
        if (this instanceof WebhookPlatformPostbackMetadata) {
            WebhookPlatformPostbackMetadata webhookPlatformPostbackMetadata = (WebhookPlatformPostbackMetadata) this;
            C2L6 c2l6 = new C2L6(C38941mF.A00);
            String str2 = webhookPlatformPostbackMetadata.A00;
            c2l6.A0r("cta_id", str2);
            c2l6.A0r("postback_cta_ref_source", webhookPlatformPostbackMetadata.A02);
            String str3 = webhookPlatformPostbackMetadata.A05;
            if (str3 != null) {
                c2l6.A0r("prev_message_id", str3);
            }
            String str4 = webhookPlatformPostbackMetadata.A01;
            if (str4 != null) {
                c2l6.A0r("ref", str4);
            }
            if (str2 != null) {
                c2l6.A0s("force_handle", webhookPlatformPostbackMetadata.A07);
            }
            String str5 = webhookPlatformPostbackMetadata.A03;
            if (str5 != null) {
                c2l6.A0r("postback_cta_ref_type", str5);
            }
            String str6 = webhookPlatformPostbackMetadata.A04;
            if (str6 != null) {
                c2l6.A0r("postback_cta_source_id", str6);
            }
            c2l6.A0s("disable_thread_bump_and_push_for_biz", webhookPlatformPostbackMetadata.A06);
            return C2R9.A00(c2l6.toString());
        }
        if (this instanceof IgnoreForWebhookPlatformMetadata) {
            return C77863jZ.A00(((IgnoreForWebhookPlatformMetadata) this).A00);
        }
        if (this instanceof QuickReplyTypePlatformMetadata) {
            str = ((QuickReplyTypePlatformMetadata) this).A00;
        } else if (this instanceof QuickReplyAdTypePlatformMetadata) {
            str = ((QuickReplyAdTypePlatformMetadata) this).A00;
        } else if (this instanceof QuickReplyAdIdPlatformMetadata) {
            str = ((QuickReplyAdIdPlatformMetadata) this).A00;
        } else {
            if (this instanceof QuickRepliesPlatformMetadata) {
                C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
                C4GG it = ((QuickRepliesPlatformMetadata) this).A00.iterator();
                while (it.hasNext()) {
                    c77173i9.A0h(((QuickReplyItem) it.next()).A00());
                }
                return c77173i9;
            }
            if (this instanceof MessagePersonaPlatformMetadata) {
                MessagePlatformPersona messagePlatformPersona = ((MessagePersonaPlatformMetadata) this).A00;
                C2L6 c2l62 = new C2L6(C38941mF.A00);
                c2l62.A0r("id", messagePlatformPersona.A00);
                c2l62.A0r("name", messagePlatformPersona.A01);
                c2l62.A0r(C18M.A00(52), messagePlatformPersona.A02);
                return c2l62;
            }
            if (this instanceof ChatEntityPlatformMetadata) {
                MessagePlatformChatEntity messagePlatformChatEntity = ((ChatEntityPlatformMetadata) this).A00;
                C2L6 c2l63 = new C2L6(C38941mF.A00);
                c2l63.A0r("content_id", messagePlatformChatEntity.A00);
                c2l63.A0r(TraceFieldType.ContentType, messagePlatformChatEntity.A01);
                return c2l63;
            }
            str = ((BroadcastUnitIDPlatformMetadata) this).A00;
        }
        return new C2R9(str);
    }

    public AbstractC38141kx A02() {
        if (!(this instanceof QuickRepliesPlatformMetadata)) {
            return A01();
        }
        ImmutableList immutableList = ((QuickRepliesPlatformMetadata) this).A00;
        return immutableList.isEmpty() ? AbstractC93734aB.A0v() : ((QuickReplyItem) C18N.A0p(immutableList)).A00();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
