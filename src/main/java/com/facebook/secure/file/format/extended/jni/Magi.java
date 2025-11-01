package com.facebook.secure.file.format.extended.jni;

import com.facebook.jni.HybridData;
import java.util.List;
import p000X.C12720ag;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class Magi {
    public static final C12720ag Companion = new C12720ag();
    public final HybridData mHybridData;

    public final class MatchResult {
        public final String error;
        public final String extension;
        public final boolean match;
        public final String mimeType;

        public final String getError() {
            return this.error;
        }

        public final String getExtension() {
            return this.extension;
        }

        public final boolean getMatch() {
            return this.match;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public MatchResult(boolean z, String str, String str2, String str3) {
            C24750yX.A0J(str, str2);
            C24750yX.A0G(str3, 4);
            this.match = z;
            this.extension = str;
            this.mimeType = str2;
            this.error = str3;
        }
    }

    public Magi(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native HybridData initHybrid0();

    public static final native long nativeCreate();

    public static final native void nativeDispose(long j);

    public static final native MatchResult nativeMatch(long j, String str, List list, List list2);

    static {
        C20050pB.loadLibrary("magi-jni");
    }

    public Magi() {
        this(initHybrid0());
    }
}
