package com.facebook.ixt.mqtt.helper;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class IXTTriggerTopicDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public IXTTriggerTopicDataDeserializer() {
        this.A00 = IXTTriggerTopicData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (IXTTriggerTopicDataDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1938873690:
                        if (str.equals("trigger_event_type")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mTriggerEventType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1679569615:
                        if (str.equals("community_id")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mCommunityId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1562235024:
                        if (str.equals("thread_id")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mThreadId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1059891784:
                        if (str.equals("trigger")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mTrigger");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1034039159:
                        if (str.equals("nux_id")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mNuxID");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 344812054:
                        if (str.equals("serialized_state")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mSerializedState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 506361563:
                        if (str.equals("group_id")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mGroupId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1169975446:
                        if (str.equals("deeplink_url")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mDeeplinkUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1174739785:
                        if (str.equals("quick_promotion_id")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mQuickPromotionId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1661853540:
                        if (str.equals("session_id")) {
                            fbJsonFieldA0B = C18Q.A0A(IXTTriggerTopicData.class, "mSessionID");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
