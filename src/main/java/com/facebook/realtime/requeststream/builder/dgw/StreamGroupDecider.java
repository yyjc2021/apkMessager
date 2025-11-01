package com.facebook.realtime.requeststream.builder.dgw;

import p000X.C24750yX;

/* loaded from: classes4.dex */
public interface StreamGroupDecider {
    StreamGroupDecision getStreamGroupDecision(String str);

    public final class StreamGroupDecision {
        public String groupName;
        public final int streamGroupType;

        public StreamGroupDecision(String str) {
            C24750yX.A0G(str, 1);
            this.streamGroupType = 2;
            this.groupName = str;
        }

        public static /* synthetic */ void getStreamGroupType$annotations() {
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final int getStreamGroupType() {
            return this.streamGroupType;
        }

        public StreamGroupDecision() {
            this.groupName = "";
            this.streamGroupType = 1;
        }
    }
}
