package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC93764aE;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class StreamingStateViewModel extends C0JW {

    @SerializedName("streaming_state")
    public final String streamingState;

    public StreamingStateViewModel(String str) {
        this.streamingState = str;
    }

    public static /* synthetic */ StreamingStateViewModel copy$default(StreamingStateViewModel streamingStateViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = streamingStateViewModel.streamingState;
        }
        return new StreamingStateViewModel(str);
    }

    public final String component1() {
        return this.streamingState;
    }

    public final StreamingStateViewModel copy(String str) {
        return new StreamingStateViewModel(str);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof StreamingStateViewModel) && C24750yX.areEqual(this.streamingState, ((StreamingStateViewModel) obj).streamingState));
    }

    public final String getStreamingState() {
        return this.streamingState;
    }

    public int hashCode() {
        String str = this.streamingState;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("StreamingStateViewModel(streamingState=", this.streamingState);
    }
}
