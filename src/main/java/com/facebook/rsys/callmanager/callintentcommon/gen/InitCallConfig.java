package com.facebook.rsys.callmanager.callintentcommon.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.callintent.gen.CallIntent;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class InitCallConfig {
    public static InterfaceC881448s CONVERTER = new C187028r1(24);
    public static long sMcfTypeId;
    public final CallIntent callIntent;
    public final ArrayList features;
    public final boolean setupMode;

    public class Builder {
        public CallIntent callIntent;
        public ArrayList features;
        public boolean setupMode;

        public InitCallConfig build() {
            return new InitCallConfig(this);
        }
    }

    public InitCallConfig(CallIntent callIntent, ArrayList arrayList, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null) {
            C1RM.A00(boolValueOf);
            throw C0RU.createAndThrow();
        }
        this.callIntent = callIntent;
        this.setupMode = z;
        this.features = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InitCallConfig(Builder builder) {
        CallIntent callIntent = builder.callIntent;
        if (callIntent != null) {
            boolean z = builder.setupMode;
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean bool = boolValueOf;
            if (boolValueOf != null) {
                ArrayList arrayList = builder.features;
                bool = arrayList;
                if (arrayList != 0) {
                    this.callIntent = callIntent;
                    this.setupMode = z;
                    this.features = arrayList;
                    return;
                }
            }
            C1RM.A00(bool);
        } else {
            C1RM.A00(callIntent);
        }
        throw C0RU.createAndThrow();
    }

    public static native InitCallConfig createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InitCallConfig) {
                InitCallConfig initCallConfig = (InitCallConfig) obj;
                if (!this.callIntent.equals(initCallConfig.callIntent) || this.setupMode != initCallConfig.setupMode || !this.features.equals(initCallConfig.features)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.features, (AnonymousClass002.A03(this.callIntent, 527) + (this.setupMode ? 1 : 0)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InitCallConfig{callIntent=");
        sbA0k.append(this.callIntent);
        sbA0k.append(",setupMode=");
        sbA0k.append(this.setupMode);
        sbA0k.append(",features=");
        return AbstractC165637oT.A0v(this.features, sbA0k);
    }
}
