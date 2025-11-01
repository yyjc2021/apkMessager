package p000X;

import android.util.Pair;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.broadcastunitid.BroadcastUnitIDPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.chatentity.ChatEntityPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePersonaPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickRepliesPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyAdIdPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyAdTypePlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyTypePlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.webhook.IgnoreForWebhookPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.webhook.WebhookPlatformPostbackMetadata;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5xw */
/* loaded from: classes4.dex */
public abstract class AbstractC126755xw {
    public static ImmutableMap A00;

    public static final Pair A00(ImmutableMap immutableMap) {
        C24750yX.A0G(immutableMap, 0);
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Iterator it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            EnumC113895Vy enumC113895Vy = (EnumC113895Vy) entryA13.getKey();
            PlatformMetadata platformMetadata = (PlatformMetadata) entryA13.getValue();
            c2l6A0v.A0i(platformMetadata.A02(), enumC113895Vy.value);
        }
        return new Pair("platform_xmd", c2l6A0v.toString());
    }

    public static final PlatformMetadata A01(EnumC113895Vy enumC113895Vy, ImmutableMap immutableMap) {
        if (immutableMap.containsKey(enumC113895Vy)) {
            return (PlatformMetadata) immutableMap.get(enumC113895Vy);
        }
        return null;
    }

    public static final ImmutableMap A02(C0NH c0nh, C47P c47p, String str) {
        ImmutableMap immutableMapBuild;
        Object next;
        C24750yX.A0G(c0nh, 0);
        C24750yX.A0G(c47p, 1);
        if (str == null || str.length() == 0) {
            immutableMapBuild = RegularImmutableMap.A03;
        } else {
            ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
            try {
                AbstractC38141kx abstractC38141kxA0F = c47p.A0F(str);
                if (abstractC38141kxA0F != null) {
                    Iterator itA0Q = abstractC38141kxA0F.A0Q();
                    while (itA0Q.hasNext()) {
                        Map.Entry entry = (Map.Entry) itA0Q.next();
                        if (entry == null) {
                            C24750yX.A0F(entry);
                        }
                        String str2 = (String) entry.getKey();
                        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entry.getValue();
                        if (str2 == null || str2.length() == 0) {
                            next = EnumC113895Vy.A08;
                        } else {
                            Iterator<E> it = EnumC113895Vy.A00.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                next = it.next();
                                if (C24750yX.areEqual(((EnumC113895Vy) next).value, str2)) {
                                    if (next == null) {
                                        break;
                                    }
                                }
                            }
                            next = EnumC113895Vy.A08;
                        }
                        ImmutableMap immutableMapBuild2 = A00;
                        if (immutableMapBuild2 == null) {
                            ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
                            builder2.put(EnumC113895Vy.A06, IgnoreForWebhookPlatformMetadata.CREATOR);
                            builder2.put(EnumC113895Vy.A0B, QuickRepliesPlatformMetadata.CREATOR);
                            builder2.put(EnumC113895Vy.A0C, QuickReplyTypePlatformMetadata.CREATOR);
                            builder2.put(EnumC113895Vy.A02, QuickReplyAdIdPlatformMetadata.CREATOR);
                            builder2.put(EnumC113895Vy.A03, QuickReplyAdTypePlatformMetadata.CREATOR);
                            builder2.put(EnumC113895Vy.A04, BroadcastUnitIDPlatformMetadata.CREATOR);
                            builder2.put(EnumC113895Vy.A09, MessagePersonaPlatformMetadata.CREATOR);
                            builder2.put(EnumC113895Vy.A05, ChatEntityPlatformMetadata.CREATOR);
                            builder2.put(EnumC113895Vy.A0A, WebhookPlatformPostbackMetadata.CREATOR);
                            immutableMapBuild2 = builder2.build();
                            A00 = immutableMapBuild2;
                            if (immutableMapBuild2 != null) {
                            }
                        }
                        InterfaceC165127nN interfaceC165127nN = (InterfaceC165127nN) immutableMapBuild2.get(next);
                        if (interfaceC165127nN != null) {
                            if (abstractC38141kx == null) {
                                C24750yX.A0F(abstractC38141kx);
                            }
                            builder.put(next, interfaceC165127nN.AKQ(abstractC38141kx));
                        }
                    }
                }
            } catch (IOException e) {
                c0nh.softReport("PlatformMetadata", "Exception thrown when deserializing platform metadata", e);
            }
            immutableMapBuild = builder.build();
        }
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    public static final ImmutableMap A03(PlatformMetadata... platformMetadataArr) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (PlatformMetadata platformMetadata : platformMetadataArr) {
            builderA0O.put(platformMetadata.A00(), platformMetadata);
        }
        return AbstractC93744aC.A0R(builderA0O);
    }
}
