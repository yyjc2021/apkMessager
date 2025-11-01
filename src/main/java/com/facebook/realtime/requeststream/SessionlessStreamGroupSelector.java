package com.facebook.realtime.requeststream;

import com.facebook.realtime.requeststream.builder.dgw.StreamGroupDecider;

/* loaded from: classes4.dex */
public class SessionlessStreamGroupSelector implements StreamGroupDecider {
    @Override // com.facebook.realtime.requeststream.builder.dgw.StreamGroupDecider
    public StreamGroupDecider.StreamGroupDecision getStreamGroupDecision(String str) {
        return new StreamGroupDecider.StreamGroupDecision("falcomobile_streamgroup");
    }
}
