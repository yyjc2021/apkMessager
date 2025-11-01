package com.facebook.messaging.threadcapabilities.graphql.cache.impl;

import java.util.Set;
import kotlinx.serialization.Serializable;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C55423Rhd;
import p000X.C5IV;
import p000X.OIS;

@Serializable
/* loaded from: classes9.dex */
public final class ThreadKeyCapabilitiesGraphQLState extends C0JW {
    public long A00;
    public Set A01;
    public static final Companion Companion = new Companion();
    public static final C47R[] A02 = {new C55423Rhd(C5IV.A01), null};

    public final class Companion {
        public final C47R serializer() {
            return OIS.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadKeyCapabilitiesGraphQLState) {
                ThreadKeyCapabilitiesGraphQLState threadKeyCapabilitiesGraphQLState = (ThreadKeyCapabilitiesGraphQLState) obj;
                if (!C24750yX.areEqual(this.A01, threadKeyCapabilitiesGraphQLState.A01) || this.A00 != threadKeyCapabilitiesGraphQLState.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadKeyCapabilitiesGraphQLState(capabilityNames=");
        sbA0k.append(this.A01);
        sbA0k.append(", expirationMillis=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
