package com.facebook.messaginginblue.threadview.data.model.messages.metadata;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.annotation.JsonCreator;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C48228MwT;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public final class QuickReplyContentType {
    public static final C48228MwT A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ QuickReplyContentType[] A02;
    public static final QuickReplyContentType A03;
    public static final QuickReplyContentType A04;
    public String type;

    static {
        QuickReplyContentType quickReplyContentType = new QuickReplyContentType("TEXT", 0, "text");
        A03 = quickReplyContentType;
        QuickReplyContentType quickReplyContentType2 = new QuickReplyContentType(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 1, XplatRemoteAsset.UNKNOWN);
        A04 = quickReplyContentType2;
        QuickReplyContentType[] quickReplyContentTypeArr = {quickReplyContentType, quickReplyContentType2};
        A02 = quickReplyContentTypeArr;
        A01 = AbstractC269016z.A00(quickReplyContentTypeArr);
        A00 = new C48228MwT();
    }

    public QuickReplyContentType(String str, int i, String str2) {
        this.type = str2;
    }

    @JsonCreator
    public static final QuickReplyContentType fromStringQuickReplyItem(String str) {
        return A00.fromStringQuickReplyItem(str);
    }

    public static QuickReplyContentType valueOf(String str) {
        return (QuickReplyContentType) Enum.valueOf(QuickReplyContentType.class, str);
    }

    public static QuickReplyContentType[] values() {
        return (QuickReplyContentType[]) A02.clone();
    }
}
