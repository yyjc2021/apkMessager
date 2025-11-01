package com.facebook.msyssdk.sdk;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class ThreadIdentifier {
    public static final Companion Companion = new Companion();

    /* loaded from: classes7.dex */
    public final class InternalProperties {
        public final int idType;
        public final String idValue;
        public final int mailboxType;

        public InternalProperties(int i, int i2, String str) {
            C24750yX.A0G(str, 3);
            this.mailboxType = i;
            this.idType = i2;
            this.idValue = str;
        }

        public static /* synthetic */ InternalProperties copy$default(InternalProperties internalProperties, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = internalProperties.mailboxType;
            }
            if ((i3 & 2) != 0) {
                i2 = internalProperties.idType;
            }
            if ((i3 & 4) != 0) {
                str = internalProperties.idValue;
            }
            return internalProperties.copy(i, i2, str);
        }

        public final int component1() {
            return this.mailboxType;
        }

        public final int component2() {
            return this.idType;
        }

        public final String component3() {
            return this.idValue;
        }

        public final InternalProperties copy(int i, int i2, String str) {
            C24750yX.A0G(str, 2);
            return new InternalProperties(i, i2, str);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof InternalProperties) {
                    InternalProperties internalProperties = (InternalProperties) obj;
                    if (this.mailboxType != internalProperties.mailboxType || this.idType != internalProperties.idType || !C24750yX.areEqual(this.idValue, internalProperties.idValue)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int getIdType() {
            return this.idType;
        }

        public final String getIdValue() {
            return this.idValue;
        }

        public final int getMailboxType() {
            return this.mailboxType;
        }

        public int hashCode() {
            return AbstractC93734aB.A05(this.idValue, ((this.mailboxType * 31) + this.idType) * 31);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("InternalProperties(mailboxType=");
            sbA0k.append(this.mailboxType);
            sbA0k.append(", idType=");
            sbA0k.append(this.idType);
            sbA0k.append(", idValue=");
            return AbstractC22360AkL.A0t(this.idValue, sbA0k);
        }
    }

    static {
        C20050pB.loadLibrary("sdkthreadidentifierjni");
    }

    public static final native InternalProperties getSDKThreadIdentifierObject(String str);

    public static final native String getSDKThreadIdentifierString(int i, int i2, String str);

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final InternalProperties getSDKThreadIdentifierObject(String str) {
            return ThreadIdentifier.getSDKThreadIdentifierObject(str);
        }

        public final String getSDKThreadIdentifierString(int i, int i2, String str) {
            return ThreadIdentifier.getSDKThreadIdentifierString(i, i2, str);
        }

        public Companion() {
        }
    }
}
