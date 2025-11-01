package com.facebook.feed.freshfeed.skipmaterialization.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class ClientEdgeMetaDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ClientEdgeMetaDataDeserializer() {
        this.A00 = ClientEdgeMetaData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ClientEdgeMetaDataDeserializer.class) {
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
                    case 102:
                        if (str.equals("f")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "filePath");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 116:
                        if (str.equals("t")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "storyRankingTime");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3259:
                        if (str.equals("fa")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "fetchedAt");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3278:
                        if (str.equals("ft")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "feedType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "dedupKey");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 96572:
                        if (str.equals("aid")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "adId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 96588:
                        if (str.equals("ait")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "adImpressionTime");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 108058:
                        if (str.equals("mgt")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "minGapType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3030706:
                        if (str.equals("bpos")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "backendPosition");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3418749:
                        if (str.equals("oqid")) {
                            fbJsonFieldA0B = C18Q.A0A(ClientEdgeMetaData.class, "originalQid");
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
